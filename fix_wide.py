#!/usr/bin/env python3
"""Replace findDex in AW.smali with an even-pair register version, and fix
the odd-wide consts in dumpPayload/sendDex. ART requires wide pairs to start
on an even register and rejects merged int/long types on the same register."""
import re, sys

AW = '/home/user/v6w/smali/com/SecShell/SecShell/AW.smali'
src = open(AW).read()

NEW_FINDDEX = r'''.method private static findDex([Ljava/lang/String;)J
    .locals 18

    if-eqz p0, :ret_neg

    const/4 v0, 0x0

    move-object/from16 v1, p0

    array-length v1, v1

    move v2, v1

    :lineloop
    if-ge v0, v2, :ret_neg

    aget-object v3, p0, v0

    add-int/lit8 v0, v0, 0x1

    if-eqz v3, :lineloop

    const-string v4, "-"

    invoke-virtual {v3, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    if-ltz v4, :lineloop

    const/4 v5, 0x0

    invoke-virtual {v3, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    const/16 v1, 0x10

    invoke-static {v5, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v10

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v3, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    const-string v4, " "

    invoke-virtual {v7, v4}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v4

    if-ltz v4, :lineloop

    const/4 v5, 0x0

    invoke-virtual {v7, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v5

    const/16 v1, 0x10

    invoke-static {v5, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v8

    sub-long v16, v8, v10

    add-int/lit8 v14, v4, 0x1

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v15

    if-ge v14, v15, :lineloop

    invoke-virtual {v7, v14}, Ljava/lang/String;->charAt(I)C

    move-result v14

    const/16 v15, 0x72

    if-ne v14, v15, :lineloop

    const-string v4, ".apk"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".so"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".oat"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".vdex"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".jar"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, ".art"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-string v4, "/dev/"

    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :lineloop

    const-wide/32 v6, 0x100000

    cmp-long v14, v16, v6

    if-gez v14, :probe

    goto :lineloop

    :probe
    const/4 v4, 0x0

    :probeloop
    const/16 v5, 0x10

    if-ge v4, v5, :lineloop

    int-to-long v8, v4

    const/16 v1, 0xc

    shl-long/2addr v8, v1

    add-long v6, v10, v8

    new-instance v9, Ljava/io/FileInputStream;

    const-string v5, "/proc/self/mem"

    invoke-direct {v9, v5}, Ljava/io/FileInputStream;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v6, v7}, Ljava/io/FileInputStream;->skip(J)J

    const/16 v5, 0x30

    new-array v5, v5, [B

    invoke-virtual {v9, v5}, Ljava/io/FileInputStream;->read([B)I

    move-result v1

    invoke-virtual {v9}, Ljava/io/FileInputStream;->close()V

    const/16 v9, 0x30

    if-lt v1, v9, :nextpage

    const/4 v9, 0x0

    aget-byte v1, v5, v9

    const/16 v14, 0x64

    if-ne v1, v14, :nextpage

    const/4 v9, 0x1

    aget-byte v1, v5, v9

    const/16 v14, 0x65

    if-ne v1, v14, :nextpage

    const/4 v9, 0x2

    aget-byte v1, v5, v9

    const/16 v14, 0x78

    if-ne v1, v14, :nextpage

    const/4 v9, 0x3

    aget-byte v1, v5, v9

    const/16 v14, 0xa

    if-ne v1, v14, :nextpage

    const/4 v9, 0x4

    aget-byte v1, v5, v9

    const/16 v14, 0x30

    if-ne v1, v14, :nextpage

    const/4 v9, 0x5

    aget-byte v1, v5, v9

    const/16 v14, 0x33

    if-ne v1, v14, :nextpage

    const/4 v9, 0x6

    aget-byte v1, v5, v9

    add-int/lit8 v1, v1, -0x35

    if-ltz v1, :nextpage

    const/16 v14, 0x4

    if-gt v1, v14, :nextpage

    const/4 v9, 0x7

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x24

    aget-byte v1, v5, v9

    const/16 v14, 0x70

    if-ne v1, v14, :nextpage

    const/16 v9, 0x25

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x26

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x27

    aget-byte v1, v5, v9

    if-nez v1, :nextpage

    const/16 v9, 0x20

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v12, v1

    const/16 v9, 0x21

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x8

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const/16 v9, 0x22

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x10

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const/16 v9, 0x23

    aget-byte v1, v5, v9

    const/16 v14, 0xff

    and-int/2addr v1, v14

    int-to-long v14, v1

    const/16 v1, 0x18

    shl-long/2addr v14, v1

    or-long/2addr v12, v14

    const-wide/32 v8, 0x1000000

    cmp-long v14, v12, v8

    if-ltz v14, :fs_ok

    goto :nextpage

    :fs_ok
    int-to-long v8, v4

    const/16 v1, 0xc

    shl-long/2addr v8, v1

    sub-long v10, v16, v8

    cmp-long v14, v12, v10

    if-gtz v14, :nextpage

    const-wide v8, 0x4d7cd98

    cmp-long v14, v12, v8

    if-eqz v14, :nextpage

    return-wide v6

    :nextpage
    add-int/lit8 v4, v4, 0x1

    goto :probeloop

    :ret_neg
    const-wide/16 v6, -0x1

    return-wide v6
.end method'''

# splice findDex
m = re.search(r'\.method private static findDex\(\[Ljava/lang/String;\)J.*?\.end method', src, re.S)
assert m, 'findDex not found'
src = src[:m.start()] + NEW_FINDDEX + src[m.end():]

# dumpPayload sleep: odd-wide v1 pair -> v4/v5 (cmp-const already even, skip)
old2 = '''    const-wide/16 v1, 0xc8

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V'''
new2 = '''    const-wide/16 v4, 0xc8

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V'''
if old2 in src:
    src = src.replace(old2, new2, 1)
elif new2 not in src:
    raise SystemExit('dumpPayload sleep state unknown')

# sendDex sleep: odd-wide v3 -> v4/v5
old3 = '''    const-wide/16 v3, 0x1f4

    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V'''
new3 = '''    const-wide/16 v4, 0x1f4

    invoke-static {v4, v5}, Ljava/lang/Thread;->sleep(J)V'''
if old3 in src:
    src = src.replace(old3, new3, 1)
elif new3 not in src:
    raise SystemExit('sendDex sleep state unknown')

open(AW, 'w').write(src)
print('spliced OK')

# global audit: every wide-producing instruction must target an EVEN register
WIDE = re.compile(r'^\s*(move-result-wide|int-to-long|long-to-int\s+skip|const-wide[^\s]*|add-long[^\s]*|sub-long[^\s]*|mul-long|div-long|rem-long|and-long|or-long|xor-long|shl-long|shr-long|ushr-long)\s+(v\d+)', re.M)
bad = []
for mm in WIDE.finditer(src):
    reg = mm.group(2)
    n = int(reg[1:])
    # add-long vAA, vBB, vCC -> dest is first vN
    if n % 2 == 1:
        line = src[:mm.start()].count('\n') + 1
        bad.append((line, mm.group(0).strip()))
NIBBLE = re.compile(r'^\s*(int-to-long|long-to-int|int-to-char|int-to-byte|neg-long|not-long|neg-int|not-int|\w+-long/2addr|\w+-int/2addr|\w+-float/2addr|\w+-double/2addr|move-wide/16|move/16|move-object/16)\s+(v\d+)', re.M)
for mm in NIBBLE.finditer(src):
    n = int(mm.group(2)[1:])
    if n > 15:
        line = src[:mm.start()].count('\n') + 1
        bad.append((line, mm.group(0).strip() + ' [nibble>15]'))
if bad:
    print('ODD WIDE DESTINATIONS:')
    for l, t in bad: print(' ', l, t)
    sys.exit(1)
print('even-wide audit PASS')
