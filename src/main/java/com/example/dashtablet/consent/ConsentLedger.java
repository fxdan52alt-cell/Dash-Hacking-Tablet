package com.example.dashtablet.consent;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * Server-owned, purpose-scoped consent state. Call only from the logical server thread.
 * This class records consent; it does not execute or authorize gameplay effects by itself.
 */
public final class ConsentLedger {
    public enum Purpose {
        VISUAL_EFFECTS,
        MOVEMENT_CHALLENGE,
        INVENTORY_PREVIEW,
        STATUS_SHARING
    }

    public enum RequestStatus {
        CREATED,
        INVALID,
        DUPLICATE,
        ALREADY_CONSENTED
    }

    public enum ReplyStatus {
        ACCEPTED,
        REJECTED,
        NOT_FOUND,
        NOT_TARGET,
        EXPIRED
    }

    public record Request(UUID id, UUID requester, UUID target, Purpose purpose, long expiresAtTick) {}
    public record Session(UUID requester, UUID target, Purpose purpose, long expiresAtTick) {}

    private record ConsentKey(UUID requester, UUID target, Purpose purpose) {}

    private final Map<UUID, Request> pending = new HashMap<>();
    private final Map<ConsentKey, Session> active = new HashMap<>();

    public synchronized RequestStatus request(
            UUID requester, UUID target, Purpose purpose, long nowTick, long ttlTicks) {
        expire(nowTick);
        if (requester == null || target == null || purpose == null
                || requester.equals(target) || nowTick < 0 || ttlTicks <= 0
                || Long.MAX_VALUE - nowTick < ttlTicks) {
            return RequestStatus.INVALID;
        }

        ConsentKey key = new ConsentKey(requester, target, purpose);
        if (active.containsKey(key)) {
            return RequestStatus.ALREADY_CONSENTED;
        }
        boolean duplicate = pending.values().stream().anyMatch(r ->
                r.requester().equals(requester)
                        && r.target().equals(target)
                        && r.purpose() == purpose);
        if (duplicate) {
            return RequestStatus.DUPLICATE;
        }

        UUID id = UUID.randomUUID();
        pending.put(id, new Request(id, requester, target, purpose, nowTick + ttlTicks));
        return RequestStatus.CREATED;
    }

    /** Only the intended target may answer a request. */
    public synchronized ReplyStatus reply(
            UUID respondingPlayer, UUID requestId, boolean accept, long nowTick, long sessionTtlTicks) {
        if (respondingPlayer == null || requestId == null) {
            return ReplyStatus.NOT_FOUND;
        }
        Request request = pending.get(requestId);
        if (request == null) {
            return ReplyStatus.NOT_FOUND;
        }
        if (!request.target().equals(respondingPlayer)) {
            return ReplyStatus.NOT_TARGET;
        }
        pending.remove(requestId);
        if (nowTick >= request.expiresAtTick() || nowTick < 0) {
            return ReplyStatus.EXPIRED;
        }
        if (!accept) {
            return ReplyStatus.REJECTED;
        }
        if (sessionTtlTicks <= 0 || Long.MAX_VALUE - nowTick < sessionTtlTicks) {
            return ReplyStatus.EXPIRED;
        }

        ConsentKey key = new ConsentKey(request.requester(), request.target(), request.purpose());
        active.put(key, new Session(request.requester(), request.target(), request.purpose(),
                nowTick + sessionTtlTicks));
        return ReplyStatus.ACCEPTED;
    }

    /**
     * Either participant can revoke a matching session or cancel a pending request
     * between the same pair for the specified purpose.
     *
     * @return true when any active session or pending request was removed
     */
    public synchronized boolean revoke(UUID actor, UUID otherPlayer, Purpose purpose) {
        if (actor == null || otherPlayer == null || purpose == null || actor.equals(otherPlayer)) {
            return false;
        }
        ConsentKey forward = new ConsentKey(actor, otherPlayer, purpose);
        ConsentKey reverse = new ConsentKey(otherPlayer, actor, purpose);
        boolean removed = active.remove(forward) != null;
        removed |= active.remove(reverse) != null;
        int pendingBefore = pending.size();
        pending.values().removeIf(r ->
                r.purpose() == purpose
                        && ((r.requester().equals(actor) && r.target().equals(otherPlayer))
                        || (r.requester().equals(otherPlayer) && r.target().equals(actor))));
        return removed || pending.size() < pendingBefore;
    }

    public synchronized boolean hasConsent(
            UUID requester, UUID target, Purpose purpose, long nowTick) {
        expire(nowTick);
        Session session = active.get(new ConsentKey(requester, target, purpose));
        return session != null && nowTick >= 0 && nowTick < session.expiresAtTick();
    }

    /** Remove all pending requests and sessions involving a disconnecting player. */
    public synchronized void clearPlayer(UUID player) {
        if (player == null) return;
        pending.values().removeIf(r -> r.requester().equals(player) || r.target().equals(player));
        active.keySet().removeIf(k -> k.requester().equals(player) || k.target().equals(player));
    }

    /** Expire pending requests and active sessions using the server's monotonic tick count. */
    public synchronized void expire(long nowTick) {
        if (nowTick < 0) return;
        pending.values().removeIf(r -> nowTick >= r.expiresAtTick());
        active.values().removeIf(s -> nowTick >= s.expiresAtTick());
    }

    public synchronized int pendingCount() {
        return pending.size();
    }

    public synchronized int activeSessionCount() {
        return active.size();
    }

    public synchronized Set<Request> pendingFor(UUID target) {
        Set<Request> result = new HashSet<>();
        if (target != null) {
            for (Request request : pending.values()) {
                if (request.target().equals(target)) result.add(request);
            }
        }
        return Set.copyOf(result);
    }
}
