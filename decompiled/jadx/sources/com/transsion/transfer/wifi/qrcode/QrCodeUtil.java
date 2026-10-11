package com.transsion.transfer.wifi.qrcode;

import android.text.TextUtils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.transfer.wifi.util.e;
import com.transsion.transfer.wifi.util.g;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import lv.a;

/* compiled from: source */
public final class QrCodeUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final QrCodeUtil f68042a = new QrCodeUtil();

    private QrCodeUtil() {
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final lv.a a(java.util.Map r22) {
        /*
            r21 = this;
            lv.a r15 = new lv.a
            r0 = r15
            r18 = 131071(0x1ffff, float:1.8367E-40)
            r19 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r20 = r15
            r15 = r16
            r17 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            java.util.Set r0 = r22.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0029:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L_0x01e2
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            int r6 = r5.hashCode()
            switch(r6) {
                case -1627415939: goto L_0x019b;
                case -1086077885: goto L_0x0186;
                case -1080938842: goto L_0x0171;
                case -72536842: goto L_0x015b;
                case 103677969: goto L_0x0145;
                case 103678184: goto L_0x012e;
                case 103678359: goto L_0x0117;
                case 103678370: goto L_0x0100;
                case 426966230: goto L_0x00e9;
                case 582580317: goto L_0x00d2;
                case 785242969: goto L_0x00bb;
                case 925994048: goto L_0x00a4;
                case 1066736709: goto L_0x008d;
                case 1089799227: goto L_0x0076;
                case 1420622267: goto L_0x005f;
                case 2115161177: goto L_0x0049;
                default: goto L_0x0045;
            }
        L_0x0045:
            r6 = r20
            goto L_0x01a5
        L_0x0049:
            java.lang.String r6 = "mb_channel"
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L_0x0052
            goto L_0x0045
        L_0x0052:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6 = r20
            r6.t(r1)
            goto L_0x01de
        L_0x005f:
            r6 = r20
            java.lang.String r7 = "mb_unique"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x006b
            goto L_0x01a5
        L_0x006b:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.y(r1)
            goto L_0x01de
        L_0x0076:
            r6 = r20
            java.lang.String r7 = "mb_wifi_ssid"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0082
            goto L_0x01a5
        L_0x0082:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.H(r1)
            goto L_0x01de
        L_0x008d:
            r6 = r20
            java.lang.String r7 = "mb_product"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0099
            goto L_0x01a5
        L_0x0099:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.w(r1)
            goto L_0x01de
        L_0x00a4:
            r6 = r20
            java.lang.String r7 = "mb_device"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x00b0
            goto L_0x01a5
        L_0x00b0:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.u(r1)
            goto L_0x01de
        L_0x00bb:
            r6 = r20
            java.lang.String r7 = "mb_version_sdk_int"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x00c7
            goto L_0x01a5
        L_0x00c7:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.D(r1)
            goto L_0x01de
        L_0x00d2:
            r6 = r20
            java.lang.String r7 = "mb_brand"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x00de
            goto L_0x01a5
        L_0x00de:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.s(r1)
            goto L_0x01de
        L_0x00e9:
            r6 = r20
            java.lang.String r7 = "mb_avatar_index"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x00f5
            goto L_0x01a5
        L_0x00f5:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.r(r1)
            goto L_0x01de
        L_0x0100:
            r6 = r20
            java.lang.String r7 = "mb_vn"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x010c
            goto L_0x01a5
        L_0x010c:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.B(r1)
            goto L_0x01de
        L_0x0117:
            r6 = r20
            java.lang.String r7 = "mb_vc"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0123
            goto L_0x01a5
        L_0x0123:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.A(r1)
            goto L_0x01de
        L_0x012e:
            r6 = r20
            java.lang.String r7 = "mb_pn"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x013a
            goto L_0x01a5
        L_0x013a:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.v(r1)
            goto L_0x01de
        L_0x0145:
            r6 = r20
            java.lang.String r7 = "mb_ip"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0150
            goto L_0x01a5
        L_0x0150:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.F(r1)
            goto L_0x01de
        L_0x015b:
            r6 = r20
            java.lang.String r7 = "mb_version_release"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0166
            goto L_0x01a5
        L_0x0166:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.C(r1)
            goto L_0x01de
        L_0x0171:
            r6 = r20
            java.lang.String r7 = "mb_uid"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x017c
            goto L_0x01a5
        L_0x017c:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.z(r1)
            goto L_0x01de
        L_0x0186:
            r6 = r20
            java.lang.String r7 = "mb_wifi_channel"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x0191
            goto L_0x01a5
        L_0x0191:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.E(r1)
            goto L_0x01de
        L_0x019b:
            r6 = r20
            java.lang.String r7 = "mb_wifi_pwd"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L_0x01d5
        L_0x01a5:
            com.transsion.transfer.wifi.util.g r5 = com.transsion.transfer.wifi.util.g.f68105a
            com.transsion.transfer.wifi.qrcode.QrCodeUtil r7 = f68042a
            java.lang.String r7 = r7.c()
            java.lang.Object r8 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = " --> analysis() --> 没有匹配上 --> key = "
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = " --> value = "
            r9.append(r7)
            r9.append(r1)
            java.lang.String r1 = r9.toString()
            com.transsion.transfer.wifi.util.g.b(r5, r1, r4, r3, r2)
            goto L_0x01de
        L_0x01d5:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            r6.G(r1)
        L_0x01de:
            r20 = r6
            goto L_0x0029
        L_0x01e2:
            r6 = r20
            com.transsion.transfer.wifi.util.g r0 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r1 = r21.c()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = " --> analysis() --> wifiInfoModel = "
            r5.append(r1)
            r5.append(r6)
            java.lang.String r1 = r5.toString()
            com.transsion.transfer.wifi.util.g.b(r0, r1, r4, r3, r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.qrcode.QrCodeUtil.a(java.util.Map):lv.a");
    }

    private final String c() {
        String simpleName = QrCodeUtil.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* synthetic */ Object g(QrCodeUtil qrCodeUtil, String str, int i11, int i12, Continuation continuation, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 400;
        }
        if ((i13 & 4) != 0) {
            i12 = 400;
        }
        return qrCodeUtil.f(str, i11, i12, continuation);
    }

    public final String b(a aVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        g gVar = g.f68105a;
        g.b(gVar, c() + " --> createTransferQrStr() --> wifiInfoModel = " + aVar, false, 2, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(d());
        sb2.append("mb_unique");
        sb2.append(UrlUtils.EQUAL_MARK);
        sb2.append("mb_unique");
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_device");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str = aVar.e();
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_brand");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str2 = aVar.c();
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_product");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str3 = aVar.g();
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_version_release");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str4 = aVar.k();
        } else {
            str4 = null;
        }
        sb2.append(str4);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_version_sdk_int");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str5 = aVar.l();
        } else {
            str5 = null;
        }
        sb2.append(str5);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_vc");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str6 = aVar.i();
        } else {
            str6 = null;
        }
        sb2.append(str6);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_vn");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str7 = aVar.j();
        } else {
            str7 = null;
        }
        sb2.append(str7);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_pn");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str8 = aVar.f();
        } else {
            str8 = null;
        }
        sb2.append(str8);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_uid");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str9 = aVar.h();
        } else {
            str9 = null;
        }
        sb2.append(str9);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_avatar_index");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str10 = aVar.b();
        } else {
            str10 = null;
        }
        sb2.append(str10);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_channel");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str11 = aVar.d();
        } else {
            str11 = null;
        }
        sb2.append(str11);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_wifi_ssid");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str12 = aVar.p();
        } else {
            str12 = null;
        }
        sb2.append(str12);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_wifi_pwd");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str13 = aVar.o();
        } else {
            str13 = null;
        }
        sb2.append(str13);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_wifi_channel");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str14 = aVar.m();
        } else {
            str14 = null;
        }
        sb2.append(str14);
        sb2.append(UrlUtils.AND_MARK);
        sb2.append("mb_ip");
        sb2.append(UrlUtils.EQUAL_MARK);
        if (aVar != null) {
            str15 = aVar.n();
        } else {
            str15 = null;
        }
        sb2.append(str15);
        String sb3 = sb2.toString();
        Intrinsics.g(sb3, "toString(...)");
        g.b(gVar, c() + " --> createTransferQrStr() --> 二维码创建完成 --> qrCode = " + sb3, false, 2, (Object) null);
        return sb3;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0034  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d() {
        /*
            r6 = this;
            java.lang.String r0 = "https://h5.aoneroom.com/download?type=/transfer/wifi_connect&"
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x001c }
            sm.f$a r1 = sm.f.f2508c     // Catch:{ all -> 0x001c }
            sm.f r1 = r1.a()     // Catch:{ all -> 0x001c }
            java.lang.String r2 = "transfer_share_link_url"
            r3 = 2
            r4 = 0
            r5 = 0
            com.transsion.mb.config.manager.ConfigBean r1 = sm.f.d(r1, r2, r5, r3, r4)     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x001e
            java.lang.String r1 = r1.getValue()     // Catch:{ all -> 0x001c }
            if (r1 != 0) goto L_0x001f
            goto L_0x001e
        L_0x001c:
            r1 = move-exception
            goto L_0x0024
        L_0x001e:
            r1 = r0
        L_0x001f:
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x001c }
            goto L_0x002e
        L_0x0024:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.a(r1)
            java.lang.Object r1 = kotlin.Result.m1constructorimpl(r1)
        L_0x002e:
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r1)
            if (r2 != 0) goto L_0x0035
            r0 = r1
        L_0x0035:
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.qrcode.QrCodeUtil.d():java.lang.String");
    }

    public final void e(String str, Function1 function1) {
        Intrinsics.h(str, MimeTypes.BASE_TYPE_TEXT);
        Map a11 = e.f68101a.a(str);
        if (a11.isEmpty()) {
            if (function1 != null) {
                Unit unit = (Unit) function1.invoke((Object) null);
            }
        } else if (TextUtils.equals((CharSequence) a11.get("mb_unique"), "mb_unique")) {
            a a12 = a(a11);
            if (function1 != null) {
                Unit unit2 = (Unit) function1.invoke(a12);
            }
        } else if (function1 != null) {
            Unit unit3 = (Unit) function1.invoke((Object) null);
        }
    }

    public final Object f(String str, int i11, int i12, Continuation continuation) {
        return i.g(y0.b(), new QrCodeUtil$syncEncodeQRCode$2(str, i11, i12, (Continuation<? super QrCodeUtil$syncEncodeQRCode$2>) null), continuation);
    }
}
