package com.example.dashtablet.consent;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ConsentLedgerTest {
    private final ConsentLedger ledger = new ConsentLedger();
    private final UUID requester = UUID.randomUUID();
    private final UUID target = UUID.randomUUID();

    private ConsentLedger.Request createRequest(ConsentLedger.Purpose purpose) {
        assertEquals(ConsentLedger.RequestStatus.CREATED, ledger.request(requester, target, purpose, 10, 100));
        return ledger.pendingFor(target).iterator().next();
    }

    @Test
    void onlyTargetCanAccept() {
        var request = createRequest(ConsentLedger.Purpose.VISUAL_EFFECTS);
        assertEquals(ConsentLedger.ReplyStatus.NOT_TARGET,
                ledger.reply(requester, request.id(), true, 11, 200));
        assertFalse(ledger.hasConsent(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, 12));
        assertEquals(1, ledger.pendingCount(), "an unrelated player must not consume the request");
    }

    @Test
    void acceptanceIsPurposeScopedAndExpires() {
        var request = createRequest(ConsentLedger.Purpose.VISUAL_EFFECTS);
        assertEquals(ConsentLedger.ReplyStatus.ACCEPTED,
                ledger.reply(target, request.id(), true, 11, 20));
        assertTrue(ledger.hasConsent(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, 12));
        assertFalse(ledger.hasConsent(requester, target, ConsentLedger.Purpose.STATUS_SHARING, 12));
        assertFalse(ledger.hasConsent(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, 31));
    }

    @Test
    void rejectionDoesNotCreateSession() {
        var request = createRequest(ConsentLedger.Purpose.STATUS_SHARING);
        assertEquals(ConsentLedger.ReplyStatus.REJECTED,
                ledger.reply(target, request.id(), false, 11, 20));
        assertEquals(0, ledger.activeSessionCount());
    }

    @Test
    void duplicateAndSelfRequestsAreRejected() {
        assertEquals(ConsentLedger.RequestStatus.CREATED,
                ledger.request(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, 1, 20));
        assertEquals(ConsentLedger.RequestStatus.DUPLICATE,
                ledger.request(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, 2, 20));
        assertEquals(ConsentLedger.RequestStatus.INVALID,
                ledger.request(requester, requester, ConsentLedger.Purpose.VISUAL_EFFECTS, 2, 20));
    }

    @Test
    void eitherParticipantCanRevoke() {
        var request = createRequest(ConsentLedger.Purpose.MOVEMENT_CHALLENGE);
        assertEquals(ConsentLedger.ReplyStatus.ACCEPTED,
                ledger.reply(target, request.id(), true, 11, 200));
        assertTrue(ledger.revoke(target, requester, ConsentLedger.Purpose.MOVEMENT_CHALLENGE));
        assertFalse(ledger.hasConsent(requester, target, ConsentLedger.Purpose.MOVEMENT_CHALLENGE, 12));
    }

    @Test
    void eitherParticipantCanCancelPendingRequest() {
        createRequest(ConsentLedger.Purpose.STATUS_SHARING);
        assertTrue(ledger.revoke(target, requester, ConsentLedger.Purpose.STATUS_SHARING));
        assertEquals(0, ledger.pendingCount());
        assertFalse(ledger.revoke(target, requester, ConsentLedger.Purpose.STATUS_SHARING));
    }

    @Test
    void disconnectClearsBothDirectionsAndPendingRequests() {
        var request = createRequest(ConsentLedger.Purpose.INVENTORY_PREVIEW);
        assertEquals(ConsentLedger.ReplyStatus.ACCEPTED,
                ledger.reply(target, request.id(), true, 11, 200));
        ledger.request(target, requester, ConsentLedger.Purpose.STATUS_SHARING, 12, 100);
        ledger.clearPlayer(target);
        assertEquals(0, ledger.pendingCount());
        assertEquals(0, ledger.activeSessionCount());
    }

    @Test
    void expiredRequestCannotBeAccepted() {
        var request = createRequest(ConsentLedger.Purpose.VISUAL_EFFECTS);
        assertEquals(ConsentLedger.ReplyStatus.EXPIRED,
                ledger.reply(target, request.id(), true, 111, 20));
    }

    @Test
    void invalidClockCannotReportConsent() {
        var request = createRequest(ConsentLedger.Purpose.VISUAL_EFFECTS);
        assertEquals(ConsentLedger.ReplyStatus.ACCEPTED,
                ledger.reply(target, request.id(), true, 11, 20));
        assertFalse(ledger.hasConsent(requester, target, ConsentLedger.Purpose.VISUAL_EFFECTS, -1));
    }
}
