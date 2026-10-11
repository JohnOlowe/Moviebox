/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import android.content.Context;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$a;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$closeWifiAndReCreateHot$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$createGroup$1$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$createGroupQ$1$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$onFail$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestConnectionInfo$1$1$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$retry$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$retryCreate$1;
import com.transsion.transfer.wifi.create.adapter.b;
import com.transsion.transfer.wifi.create.adapter.d;
import com.transsion.transfer.wifi.create.adapter.e;
import com.transsion.transfer.wifi.create.adapter.f;
import com.transsion.transfer.wifi.create.adapter.g;
import com.transsion.transfer.wifi.create.adapter.h;
import com.transsion.transfer.wifi.create.adapter.i;
import com.transsion.transfer.wifi.create.adapter.j;
import com.transsion.transfer.wifi.create.adapter.k;
import com.transsion.transfer.wifi.create.adapter.l;
import com.transsion.transfer.wifi.util.WifiUtils;
import java.lang.reflect.Method;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;
import lv.a;

public final class P2PWifiAdapter
extends b {
    private final int d;
    private int e;
    private int f;
    private final Lazy g;
    private WifiP2pManager.Channel h;

    public P2PWifiAdapter() {
        this.d = 10;
        Object object = new j();
        this.g = object = LazyKt.b((Function0)object);
    }

    private static final void A(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup object, WifiP2pInfo object2) {
        int n8 = 2;
        if (object2 != null) {
            object2 = ((WifiP2pInfo)object2).groupOwnerAddress;
            com.transsion.transfer.wifi.util.g g9 = com.transsion.transfer.wifi.util.g.a;
            Object object3 = p2PWifiAdapter.b();
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object3);
            charSequence.append(" --> requestConnectionInfo() --> Group Owner Address = ");
            charSequence.append(object2);
            object3 = charSequence.toString();
            com.transsion.transfer.wifi.util.g.b(g9, (String)object3, false, n8, null);
            object2 = p2PWifiAdapter.v((InetAddress)object2);
            boolean bl = TextUtils.isEmpty((CharSequence)object2);
            if (!bl) {
                object3 = p2PWifiAdapter.e();
                if (object3 != null) {
                    charSequence = ((WifiP2pGroup)object).getNetworkName();
                    ((a)object3).H((String)charSequence);
                }
                if ((object3 = p2PWifiAdapter.e()) != null) {
                    object = ((WifiP2pGroup)object).getPassphrase();
                    ((a)object3).G((String)object);
                }
                if ((object = p2PWifiAdapter.e()) != null) {
                    ((a)object).F((String)object2);
                }
                object = p2PWifiAdapter.b();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object);
                ((StringBuilder)object3).append(" --> requestConnectionInfo() --> \u6700\u7ec8ip\u4e3a correctIp = ");
                ((StringBuilder)object3).append((String)object2);
                object = ((StringBuilder)object3).toString();
                com.transsion.transfer.wifi.util.g.b(g9, (String)object, false, n8, null);
                object3 = p2PWifiAdapter.c();
                if (object3 != null) {
                    P2PWifiAdapter$requestConnectionInfo$1$1$1 p2PWifiAdapter$requestConnectionInfo$1$1$1 = new P2PWifiAdapter$requestConnectionInfo$1$1$1(p2PWifiAdapter, null);
                    int n9 = 3;
                    charSequence = null;
                    kotlinx.coroutines.i.d((n0)object3, null, null, p2PWifiAdapter$requestConnectionInfo$1$1$1, n9, null);
                }
            } else {
                object = p2PWifiAdapter.b();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object);
                ((StringBuilder)object2).append(" --> requestConnectionInfo() --> \u83b7\u53d6\u53ef\u8fde\u63a5Ip\u5931\u8d25 --> correctIp \u4e3a\u7a7a");
                object = ((StringBuilder)object2).toString();
                com.transsion.transfer.wifi.util.g.b(g9, (String)object, false, n8, null);
                p2PWifiAdapter.D();
            }
        } else {
            object = com.transsion.transfer.wifi.util.g.a;
            object2 = p2PWifiAdapter.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" --> requestConnectionInfo() --> \u83b7\u53d6\u53ef\u8fde\u63a5\u4fe1\u606f\u5931\u8d25 (p2pInfo == null)");
            object2 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object2, false, n8, null);
            p2PWifiAdapter.D();
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object B(Continuation var1_1) {
        block12: {
            block11: {
                var2_2 = var1_1 instanceof P2PWifiAdapter$requestGroupInfo$1;
                if (!var2_2) ** GOTO lbl-1000
                var3_3 = var1_1;
                var3_3 = (P2PWifiAdapter$requestGroupInfo$1)var1_1;
                var4_4 = var3_3.label;
                var5_5 = -1 << -1;
                var6_6 = var4_4 & var5_5;
                if (var6_6 != 0) {
                    var3_3.label = var4_4 -= var5_5;
                } else lbl-1000:
                // 2 sources

                {
                    var3_3 = new P2PWifiAdapter$requestGroupInfo$1(this, (Continuation)var1_1);
                }
                var1_1 = var3_3.result;
                var7_7 = IntrinsicsKt.f();
                var5_5 = var3_3.label;
                var6_6 = 2;
                var8_8 = 1;
                if (var5_5 == 0) ** GOTO lbl23
                if (var5_5 == var8_8) {
                    ResultKt.b(var1_1);
                } else {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
lbl23:
                    // 1 sources

                    ResultKt.b(var1_1);
                    var9_9 = this.f;
                    var5_5 = this.d;
                    if (var9_9 >= var5_5) {
                        this.x(101);
                        return Unit.a;
                    }
                    var1_1 = com.transsion.transfer.wifi.util.g.a;
                    var10_10 = this.b();
                    var11_11 = this.f;
                    var12_12 = new StringBuilder();
                    var12_12.append(var10_10);
                    var12_12.append(" --> requestGroupInfo() --> Wi-Fi P2P \u521b\u5efa\u6210\u529f\u4e4b\u540e\uff0c\u5c06\u81ea\u5df1\u6dfb\u52a0\u5230\u7fa4\u7ec4 --> \u7b2c");
                    var12_12.append(var11_11);
                    var12_12.append(" \u6b21\u83b7\u53d6\u70ed\u70b9\u76f8\u5173\u4fe1\u606f");
                    var10_10 = var12_12.toString();
                    com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)var1_1, var10_10, false, var6_6, null);
                    var3_3.label = var8_8;
                    var13_13 = 300L;
                    var1_1 = u0.a(var13_13, (Continuation)var3_3);
                    if (var1_1 == var7_7) {
                        return var7_7;
                    }
                }
                var1_1 = this.h;
                if (var1_1 == null) break block11;
                var1_1 = this.w();
                if (var1_1 != null) {
                    var3_3 = this.h;
                    var7_7 = new k(this);
                    var1_1.requestGroupInfo((WifiP2pManager.Channel)var3_3, (WifiP2pManager.GroupInfoListener)var7_7);
                    var1_1 = Unit.a;
                } else {
                    var9_9 = 0;
                    var1_1 = null;
                }
                if (var1_1 != null) break block12;
            }
            var1_1 = com.transsion.transfer.wifi.util.g.a;
            var3_3 = this.b();
            var7_7 = new StringBuilder();
            var7_7.append((String)var3_3);
            var7_7.append(" --> requestGroupInfo() --> p2pChannel == null --> \u5931\u8d25\u91cd\u8bd5 --> retryCreate()");
            var3_3 = var7_7.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)var1_1, (String)var3_3, false, var6_6, null);
            this.E();
        }
        return Unit.a;
    }

    private static final void C(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup object) {
        int n8 = 2;
        if (object != null) {
            com.transsion.transfer.wifi.util.g g9 = com.transsion.transfer.wifi.util.g.a;
            String string2 = p2PWifiAdapter.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> requestGroupInfo() --> requestGroupInfo() --> \u83b7\u53d6Group\u4fe1\u606f\u6210\u529f,\u5f00\u59cb\u83b7\u53d6\u8fde\u63a5\u4fe1\u606f");
            string2 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b(g9, string2, false, n8, null);
            p2PWifiAdapter.z((WifiP2pGroup)object);
        } else {
            object = com.transsion.transfer.wifi.util.g.a;
            String string3 = p2PWifiAdapter.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> requestGroupInfo() --> \u83b7\u53d6Group\u4fe1\u606f\u5931\u8d25 --> wifiP2pGroup == null");
            string3 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, string3, false, n8, null);
            p2PWifiAdapter.D();
        }
    }

    private final void D() {
        n0 n02 = this.c();
        if (n02 != null) {
            P2PWifiAdapter$retry$1 p2PWifiAdapter$retry$1 = new P2PWifiAdapter$retry$1(this, null);
            int n8 = 3;
            kotlinx.coroutines.i.d(n02, null, null, p2PWifiAdapter$retry$1, n8, null);
        }
    }

    private final void E() {
        int n8 = this.e;
        int n9 = 1;
        this.e = n8 += n9;
        int n10 = this.d;
        int n11 = 2;
        if (n8 <= n10) {
            com.transsion.transfer.wifi.util.g g9 = com.transsion.transfer.wifi.util.g.a;
            String string2 = this.b();
            int n12 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> retryCreate() --> \u91cd\u65b0\u521b\u5efa\u70ed\u70b9 -- \u5931\u8d25\u6b21\u6570 = ");
            stringBuilder.append(n12);
            string2 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b(g9, string2, false, n11, null);
            n8 = this.e;
            if (n8 > n9 && n8 != (n9 = 5)) {
                n0 n02 = this.c();
                if (n02 != null) {
                    P2PWifiAdapter$retryCreate$1 p2PWifiAdapter$retryCreate$1 = new P2PWifiAdapter$retryCreate$1(this, null);
                    int n13 = 3;
                    stringBuilder = null;
                    kotlinx.coroutines.i.d(n02, null, null, p2PWifiAdapter$retryCreate$1, n13, null);
                }
            } else {
                this.r();
            }
        } else {
            com.transsion.transfer.wifi.util.g g10 = com.transsion.transfer.wifi.util.g.a;
            String string3 = this.b();
            n10 = this.e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> retryCreate() --> \u91cd\u8bd5\u6b21\u6570 = ");
            stringBuilder.append(n10);
            stringBuilder.append("\uff0c\u5224\u5b9a\u521b\u5efa\u70ed\u70b9\u5931\u8d25");
            string3 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b(g10, string3, false, n11, null);
            n8 = 102;
            this.x(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void F() {
        Object object;
        Object[] objectArray;
        Object object2;
        Object object3;
        int n8;
        block8: {
            Throwable throwable2;
            block7: {
                block6: {
                    Object object4;
                    int n9;
                    Object object5;
                    Object object6;
                    Object object7;
                    int n10 = 1;
                    int n11 = 3;
                    n8 = 2;
                    object3 = new P2PWifiAdapter$a(this);
                    try {
                        object2 = Result.Companion;
                        object2 = this.w();
                        if (object2 != null) {
                            object2 = object2.getClass();
                            object7 = "setDeviceName";
                            object6 = new Class[n11];
                            object5 = WifiP2pManager.Channel.class;
                            object6[0] = object5;
                            object5 = String.class;
                            object6[n10] = object5;
                            object5 = WifiP2pManager.ActionListener.class;
                            object6[n8] = object5;
                            object2 = ((Class)object2).getDeclaredMethod((String)object7, (Class<?>)object6);
                            object7 = com.transsion.transfer.wifi.util.g.a;
                            object6 = this.b();
                            n9 = Build.VERSION.SDK_INT;
                            object4 = this.e();
                            object4 = object4 != null ? ((a)object4).p() : null;
                        }
                        break block6;
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    Object object8 = this.e();
                    object8 = object8 != null ? ((a)object8).m() : null;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object6);
                    object6 = " --> setDeviceName() --> API < 29 -- Android";
                    stringBuilder.append((String)object6);
                    stringBuilder.append(n9);
                    object6 = "\u8bbe\u5907(Q\u4ee5\u4e0a\u4e0b) \u521b\u5efa --> WIFI\u540d\u79f0 = ";
                    stringBuilder.append((String)object6);
                    stringBuilder.append((String)object4);
                    object6 = " -- WIFI\u9891\u6bb5 = ";
                    stringBuilder.append((String)object6);
                    stringBuilder.append((String)object8);
                    object6 = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object7, (String)object6, false, n8, null);
                    object7 = this.w();
                    object6 = this.h;
                    object5 = this.e();
                    if (object5 != null) {
                        object5 = ((a)object5).p();
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    objectArray = new Object[n11];
                    objectArray[0] = object6;
                    objectArray[n10] = object5;
                    objectArray[n8] = object3;
                    ((Method)object2).invoke(object7, objectArray);
                }
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block8;
            }
            objectArray = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        objectArray = com.transsion.transfer.wifi.util.g.a;
        object3 = this.b();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        object3 = " --> setDeviceName() --> Build.VERSION.SDK_INT < Q --> \u53cd\u5c04\u521b\u5efa\u5931\u8d25 -->exception = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append(" --> \u5931\u8d25\u91cd\u8bd5");
        object = ((StringBuilder)object2).toString();
        com.transsion.transfer.wifi.util.g.d((com.transsion.transfer.wifi.util.g)objectArray, (String)object, false, n8, null);
        this.E();
    }

    private static final WifiP2pManager G() {
        Object object = ((Context)Utils.a()).getApplicationContext();
        String string2 = "wifip2p";
        boolean bl = (object = ((Context)object).getSystemService(string2)) instanceof WifiP2pManager;
        object = bl ? (WifiP2pManager)object : null;
        return object;
    }

    public static /* synthetic */ void j(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup) {
        P2PWifiAdapter.C(p2PWifiAdapter, wifiP2pGroup);
    }

    public static /* synthetic */ void k(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup, WifiP2pInfo wifiP2pInfo) {
        P2PWifiAdapter.A(p2PWifiAdapter, wifiP2pGroup, wifiP2pInfo);
    }

    public static /* synthetic */ WifiP2pManager l() {
        return P2PWifiAdapter.G();
    }

    public static final /* synthetic */ void m(P2PWifiAdapter p2PWifiAdapter) {
        p2PWifiAdapter.s();
    }

    public static final /* synthetic */ int n(P2PWifiAdapter p2PWifiAdapter) {
        return p2PWifiAdapter.f;
    }

    public static final /* synthetic */ Object o(P2PWifiAdapter p2PWifiAdapter, Continuation continuation) {
        return p2PWifiAdapter.B(continuation);
    }

    public static final /* synthetic */ void p(P2PWifiAdapter p2PWifiAdapter) {
        p2PWifiAdapter.E();
    }

    public static final /* synthetic */ void q(P2PWifiAdapter p2PWifiAdapter, int n8) {
        p2PWifiAdapter.f = n8;
    }

    private final void r() {
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        n0 n02 = this.c();
        if (n02 != null) {
            i0 i02 = y0.b();
            P2PWifiAdapter$closeWifiAndReCreateHot$1 p2PWifiAdapter$closeWifiAndReCreateHot$1 = new P2PWifiAdapter$closeWifiAndReCreateHot$1(ref$IntRef, this, null);
            int n8 = 2;
            kotlinx.coroutines.i.d(n02, i02, null, p2PWifiAdapter$closeWifiAndReCreateHot$1, n8, null);
        }
    }

    private final void s() {
        block6: {
            Object object;
            Object object2;
            Object object3;
            block5: {
                object3 = this.h;
                if (object3 == null) break block5;
                object2 = this.w();
                if (object2 != null) {
                    object = new P2PWifiAdapter$createGroup$1$1(this);
                    ((WifiP2pManager)object2).createGroup((WifiP2pManager.Channel)object3, (WifiP2pManager.ActionListener)object);
                    object3 = Unit.a;
                } else {
                    object3 = null;
                }
                if (object3 != null) break block6;
            }
            object3 = com.transsion.transfer.wifi.util.g.a;
            object2 = this.b();
            object = new StringBuilder();
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(" --> createGroup() --> p2pChannel == null --> \u5931\u8d25\u91cd\u8bd5");
            object2 = ((StringBuilder)object).toString();
            object = null;
            int n8 = 2;
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object3, (String)object2, false, n8, null);
            this.E();
        }
    }

    private final void t(WifiP2pConfig.Builder object) {
        block6: {
            Object object2;
            Object object3;
            block5: {
                object3 = this.h;
                if (object3 == null) break block5;
                object2 = this.w();
                if (object2 != null) {
                    object = com.transsion.transfer.wifi.create.adapter.h.a((WifiP2pConfig.Builder)object);
                    P2PWifiAdapter$createGroupQ$1$1 p2PWifiAdapter$createGroupQ$1$1 = new P2PWifiAdapter$createGroupQ$1$1(this);
                    i.a((WifiP2pManager)object2, (WifiP2pManager.Channel)object3, (WifiP2pConfig)object, p2PWifiAdapter$createGroupQ$1$1);
                    object = Unit.a;
                } else {
                    object = null;
                }
                if (object != null) break block6;
            }
            object = com.transsion.transfer.wifi.util.g.a;
            object3 = this.b();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(" --> createGroupQ() --> p2pChannel == null --> \u5931\u8d25\u91cd\u8bd5");
            object3 = ((StringBuilder)object2).toString();
            object2 = null;
            int n8 = 2;
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object3, false, n8, null);
            this.E();
        }
    }

    private final void u() {
        Object object = this.e();
        Object object2 = "";
        if (object == null || (object = ((a)object).p()) == null) {
            object = object2;
        }
        Object object3 = Result.Companion;
        object3 = com.transsion.transfer.wifi.util.b.a;
        object3 = ((com.transsion.transfer.wifi.util.b)object3).a((String)object);
        int n8 = 8;
        object3 = ((String)object3).substring(0, n8);
        Object object4 = "substring(...)";
        try {
            Intrinsics.g(object3, (String)object4);
            object3 = Result.constructor-impl(object3);
        }
        catch (Throwable throwable) {
            object4 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object4 = Result.exceptionOrNull-impl(object3);
        if (object4 == null) {
            object2 = object3;
        }
        object3 = com.transsion.transfer.wifi.create.adapter.f.a(com.transsion.transfer.wifi.create.adapter.e.a(com.transsion.transfer.wifi.create.adapter.d.a(), (String)object), (String)object2);
        Intrinsics.g(object3, "setPassphrase(...)");
        object4 = this.e();
        int n9 = 2;
        int n10 = 1;
        if (object4 != null && (n8 = (int)(((a)object4).a() ? 1 : 0)) == n10) {
            com.transsion.transfer.wifi.create.adapter.g.a((WifiP2pConfig.Builder)object3, n9);
            object4 = "5G";
        } else {
            com.transsion.transfer.wifi.create.adapter.g.a((WifiP2pConfig.Builder)object3, n10);
            object4 = "2.4G";
        }
        com.transsion.transfer.wifi.util.g g9 = com.transsion.transfer.wifi.util.g.a;
        String string2 = this.b();
        int n11 = Build.VERSION.SDK_INT;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifiP2pGroup() --> API >= 29 -- Android");
        stringBuilder.append(n11);
        stringBuilder.append("\u8bbe\u5907(Q\u53ca\u5176\u4ee5\u4e0a) \u521b\u5efa --> WIFI\u540d\u79f0 = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" -- \u5bc6\u7801 = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(" -- WIFI\u9891\u6bb5 = ");
        stringBuilder.append((String)object4);
        object = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.b(g9, (String)object, false, n9, null);
        this.t((WifiP2pConfig.Builder)object3);
    }

    private final String v(InetAddress object) {
        Object object2 = WifiUtils.a;
        object = ((WifiUtils)object2).g((InetAddress)object);
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        int n8 = 2;
        if (!bl) {
            object2 = com.transsion.transfer.wifi.util.g.a;
            String string2 = this.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> getCorrectIp() --> ip --> getCorrectOwnerAddress() = ");
            stringBuilder.append((String)object);
            string2 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object2, string2, false, n8, null);
        } else {
            object = ((WifiUtils)object2).l();
            object2 = com.transsion.transfer.wifi.util.g.a;
            String string3 = this.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> getCorrectIp() --> ip --> localIP() = ");
            stringBuilder.append((String)object);
            string3 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object2, string3, false, n8, null);
        }
        return object;
    }

    private final WifiP2pManager w() {
        return (WifiP2pManager)this.g.getValue();
    }

    private final void x(int n8) {
        n0 n02 = this.c();
        if (n02 != null) {
            P2PWifiAdapter$onFail$1 p2PWifiAdapter$onFail$1 = new P2PWifiAdapter$onFail$1(this, n8, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, p2PWifiAdapter$onFail$1, n9, null);
        }
    }

    private final void z(WifiP2pGroup object) {
        block6: {
            Object object2;
            Object object3;
            block5: {
                object3 = this.h;
                if (object3 == null) break block5;
                object2 = this.w();
                if (object2 != null) {
                    l l8 = new l(this, (WifiP2pGroup)object);
                    ((WifiP2pManager)object2).requestConnectionInfo((WifiP2pManager.Channel)object3, l8);
                    object = Unit.a;
                } else {
                    object = null;
                }
                if (object != null) break block6;
            }
            object = com.transsion.transfer.wifi.util.g.a;
            object3 = this.b();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(" --> requestConnectionInfo() --> p2pChannel == null --> \u5931\u8d25\u91cd\u8bd5 --> retryCreate()");
            object3 = ((StringBuilder)object2).toString();
            object2 = null;
            int n8 = 2;
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object3, false, n8, null);
            this.E();
        }
    }

    public Object a(Continuation object) {
        int n8;
        Object object2;
        Object object3;
        object = com.transsion.transfer.wifi.util.g.a;
        Object object4 = this.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> createWifiHot() --> start");
        object4 = stringBuilder.toString();
        stringBuilder = null;
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object4, false, n9, null);
        object4 = this.w();
        if (object4 != null) {
            object3 = ((Context)Utils.a()).getApplicationContext();
            object2 = Looper.getMainLooper();
            object4 = ((WifiP2pManager)object4).initialize((Context)object3, (Looper)object2, null);
        } else {
            n8 = 0;
            object4 = null;
        }
        this.h = object4;
        n8 = Build.VERSION.SDK_INT;
        object3 = WifiUtils.a;
        boolean bl = ((WifiUtils)object3).s();
        object2 = " --> createWifiHot() --> Android";
        if (bl) {
            object3 = this.b();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((String)object3);
            stringBuilder2.append((String)object2);
            stringBuilder2.append(n8);
            stringBuilder2.append("\u8bbe\u5907(Q\u4ee5\u4e0b) \u5f00\u59cb\u521b\u5efaP2P WIFI\u70ed\u70b9");
            object4 = stringBuilder2.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object4, false, n9, null);
            this.F();
        } else {
            object3 = this.b();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append((String)object3);
            stringBuilder3.append((String)object2);
            stringBuilder3.append(n8);
            stringBuilder3.append("\u8bbe\u5907(Q\u53ca\u5176\u4ee5\u4e0a) \u5f00\u59cb\u521b\u5efaP2P WIFI\u70ed\u70b9");
            object4 = stringBuilder3.toString();
            com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object4, false, n9, null);
            this.u();
        }
        return Unit.a;
    }

    public void f() {
        this.y();
        this.g(null);
        this.h(null);
        this.h = null;
    }

    public void y() {
        Object object = Result.Companion;
        Object object2 = com.transsion.transfer.wifi.util.i.a;
        Object object3 = this.w();
        Object object4 = this.h;
        boolean bl = true;
        boolean bl2 = true;
        ((com.transsion.transfer.wifi.util.i)object2).d((WifiP2pManager)object3, (WifiP2pManager.Channel)object4, bl2, false, false, bl);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = com.transsion.transfer.wifi.util.g.a;
            object3 = this.b();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            object3 = " --> releaseWifiP2P() --> \u5173\u95edP2P\u9891\u6bb5\u5f02\u5e38 -- it = ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(object);
            object = ((StringBuilder)object4).toString();
            int n8 = 2;
            object4 = null;
            bl2 = false;
            com.transsion.transfer.wifi.util.g.d((com.transsion.transfer.wifi.util.g)object2, (String)object, false, n8, null);
        }
    }
}

