#!/usr/bin/env python3
"""Generates working placeholder PNGs (stdlib only). Never overwrites an existing file
unless --force is given, so user-supplied art is safe. Usage: python3 tools/generate_placeholders.py [--force]"""
import json, os, struct, sys, zlib

ROOT = os.path.join(os.path.dirname(__file__), "..", "src", "main", "resources", "assets", "dashtablet", "textures")
FORCE = "--force" in sys.argv

def png(path, w, h, px):
    raw = b"".join(b"\x00" + b"".join(bytes(px(x, y)) for x in range(w)) for y in range(h))
    def chunk(t, d):
        c = struct.pack(">I", len(d)) + t + d
        return c + struct.pack(">I", zlib.crc32(t + d) & 0xffffffff)
    data = b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", w, h, 8, 6, 0, 0, 0)) \
        + chunk(b"IDAT", zlib.compress(raw, 9)) + chunk(b"IEND", b"")
    os.makedirs(os.path.dirname(path), exist_ok=True)
    with open(path, "wb") as f:
        f.write(data)

BG=(14,10,24,255); EDGE=(160,60,255,255); FILL=(30,18,52,255); HOVER=(52,28,92,255); OFF=(40,40,48,255)
def box(fill, edge, b=1):
    return lambda w, h: (lambda x, y: edge if (x<b or y<b or x>=w-b or y>=h-b) else fill)
def solid(c): return lambda w, h: (lambda x, y: c)
def checker(a, b_, n=8): return lambda w, h: (lambda x, y: a if ((x//n)+(y//n))%2==0 else b_)
def noise(base): return lambda w, h: (lambda x, y: (base[0],base[1],base[2], 40 + ((x*31+y*17)%90)))
def icon(c): return lambda w, h: (lambda x, y: c if (abs(x-w/2)+abs(y-h/2) < w/2.6) else (0,0,0,0))
def dot(c): return lambda w, h: (lambda x, y: c if ((x-w/2+.5)**2+(y-h/2+.5)**2 < (w/2)**2) else (0,0,0,0))

N9 = lambda w, h, b: {"gui": {"scaling": {"type": "nine_slice", "width": w, "height": h, "border": b}}}
S = "gui/sprites/tablet/"
# (relative path, w, h, painter, optional mcmeta)
SPECS = [
 ("item/hacking_tablet.png", 16,16, lambda w,h:(lambda x,y: EDGE if (x in(2,13) or y in(1,14)) and 2<=x<=13 and 1<=y<=14 else (FILL if 2<=x<=13 and 1<=y<=14 else (0,0,0,0))), None),
 ("gui/tablet/background.png", 256,256, box(BG, EDGE, 2), None),
 ("gui/tablet/scanline.png", 256,16, noise((160,60,255)), None),
 (S+"panel.png", 32,32, box(FILL,EDGE,1), N9(32,32,4)),
 (S+"button.png", 200,20, box(FILL,EDGE,1), N9(200,20,3)),
 (S+"button_highlighted.png", 200,20, box(HOVER,EDGE,1), N9(200,20,3)),
 (S+"button_disabled.png", 200,20, box(OFF,(90,90,100,255),1), N9(200,20,3)),
 (S+"tab.png", 32,24, box(FILL,EDGE,1), N9(32,24,3)),
 (S+"tab_selected.png", 32,24, box(HOVER,(220,140,255,255),1), N9(32,24,3)),
 (S+"search_field.png", 200,20, box(BG,EDGE,1), N9(200,20,3)),
 (S+"status_online.png", 8,8, dot((60,255,120,255)), None),
 (S+"status_offline.png", 8,8, dot((120,120,130,255)), None),
 (S+"status_active.png", 8,8, dot((190,80,255,255)), None),
 (S+"status_error.png", 8,8, dot((255,70,70,255)), None),
 ("gui/overlay/corruption_purple.png", 256,256, noise((150,0,220)), None),
 ("gui/overlay/distortion_noise.png", 256,256, noise((255,255,255)), None),
 ("gui/overlay/missing_texture.png", 16,16, checker((0,0,0,255),(248,0,248,255),8), None),
 ("gui/sprites/overlay/fake_error_window.png", 32,32, box((200,200,205,255),(40,40,60,255),2), N9(32,32,4)),
 ("gui/sprites/overlay/usb_toast.png", 160,32, box(FILL,EDGE,1), N9(160,32,4)),
 ("gui/sprites/overlay/terminal_bg.png", 32,32, box((0,8,0,255),(0,120,0,255),1), N9(32,32,3)),
 ("particle/corruption.png", 8,8, dot((190,80,255,255)), None),
]
for cat in ["infection_access","player_effects","inventory_visual","fake_events_chat","pc_pranks","world_server","settings","logs"]:
    SPECS.append((S+"icon_%s.png" % cat, 16,16, icon(EDGE), None))

made = 0
for rel, w, h, painter, meta in SPECS:
    p = os.path.join(ROOT, rel)
    if FORCE or not os.path.exists(p):
        png(p, w, h, painter(w, h)); made += 1
    if meta and (FORCE or not os.path.exists(p + ".mcmeta")):
        with open(p + ".mcmeta", "w") as f: json.dump(meta, f, indent=2)
print("placeholders written: %d of %d" % (made, len(SPECS)))
