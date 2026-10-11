/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.qrcode;

import android.text.TextUtils;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.transfer.wifi.qrcode.QrCodeUtil$syncEncodeQRCode$2;
import com.transsion.transfer.wifi.util.e;
import com.transsion.transfer.wifi.util.g;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import lv.a;
import sm.f;
import sm.f$a;

public final class QrCodeUtil {
    public static final QrCodeUtil a;

    static {
        QrCodeUtil qrCodeUtil;
        a = qrCodeUtil = new QrCodeUtil();
    }

    private QrCodeUtil() {
    }

    /*
     * Unable to fully structure code
     */
    private final a a(Map var1_1) {
        var3_3 = var2_2;
        var4_4 = 131071;
        var5_5 = false;
        var6_6 = null;
        var7_7 = 0;
        var8_8 = false;
        var9_9 = null;
        var10_10 = 0;
        var11_11 = null;
        var12_12 = null;
        var13_13 = null;
        var14_14 = null;
        var15_15 = var2_2;
        var2_2 = null;
        var3_3(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, var4_4, null);
        var3_3 = var1_1.entrySet().iterator();
        while (true) {
            block20: {
                block21: {
                    var5_5 = var3_3.hasNext();
                    var7_7 = 2;
                    if (!var5_5) break;
                    var6_6 = (Map.Entry)var3_3.next();
                    var9_9 = (String)var6_6.getKey();
                    var10_10 = var9_9.hashCode();
                    switch (var10_10) lbl-1000:
                    // 2 sources

                    {
                        default: {
                            var11_11 = var15_15;
                            break;
                        }
                        case 2115161177: {
                            var11_11 = "mb_channel";
                            var8_8 = var9_9.equals(var11_11);
                            if (!var8_8) ** GOTO lbl-1000
                            var6_6 = (String)var6_6.getValue();
                            var11_11 = var15_15;
                            var15_15.t((String)var6_6);
                            break block20;
                        }
                        case 1420622267: {
                            var11_11 = var15_15;
                            var12_12 = "mb_unique";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.y((String)var6_6);
                            break block20;
                        }
                        case 1089799227: {
                            var11_11 = var15_15;
                            var12_12 = "mb_wifi_ssid";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.H((String)var6_6);
                            break block20;
                        }
                        case 1066736709: {
                            var11_11 = var15_15;
                            var12_12 = "mb_product";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.w((String)var6_6);
                            break block20;
                        }
                        case 925994048: {
                            var11_11 = var15_15;
                            var12_12 = "mb_device";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.u((String)var6_6);
                            break block20;
                        }
                        case 785242969: {
                            var11_11 = var15_15;
                            var12_12 = "mb_version_sdk_int";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.D((String)var6_6);
                            break block20;
                        }
                        case 582580317: {
                            var11_11 = var15_15;
                            var12_12 = "mb_brand";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.s((String)var6_6);
                            break block20;
                        }
                        case 426966230: {
                            var11_11 = var15_15;
                            var12_12 = "mb_avatar_index";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.r((String)var6_6);
                            break block20;
                        }
                        case 103678370: {
                            var11_11 = var15_15;
                            var12_12 = "mb_vn";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.B((String)var6_6);
                            break block20;
                        }
                        case 103678359: {
                            var11_11 = var15_15;
                            var12_12 = "mb_vc";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.A((String)var6_6);
                            break block20;
                        }
                        case 103678184: {
                            var11_11 = var15_15;
                            var12_12 = "mb_pn";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.v((String)var6_6);
                            break block20;
                        }
                        case 103677969: {
                            var11_11 = var15_15;
                            var12_12 = "mb_ip";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.F((String)var6_6);
                            break block20;
                        }
                        case -72536842: {
                            var11_11 = var15_15;
                            var12_12 = "mb_version_release";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.C((String)var6_6);
                            break block20;
                        }
                        case -1080938842: {
                            var11_11 = var15_15;
                            var12_12 = "mb_uid";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.z((String)var6_6);
                            break block20;
                        }
                        case -1086077885: {
                            var11_11 = var15_15;
                            var12_12 = "mb_wifi_channel";
                            var8_8 = var9_9.equals(var12_12);
                            if (!var8_8) break;
                            var6_6 = (String)var6_6.getValue();
                            var15_15.E((String)var6_6);
                            break block20;
                        }
                        case -1627415939: {
                            var11_11 = var15_15;
                            var12_12 = "mb_wifi_pwd";
                            var8_8 = var9_9.equals(var12_12);
                            if (var8_8) break block21;
                        }
                    }
                    var9_9 = g.a;
                    var12_12 = QrCodeUtil.a.c();
                    var13_13 = var6_6.getKey();
                    var6_6 = var6_6.getValue();
                    var14_14 = new StringBuilder();
                    var14_14.append(var12_12);
                    var14_14.append(" --> analysis() --> \u6ca1\u6709\u5339\u914d\u4e0a --> key = ");
                    var14_14.append((Object)var13_13);
                    var12_12 = " --> value = ";
                    var14_14.append(var12_12);
                    var14_14.append(var6_6);
                    var6_6 = var14_14.toString();
                    g.b((g)var9_9, (String)var6_6, false, var7_7, null);
                    break block20;
                }
                var6_6 = (String)var6_6.getValue();
                var15_15.G((String)var6_6);
            }
            var15_15 = var11_11;
        }
        var11_11 = var15_15;
        var3_3 = g.a;
        var6_6 = this.c();
        var9_9 = new StringBuilder();
        var9_9.append((String)var6_6);
        var9_9.append(" --> analysis() --> wifiInfoModel = ");
        var9_9.append(var15_15);
        var6_6 = var9_9.toString();
        g.b((g)var3_3, (String)var6_6, false, var7_7, null);
        return var15_15;
    }

    private final String c() {
        String string2 = QrCodeUtil.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ Object g(QrCodeUtil qrCodeUtil, String string2, int n8, int n9, Continuation continuation, int n10, Object object) {
        int n11 = n10 & 2;
        int n12 = 400;
        if (n11 != 0) {
            n8 = n12;
        }
        if ((n10 &= 4) != 0) {
            n9 = n12;
        }
        return qrCodeUtil.f(string2, n8, n9, continuation);
    }

    public final String b(a object) {
        g g9 = g.a;
        CharSequence charSequence = this.c();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        stringBuilder.append(" --> createTransferQrStr() --> wifiInfoModel = ");
        stringBuilder.append(object);
        charSequence = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        g.b(g9, (String)charSequence, false, n8, null);
        charSequence = new StringBuilder();
        CharSequence charSequence2 = this.d();
        ((StringBuilder)charSequence).append((String)charSequence2);
        charSequence2 = "mb_unique";
        ((StringBuilder)charSequence).append((String)charSequence2);
        String string2 = "=";
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append((String)charSequence2);
        charSequence2 = "&";
        ((StringBuilder)charSequence).append((String)charSequence2);
        String string3 = "mb_device";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).e() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_brand";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).c() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_product";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).g() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_version_release";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).k() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_version_sdk_int";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).l() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_vc";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).i() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_vn";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).j() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_pn";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).f() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_uid";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).h() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_avatar_index";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).b() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_channel";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).d() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_wifi_ssid";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).p() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_wifi_pwd";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).o() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        string3 = "mb_wifi_channel";
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append(string2);
        string3 = object != null ? ((a)object).m() : null;
        ((StringBuilder)charSequence).append(string3);
        ((StringBuilder)charSequence).append((String)charSequence2);
        charSequence2 = "mb_ip";
        ((StringBuilder)charSequence).append((String)charSequence2);
        ((StringBuilder)charSequence).append(string2);
        object = object != null ? ((a)object).n() : null;
        ((StringBuilder)charSequence).append((String)object);
        object = ((StringBuilder)charSequence).toString();
        Intrinsics.g(object, "toString(...)");
        charSequence = this.c();
        charSequence2 = new StringBuilder();
        ((StringBuilder)charSequence2).append((String)charSequence);
        ((StringBuilder)charSequence2).append(" --> createTransferQrStr() --> \u4e8c\u7ef4\u7801\u521b\u5efa\u5b8c\u6210 --> qrCode = ");
        ((StringBuilder)charSequence2).append((String)object);
        charSequence = ((StringBuilder)charSequence2).toString();
        g.b(g9, (String)charSequence, false, n8, null);
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String d() {
        Object object;
        Object object2;
        String string2;
        block4: {
            Throwable throwable2;
            block3: {
                block2: {
                    string2 = "https://h5.aoneroom.com/download?type=/transfer/wifi_connect&";
                    try {
                        object2 = Result.Companion;
                        object2 = f.c;
                        object2 = ((f$a)object2).a();
                        object = "transfer_share_link_url";
                        int n8 = 2;
                        object2 = f.d((f)object2, (String)object, false, n8, null);
                        if (object2 != null && (object2 = ((ConfigBean)object2).getValue()) != null) break block2;
                    }
                    catch (Throwable throwable2) {
                        break block3;
                    }
                    object2 = string2;
                }
                object2 = Result.constructor-impl(object2);
                break block4;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object != null) return string2;
        return object2;
    }

    public final void e(String object, Function1 function1) {
        Intrinsics.h(object, "text");
        Object object2 = e.a;
        object = ((e)object2).a((String)object);
        boolean bl = object.isEmpty();
        if (bl) {
            if (function1 != null) {
                object = (Unit)function1.invoke(null);
            }
        } else {
            object2 = "mb_unique";
            CharSequence charSequence = (CharSequence)object.get(object2);
            bl = TextUtils.equals(charSequence, (CharSequence)object2);
            if (bl) {
                object = this.a((Map)object);
                if (function1 != null) {
                    object = (Unit)function1.invoke(object);
                }
            } else if (function1 != null) {
                object = (Unit)function1.invoke(null);
            }
        }
    }

    public final Object f(String string2, int n8, int n9, Continuation continuation) {
        i0 i02 = y0.b();
        QrCodeUtil$syncEncodeQRCode$2 qrCodeUtil$syncEncodeQRCode$2 = new QrCodeUtil$syncEncodeQRCode$2(string2, n8, n9, null);
        return i.g(i02, qrCodeUtil$syncEncodeQRCode$2, continuation);
    }
}

