#!/usr/bin/env python3
"""
Patch classes2.dex, classes4.dex, classes7.dex, classes8.dex, and classes9.dex during APK staging:

1. classes2.dex:
   - Auto-logs in as "Beloved" across com.transsnet.loginapi.bean.UserInfo and
     com.transsnet.login.r (ILoginApi implementation) while preserving real server
     X-Client-Token / X-User / Bearer JWT authentication.
   - Disables CertificatePinner in zg.c.j() and Cronet interceptor in zg.c.f()
     so OkHttp interceptors in AppPatch always run.
   - Removes premium badge on com.transsion.moviedetailapi.DownloadItem.getRequireMemberType().
   - Enables 5 concurrent downloads (oy.c.<init> d = 5) and removes non-premium
     speed throttling (oy.c.l() = 1.0, oy.c.d() = 0L).
   - Forces DownloadEsHelper.i() to sync rootPath (this.g) directly from lj.b$a.e()
     and rootPathType (this.i) = 1 so downloads write directly to the active directory
     without staging in internal storage.

2. classes4.dex:
   - Spoofs X-Client-Info package_name="com.community.oneroom" and
     version_code=50020131 in yg.b$a.c() so the backend returns real video and
     trailer URLs instead of "update required" placeholder notices.
   - Redirects com.blankj.utilcode.util.w.a() and w.b() to query available/total
     storage space of System.getProperty("downloadPath", "/sdcard/") instead of
     internal /data storage.

3. classes7.dex:
   - Removes Kotlin Intrinsics.h non-null parameter assertions in MemberDetail.<init>,
     MemberDetail.setRewardInfo, and PremiumV2CheckAccessDto.<init>.
   - Removes premium badges & unlocks resolutions on DownloadBean, VipInfo,
     MemberResolutionBean, and DownloadResolutionItem.
   - Hooks lj.b$a.e() to return the user's custom output directory from MMKV
     ("rootPath") when set, falling back to Android/data/.../files/Download
     directly (without the "/d" subfolder).
   - Suppresses "Ads skipped for Premium" tip banner in
     PlaybackPremiumTipView.setPremiumTip().

4. classes8.dex:
   - Suppresses server-driven WarningMessageDialog in AppLifeStatusUIImpl.a().
   - Populates Beloved + TV Pro MemberInfo in MeViewmodel.T().
   - Enables DASH streams alongside DEFAULT/HLS in StreamFloatManager.o().
   - Removes premium badges on ShortTV / PUGC items.
   - Patches downloading item UI (ly.g.B, ly.g.C, ly.g.y, DownloadingHolder.u)
     to display downloaded/total size ("current/total"), current internet speed
     (without the "+XXX/s" premium badge), time left ("<speed>/s <time> left"),
     and the pause icon (ic_download_pause).
   - Hooks com.transsion.subtitle_download.task.b.<clinit>() so "subtitle" and
     "subtitle_zip" are placed inside lj.b$a.e() (the active output directory).
   - Updates DownloadTaskUtil.e() and DownloadReDetectorPathSettingFragment.O0()
     so downloads always output to the active directory.

5. classes9.dex:
   - Updates X/2013's XOR-encoded expectedSignature to keystore/damjay_debug.keystore.
   - Sets X/2099.featureMask to 0x00 so all GETMODPC dialogs are disabled.
"""
import hashlib
import os
import struct
import sys
import zlib

OLD_SIG_HEX = "6a765a8e45dab6b48aa5bfc4e8e70659b347781de64c3ff530f27dc43f1be9a4"
NEW_SIG_HEX = "805895fcaf1b3b3a20cd9d249e90a6331425e0e98c2d4a1683a0bbd06188cfc2"
XOR_KEY = 0x550


def update_dex_headers(buf: bytearray) -> None:
    sha1 = hashlib.sha1(buf[32:]).digest()
    buf[12:32] = sha1
    checksum = zlib.adler32(buf[12:]) & 0xFFFFFFFF
    struct.pack_into("<I", buf, 8, checksum)


def patch_return_void_nop(buf: bytearray, code_off: int) -> None:
    tries = struct.unpack_from("<H", buf, code_off + 6)[0]
    insns_sz = struct.unpack_from("<I", buf, code_off + 12)[0]
    assert tries == 0, f"Unexpected tries={tries} at 0x{code_off:06x}"
    insns_off = code_off + 16
    buf[insns_off : insns_off + insns_sz * 2] = b"\x0e\x00" + (b"\x00\x00" * (insns_sz - 1))


def write_code_units(buf: bytearray, code_off: int, expected_size: int, units: list) -> None:
    insns_size = struct.unpack_from("<I", buf, code_off + 12)[0]
    if insns_size != expected_size:
        raise RuntimeError(
            f"Unexpected insns_size at 0x{code_off:x}: got {insns_size}, expected {expected_size}"
        )
    if len(units) != expected_size:
        raise RuntimeError(
            f"Unit count mismatch at 0x{code_off:x}: got {len(units)}, expected {expected_size}"
        )
    struct.pack_into(f"<{expected_size}H", buf, code_off + 16, *units)


def patch_classes2(path: str) -> None:
    with open(path, "rb") as f:
        buf = bytearray(f.read())

    # 1. Place "Beloved" at string_ids[3595] (0x0e0b) while keeping string_data_item
    #    contiguous up to string_ids[3597] (0x0edd17) and strictly sorted.
    _, s_off = struct.unpack_from("<II", buf, 56)
    off_3595 = struct.unpack_from("<I", buf, s_off + 4 * 3595)[0]
    off_3597 = struct.unpack_from("<I", buf, s_off + 4 * 3597)[0]
    beloved_entry = b"\x07Beloved\x00"
    off_3596_new = off_3595 + len(beloved_entry)
    rem_len = off_3597 - off_3596_new - 2  # minus 1-byte uleb128 length and 1-byte NUL
    base_3596 = b"Bidding price is less than min price"
    padded_3596 = bytes([rem_len]) + base_3596 + (b" " * (rem_len - len(base_3596))) + b"\x00"
    assert off_3595 + len(beloved_entry) + len(padded_3596) == off_3597
    buf[off_3595:off_3597] = beloved_entry + padded_3596
    struct.pack_into("<I", buf, s_off + 4 * 3596, off_3596_new)

    # 2. Patch ONLY UserInfo.getNickname() and getUsername() to return "Beloved" (str 0x0e0b)
    #    Leave getToken() and getUserId() untouched so real server JWTs & UIDs work.
    beloved_getter = bytes.fromhex("1a000b0e1100")  # const-string v0, "Beloved"; return-object v0
    for code_off in (0x364DD4, 0x364E94):  # getNickname, getUsername
        buf[code_off + 16 : code_off + 22] = beloved_getter

    # UserInfo.getUserType() -> const/4 v0, 0x1; return v0; nop
    buf[0x364E7C + 16 : 0x364E7C + 22] = bytes.fromhex("12100f000000")

    # 3. Patch com.transsnet.login.r.a() (isLogin, 0x364768, tries=0, insns_sz=18)
    a_insns_sz = struct.unpack_from("<I", buf, 0x364768 + 12)[0]
    buf[0x364768 + 16 : 0x364768 + 16 + a_insns_sz * 2] = b"\x12\x10\x0f\x00" + (b"\x00\x00" * (a_insns_sz - 2))

    # 4. Patch tries=0 login-prompt / logout UI methods (Q, L, j) to return-void + nop
    for code_off in (0x364444, 0x3646EC, 0x364BA8):
        patch_return_void_nop(buf, code_off)

    # 5. Disable CertificatePinner in zg.c.j() (code_off=0x394988, 171 cu)
    j_insns = 0x394988 + 16
    for i in range(157, 166):
        struct.pack_into("<H", buf, j_insns + i * 2, 0x0000)

    # 6. Disable Cronet interceptor in zg.c.f() (code_off=0x394850, 128 cu) -> return null
    f_insns = 0x394850 + 16
    for i in range(0, 96):
        struct.pack_into("<H", buf, f_insns + i * 2, 0x0000)
    struct.pack_into("<HH", buf, f_insns + 96 * 2, 0x0012, 0x0011)

    # 7. Remove premium badge on MovieDetail DownloadItem (code_off=0x32789c, 3 cu) -> return null
    write_code_units(buf, 0x32789C, 3, [0x0012, 0x0011, 0x0000])

    # 8. Maximize download thread pool, enable 5 concurrent downloads with 8 threads each,
    #    set downloadRangeSize to 16 MiB, increase retryDownloadCount to 20, and remove all
    #    speed throttling in DownloadExecutor & oy.c:
    #    - DownloadExecutor.<clinit> (code_off=0x35044c, 62 cu): cu[32] 8 -> 64 threads
    assert struct.unpack_from("<H", buf, 0x35044C + 16 + 32 * 2)[0] == 0x0008
    struct.pack_into("<H", buf, 0x35044C + 16 + 32 * 2, 0x0040)
    #    - oy.c.<init> (code_off=0x392a88, 64 cu): cu[14] const/4 v0, 5; cu[29] nop (don't divide e by d)
    struct.pack_into("<H", buf, 0x392A88 + 16 + 14 * 2, 0x5012)
    assert struct.unpack_from("<H", buf, 0x392A88 + 16 + 29 * 2)[0] == 0x10B3
    struct.pack_into("<H", buf, 0x392A88 + 16 + 29 * 2, 0x0000)
    #    - oy.c.f()I (code_off=0x392c88, 3 cu) -> return 8 (threads per task; 5 * 8 = 40 <= 64 pool threads)
    write_code_units(buf, 0x392C88, 3, [0x0013, 0x0008, 0x000F])
    #    - oy.c.k()J (code_off=0x392b6c, 44 cu) & oy.c.g()J (code_off=0x392ca0, 13 cu) -> return 16 MiB (0x01000000L)
    write_code_units(
        buf, 0x392B6C, 44, [0x0017, 0x0000, 0x0100, 0x0010] + [0x0000] * 40
    )
    write_code_units(
        buf, 0x392CA0, 13, [0x0017, 0x0000, 0x0100, 0x0010] + [0x0000] * 9
    )
    #    - oy.c.j()I (code_off=0x392cfc, 3 cu) -> return 20 (retryDownloadCount)
    write_code_units(buf, 0x392CFC, 3, [0x0013, 0x0014, 0x000F])
    #    - oy.c.l()D (code_off=0x392bd4, 48 cu) -> return 0.0 (0% speed reduction)
    write_code_units(
        buf, 0x392BD4, 48, [0x0016, 0x0000, 0x0010] + [0x0000] * 45
    )
    #    - oy.c.d()D (code_off=0x392c44, 13 cu) -> return 0.0 (0% speed reduction)
    write_code_units(
        buf, 0x392C44, 13, [0x0016, 0x0000, 0x0010] + [0x0000] * 10
    )

    # 9. DownloadEsHelper.i()V (code_off=0x353eec, 172 cu):
    #    - cu[12..17]: move-object v2, v0 (always use lj.b$a.e() as download_root_path)
    #    - cu[53..56]: const/4 v1, 0x1 (always use rootPathType = 1 so downloads write
    #      directly to the target directory instead of staging in internal storage)
    i_insns = 0x353EEC + 16
    struct.pack_into("<6H", buf, i_insns + 12 * 2, 0x0207, 0x0000, 0x0000, 0x0000, 0x0000, 0x0000)
    struct.pack_into("<4H", buf, i_insns + 53 * 2, 0x1112, 0x0000, 0x0000, 0x0000)

    # 10. Fix DownloadUtil.z (code_off=0x35dff0):
    #     cu[279] called Subject.getGenre() (0x5233) instead of Subject.getReleaseDate() (0x523f)
    #     right before DownloadBean.setReleaseDate(String).
    assert struct.unpack_from("<H", buf, 0x35DFF0 + 16 + 279 * 2)[0] == 0x5233
    struct.pack_into("<H", buf, 0x35DFF0 + 16 + 279 * 2, 0x523F)

    # 11. Prevent DownloadUtil.i(DownloadBean)Z (code_off=0x35f270, 200 cu) from wiping
    #     progress and ranges when resuming a download: after ensuring the file exists,
    #     return false (v1=0) at cu[67..68] instead of zeroing progress.
    assert struct.unpack_from("<2H", buf, 0x35F270 + 16 + 67 * 2) == (0x023D, 0x005D)
    struct.pack_into("<2H", buf, 0x35F270 + 16 + 67 * 2, 0x010F, 0x0000)

    # 12. In DownloadEsHelper.A(boolean, Continuation) (code_off=0x351d64, 297 cu):
    #     A cache hit already has its metadata; continue at Iterator.hasNext (cu[0x94])
    #     rather than hydrate subtitles again at cu[0x111]. goto offsets are relative:
    #     cu[0xca] + 0x47 = 0x111; cu[0xca] - 54 = 0x94. No iterator step is bypassed.
    assert struct.unpack_from("<H", buf, 0x351D64 + 16 + 202 * 2)[0] == 0x4728
    struct.pack_into("<H", buf, 0x351D64 + 16 + 202 * 2, 0xCA28)

    # 13. In DownloadUtil.s(DownloadBean)Ljava/lang/String; (code_off=0x3602ec, 250 cu):
    #     Nop cu[44..45] (if-nez v3, +4) so const-string v1, "mp4" at cu[46..47] always
    #     executes, ensuring target files are always created as <fileName>.mp4.
    assert struct.unpack_from("<2H", buf, 0x3602EC + 16 + 44 * 2) == (0x0339, 0x0004)
    struct.pack_into("<2H", buf, 0x3602EC + 16 + 44 * 2, 0x0000, 0x0000)

    update_dex_headers(buf)
    with open(path, "wb") as f:
        f.write(buf)


def patch_classes4(path: str) -> None:
    with open(path, "rb") as f:
        buf = bytearray(f.read())

    # 1. Lyg/b$a;->c (code_off=0xbde220, insns_off=0xbde230):
    #    Replace invoke-static c->e(); move-result-object v4 at cu[15..18] (0xbde24e..0xbde256)
    #    with const-string v4, "com.community.oneroom" (0x7cf1); nop; nop.
    #    Replace invoke-static AppUtils->b(); move-result v1 at cu[46..49]
    #    with const v1, 50020131 (0x02fb4883); nop.
    pkg_off = 0xBDE24E
    assert buf[pkg_off : pkg_off + 8] == bytes.fromhex("7100c64000000c04")
    buf[pkg_off : pkg_off + 8] = bytes.fromhex("1a04f17c00000000")

    c_insns = 0xBDE220 + 16
    struct.pack_into("<HHHH", buf, c_insns + 46 * 2, 0x0114, 0x4883, 0x02FB, 0x0000)

    # 2. com.blankj.utilcode.util.w.a()J (0x8bc36c, 13 cu) and w.b()J (0x8bc398, 13 cu):
    #    Use System.getProperty("downloadPath", "/sdcard/") so all free/total storage checks
    #    inspect the active download directory instead of internal /data storage.
    prop_prefix = [
        0x001A, 0x842D,          # const-string v0, "downloadPath"
        0x011A, 0x0D59,          # const-string v1, "/sdcard/"
        0x2071, 0xF35B, 0x0010,  # invoke-static {v0, v1}, System.getProperty(String, String)
        0x000C,                  # move-result-object v0
    ]
    for code_off in (0x8BC36C, 0x8BC398):
        struct.pack_into("<H", buf, code_off + 4, 2)  # outs = 2
        struct.pack_into("<8H", buf, code_off + 16, *prop_prefix)

    update_dex_headers(buf)
    with open(path, "wb") as f:
        f.write(buf)


def patch_classes7(path: str) -> None:
    with open(path, "rb") as f:
        buf = bytearray(f.read())

    # 1. MemberDetail.<init> (0xa6091c): nop out Intrinsics.h(p3, "rewardInfo") (first 10 bytes)
    md_init_off = 0xA6091C + 16
    assert buf[md_init_off : md_init_off + 10] == bytes.fromhex("1a0054ac712069ee0400")
    buf[md_init_off : md_init_off + 10] = b"\x00" * 10

    # 2. MemberDetail.setRewardInfo (0xa60d68): nop out Intrinsics.h(p1, "<set-?>") (first 10 bytes)
    md_set_off = 0xA60D68 + 16
    assert buf[md_set_off : md_set_off + 10] == bytes.fromhex("1a006918712069ee0200")
    buf[md_set_off : md_set_off + 10] = b"\x00" * 10

    # 3. PremiumV2CheckAccessDto.<init> (0xa66a88): nop out Intrinsics.h(p2, "action") + Intrinsics.h(p3, "popup") (first 20 bytes)
    dto_init_off = 0xA66A88 + 16
    assert buf[dto_init_off : dto_init_off + 20] == bytes.fromhex("1a00e16b712069ee03001a0052a7712069ee0400")
    buf[dto_init_off : dto_init_off + 20] = b"\x00" * 20

    # 4. Remove Premium badges & unlock all resolutions in classes7.dex:
    # - DownloadBean.getRequireMemberType() (0x93d934, 3 cu) -> null
    # - VipInfo.getMemberIcon() (0x940cd8, 3 cu) -> null
    # - VipInfo.getRequireMemberType() (0x940d08, 3 cu) -> null
    # - MemberResolutionBean.getVipResolutionTip() (0x941838, 3 cu) -> Boolean.FALSE (0xd57b)
    # - MemberResolutionBean.isUnlock() (0x9418b8, 3 cu) -> Boolean.TRUE (0xd57c)
    # - DownloadResolutionItem.getRequireMemberType() (0xa947b8, 3 cu) -> 0
    write_code_units(buf, 0x93D934, 3, [0x0012, 0x0011, 0x0000])
    write_code_units(buf, 0x940CD8, 3, [0x0012, 0x0011, 0x0000])
    write_code_units(buf, 0x940D08, 3, [0x0012, 0x0011, 0x0000])
    write_code_units(buf, 0x941838, 3, [0x0062, 0xD57B, 0x0011])
    write_code_units(buf, 0x9418B8, 3, [0x0062, 0xD57C, 0x0011])
    write_code_units(buf, 0xA947B8, 3, [0x0012, 0x000F, 0x0000])

    # 5. Patch lj.b$a.e()Ljava/lang/String; (code_off=0xc41994, 57 cu, regs=4, ins=1, outs=3):
    #    Checks MMKV.getString("rootPath", ""); if non-empty, uses it as the base directory,
    #    otherwise falls back to this.c().getAbsolutePath(), and constructs/returns "<baseDir>/d".
    struct.pack_into("<H", buf, 0xC41994 + 4, 3)  # outs = 3 for MMKV.getString & File.<init>(String, String)
    lj_e_cus = [
        0x0062, 0x3A9A,          # sget-object v0, Lcom/transsion/baselib/report/launch/b;->a
        0x106E, 0x363F, 0x0000,  # invoke-virtual {v0}, b()Lcom/tencent/mmkv/MMKV;
        0x000C,                  # move-result-object v0
        0x011A, 0xACD8,          # const-string v1, "rootPath"
        0x021A, 0x0000,          # const-string v2, ""
        0x306E, 0x124E, 0x0210,  # invoke-virtual {v0, v1, v2}, MMKV->getString(String, String)
        0x000C,                  # move-result-object v0
        0x0038, 0x0008,          # if-eqz v0, :fallback (+8 -> cu[22])
        0x1072, 0xE7E7, 0x0000,  # invoke-interface {v0}, CharSequence->length()I
        0x010A,                  # move-result v1
        0x0139, 0x000A,          # if-nez v1, :append_d (+10 -> cu[30])
        # :fallback (cu[22..29])
        0x106E, 0xEF73, 0x0003,  # invoke-virtual {p0}, Llj/b$a;->c()Ljava/io/File;
        0x000C,                  # move-result-object v0
        0x106E, 0xE79E, 0x0000,  # invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
        0x000C,                  # move-result-object v0
        # :append_d (cu[30..44])
        0x011A, 0x7B20,          # const-string v1, "d"
        0x0222, 0x27BC,          # new-instance v2, Ljava/io/File;
        0x3070, 0xE798, 0x0102,  # invoke-direct {v2, v0, v1}, Ljava/io/File;-><init>(String, String)V
        0x106E, 0xE7AC, 0x0002,  # invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z
        0x106E, 0xE79E, 0x0002,  # invoke-virtual {v2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;
        0x000C,                  # move-result-object v0
        0x0011,                  # return-object v0
    ] + [0x0000] * 12
    write_code_units(buf, 0xC41994, 57, lj_e_cus)

    # 6. Suppress "Ads skipped for Premium" banner in PlaybackPremiumTipView.setPremiumTip()V (0xacf47c)
    patch_return_void_nop(buf, 0xACF47C)

    # 7. Patch DownloadBean.getFileName()Ljava/lang/String; (code_off=0x93d4d4, 176 cu, regs=11, ins=1):
    #    Repurpose unused method_id 0x6a57 (MemberProvider->h) to proto 0x1417 ((String)String)
    #    and delegate directly to MemberProvider.h(String) -> hx.FileNameHelper.dispatch(String).
    assert struct.unpack_from("<H", buf, 0x10A3D0 + 2)[0] == 0x1B40
    struct.pack_into("<H", buf, 0x10A3D0 + 2, 0x1417)
    fn_cus = [
        0x0022, 0x2801,          # new-instance v0, Ljava/lang/StringBuilder;
        0x1070, 0xE88B, 0x0000,  # invoke-direct {v0}, StringBuilder;-><init>()V
        0x0213, 0x001F,          # const/16 v2, 0x001f
        0x106E, 0x2EF5, 0x000A,  # invoke-virtual {p0}, DownloadBean->isSeries()Z
        0x010A,                  # move-result v1
        0x206E, 0xE895, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(Z)
        0x206E, 0xE88E, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(C)
    ]
    for fid in (0x37E8, 0x37AF, 0x37B1, 0x37E1):  # se, ep, epse, resolution
        fn_cus.extend([
            0xA152, fid,             # iget v1, p0, fid
            0x206E, 0xE891, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(I)
            0x206E, 0xE88E, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(C)
        ])
    for fid in (0x37F1, 0x37F2, 0x37D0, 0x37DD):  # subjectId, subjectName, name, releaseDate
        fn_cus.extend([
            0xA154, fid,             # iget-object v1, p0, fid
            0x206E, 0xE894, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(String)
            0x206E, 0xE88E, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(C)
        ])
    fn_cus.extend([
        0xA154, 0x37E2,          # iget-object v1, p0, resourceId
        0x206E, 0xE894, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(String)
        0x106E, 0xE89B, 0x0000,  # invoke-virtual {v0}, StringBuilder->toString()String
        0x000C,                  # move-result-object v0
        0x1071, 0x6A57, 0x0000,  # invoke-static {v0}, MemberProvider->h(String)String
        0x000C,                  # move-result-object v0
        0x0011,                  # return-object v0
    ])
    fn_cus.extend([0x0000] * (176 - len(fn_cus)))
    write_code_units(buf, 0x93D4D4, 176, fn_cus)

    # 8. Increase download thread chunk buffer size in lj.b$a.d()I (code_off=0xc4192c, 43 cu)
    #    from 8 KiB (0x2000) to 256 KiB (0x00040000) for maximum I/O throughput.
    write_code_units(buf, 0xC4192C, 43, [0x0015, 0x0004, 0x000F] + [0x0000] * 40)

    # 9. Prevent com.transsion.img.BuildInfo from hashing the re-signed APK via libimg_utils.so
    #    and return the official CLIENT_BUILD tag via MemberProvider.h(null) (method_id 0x6A57),
    #    preserving the original tries=1 / try_item / catch_all structure so code_item byte
    #    length and 4-byte stream alignment in kDexTypeCodeItem remain 100% unchanged:
    #    - BuildInfo.b(String)V (code_off=0xa20228, 85 cu, tries=1, try=[5..55), catch_all=56)
    #    - BuildInfo.a()String  (code_off=0xa201b0, 45 cu, tries=1, try=[7..11), catch_all=16)
    assert struct.unpack_from("<H", buf, 0xA20228 + 6)[0] == 1
    write_code_units(
        buf,
        0xA20228,
        85,
        [0x0000] * 5 + [
            0x0012,                  # cu[5]: const/4 v0, 0 (null)
            0x1071, 0x6A57, 0x0000,  # cu[6..8]: invoke-static {v0}, MemberProvider->h(String)String
        ] + [0x0000] * 46 + [        # cu[9..54]: nop (end of try_item [5..55))
            0x000E,                  # cu[55]: return-void
            0x000D,                  # cu[56]: move-exception v0 (catch_all handler)
            0x000E,                  # cu[57]: return-void
        ] + [0x0000] * 27,           # cu[58..84]: nop
    )

    assert struct.unpack_from("<H", buf, 0xA201B0 + 6)[0] == 1
    write_code_units(
        buf,
        0xA201B0,
        45,
        [0x0000] * 7 + [
            0x0012,                  # cu[7]: const/4 v0, 0 (null)
            0x1071, 0x6A57, 0x0000,  # cu[8..10]: invoke-static {v0}, MemberProvider->h(String)String
            0x000C,                  # cu[11]: move-result-object v0
            0x0011,                  # cu[12]: return-object v0
        ] + [0x0000] * 3 + [         # cu[13..15]: nop
            0x000D,                  # cu[16]: move-exception v0 (catch_all handler)
            0x001A, 0x0000,          # cu[17..18]: const-string v0, ""
            0x0011,                  # cu[19]: return-object v0
        ] + [0x0000] * 25,           # cu[20..44]: nop
    )

    update_dex_headers(buf)
    with open(path, "wb") as f:
        f.write(buf)


def patch_classes8(path: str) -> None:
    with open(path, "rb") as f:
        buf = bytearray(f.read())

    # 1. AppLifeStatusUIImpl.a(FragmentActivity, String, String) code_item at 0x88eb38 -> return-void + nop
    patch_return_void_nop(buf, 0x88EB38)

    # 2. MeViewmodel.T() code_item at 0x92e8a4: populate v6 = ILoginApi.i() (or new UserInfo()
    #    if null) and v7 = IPremiumApi.b().getMemberInfo() (TV Pro MemberInfo).
    me_t_off = 0x92E8A4 + 16 + 0x3A
    me_t_patch = bytes.fromhex(
        "760157692200"  # invoke-direct/range {v34 .. v34}, MeViewmodel->F()ILoginApi
        "0c06"          # move-result-object v6
        "72108aa50600"  # invoke-interface {v6}, ILoginApi->i()UserInfo
        "0c06"          # move-result-object v6
        "39060700"      # if-nez v6, +7 (skip new-instance + invoke-direct)
        "22061f1d"      # new-instance v6, Lcom/transsnet/loginapi/bean/UserInfo;
        "7010a7a50600"  # invoke-direct {v6}, Lcom/transsnet/loginapi/bean/UserInfo;-><init>()V
        "760156692200"  # invoke-direct/range {v34 .. v34}, MeViewmodel->E()IPremiumApi
        "0c07"          # move-result-object v7
        "7210370e0700"  # invoke-interface {v7}, IPremiumApi->b()MemberDetail
        "0c07"          # move-result-object v7
        "6e10450e0700"  # invoke-virtual {v7}, MemberDetail->getMemberInfo()MemberInfo
        "0c07"          # move-result-object v7
        "0000"          # nop (total 28 code units = 56 bytes)
    )
    assert len(me_t_patch) == 56
    buf[me_t_off : me_t_off + 56] = me_t_patch

    # 3. StreamFloatManager.o (code_off=0x97c4e8, insns_off=0x97c4f8):
    #    Replace if-nez v5, :cond_1 (39 05 18 00) at 0x97c53a with goto :cond_1; nop (28 18 00 00)
    #    so DASH streams are accepted alongside DEFAULT/HLS for resolution selection.
    sfm_off = 0x97C53A
    assert buf[sfm_off : sfm_off + 4] == bytes.fromhex("39051800")
    buf[sfm_off : sfm_off + 4] = bytes.fromhex("28180000")

    # 4. Remove premium badges on ShortTV / PUGC items:
    # - shorttv/bean/DownloadItem.getRequireMemberType() (0x7f0740, 3 cu) -> null
    # - shorttv/bean/ShortTVItem.getNeedPaid() (0x7fc584, 3 cu) -> 0
    # - shorttv/bean/Subject.getNeedPaid() (0x800108, 3 cu) -> 0
    # - shorttv_pugc/bean/DownloadItem.getRequireMemberType() (0x851178, 3 cu) -> null
    write_code_units(buf, 0x7F0740, 3, [0x0012, 0x0011, 0x0000])
    write_code_units(buf, 0x7FC584, 3, [0x0012, 0x000F, 0x0000])
    write_code_units(buf, 0x800108, 3, [0x0012, 0x000F, 0x0000])
    write_code_units(buf, 0x851178, 3, [0x0012, 0x0011, 0x0000])

    # 5. Patch ly.g.B (code_off=0xb18384, 397 cu):
    #    a) cu[153..170] (18 cu): always format "current/total" (progress/size) in tv_state_progress
    #    b) cu[321] (1 cu): force pause icon (goto :cond_11 -> R$drawable.ic_download_pause)
    b_insns = 0xB18384 + 16
    b_progress_total = [
        0x031A, 0x1806,          # const-string v3, "/"
        0x206E, 0xCF51, 0x0035,  # invoke-virtual {v5, v3}, StringBuilder.append
        0x3071, 0xF2B4, 0x0CBA,  # invoke-static {v10, v11, v12}, Loh/b;->a(JI)String
        0x030C,                  # move-result-object v3
        0x206E, 0xCF51, 0x0035,  # invoke-virtual {v5, v3}, StringBuilder.append
        0x0360, 0x3EA9,          # sget v3, R$id.tv_state_progress
        0x306E, 0x0931, 0x0531,  # invoke-virtual {v1, v3, v5}, BaseViewHolder.setText
        0x0000,                  # nop
    ]
    struct.pack_into(f"<{len(b_progress_total)}H", buf, b_insns + 153 * 2, *b_progress_total)
    struct.pack_into("<H", buf, b_insns + 321 * 2, 0x0F28)

    # 6. Repurpose unused method_id 0x444a (SplashActivity->d0) to proto 0x1186 ((String)String)
    #    and patch ly.g.C (code_off=0xb186b0, 123 cu, regs=15, ins=4):
    assert struct.unpack_from("<H", buf, 0xBE7D8 + 2)[0] == 0x1AE4
    struct.pack_into("<H", buf, 0xBE7D8 + 2, 0x1186)
    c_cus = [
        0x1012, 0x0113, 0x0008, 0x106E, 0x0BED, 0x000D, 0x0E0A, 0x0E32,
        0x0012, 0x2212, 0x2E32, 0x000F, 0x3212, 0x2E32, 0x000C, 0x0D60,
        0x3E39, 0x206E, 0x092C, 0x00DC, 0x0C0C, 0x206E, 0x03AE, 0x001C,
        0x000E, 0x0E60, 0x3E39, 0x206E, 0x092C, 0x00EC, 0x0E0C, 0x206E,
        0x03AE, 0x001E, 0x0E60, 0x3E68, 0x106E, 0x0BC4, 0x000D, 0x020B,
        0x0416, 0x0000, 0x0E31, 0x0402, 0x0E3C, 0x0004, 0x0216, 0x0001,
        0x3071, 0xF2B4, 0x0032, 0x0E0C, 0x106E, 0x0BEA, 0x000D, 0x010C,
        0x0138, 0x0006, 0x106E, 0xCEC6, 0x0001, 0x040B, 0x106E, 0x0BDC,
        0x000D, 0x060B, 0x64BC, 0x24BE,
        0x0022, 0x23ED,          # new-instance v0, Ljava/lang/StringBuilder;
        0x1070, 0xCF46, 0x0000,  # invoke-direct {v0}, StringBuilder;-><init>()V
        0x0113, 0x001D,          # const/16 v1, 0x001d
        0x206E, 0xCF51, 0x00E0,  # invoke-virtual {v0, v14}, StringBuilder->append(String)
        0x206E, 0xCF49, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(C)
        0x306E, 0xCF4D, 0x0540,  # invoke-virtual {v0, v4, v5}, StringBuilder->append(J)
        0x106E, 0xCF58, 0x0000,  # invoke-virtual {v0}, StringBuilder->toString()String
        0x000C,                  # move-result-object v0
        0x1071, 0x444A, 0x0000,  # invoke-static {v0}, SplashActivity->d0(String)String
        0x0D0C,                  # move-result-object v13
        0x0E60, 0x3EAB,          # sget v14, R$id->tv_time_or_status:I
        0x306E, 0x0931, 0x0DEC,  # invoke-virtual {v12, v14, v13}, BaseViewHolder->setText
        0x000E,                  # return-void
    ]
    c_cus.extend([0x0000] * (123 - len(c_cus)))
    write_code_units(buf, 0xB186B0, 123, c_cus)

    # 7. Patch DownloadingHolder.u (code_off=0x99d4e0, 146 cu, regs=15, ins=2):
    #    Updates p1.currentDownloadSpeed using millisecond-accurate elapsed time (>= 500 ms)
    #    and returns "<speed>/s <meaningful time left>" via SplashActivity.d0 -> hx.FileNameHelper
    u_cus = [
        0x0071, 0xCF5A, 0x0000,  # [ 0] invoke-static {}, System->currentTimeMillis()J
        0x000B,                  # [ 3] move-result-wide v0 (nowMs)
        0xD253, 0x4049,          # [ 4] iget-wide v2, v13, DownloadingHolder->x:J (lastTimeMs)
        0x0616, 0x0000,          # [ 6] const-wide/16 v6, 0
        0x0831, 0x0602,          # [ 8] cmp-long v8, v2, v6
        0x083D, 0x0021,          # [10] if-lez v8, +33 (to [43] :init_baseline)
        0x049C, 0x0200,          # [12] sub-long v4, v0, v2 (elapsedMs)
        0x0816, 0x01F4,          # [14] const-wide/16 v8, 500
        0x0A31, 0x0804,          # [16] cmp-long v10, v4, v8
        0x0A3A, 0x0021,          # [18] if-ltz v10, +33 (to [51] :format_output when elapsedMs < 500)
        0xD05A, 0x4049,          # [20] iput-wide v0, v13, DownloadingHolder->x:J
        0x106E, 0x0BDC, 0x000E,  # [22] invoke-virtual {v14}, DownloadBean->getProgress()J
        0x000B,                  # [25] move-result-wide v0
        0xD253, 0x4048,          # [26] iget-wide v2, v13, DownloadingHolder->w:J
        0xD05A, 0x4048,          # [28] iput-wide v0, v13, DownloadingHolder->w:J
        0x20BC,                  # [30] sub-long/2addr v0, v2 (deltaBytes)
        0x0831, 0x0600,          # [31] cmp-long v8, v0, v6
        0x083D, 0x0012,          # [33] if-lez v8, +18 (to [51] :format_output)
        0x0816, 0x03E8,          # [35] const-wide/16 v8, 1000
        0x80BD,                  # [37] mul-long/2addr v0, v8
        0x40BE,                  # [38] div-long/2addr v0, v4
        0x306E, 0x0C38, 0x010E,  # [39] invoke-virtual {v14, v0, v1}, DownloadBean->setCurrentDownloadSpeed(J)V
        0x0928,                  # [42] goto +9 (to [51] :format_output)
        0xD05A, 0x4049,          # [43] :init_baseline iput-wide v0, v13, DownloadingHolder->x:J
        0x106E, 0x0BDC, 0x000E,  # [45] invoke-virtual {v14}, DownloadBean->getProgress()J
        0x000B,                  # [48] move-result-wide v0
        0xD05A, 0x4048,          # [49] iput-wide v0, v13, DownloadingHolder->w:J
        # [51] :format_output
        0x106E, 0x0BC4, 0x000E, 0x000B, 0x0416, 0x0000, 0x0231, 0x0400,
        0x023C, 0x0004, 0x0016, 0x0001, 0x1212, 0x3071, 0xF2B4, 0x0210,
        0x020C, 0x106E, 0x0BEA, 0x000E, 0x030C, 0x0338, 0x0006, 0x106E,
        0xCEC6, 0x0003, 0x040B, 0x106E, 0x0BDC, 0x000E, 0x060B, 0x64BC,
        0x04BE,
        0x0022, 0x23ED,          # new-instance v0, Ljava/lang/StringBuilder;
        0x1070, 0xCF46, 0x0000,  # invoke-direct {v0}, StringBuilder;-><init>()V
        0x0113, 0x001D,          # const/16 v1, 0x001d
        0x206E, 0xCF51, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(String)
        0x206E, 0xCF49, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(C)
        0x306E, 0xCF4D, 0x0540,  # invoke-virtual {v0, v4, v5}, StringBuilder->append(J)
        0x106E, 0xCF58, 0x0000,  # invoke-virtual {v0}, StringBuilder->toString()String
        0x000C,                  # move-result-object v0
        0x1071, 0x444A, 0x0000,  # invoke-static {v0}, SplashActivity->d0(String)String
        0x000C,                  # move-result-object v0
        0x0011,                  # return-object v0
    ]
    u_cus.extend([0x0000] * (146 - len(u_cus)))
    write_code_units(buf, 0x99D4E0, 146, u_cus)

    # 8. Patch ly.g.y (code_off=0xb187b8, 160 cu):
    #    Compute millisecond-accurate speed ((deltaBytes * 1000L) / elapsedMs) every >= 500 ms
    #    instead of truncating elapsed time to integer seconds and waiting >= 2000 ms.
    ly_g_y = 0xB187B8 + 16
    assert struct.unpack_from("<H", buf, ly_g_y + 38 * 2)[0] == 0x97BE
    assert struct.unpack_from("<H", buf, ly_g_y + 46 * 2)[0] == 0x0002
    assert struct.unpack_from("<2H", buf, ly_g_y + 57 * 2) == (0x0C3D, 0x001A)
    assert struct.unpack_from("<9H", buf, ly_g_y + 101 * 2) == (
        0x043D, 0x0004, 0x7CBE, 0x0A28, 0x0174, 0x0BC4, 0x0011, 0x0C0B, 0x0528
    )
    struct.pack_into("<H", buf, ly_g_y + 38 * 2, 0x0000)            # keep v7 in ms (no / 1000)
    struct.pack_into("<H", buf, ly_g_y + 46 * 2, 0x01F4)            # 500 ms window threshold
    struct.pack_into("<2H", buf, ly_g_y + 57 * 2, 0x0000, 0x0000)   # never reset window on < 500 ms tick
    struct.pack_into(
        "<9H", buf, ly_g_y + 101 * 2,
        0x043D, 0x0009,          # if-lez v4, +9 (to cu[110])
        0x0E16, 0x03E8,          # const-wide/16 v14, 1000
        0xECBD,                  # mul-long/2addr v12, v14
        0x7CBE,                  # div-long/2addr v12, v7
        0x0728,                  # goto +7 (to cu[114])
        0x0000, 0x0000,          # nop; nop
    )

    # 9. Patch com.transsion.subtitle_download.task.b.<clinit> (code_off=0x8aab58, 100 cu)
    #    and strip ACC_FINAL from static fields b (0xb6eed7) and c (0xb6eed9):
    #    Uses new File(Llj/b;->a.e()).getParent() so "subtitle" and "subtitle_zip" are placed
    #    as siblings of "d" inside the chosen base directory (<baseDir>/d, <baseDir>/subtitle,
    #    <baseDir>/subtitle_zip).
    assert buf[0xB6EED7] == 0x1A and buf[0xB6EED9] == 0x1A
    buf[0xB6EED7] = 0x09  # ACC_PUBLIC | ACC_STATIC
    buf[0xB6EED9] = 0x09  # ACC_PUBLIC | ACC_STATIC
    sub_b_insns = 0x8AAB58 + 16
    sub_v0 = [
        0x0062, 0x6D83,          # sget-object v0, Llj/b;->a:Llj/b$a;
        0x106E, 0xEF5E, 0x0000,  # invoke-virtual {v0}, Llj/b$a;->e()Ljava/lang/String;
        0x000C,                  # move-result-object v0
        0x0222, 0x23A0,          # new-instance v2, Ljava/io/File;
        0x2070, 0xCDED, 0x0002,  # invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V
        0x106E, 0xCDF8, 0x0002,  # invoke-virtual {v2}, Ljava/io/File;->getParent()Ljava/lang/String;
        0x000C,                  # move-result-object v0
    ] + [0x0000] * 3
    sub_v1 = [
        0x0062, 0x6D83,          # sget-object v0, Llj/b;->a:Llj/b$a;
        0x106E, 0xEF5E, 0x0000,  # invoke-virtual {v0}, Llj/b$a;->e()Ljava/lang/String;
        0x000C,                  # move-result-object v0
        0x0322, 0x23A0,          # new-instance v3, Ljava/io/File;
        0x2070, 0xCDED, 0x0003,  # invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V
        0x106E, 0xCDF8, 0x0003,  # invoke-virtual {v3}, Ljava/io/File;->getParent()Ljava/lang/String;
        0x010C,                  # move-result-object v1
    ] + [0x0000] * 1
    struct.pack_into("<18H", buf, sub_b_insns + 8 * 2, *sub_v0)
    struct.pack_into("<16H", buf, sub_b_insns + 50 * 2, *sub_v1)

    # 10. Note: DownloadTaskUtil.e(DownloadBean)V (0x9ac7b0) is intentionally left unpatched
    #     so its `if-nez v0, :cond_1` guard only calls DownloadUtil.s(p1) when p1.getPath()
    #     is null/empty, preventing resumed downloads from renaming the partial file to `_1.mp4`.

    # 11. Patch DownloadReDetectorPathSettingFragment.O0 (code_off=0x9cd3c8, 161 cu):
    #     cu[31..32]: replace if-eqz v7, :cond_0 (0x0738, 0x004e) with goto/16 :cond_0 (0x0029, 0x004e)
    struct.pack_into("<2H", buf, 0x9CD3C8 + 16 + 31 * 2, 0x0029, 0x004E)

    # 12. Patch SubtitleDownloadTable.getSubjectFileName()Ljava/lang/String; (code_off=0x8a7b20, 37 cu, regs=8, ins=1):
    #     Encodes "<ep>\u001e<subjectId>\u001e<subjectName>" and delegates directly to
    #     SplashActivity.d0(String) -> hx.FileNameHelper.dispatch(String).
    sub_fn_cus = [
        0x0022, 0x23ED,          # new-instance v0, Ljava/lang/StringBuilder;
        0x1070, 0xCF46, 0x0000,  # invoke-direct {v0}, StringBuilder;-><init>()V
        0x0213, 0x001E,          # const/16 v2, 0x001e
        0x7152, 0x1D71,          # iget v1, p0, SubtitleDownloadTable->ep:I
        0x206E, 0xCF4C, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(I)
        0x206E, 0xCF49, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(C)
        0x7154, 0x1D82,          # iget-object v1, p0, SubtitleDownloadTable->subjectId:String
        0x206E, 0xCF51, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(String)
        0x206E, 0xCF49, 0x0020,  # invoke-virtual {v0, v2}, StringBuilder->append(C)
        0x7154, 0x1D83,          # iget-object v1, p0, SubtitleDownloadTable->subjectName:String
        0x206E, 0xCF51, 0x0010,  # invoke-virtual {v0, v1}, StringBuilder->append(String)
        0x106E, 0xCF58, 0x0000,  # invoke-virtual {v0}, StringBuilder->toString()String
        0x000C,                  # move-result-object v0
        0x1071, 0x444A, 0x0000,  # invoke-static {v0}, SplashActivity->d0(String)String
        0x000C,                  # move-result-object v0
        0x0011,                  # return-object v0
    ]
    write_code_units(buf, 0x8A7B20, 37, sub_fn_cus)

    # 13. Ensure paused/stopped downloads and completed ranges ALWAYS persist DownloadBean
    #     and DownloadRanges to Room DB immediately (bypassing the 1000ms throttle on pause):
    #     a) DownloadTaskImpl2.d()V (code_off=0x9a85b0, 106 cu, tries=[1..19), [25..102)):
    dt2_d = 0x9A85B0 + 16
    assert struct.unpack_from("<2H", buf, dt2_d + 8 * 2) == (0x1032, 0x0011)
    assert struct.unpack_from("<2H", buf, dt2_d + 11 * 2) == (0x1032, 0x000E)
    assert struct.unpack_from("<2H", buf, dt2_d + 19 * 2) == (0x0133, 0x0006)
    struct.pack_into("<2H", buf, dt2_d + 8 * 2, 0x1032, 0x0016)   # if-eq v0, 1, cu[30]
    struct.pack_into("<2H", buf, dt2_d + 11 * 2, 0x1032, 0x0013)  # if-eq v0, 2, cu[30]
    struct.pack_into("<2H", buf, dt2_d + 19 * 2, 0x0628, 0x0000)  # goto cu[25]; nop
    struct.pack_into(
        "<5H", buf, dt2_d + 25 * 2,
        0x0071, 0xCF5A, 0x0000,  # invoke-static {}, System.currentTimeMillis()J
        0x000B,                  # move-result-wide v0
        0x1328,                  # goto cu[48] (skip 1000ms throttle when paused/stopped)
    )
    #     b) DownloadTaskImpl.d()V (code_off=0x9aae64, 93 cu, tries=[1..19), [25..89)):
    dt1_d = 0x9AAE64 + 16
    assert struct.unpack_from("<2H", buf, dt1_d + 8 * 2) == (0x1032, 0x0011)
    assert struct.unpack_from("<2H", buf, dt1_d + 11 * 2) == (0x1032, 0x000E)
    assert struct.unpack_from("<2H", buf, dt1_d + 19 * 2) == (0x0133, 0x0006)
    struct.pack_into("<2H", buf, dt1_d + 8 * 2, 0x1032, 0x0016)   # if-eq v0, 1, cu[30]
    struct.pack_into("<2H", buf, dt1_d + 11 * 2, 0x1032, 0x0013)  # if-eq v0, 2, cu[30]
    struct.pack_into("<2H", buf, dt1_d + 19 * 2, 0x0628, 0x0000)  # goto cu[25]; nop
    struct.pack_into(
        "<5H", buf, dt1_d + 25 * 2,
        0x0071, 0xCF5A, 0x0000,  # invoke-static {}, System.currentTimeMillis()J
        0x000B,                  # move-result-wide v0
        0x0F28,                  # goto cu[44] (skip 1000ms throttle when paused/stopped)
    )
    #     c) DownloadTaskImpl2.f(f,I,DownloadRange)V (code_off=0x9a8954, 392 cu):
    #        nop out cu[177..178] (if-lez v15, +14) so range completion always saves to DB
    assert struct.unpack_from("<2H", buf, 0x9A8954 + 16 + 177 * 2) == (0x0F3D, 0x000E)
    struct.pack_into("<2H", buf, 0x9A8954 + 16 + 177 * 2, 0x0000, 0x0000)

    # 14. Prevent com.transsnet.downloader.core.thread.b.b()V (code_off=0x9ad7e4, tries=0, 79 cu)
    #     from resetting progress and throwing ReDownloadException on resume:
    patch_return_void_nop(buf, 0x9AD7E4)

    # 15. Remove all per-chunk download speed throttling and synchronous "rwd" fsync bottleneck:
    #     - com.transsnet.downloader.core.thread.b.h()Ljava/lang/Double; (0x9b0fc4, tries=0, 46 cu) -> return null
    write_code_units(buf, 0x9B0FC4, 46, [0x0012, 0x0011] + [0x0000] * 44)
    #     - com.transsnet.downloader.util.h.a()Z (0xa07c88, tries=0, 18 cu) -> return true
    write_code_units(buf, 0xA07C88, 18, [0x1012, 0x000F] + [0x0000] * 16)
    #     - com.transsnet.downloader.core.thread.b.f()V (0x9ad934): cu[1109] "rwd" (0x99cf) -> "rw" (0x99ce)
    assert struct.unpack_from("<H", buf, 0x9AD934 + 16 + 1109 * 2)[0] == 0x99CF
    struct.pack_into("<H", buf, 0x9AD934 + 16 + 1109 * 2, 0x99CE)

    # 16. Fix premature/incomplete download completion and ensure all ranges finish:
    #     a) DownloadFileInfoTask.c(DownloadBean, J)V (0x9abcc4, 97 cu, tries=0):
    #        Always set bean.setSize(Long.valueOf(p2)) even when p2 == 0L on probe failure
    #        so stale/placeholder sizes from /subject-api/resource are wiped out on error.
    write_code_units(
        buf, 0x9ABCC4, 97,
        [
            0x2071, 0xCECD, 0x00A9,  # invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;
            0x090C,                  # move-result-object v9
            0x206E, 0x0C5E, 0x0098,  # invoke-virtual {v8, v9}, DownloadBean;->setSize(Ljava/lang/Long;)V
            0x000E,                  # return-void
        ] + [0x0000] * 89,
    )
    #     b) DownloadFileInfoTask.d(DownloadBean, a, Continuation) (0x9abd98, 218 cu):
    #        - cu[125]: jump to :cond_8b (+14) on non-200/206 HTTP status so c(bean, 0L) runs
    #        - cu[137]: move-exception v11 (preserve v13 = DownloadBean across :catchall_89)
    #        - cu[159..182]: log the exception via Llg/a$a;->i (using v11 so v13 is preserved)
    #          and call this.c(v13, v6, v7) (v6:v7 = 0L) so size is set to 0L on error
    dfit_d = 0x9ABD98 + 16
    # File-info is explicitly HEAD. GET bytes=0- is a real full-body transfer and must
    # never be guessed to be a probe in DashServer. The downloader interceptor normalizes
    # HEAD Content-Length for this native body.contentLength() consumer, and falls back to
    # a one-byte GET probe only when a remote origin does not support HEAD.
    # Reuse existing HEAD string (0x1fa5) and Request.Builder.method(String, RequestBody)
    # method reference (0xf2f2); no method table/index changes or try-range relocation.
    assert struct.unpack_from("<7H", buf, dfit_d + 94 * 2) == (0x0A1A, 0x57C9, 0x0B1A, 0x6934, 0x306E, 0xF2ED, 0x0BA9)
    struct.pack_into("<7H", buf, dfit_d + 94 * 2, 0x0A1A, 0x1FA5, 0x0B12, 0x0000, 0x306E, 0xF2F2, 0x0BA9)
    assert struct.unpack_from("<H", buf, dfit_d + 125 * 2)[0] == 0x1428
    assert struct.unpack_from("<H", buf, dfit_d + 137 * 2)[0] == 0x0D0D
    assert struct.unpack_from("<2H", buf, dfit_d + 159 * 2) == (0x0862, 0x6D81)
    struct.pack_into("<H", buf, dfit_d + 125 * 2, 0x0E28)
    struct.pack_into("<H", buf, dfit_d + 137 * 2, 0x0B0D)
    dfit_err_cus = [
        0x0862, 0x6D81,          # sget-object v8, Llg/a;->a:Llg/a$a;
        0x091A, 0x7228,          # const-string v9, "DownloadLog"
        0x0A22, 0x23ED,          # new-instance v10, Ljava/lang/StringBuilder;
        0x1070, 0xCF46, 0x000A,  # invoke-direct {v10}, StringBuilder;-><init>()V
        0x206E, 0xCF50, 0x00BA,  # invoke-virtual {v10, v11}, StringBuilder->append(Object)
        0x106E, 0xCF58, 0x000A,  # invoke-virtual {v10}, StringBuilder->toString()
        0x0B0C,                  # move-result-object v11
        0x406E, 0xEF4A, 0x5B98,  # invoke-virtual {v8, v9, v11, v5}, Llg/a$a;->i(String, String, Z)V
        0x4070, 0x87B3, 0x76DC,  # invoke-direct {v12, v13, v6, v7}, DownloadFileInfoTask->c(DownloadBean, J)V
        0x0000, 0x0000,          # nop, nop
    ]
    assert len(dfit_err_cus) == 24
    struct.pack_into("<24H", buf, dfit_d + 159 * 2, *dfit_err_cus)

    #     c) DownloadTaskImpl2.z(Continuation) (0x9a817c, 404 cu):
    #        - At cu[126..127], replace if-ge v15, v1, :cond_86 (0x1f35, 0x0008) with
    #          goto :cond_86; nop (0x0828, 0x0000) so the first v1 ranges are not split into
    #          tiny ~64 KB header slices and instead use the full 16 MiB range size from range 0.
    #        - At cu[239..307], if v4 (downloadRanges) is empty because DownloadFileInfoTask
    #          failed (size <= 0), mark bean status = 6 (FAILED), notify downloadResponse.a(bean),
    #          and return Unit.a without starting with 0 ranges or saving bogus ranges.
    dt2_z = 0x9A817C + 16
    assert struct.unpack_from("<2H", buf, dt2_z + 126 * 2) == (0x1F35, 0x0008)
    struct.pack_into("<2H", buf, dt2_z + 126 * 2, 0x0828, 0x0000)
    assert struct.unpack_from("<2H", buf, dt2_z + 239 * 2) == (0x0262, 0x6D81)
    assert struct.unpack_from("<2H", buf, dt2_z + 308 * 2) == (0x0254, 0x4130)
    z_check_cus = [
        0x1072, 0xD13B, 0x0004,  # invoke-interface {v4}, Ljava/util/List;->isEmpty()Z
        0x030A,                  # move-result v3
        0x0338, 0x0041,          # if-eqz v3, +0x41 (to cu[308])
        0x0254, 0x4130,          # iget-object v2, v0, DownloadTaskImpl2->c:DownloadBean
        0x6312,                  # const/4 v3, 0x6 (FAILED)
        0x206E, 0x0C61, 0x0032,  # invoke-virtual {v2, v3}, DownloadBean->setStatus(I)V
        0x0154, 0x412E,          # iget-object v1, v0, DownloadTaskImpl2->a:Lcom/transsnet/downloader/core/c;
        0x2072, 0x879D, 0x0021,  # invoke-interface {v1, v2}, c->a(DownloadBean)V
        0x0162, 0x6500,          # sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
        0x0111,                  # return-object v1
    ] + [0x0000] * 49
    assert len(z_check_cus) == 69
    struct.pack_into("<69H", buf, dt2_z + 239 * 2, *z_check_cus)

    #     d) DownloadTaskImpl2$start$1.invokeSuspend (0x9a6fa8, 383 cu):
    #        Nop cu[132..133] (if-lez v14, +0x1b) so non-empty persisted ranges ALWAYS run
    #        DownloadTaskUtil.d to append any missing tail ranges up to size - 1.
    assert struct.unpack_from("<2H", buf, 0x9A6FA8 + 16 + 132 * 2) == (0x0E3D, 0x001B)
    struct.pack_into("<2H", buf, 0x9A6FA8 + 16 + 132 * 2, 0x0000, 0x0000)

    #     e) DownloadTaskImpl2.u()V (0x9a7878, 319 cu):
    #        Nop cu[86] (goto +7) so u() always spawns this.d.f() threads instead of 2.
    assert struct.unpack_from("<H", buf, 0x9A7878 + 16 + 86 * 2)[0] == 0x0728
    struct.pack_into("<H", buf, 0x9A7878 + 16 + 86 * 2, 0x0000)

    #     f) DownloadTaskImpl2.y(DownloadRange, I)V (0x9a7fe4, 190 cu):
    #        Replace cu[22..23] (if-lez v1, +0x57) with goto +0x57 so y() never deletes
    #        tail ranges from downloadRanges.
    assert struct.unpack_from("<2H", buf, 0x9A7FE4 + 16 + 22 * 2) == (0x013D, 0x0057)
    struct.pack_into("<2H", buf, 0x9A7FE4 + 16 + 22 * 2, 0x5728, 0x0000)

    #     g) DownloadTaskImpl2.e()V (0x9a86b0, 312 cu) & DownloadTaskImpl.e()V (0x9aaf4c, 278 cu):
    #        Require BOTH progress >= size AND r() == true (every range's progress > end - start)
    #        before marking status = 5 (COMPLETED), and bypass the isPreDownload early-completion branch.
    dt2_e = 0x9A86B0 + 16
    assert struct.unpack_from("<2H", buf, dt2_e + 59 * 2) == (0x003B, 0x0008)
    assert struct.unpack_from("<2H", buf, dt2_e + 76 * 2) == (0x0238, 0x0061)
    struct.pack_into("<2H", buf, dt2_e + 59 * 2, 0x003A, 0x00F9)  # if-ltz v0, :cond_134 (cu[308])
    struct.pack_into("<2H", buf, dt2_e + 76 * 2, 0x0029, 0x0061)  # goto/16 :cond_af (cu[173])

    dt1_e = 0x9AAF4C + 16
    assert struct.unpack_from("<2H", buf, dt1_e + 53 * 2) == (0x003B, 0x0008)
    assert struct.unpack_from("<2H", buf, dt1_e + 70 * 2) == (0x0238, 0x0061)
    struct.pack_into("<2H", buf, dt1_e + 53 * 2, 0x003A, 0x00DD)  # if-ltz v0, :cond_112 (cu[274])
    struct.pack_into("<2H", buf, dt1_e + 70 * 2, 0x0029, 0x0061)  # goto/16 :cond_a9 (cu[167])

    #     h) DownloadTaskImpl2.f(f, I, DownloadRange)V (0x9a8954, 392 cu):
    #        - cu[149..150]: replace if-lez v15, +7 with goto +7 so f() never returns early
    #          before persisting the completed range and spawning the next range thread.
    #        - cu[220..221]: replace if-gez v13, +0x20 with goto +0x20 so finished header
    #          threads immediately spawn the next body range without waiting for all other
    #          header threads to finish first.
    dt2_f = 0x9A8954 + 16
    assert struct.unpack_from("<2H", buf, dt2_f + 149 * 2) == (0x0F3D, 0x0007)
    assert struct.unpack_from("<2H", buf, dt2_f + 220 * 2) == (0x0D3B, 0x0020)
    struct.pack_into("<2H", buf, dt2_f + 149 * 2, 0x0728, 0x0000)
    struct.pack_into("<2H", buf, dt2_f + 220 * 2, 0x2028, 0x0000)

    #     i) com.transsnet.downloader.core.thread.b.e()V (0x9ad8e0, 34 cu, tries=0):
    #        Prevent b.e() from overwriting downloadRange.end when size is 0.
    patch_return_void_nop(buf, 0x9AD8E0)

    #     j) com.transsnet.downloader.core.thread.b.f()V (0x9ad934, 5934 cu):
    #        - cu[1309..1315]: when InputStream.read() returns -1 (premature EOF) before
    #          downloadRange.isRangeDownloadSuccess(), construct IOException(v2) in v0 and
    #          jump to the IOException handler (cu[2238]) so startDownload() retries the range
    #          instead of setting isBreak = true and calling d.e().
    #        - cu[1543..1544]: replace if-lt v15, v12, +0x3d with goto +0x27 (:cond_62e) to
    #          disable the 10-second "RestartException: too slow" abort.
    thr_b_f = 0x9AD934 + 16
    assert struct.unpack_from("<7H", buf, thr_b_f + 1309 * 2) == (
        0x3808, 0x0001, 0x3908, 0x0002, 0x3C08, 0x0008, 0x9807
    )
    assert struct.unpack_from("<2H", buf, thr_b_f + 1543 * 2) == (0xCF34, 0x003D)
    struct.pack_into(
        "<7H", buf, thr_b_f + 1309 * 2,
        0x0022, 0x23A5,          # new-instance v0, Ljava/io/IOException;
        0x2070, 0xCE16, 0x0020,  # invoke-direct {v0, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        0x0029, 0x039C,          # goto/16 +924 (1314 + 924 = 2238 = :catch_8bd + 1)
    )
    struct.pack_into("<2H", buf, thr_b_f + 1543 * 2, 0x2728, 0x0000)

    #     k) com.transsnet.downloader.core.b.e()Lokhttp3/OkHttpClient; (0x9ab8cc, 86 cu):
    #        - cu[37]: increase ConnectionPool maxIdleConnections from 16 (0x0010) to 64 (0x0040)
    #        - cu[66..80]: nop out protocols(Collections.singletonList(Protocol.HTTP_1_1)) so
    #          OkHttpClient retains default HTTP_2 + HTTP_1_1 (while DashServer.ensureDownloadClientInstalled
    #          installs the direct in-memory 127.0.0.1 interceptor onto b.a).
    core_b_e = 0x9AB8CC + 16
    assert struct.unpack_from("<H", buf, core_b_e + 37 * 2)[0] == 0x0010
    assert struct.unpack_from("<2H", buf, core_b_e + 66 * 2) == (0x0162, 0x6F94)
    struct.pack_into("<H", buf, core_b_e + 37 * 2, 0x0040)
    struct.pack_into("<15H", buf, core_b_e + 66 * 2, *([0x0000] * 15))

    # 17. Repurpose unused method_id 0x4449 (SplashActivity->X at 0xbe7d0) to proto 0x2ccd
    #     ((Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V) -> hx.DownloadHistoryManager.dispatchHook:
    assert struct.unpack_from("<H", buf, 0xBE7D0 + 2)[0] == 0x1AE4
    struct.pack_into("<H", buf, 0xBE7D0 + 2, 0x2CCD)

    # 18. Hook DownloadListBaseFragment.D0(List) (code_off=0x9bac78, 20 cu, regs=4, ins=2):
    #     Route BaseQuickAdapter.n1(Collection) at cu[16..18] through SplashActivity.X(this, kVar, list)
    #     so ported download history rows are enriched with matched metadata and RecyclerView
    #     scroll position is preserved across list refreshes instead of snapping back to top.
    dlbf_d0 = 0x9BAC78 + 16
    assert struct.unpack_from("<3H", buf, dlbf_d0 + 16 * 2) == (0x206E, 0x0913, 0x0030)
    struct.pack_into("<H", buf, 0x9BAC78 + 4, 3)  # outs = 3
    struct.pack_into("<3H", buf, dlbf_d0 + 16 * 2, 0x3071, 0x4449, 0x0302)

    # 19. Hook ly.f.A(BaseViewHolder, DownloadBean) (code_off=0xb17c3c, 583 cu, regs=23, ins=3)
    #     and ly.f.D(BaseViewHolder, DownloadBean) (code_off=0xb17a50, 101 cu, regs=13, ins=3):
    #     - In ly.f.A at cu[256..259], jump directly to cu[356] (goto +100 = 0x6428), always showing "Play".
    #     - In ly.f.D at cu[0..5] (called at the very end of ly.f.A and ly.f.B after all default
    #       views are populated), invoke SplashActivity.X(v10, v11, v12) and jump to cu[21]
    #       (goto +18 = 0x1228) so onBindDownloadedItem sets final titles, file-exist status,
    #       and click/long-click handlers.
    ly_f_a = 0xB17C3C + 16
    assert struct.unpack_from("<4H", buf, ly_f_a + 256 * 2) == (0x0438, 0x0064, 0x0071, 0x0893)
    struct.pack_into("<4H", buf, ly_f_a + 256 * 2, 0x6428, 0x0000, 0x0000, 0x0000)
    ly_f_d = 0xB17A50 + 16
    assert struct.unpack_from("<6H", buf, ly_f_d) == (0x106E, 0x0C29, 0x000C, 0x000A, 0x0038, 0x0011)
    struct.pack_into("<6H", buf, ly_f_d, 0x3071, 0x4449, 0x0CBA, 0x1228, 0x0000, 0x0000)

    # 20. Fix Downloads History scroll-back-to-top bug across DownloadedBaseFragment,
    #     LocalFileListFragment, and AllHistoricalPlayRecordFragment:
    #     - DownloadedBaseFragment.c1 (0x9d5b7c) & d1 (0x9d5c24): disable auto-scroll-to-top on R() LiveData
    patch_return_void_nop(buf, 0x9D5B7C)
    patch_return_void_nop(buf, 0x9D5C24)
    #     - LocalFileListFragment.t1 (0x9da49c): compare DownloadBean.getPath() (0x0bd8) instead of
    #       getResourceId() (0x0be2) at cu[30] and cu[34] so null == null doesn't match index 0
    lflf_t1 = 0x9DA49C + 16
    assert struct.unpack_from("<H", buf, lflf_t1 + 30 * 2)[0] == 0x0BE2
    assert struct.unpack_from("<H", buf, lflf_t1 + 34 * 2)[0] == 0x0BE2
    struct.pack_into("<H", buf, lflf_t1 + 30 * 2, 0x0BD8)
    struct.pack_into("<H", buf, lflf_t1 + 34 * 2, 0x0BD8)
    #     - AllHistoricalPlayRecordFragment.initAd (0x9b7228): disable BiddingListManager ad scroll listener
    patch_return_void_nop(buf, 0x9B7228)
    #     - AllHistoricalPlayRecordFragment.R0 (0x9b6cf0, cu[88..90]) & S0 (0x9b6dd8, cu[99..101]):
    #       route BaseQuickAdapter.n1 through SplashActivity.X to preserve scroll position
    ahprf_r0 = 0x9B6CF0 + 16
    assert struct.unpack_from("<3H", buf, ahprf_r0 + 88 * 2) == (0x206E, 0x0913, 0x0050)
    struct.pack_into("<3H", buf, ahprf_r0 + 88 * 2, 0x3071, 0x4449, 0x0504)
    ahprf_s0 = 0x9B6DD8 + 16
    assert struct.unpack_from("<3H", buf, ahprf_s0 + 99 * 2) == (0x206E, 0x0913, 0x0070)
    struct.pack_into("<3H", buf, ahprf_s0 + 99 * 2, 0x3071, 0x4449, 0x0706)

    # 21. Fix LocalVideoNotExistUtil$download$1.invokeSuspend (code_off=0xa05120, 364 cu, regs=14, ins=2):
    #     - At cu[188..205]: invoke SplashActivity.X(v12, v1, v2) -> DownloadHistoryManager.prepareBeanForRedownload(v1)
    #       followed by 15 nops so execution always proceeds to cu[206..215] (v1.setPath(DownloadUtil.a.s(v1))),
    #       creating the target .mp4 file on disk before DownloadManagerImpl.p(v1) runs.
    #     - At cu[281..283]: nop out File.delete() so the target file is not deleted after starting download.
    #     - At cu[311..312]: nop out if-eqz v13, +9 so LocalVideoNotExistUtil.j(seriesPosition) posts
    #       my.a for both Movies and Series.
    lvne_dl = 0xA05120 + 16
    assert struct.unpack_from("<3H", buf, lvne_dl + 188 * 2) == (0x106E, 0x0BE6, 0x0001)
    assert struct.unpack_from("<2H", buf, lvne_dl + 204 * 2) == (0x5D33, 0x000C)
    struct.pack_into(
        "<18H",
        buf,
        lvne_dl + 188 * 2,
        0x3071, 0x4449, 0x021C,
        *([0x0000] * 15),
    )
    assert struct.unpack_from("<3H", buf, lvne_dl + 281 * 2) == (0x106E, 0xCDF2, 0x0001)
    struct.pack_into("<3H", buf, lvne_dl + 281 * 2, 0x0000, 0x0000, 0x0000)
    assert struct.unpack_from("<2H", buf, lvne_dl + 311 * 2) == (0x0D38, 0x0009)
    struct.pack_into("<2H", buf, lvne_dl + 311 * 2, 0x0000, 0x0000)

    # 22. Hook DownloadedBaseFragment.B0(k, View, int) (code_off=0x9d6280, 48 cu, regs=5, ins=4, outs=3):
    #     At cu[5..15], fetch v2 = (DownloadBean) adapter.getItem(pos) and invoke
    #     SplashActivity.X(v1, v3, v2) -> DownloadHistoryManager.onDownloadedRowClick(this, view, bean)
    #     before checking v2.isFroYouList() at cu[16], so clicking an unmatched row opens
    #     DownloadHistoryPortDialog while clicking a matched row ensures v2 is registered in
    #     DownloadEsHelper and proceeds natively to LocalFileErrorDialog / LocalVideoDetailActivity.
    dbf_b0 = 0x9D6280 + 16
    assert struct.unpack_from("<11H", buf, dbf_b0 + 5 * 2) == (
        0x001A, 0xAD62, 0x2071, 0xDBB1, 0x0003,
        0x206E, 0x090A, 0x0042, 0x020C, 0x021F, 0x0444,
    )
    struct.pack_into(
        "<11H",
        buf,
        dbf_b0 + 5 * 2,
        0x206E, 0x090A, 0x0042,  # invoke-virtual {v2, v4}, BaseQuickAdapter->getItem(I)Object
        0x020C,                  # move-result-object v2
        0x021F, 0x0444,          # check-cast v2, DownloadBean
        0x3071, 0x4449, 0x0231,  # invoke-static {v1, v3, v2}, SplashActivity->X(Object, Object, Object)V
        0x0000, 0x0000,          # nop, nop
    )

    update_dex_headers(buf)
    with open(path, "wb") as f:
        f.write(buf)


def patch_classes9(path: str) -> None:
    with open(path, "rb") as f:
        buf = bytearray(f.read())

    # 1. Replace expectedSignature in X/2013.<clinit>
    old_bytes = b"".join(struct.pack("<H", ord(c) ^ XOR_KEY) for c in OLD_SIG_HEX)
    new_bytes = b"".join(struct.pack("<H", ord(c) ^ XOR_KEY) for c in NEW_SIG_HEX)
    idx = buf.find(old_bytes)
    if idx == -1:
        raise RuntimeError("Could not find X/2013 expectedSignature in classes9.dex")
    buf[idx : idx + len(old_bytes)] = new_bytes

    # 2. Set X/2099.featureMask = 0 (const/16 v0, 0xfe -> const/16 v0, 0x00) at 0x140a60
    clinit_2099 = 0x140A60
    insns_start = clinit_2099 + 16
    insns_end = insns_start + 64
    sub = buf[insns_start:insns_end]
    m_off = sub.find(b"\x13\x00\xfe\x00")
    if m_off != -1:
        buf[insns_start + m_off : insns_start + m_off + 4] = b"\x13\x00\x00\x00"

    update_dex_headers(buf)
    with open(path, "wb") as f:
        f.write(buf)


def main() -> None:
    if len(sys.argv) < 2:
        print(f"Usage: {sys.argv[0]} <apktool-stage-dir>", file=sys.stderr)
        sys.exit(2)
    stage = sys.argv[1]
    dex2 = os.path.join(stage, "classes2.dex")
    dex4 = os.path.join(stage, "classes4.dex")
    dex7 = os.path.join(stage, "classes7.dex")
    dex8 = os.path.join(stage, "classes8.dex")
    dex9 = os.path.join(stage, "classes9.dex")
    if os.path.isfile(dex2):
        patch_classes2(dex2)
    if os.path.isfile(dex4):
        patch_classes4(dex4)
    if os.path.isfile(dex7):
        patch_classes7(dex7)
    if os.path.isfile(dex8):
        patch_classes8(dex8)
    if os.path.isfile(dex9):
        patch_classes9(dex9)
    print(
        "    ok  Patched classes2.dex, classes4.dex, classes7.dex, classes8.dex, and classes9.dex"
    )


if __name__ == "__main__":
    main()
