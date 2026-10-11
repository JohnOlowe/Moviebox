package com.transsion.transfer.wifi.connect.adapter;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.a;
import com.transsion.transfer.wifi.util.c;
import com.transsion.transfer.wifi.util.g;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class AddNetWorkConnectAdapter extends BaseWifiConnectAdapter {

    /* renamed from: e  reason: collision with root package name */
    private int f67978e = -1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f67979f;

    /* renamed from: g  reason: collision with root package name */
    private int f67980g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f67981h;

    /* renamed from: i  reason: collision with root package name */
    private Network f67982i;

    /* renamed from: j  reason: collision with root package name */
    private int f67983j = 10;

    /* renamed from: k  reason: collision with root package name */
    private int f67984k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f67985l = -1;

    /* renamed from: m  reason: collision with root package name */
    private List f67986m;

    /* renamed from: n  reason: collision with root package name */
    private long f67987n = 1000;

    /* renamed from: o  reason: collision with root package name */
    private final Object f67988o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private int f67989p = 5;

    /* renamed from: q  reason: collision with root package name */
    private int f67990q = 15;

    private final int m(int i11, String str, String str2) {
        g gVar = g.f68105a;
        String e11 = e();
        g.b(gVar, e11 + " --> blindConnect() --> Connect Step 4 No Need Scan Result,Force Connect ", false, 2, (Object) null);
        if (i11 != -1) {
            return i11;
        }
        String string = Utils.a().getApplicationContext().getString(R$string.wifi_direct_prefix);
        Intrinsics.g(string, "getString(...)");
        if (StringsKt.W(str, string, false, 2, (Object) null)) {
            int v11 = v(str, str2, "PSK");
            if (v11 == -1) {
                v11 = v(str, str2, "EAP");
            }
            if (v11 == -1) {
                return v(str, str2, "WEP");
            }
            return v11;
        } else if (TextUtils.isEmpty(str2)) {
            return v(str, str2, "OPEN");
        } else {
            int v12 = v(str, str2, "PSK");
            if (v12 == -1) {
                v12 = v(str, str2, "EAP");
            }
            if (v12 == -1) {
                return v(str, str2, "WEP");
            }
            return v12;
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005d A[Catch:{ all -> 0x00c9, all -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0065 A[Catch:{ all -> 0x00c9, all -> 0x0062 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0095 A[SYNTHETIC, Splitter:B:30:0x0095] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00e3 A[Catch:{ all -> 0x00c9, all -> 0x0062 }, EDGE_INSN: B:49:0x00e3->B:40:0x00e3 ?: BREAK  
    EDGE_INSN: B:50:0x00e3->B:40:0x00e3 ?: BREAK  
    EDGE_INSN: B:51:0x00e3->B:40:0x00e3 ?: BREAK  ] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object n(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$connectNetWork$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$connectNetWork$1 r0 = (com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$connectNetWork$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$connectNetWork$1 r0 = new com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$connectNetWork$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r10)
            goto L_0x003f
        L_0x0029:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0031:
            kotlin.ResultKt.b(r10)
            r0.label = r3
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = kotlinx.coroutines.u0.a(r4, r0)
            if (r10 != r1) goto L_0x003f
            return r1
        L_0x003f:
            r9.s()
            r10 = 2
            r0 = 0
            r1 = 0
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0062 }
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef     // Catch:{ all -> 0x0062 }
            r2.<init>()     // Catch:{ all -> 0x0062 }
            r4 = -1
            r9.f67978e = r4     // Catch:{ all -> 0x0062 }
            r9.f67979f = r1     // Catch:{ all -> 0x0062 }
            com.transsion.transfer.wifi.util.g r4 = com.transsion.transfer.wifi.util.g.f68105a     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = r9.e()     // Catch:{ all -> 0x0062 }
            lv.a r6 = r9.i()     // Catch:{ all -> 0x0062 }
            if (r6 == 0) goto L_0x0065
            java.lang.String r6 = r6.p()     // Catch:{ all -> 0x0062 }
            goto L_0x0066
        L_0x0062:
            r2 = move-exception
            goto L_0x00ed
        L_0x0065:
            r6 = r0
        L_0x0066:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0062 }
            r7.<init>()     // Catch:{ all -> 0x0062 }
            r7.append(r5)     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = " --> connectNetWork() --> 连接网络 --> Connect Step 1 START_CONNECT --> Target SSID = "
            r7.append(r5)     // Catch:{ all -> 0x0062 }
            r7.append(r6)     // Catch:{ all -> 0x0062 }
            java.lang.String r5 = r7.toString()     // Catch:{ all -> 0x0062 }
            com.transsion.transfer.wifi.util.g.b(r4, r5, r1, r10, r0)     // Catch:{ all -> 0x0062 }
        L_0x007d:
            com.transsion.transfer.wifi.util.WifiUtils r4 = com.transsion.transfer.wifi.util.WifiUtils.f68095a     // Catch:{ all -> 0x0062 }
            android.net.wifi.WifiManager r5 = r4.m()     // Catch:{ all -> 0x0062 }
            int r5 = r5.getWifiState()     // Catch:{ all -> 0x0062 }
            r6 = 3
            if (r5 == r6) goto L_0x00e3
            int r5 = r2.element     // Catch:{ all -> 0x0062 }
            int r6 = r9.f67983j     // Catch:{ all -> 0x0062 }
            int r6 = r6 * r10
            if (r5 >= r6) goto L_0x00e3
            boolean r5 = r9.f67981h     // Catch:{ all -> 0x0062 }
            if (r5 != 0) goto L_0x00e3
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x00c9 }
            com.transsion.transfer.wifi.util.g r5 = com.transsion.transfer.wifi.util.g.f68105a     // Catch:{ all -> 0x00c9 }
            java.lang.String r6 = r9.e()     // Catch:{ all -> 0x00c9 }
            int r7 = r2.element     // Catch:{ all -> 0x00c9 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c9 }
            r8.<init>()     // Catch:{ all -> 0x00c9 }
            r8.append(r6)     // Catch:{ all -> 0x00c9 }
            java.lang.String r6 = " --> connectNetWork() --> wait wifi open, time = "
            r8.append(r6)     // Catch:{ all -> 0x00c9 }
            r8.append(r7)     // Catch:{ all -> 0x00c9 }
            java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x00c9 }
            com.transsion.transfer.wifi.util.g.b(r5, r6, r1, r10, r0)     // Catch:{ all -> 0x00c9 }
            android.net.wifi.WifiManager r4 = r4.m()     // Catch:{ all -> 0x00c9 }
            r4.setWifiEnabled(r3)     // Catch:{ all -> 0x00c9 }
            r4 = 350(0x15e, double:1.73E-321)
            java.lang.Thread.sleep(r4)     // Catch:{ all -> 0x00c9 }
            kotlin.Unit r4 = kotlin.Unit.f74408a     // Catch:{ all -> 0x00c9 }
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x00c9 }
            goto L_0x00d4
        L_0x00c9:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x0062 }
            java.lang.Object r4 = kotlin.ResultKt.a(r4)     // Catch:{ all -> 0x0062 }
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)     // Catch:{ all -> 0x0062 }
        L_0x00d4:
            java.lang.Throwable r4 = kotlin.Result.m4exceptionOrNullimpl(r4)     // Catch:{ all -> 0x0062 }
            if (r4 != 0) goto L_0x00e0
            int r4 = r2.element     // Catch:{ all -> 0x0062 }
            int r4 = r4 + r3
            r2.element = r4     // Catch:{ all -> 0x0062 }
            goto L_0x007d
        L_0x00e0:
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0062 }
            return r10
        L_0x00e3:
            r9.t()     // Catch:{ all -> 0x0062 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0062 }
            java.lang.Object r2 = kotlin.Result.m1constructorimpl(r2)     // Catch:{ all -> 0x0062 }
            goto L_0x00f7
        L_0x00ed:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.a(r2)
            java.lang.Object r2 = kotlin.Result.m1constructorimpl(r2)
        L_0x00f7:
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r2)
            if (r2 != 0) goto L_0x00fe
            goto L_0x0126
        L_0x00fe:
            com.transsion.transfer.wifi.util.g r3 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r4 = r9.e()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            java.lang.String r4 = " --> connectNetWork() --> it = "
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            com.transsion.transfer.wifi.util.g.d(r3, r2, r1, r10, r0)
            com.transsion.transfer.wifi.connect.b r10 = r9.h()
            if (r10 == 0) goto L_0x0126
            r0 = 2030(0x7ee, float:2.845E-42)
            r10.b(r0)
        L_0x0126:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter.n(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final int o(String str, String str2, String str3) {
        boolean z10 = false;
        int i11 = -1;
        try {
            synchronized (this.f67988o) {
                try {
                    WifiUtils wifiUtils = WifiUtils.f68095a;
                    if (wifiUtils.j().equals(str)) {
                        g.b(g.f68105a, "Current MB SSID had Connected. current SSID = " + wifiUtils.j(), false, 2, (Object) null);
                        return 0;
                    }
                    this.f67985l = this.f67984k;
                    WifiConfiguration wifiConfiguration = new WifiConfiguration();
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                    String format = String.format("\"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                    Intrinsics.g(format, "format(...)");
                    wifiConfiguration.SSID = format;
                    wifiConfiguration.priority = 1000000;
                    a.f68097a.f(wifiConfiguration, str3, str2);
                    int i12 = 0;
                    int i13 = -1;
                    while (i12 < this.f67989p && !this.f67981h && (i13 = WifiUtils.f68095a.m().addNetwork(wifiConfiguration)) == -1) {
                        try {
                            i12++;
                            Thread.sleep(350);
                        } catch (InterruptedException e11) {
                            g.d(g.f68105a, e() + " --> connectToWifi() --> addNetwork Interrupt = " + e11, false, 2, (Object) null);
                        } catch (Throwable th2) {
                            th = th2;
                            i11 = i13;
                            throw th;
                        }
                    }
                    g gVar = g.f68105a;
                    g.h(gVar, e() + " --> connectToWifi() --> new network id:" + i13, false, 2, (Object) null);
                    if (i13 == -1) {
                        g.h(gVar, e() + " --> connectToWifi() --> add ssid to network failure!", false, 2, (Object) null);
                        try {
                            return i13;
                        } catch (Exception e12) {
                            e = e12;
                            i11 = i13;
                        }
                    } else {
                        if (!TextUtils.isEmpty(str2)) {
                            a.f68097a.g(WifiUtils.f68095a.m(), wifiConfiguration);
                        }
                        WifiUtils wifiUtils2 = WifiUtils.f68095a;
                        if (wifiUtils2.m() != null) {
                            wifiUtils2.m().disconnect();
                        }
                        this.f67984k = i13;
                        int i14 = this.f67985l;
                        if (!(i14 == -1 || i14 == i13)) {
                            wifiUtils2.m().disableNetwork(this.f67985l);
                        }
                        if (wifiUtils2.m() != null) {
                            z10 = wifiUtils2.m().enableNetwork(i13, true);
                        }
                        if (!z10) {
                            wifiUtils2.m().reassociate();
                        }
                        x();
                        Unit unit = Unit.f74408a;
                        return i13;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
        } catch (Exception e13) {
            e = e13;
            e.printStackTrace();
            return i11;
        }
    }

    private final Method p(int i11) {
        Class[] parameterTypes;
        WifiUtils wifiUtils = WifiUtils.f68095a;
        if (wifiUtils.m() == null) {
            return null;
        }
        Iterator a11 = ArrayIteratorKt.a(wifiUtils.m().getClass().getDeclaredMethods());
        Method method = null;
        while (a11.hasNext()) {
            Method method2 = (Method) a11.next();
            if (StringsKt.H("connect", method2.getName(), true) && (parameterTypes = method2.getParameterTypes()) != null && parameterTypes.length > 0 && StringsKt.H("int", parameterTypes[0].getName(), true)) {
                method = method2;
            }
        }
        if (method != null) {
            try {
                method.invoke(WifiUtils.f68095a.m(), new Object[]{Integer.valueOf(i11), null});
            } catch (Exception e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return method;
    }

    private final void q() {
        String str;
        boolean z10;
        boolean z11;
        String str2;
        String str3;
        String str4;
        String str5;
        String o11;
        int i11 = this.f67978e;
        lv.a i12 = i();
        String str6 = "";
        if (i12 == null || (str = i12.p()) == null) {
            str = str6;
        }
        lv.a i13 = i();
        if (!(i13 == null || (o11 = i13.o()) == null)) {
            str6 = o11;
        }
        this.f67978e = m(i11, str, str6);
        g gVar = g.f68105a;
        g.b(gVar, e() + " --> doBlindConnect() --> Connect Step 5 No Need Scan Result,Force Connect Result=" + this.f67978e, false, 2, (Object) null);
        if (this.f67978e != -1) {
            String j11 = WifiUtils.f68095a.j();
            lv.a i14 = i();
            if (i14 != null) {
                str3 = i14.p();
            } else {
                str3 = null;
            }
            if (Intrinsics.c(j11, str3)) {
                String e11 = e();
                lv.a i15 = i();
                if (i15 != null) {
                    str5 = i15.p();
                } else {
                    str5 = null;
                }
                g.b(gVar, e11 + " --> doBlindConnect() --> Connect Step 6.0 connected wifi = " + str5 + " -- netId = " + this.f67978e + "  --  isOkRetryConnect:", false, 2, (Object) null);
            } else {
                try {
                    Thread.sleep(350);
                    String e12 = e();
                    lv.a i16 = i();
                    if (i16 != null) {
                        str4 = i16.p();
                    } else {
                        str4 = null;
                    }
                    g.b(gVar, e12 + " --> doBlindConnect() --> Connect Step 6.1 didn't connect wifi，reEnableNetWork ssid: " + str4 + " -- netId = " + this.f67978e + " ", false, 2, (Object) null);
                    w(this.f67978e);
                } catch (InterruptedException e13) {
                    e13.printStackTrace();
                    return;
                }
            }
        } else {
            this.f67986m = null;
        }
        NetworkInfo.DetailedState r11 = r();
        if (r11 == null || r11 == NetworkInfo.DetailedState.CONNECTING || r11 == NetworkInfo.DetailedState.AUTHENTICATING) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i17 = 0;
        while (z10 && i17 < this.f67990q && !this.f67981h) {
            try {
                Thread.sleep(350);
                NetworkInfo.DetailedState r12 = r();
                if (r12 != null) {
                    if (r12 == NetworkInfo.DetailedState.CONNECTING || r12 == NetworkInfo.DetailedState.AUTHENTICATING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                i17++;
            } catch (InterruptedException e14) {
                e14.printStackTrace();
            }
        }
        WifiUtils wifiUtils = WifiUtils.f68095a;
        String j12 = wifiUtils.j();
        if (!TextUtils.isEmpty(j12)) {
            lv.a i18 = i();
            if (i18 != null) {
                str2 = i18.p();
            } else {
                str2 = null;
            }
            z11 = Intrinsics.c(j12, str2);
        } else {
            z11 = false;
        }
        if (!z11) {
            g gVar2 = g.f68105a;
            g.b(gVar2, e() + " --> doBlindConnect() --> Connect Step 9.1 blindConnectCounts：" + this.f67980g, false, 2, (Object) null);
            if (this.f67980g < this.f67989p) {
                wifiUtils.m().startScan();
                try {
                    Thread.sleep(this.f67987n);
                } catch (InterruptedException e15) {
                    g.b(g.f68105a, e() + " --> doBlindConnect() --> blindConnectCounts InterruptedException: " + e15, false, 2, (Object) null);
                }
                this.f67978e = -1;
                this.f67979f = false;
                this.f67980g++;
                t();
                return;
            }
            g.d(gVar2, e() + " --> doBlindConnect() --> Connect Step 9.1 SHOW_RETRY", false, 2, (Object) null);
            b h11 = h();
            if (h11 != null) {
                h11.b(2033);
            }
        } else if (this.f67978e != -1) {
            g.b(g.f68105a, e() + " --> doBlindConnect() --> Connect Step 9 addNetSucceed", false, 2, (Object) null);
            b h12 = h();
            if (h12 != null) {
                h12.d(this.f67978e);
            }
        } else {
            g.b(g.f68105a, e() + " --> doBlindConnect() --> Connect Step 9 SHOW_RETRY", false, 2, (Object) null);
            b h13 = h();
            if (h13 != null) {
                h13.b(2033);
            }
        }
    }

    private final void s() {
        c cVar = c.f68099a;
        if (cVar.e()) {
            Context applicationContext = Utils.a().getApplicationContext();
            Intrinsics.g(applicationContext, "getApplicationContext(...)");
            if (cVar.d(applicationContext) < 2097152) {
                g gVar = g.f68105a;
                String e11 = e();
                g.b(gVar, e11 + " --> initParameter() --> Transsion Phone lowMemLimit", false, 2, (Object) null);
                this.f67987n = 1500;
                this.f67990q = 30;
                this.f67983j = 20;
                this.f67989p = 8;
            }
        }
    }

    private final void t() {
        String str;
        Object obj;
        Integer num;
        String str2;
        String str3;
        String str4;
        String str5;
        g gVar = g.f68105a;
        String e11 = e();
        lv.a i11 = i();
        if (i11 != null) {
            str = i11.p();
        } else {
            str = null;
        }
        g.b(gVar, e11 + " --> processWifiConnect() --> Connect Step 2 CONNECTION_INITIALIZED --> ssid = " + str + " --> startScan()", false, 2, (Object) null);
        WifiUtils wifiUtils = WifiUtils.f68095a;
        wifiUtils.m().startScan();
        int networkId = wifiUtils.m().getConnectionInfo().getNetworkId();
        List<WifiConfiguration> configuredNetworks = wifiUtils.m().getConfiguredNetworks();
        Intrinsics.g(configuredNetworks, "getConfiguredNetworks(...)");
        g.b(gVar, e() + " --> processWifiConnect() --> Connect Step 2.1  --> currentConnectId = " + networkId + " --> existingConfigs.size = " + configuredNetworks.size(), false, 2, (Object) null);
        Iterator<WifiConfiguration> it = configuredNetworks.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WifiConfiguration next = it.next();
            String str6 = next.SSID;
            Intrinsics.g(str6, "SSID");
            String Q = StringsKt.Q(str6, "\"", "", false, 4, (Object) null);
            String str7 = next.preSharedKey;
            if (!TextUtils.isEmpty(Q)) {
                lv.a i12 = i();
                if (i12 != null) {
                    str5 = i12.p();
                } else {
                    str5 = null;
                }
                if (StringsKt.I(str5, Q, false, 2, (Object) null)) {
                    this.f67978e = next.networkId;
                    g gVar2 = g.f68105a;
                    g.b(gVar2, e() + " --> processWifiConnect() --> Connect Step 2.2  currentConnectId = " + networkId + " -- netId = " + this.f67978e + " -- pwd = " + str7, false, 2, (Object) null);
                    String string = Utils.a().getApplicationContext().getString(R$string.wifi_direct_prefix);
                    Intrinsics.g(string, "getString(...)");
                    if (!StringsKt.W(Q, string, false, 2, (Object) null) || !TextUtils.isEmpty(str7)) {
                        g.b(gVar2, e() + " --> processWifiConnect() --> Connect Step 2.4  reEnableNetWork WifiConfiguration SSID = " + Q + ", netId = " + this.f67978e, false, 2, (Object) null);
                        this.f67985l = networkId;
                        WifiUtils.f68095a.m().disconnect();
                        w(this.f67978e);
                        this.f67979f = true;
                    } else {
                        g.b(gVar2, e() + " --> processWifiConnect() --> Connect Step 2.3  error pwd type save WifiConfiguration SSID = " + Q + ", netId = " + this.f67978e, false, 2, (Object) null);
                        this.f67978e = -1;
                        this.f67979f = false;
                    }
                }
            }
        }
        g.b(g.f68105a, e() + " --> processWifiConnect() --> Connect Step 2.4-1  列表遍历结束 --> netId = " + this.f67978e + " -- findOldConfig = " + this.f67979f, false, 2, (Object) null);
        if (!this.f67979f) {
            int i13 = this.f67983j;
            int i14 = 0;
            while (i14 < i13) {
                List<ScanResult> scanResults = WifiUtils.f68095a.m().getScanResults();
                this.f67986m = scanResults;
                if (scanResults != null) {
                    g gVar3 = g.f68105a;
                    String e12 = e();
                    List list = this.f67986m;
                    if (list != null) {
                        num = Integer.valueOf(list.size());
                    } else {
                        num = null;
                    }
                    g.b(gVar3, e12 + " --> processWifiConnect() --> Connect Step 2.5  Start WifiScan Retry counts:+ i +, ScanResultList Size: " + num, false, 2, (Object) null);
                    for (ScanResult next2 : scanResults) {
                        lv.a i15 = i();
                        if (i15 != null) {
                            str2 = i15.p();
                        } else {
                            str2 = null;
                        }
                        if (StringsKt.I(str2, next2.SSID, false, 2, (Object) null)) {
                            g gVar4 = g.f68105a;
                            g.b(gVar4, e() + " --> processWifiConnect() --> Connect Step 3 Find XShare HotSpot , Start Connect to Target WIFI , SSID = " + next2.SSID + " +  capabilities =  " + next2.capabilities, false, 2, (Object) null);
                            lv.a i16 = i();
                            if (i16 != null) {
                                str3 = i16.p();
                            } else {
                                str3 = null;
                            }
                            lv.a i17 = i();
                            if (i17 != null) {
                                str4 = i17.o();
                            } else {
                                str4 = null;
                            }
                            this.f67978e = o(str3, str4, next2.capabilities);
                            g.d(gVar4, e() + " --> processWifiConnect() --> Connect Step 3.1 Connect to Target WIFI Finished -- netId = " + this.f67978e, false, 2, (Object) null);
                            if (this.f67978e != -1) {
                                break;
                            }
                        }
                    }
                }
                if (this.f67978e != -1) {
                    break;
                }
                try {
                    Result.Companion companion = Result.Companion;
                    Thread.sleep(this.f67987n);
                    if (i14 % 3 == 0) {
                        WifiUtils.f68095a.m().startScan();
                    }
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Throwable r62 = Result.m4exceptionOrNullimpl(obj);
                if (r62 == null) {
                    i14++;
                } else {
                    g.d(g.f68105a, e() + " --> processWifiConnect() --> CONFIGURED_WIFI InterruptedException --> it = " + r62, false, 2, (Object) null);
                    b h11 = h();
                    if (h11 != null) {
                        h11.b(2031);
                        return;
                    }
                    return;
                }
            }
        }
        u();
    }

    private final void u() {
        boolean z10;
        boolean z11;
        String str;
        g.b(g.f68105a, e() + " --> processWifiScanResult() --> Connect Step 4 processWifiScanResult findOldConfig = " + this.f67979f, false, 2, (Object) null);
        if (!this.f67979f) {
            q();
            return;
        }
        NetworkInfo.DetailedState r11 = r();
        if (r11 == null || r11 == NetworkInfo.DetailedState.CONNECTING || r11 == NetworkInfo.DetailedState.AUTHENTICATING) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i11 = 0;
        while (z10 && i11 < this.f67990q && !this.f67981h) {
            try {
                Thread.sleep(350);
                NetworkInfo.DetailedState r12 = r();
                if (r12 != null) {
                    if (r12 == NetworkInfo.DetailedState.CONNECTING || r12 == NetworkInfo.DetailedState.AUTHENTICATING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                i11++;
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        WifiUtils wifiUtils = WifiUtils.f68095a;
        String j11 = wifiUtils.j();
        if (!TextUtils.isEmpty(j11)) {
            lv.a i12 = i();
            if (i12 != null) {
                str = i12.p();
            } else {
                str = null;
            }
            z11 = Intrinsics.c(j11, str);
        } else {
            z11 = false;
        }
        if (!z11) {
            g gVar = g.f68105a;
            g.b(gVar, e() + " --> processWifiScanResult() --> Connect Step 7.1 blindConnectCounts = " + this.f67980g, false, 2, (Object) null);
            if (this.f67980g < this.f67989p) {
                wifiUtils.m().startScan();
                try {
                    Thread.sleep(this.f67987n);
                } catch (InterruptedException e12) {
                    g.d(g.f68105a, e() + " --> processWifiScanResult() --> blindConnectCounts InterruptedException: " + e12, false, 2, (Object) null);
                }
                this.f67978e = -1;
                this.f67979f = false;
                this.f67980g++;
                q();
                return;
            }
            g.d(gVar, e() + " --> processWifiScanResult() --> Connect Step 7.1 SHOW_RETRY", false, 2, (Object) null);
            b h11 = h();
            if (h11 != null) {
                h11.b(2032);
            }
        } else if (this.f67978e != -1) {
            g.b(g.f68105a, e() + " --> processWifiScanResult() --> Connect Step 7 addNetSucceed", false, 2, (Object) null);
            b h12 = h();
            if (h12 != null) {
                h12.d(this.f67978e);
            }
        } else {
            g.b(g.f68105a, e() + " --> processWifiScanResult() --> Connect Step 7 SHOW_RETRY", false, 2, (Object) null);
            b h13 = h();
            if (h13 != null) {
                h13.b(2032);
            }
        }
    }

    private final int v(String str, String str2, String str3) {
        try {
            g gVar = g.f68105a;
            String e11 = e();
            g.b(gVar, e11 + " --> reConnect() --> ssid:" + str + ", pass:" + str2 + ", type:" + str3, false, 2, (Object) null);
            Thread.sleep(300);
            return o(str, str2, str3);
        } catch (InterruptedException e12) {
            g gVar2 = g.f68105a;
            String e13 = e();
            g.d(gVar2, e13 + " --> reConnect() --> reConnect InterruptedException: " + e12, false, 2, (Object) null);
            return -1;
        }
    }

    private final void w(int i11) {
        boolean z10;
        try {
            this.f67984k = i11;
            j("reEnableNetWork() --> set network id = " + i11);
            int i12 = this.f67985l;
            if (!(i12 == -1 || i12 == this.f67984k)) {
                WifiUtils.f68095a.m().disableNetwork(this.f67985l);
            }
            if (Build.VERSION.SDK_INT > 23) {
                z10 = WifiUtils.f68095a.m().enableNetwork(i11, true);
            } else if (p(i11) == null) {
                z10 = WifiUtils.f68095a.m().enableNetwork(i11, true);
            } else {
                z10 = false;
            }
            if (!z10) {
                WifiUtils.f68095a.m().reassociate();
            }
            x();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    private final void x() {
        synchronized (this.f67988o) {
            j("removeOldNetwork() --> removeOldNetwork mLastNetworkId = " + this.f67985l + " --> mCurrentNetworkId = " + this.f67984k);
            int i11 = this.f67985l;
            if (!(i11 == -1 || i11 == this.f67984k)) {
                j("removeOldNetwork() --> remove network id:" + i11);
                boolean z10 = false;
                for (int i12 = 0; i12 < 10 && !z10; i12++) {
                    try {
                        z10 = WifiUtils.f68095a.m().removeNetwork(this.f67985l);
                        j("removeOldNetwork() --> removeNetwork Result = " + z10);
                    } catch (Exception unused) {
                    }
                }
                WifiUtils.f68095a.m().saveConfiguration();
            }
            Unit unit = Unit.f74408a;
        }
    }

    public void c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            if (this.f67982i != null) {
                this.f67982i = null;
            }
            Object systemService = Utils.a().getApplicationContext().getSystemService("connectivity");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ((ConnectivityManager) systemService).bindProcessToNetwork((Network) null);
            g gVar = g.f68105a;
            String e11 = e();
            g.b(gVar, e11 + " --> releaseDefaultNetwork() --> end", false, 2, (Object) null);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null) {
            g gVar2 = g.f68105a;
            String e12 = e();
            g.d(gVar2, e12 + " --> releaseDefaultNetwork() --> it = " + r32, false, 2, (Object) null);
        }
    }

    public void d() {
        this.f67980g = 0;
        this.f67981h = false;
        g gVar = g.f68105a;
        String e11 = e();
        lv.a i11 = i();
        g.b(gVar, e11 + " --> connect() --> 系统级接入方开始添加网络 = " + i11, false, 2, (Object) null);
        n0 g11 = g();
        if (g11 != null) {
            t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new AddNetWorkConnectAdapter$doConnect$1(this, (Continuation<? super AddNetWorkConnectAdapter$doConnect$1>) null), 3, (Object) null);
        }
    }

    public final NetworkInfo.DetailedState r() {
        Object systemService = Utils.a().getApplicationContext().getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.getDetailedState();
        }
        return null;
    }
}
