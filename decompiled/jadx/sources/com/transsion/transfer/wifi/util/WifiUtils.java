package com.transsion.transfer.wifi.util;

import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class WifiUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final WifiUtils f68095a = new WifiUtils();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f68096b = LazyKt.b(new k());

    private WifiUtils() {
    }

    /* access modifiers changed from: private */
    public final String e() {
        String simpleName = WifiUtils.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final boolean o(String str) {
        return p(Utils.a(), str);
    }

    private final boolean p(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String replace = new Regex("\"").replace((CharSequence) str, "");
        if (context == null) {
            return false;
        }
        String string = context.getString(R$string.wifi_ap_prefix);
        Intrinsics.g(string, "getString(...)");
        if (!StringsKt.W(replace, string, false, 2, (Object) null)) {
            String string2 = context.getString(R$string.wifi_direct_prefix);
            Intrinsics.g(string2, "getString(...)");
            if (!StringsKt.W(replace, string2, false, 2, (Object) null)) {
                String string3 = context.getString(R$string.wifi_ap_prefix_old);
                Intrinsics.g(string3, "getString(...)");
                if (!StringsKt.W(replace, string3, false, 2, (Object) null)) {
                    String string4 = context.getString(R$string.wifi_local_ap_prefix);
                    Intrinsics.g(string4, "getString(...)");
                    if (StringsKt.W(replace, string4, false, 2, (Object) null)) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static final WifiManager u() {
        Object systemService = Utils.a().getApplicationContext().getSystemService("wifi");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        return (WifiManager) systemService;
    }

    public final String d(String str) {
        Intrinsics.h(str, "ssid");
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int length = str.length() - 1;
        if (length < 0) {
            return str;
        }
        if (str.charAt(0) == '\"' && str.charAt(length) == '\"') {
            return str;
        }
        return "\"" + str + "\"";
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: android.net.wifi.p2p.WifiP2pConfig} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v0 */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: type inference failed for: r2v7 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0022 A[Catch:{ Exception -> 0x0019 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.net.wifi.p2p.WifiP2pConfig f(lv.a r4, android.net.wifi.p2p.WifiP2pDevice r5) {
        /*
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L_0x0037
            com.transsion.transfer.wifi.util.j.a()     // Catch:{ Exception -> 0x0019 }
            android.net.wifi.p2p.WifiP2pConfig$Builder r5 = com.transsion.transfer.wifi.create.adapter.d.a()     // Catch:{ Exception -> 0x0019 }
            java.lang.String r0 = ""
            if (r4 == 0) goto L_0x001b
            java.lang.String r1 = r4.p()     // Catch:{ Exception -> 0x0019 }
            if (r1 != 0) goto L_0x001c
            goto L_0x001b
        L_0x0019:
            r4 = move-exception
            goto L_0x0033
        L_0x001b:
            r1 = r0
        L_0x001c:
            android.net.wifi.p2p.WifiP2pConfig$Builder r5 = r5.setNetworkName(r1)     // Catch:{ Exception -> 0x0019 }
            if (r4 == 0) goto L_0x002a
            java.lang.String r4 = r4.o()     // Catch:{ Exception -> 0x0019 }
            if (r4 != 0) goto L_0x0029
            goto L_0x002a
        L_0x0029:
            r0 = r4
        L_0x002a:
            android.net.wifi.p2p.WifiP2pConfig$Builder r4 = r5.setPassphrase(r0)     // Catch:{ Exception -> 0x0019 }
            android.net.wifi.p2p.WifiP2pConfig r2 = r4.build()     // Catch:{ Exception -> 0x0019 }
            goto L_0x0043
        L_0x0033:
            r4.printStackTrace()
            goto L_0x0043
        L_0x0037:
            android.net.wifi.p2p.WifiP2pConfig r4 = new android.net.wifi.p2p.WifiP2pConfig
            r4.<init>()
            if (r5 == 0) goto L_0x0040
            java.lang.String r2 = r5.deviceAddress
        L_0x0040:
            r4.deviceAddress = r2
            r2 = r4
        L_0x0043:
            if (r2 == 0) goto L_0x004c
            android.net.wifi.WpsInfo r4 = r2.wps
            if (r4 == 0) goto L_0x004c
            r5 = 0
            r4.setup = r5
        L_0x004c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.util.WifiUtils.f(lv.a, android.net.wifi.p2p.WifiP2pDevice):android.net.wifi.p2p.WifiP2pConfig");
    }

    public final String g(InetAddress inetAddress) {
        String hostAddress;
        if (inetAddress == null || inetAddress.isLoopbackAddress() || (hostAddress = inetAddress.getHostAddress()) == null || !StringsKt.W(hostAddress, "192.168", false, 2, (Object) null)) {
            return "";
        }
        return hostAddress;
    }

    public final Object h(Continuation continuation) {
        return i.g(y0.b(), new WifiUtils$getCorrectP2pAddress$2((Continuation<? super WifiUtils$getCorrectP2pAddress$2>) null), continuation);
    }

    public final NetworkInfo.DetailedState i() {
        Object systemService = Utils.a().getApplicationContext().getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            return activeNetworkInfo.getDetailedState();
        }
        return null;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:15|16) */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r4 = com.transsion.transfer.wifi.util.g.f68105a;
        r5 = e();
        com.transsion.transfer.wifi.util.g.d(r4, r5 + " --> getCurrentSSID() --> getCurrentSSID->Current SSID:" + r3, false, 2, (java.lang.Object) null);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0065 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String j() {
        /*
            r7 = this;
            monitor-enter(r7)
            r0 = 0
            r1 = 2
            r2 = 0
            android.net.wifi.WifiManager r3 = r7.m()     // Catch:{ Exception -> 0x0083 }
            android.net.wifi.WifiInfo r3 = r3.getConnectionInfo()     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = r3.getSSID()     // Catch:{ Exception -> 0x0083 }
            int r4 = r3.length()     // Catch:{ Exception -> 0x0083 }
            r5 = 3
            if (r4 < r5) goto L_0x0087
            android.net.wifi.WifiManager r4 = r7.m()     // Catch:{ Exception -> 0x0083 }
            android.net.wifi.WifiInfo r4 = r4.getConnectionInfo()     // Catch:{ Exception -> 0x0083 }
            android.net.wifi.SupplicantState r4 = r4.getSupplicantState()     // Catch:{ Exception -> 0x0083 }
            android.net.wifi.SupplicantState r5 = android.net.wifi.SupplicantState.DISCONNECTED     // Catch:{ Exception -> 0x0083 }
            if (r4 == r5) goto L_0x0087
            kotlin.jvm.internal.Intrinsics.e(r3)     // Catch:{ Exception -> 0x0083 }
            int r4 = r3.length()     // Catch:{ Exception -> 0x0083 }
            r5 = 1
            int r4 = r4 - r5
            java.lang.String r3 = r3.substring(r5, r4)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r4 = "unknown ssid"
            boolean r4 = kotlin.text.StringsKt.c0(r3, r4, r2, r1, r0)     // Catch:{ Exception -> 0x0083 }
            if (r4 == 0) goto L_0x0085
            android.app.Application r4 = com.blankj.utilcode.util.Utils.a()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r5)     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            kotlin.jvm.internal.Intrinsics.f(r4, r5)     // Catch:{ Exception -> 0x0065 }
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4     // Catch:{ Exception -> 0x0065 }
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()     // Catch:{ Exception -> 0x0065 }
            if (r4 == 0) goto L_0x0085
            java.lang.String r4 = r4.getExtraInfo()     // Catch:{ Exception -> 0x0065 }
            java.lang.String r5 = "getExtraInfo(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ Exception -> 0x0065 }
            r3 = r4
            goto L_0x0085
        L_0x0063:
            r0 = move-exception
            goto L_0x00ac
        L_0x0065:
            com.transsion.transfer.wifi.util.g r4 = com.transsion.transfer.wifi.util.g.f68105a     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = r7.e()     // Catch:{ Exception -> 0x0083 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0083 }
            r6.<init>()     // Catch:{ Exception -> 0x0083 }
            r6.append(r5)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = " --> getCurrentSSID() --> getCurrentSSID->Current SSID:"
            r6.append(r5)     // Catch:{ Exception -> 0x0083 }
            r6.append(r3)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = r6.toString()     // Catch:{ Exception -> 0x0083 }
            com.transsion.transfer.wifi.util.g.d(r4, r5, r2, r1, r0)     // Catch:{ Exception -> 0x0083 }
            goto L_0x0085
        L_0x0083:
            r3 = move-exception
            goto L_0x008b
        L_0x0085:
            monitor-exit(r7)
            return r3
        L_0x0087:
            java.lang.String r0 = ""
            monitor-exit(r7)
            return r0
        L_0x008b:
            com.transsion.transfer.wifi.util.g r4 = com.transsion.transfer.wifi.util.g.f68105a     // Catch:{ all -> 0x0063 }
            java.lang.String r5 = r7.e()     // Catch:{ all -> 0x0063 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0063 }
            r6.<init>()     // Catch:{ all -> 0x0063 }
            r6.append(r5)     // Catch:{ all -> 0x0063 }
            java.lang.String r5 = " --> getCurrentSSID() --> getCurrentSSID Exception = "
            r6.append(r5)     // Catch:{ all -> 0x0063 }
            r6.append(r3)     // Catch:{ all -> 0x0063 }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x0063 }
            com.transsion.transfer.wifi.util.g.d(r4, r3, r2, r1, r0)     // Catch:{ all -> 0x0063 }
            java.lang.String r0 = ""
            monitor-exit(r7)
            return r0
        L_0x00ac:
            monitor-exit(r7)     // Catch:{ all -> 0x0063 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.util.WifiUtils.j():java.lang.String");
    }

    public final long k() {
        try {
            DhcpInfo dhcpInfo = m().getDhcpInfo();
            Intrinsics.g(dhcpInfo, "getDhcpInfo(...)");
            long j11 = (long) dhcpInfo.gateway;
            if (j11 != 0) {
                return j11;
            }
            return 0;
        } catch (Exception e11) {
            g gVar = g.f68105a;
            String e12 = e();
            g.d(gVar, e12 + " --> getGateway() --> 获取ip异常 it = :" + e11, false, 2, (Object) null);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String l() {
        /*
            r10 = this;
            java.lang.String r0 = ""
            r1 = 0
            r2 = 2
            r3 = 0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0049 }
            java.util.Enumeration r4 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch:{ all -> 0x0049 }
        L_0x000b:
            if (r4 == 0) goto L_0x004b
            boolean r5 = r4.hasMoreElements()     // Catch:{ all -> 0x0049 }
            r6 = 1
            if (r5 != r6) goto L_0x004b
            java.lang.Object r5 = r4.nextElement()     // Catch:{ all -> 0x0049 }
            java.net.NetworkInterface r5 = (java.net.NetworkInterface) r5     // Catch:{ all -> 0x0049 }
            java.util.Enumeration r5 = r5.getInetAddresses()     // Catch:{ all -> 0x0049 }
        L_0x001e:
            if (r5 == 0) goto L_0x000b
            boolean r7 = r5.hasMoreElements()     // Catch:{ all -> 0x0049 }
            if (r7 != r6) goto L_0x000b
            java.lang.Object r7 = r5.nextElement()     // Catch:{ all -> 0x0049 }
            java.net.InetAddress r7 = (java.net.InetAddress) r7     // Catch:{ all -> 0x0049 }
            boolean r8 = r7.isLoopbackAddress()     // Catch:{ all -> 0x0049 }
            if (r8 != 0) goto L_0x001e
            java.lang.String r8 = r7.getHostAddress()     // Catch:{ all -> 0x0049 }
            if (r8 == 0) goto L_0x001e
            java.lang.String r9 = "192.168"
            boolean r8 = kotlin.text.StringsKt.W(r8, r9, r3, r2, r1)     // Catch:{ all -> 0x0049 }
            if (r8 != r6) goto L_0x001e
            java.lang.String r1 = r7.getHostAddress()     // Catch:{ all -> 0x0049 }
            if (r1 != 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r0 = r1
        L_0x0048:
            return r0
        L_0x0049:
            r4 = move-exception
            goto L_0x0050
        L_0x004b:
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0049 }
            goto L_0x005a
        L_0x0050:
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.a(r4)
            java.lang.Object r4 = kotlin.Result.m1constructorimpl(r4)
        L_0x005a:
            java.lang.Throwable r5 = kotlin.Result.m4exceptionOrNullimpl(r4)
            if (r5 != 0) goto L_0x0062
            r0 = r4
            goto L_0x0078
        L_0x0062:
            com.transsion.transfer.wifi.util.g r4 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "WifiUtils --> getLocalIP() --> 获取IP异常 -- it = "
            r6.append(r7)
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.transsion.transfer.wifi.util.g.d(r4, r5, r3, r2, r1)
        L_0x0078:
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.util.WifiUtils.l():java.lang.String");
    }

    public final WifiManager m() {
        return (WifiManager) f68096b.getValue();
    }

    public final boolean n() {
        return m().is5GHzBandSupported();
    }

    public final boolean q() {
        return m().isP2pSupported();
    }

    public final boolean r(Context context) {
        Intrinsics.h(context, "context");
        if (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        return false;
    }

    public final boolean s() {
        if (Build.VERSION.SDK_INT < 29) {
            return true;
        }
        return false;
    }

    public final String t(long j11) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append((int) (j11 & 255));
        stringBuffer.append('.');
        stringBuffer.append((int) ((j11 >> 8) & 255));
        stringBuffer.append('.');
        stringBuffer.append((int) ((j11 >> 16) & 255));
        stringBuffer.append('.');
        stringBuffer.append((int) ((j11 >> 24) & 255));
        String stringBuffer2 = stringBuffer.toString();
        Intrinsics.g(stringBuffer2, "toString(...)");
        return stringBuffer2;
    }

    public final void v(AppCompatActivity appCompatActivity) {
        Object obj;
        String str;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            if (appCompatActivity != null) {
                str = appCompatActivity.getPackageName();
            } else {
                str = null;
            }
            intent.setData(Uri.parse("package:" + str));
            if (appCompatActivity != null) {
                appCompatActivity.startActivity(intent);
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            obj = Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r62 = Result.m4exceptionOrNullimpl(obj);
        if (r62 != null) {
            g.d(g.f68105a, f68095a.e() + " --> openManageWriteSetting() --> it = " + r62, false, 2, (Object) null);
        }
    }

    public final void w(AppCompatActivity appCompatActivity) {
        Intent intent = new Intent("android.settings.WIFI_SETTINGS");
        if (appCompatActivity != null) {
            appCompatActivity.startActivity(intent);
        }
    }

    public final void x() {
        Object obj;
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            Result.Companion companion = Result.Companion;
            Object systemService = Utils.a().getApplicationContext().getApplicationContext().getSystemService("connectivity");
            if (systemService instanceof ConnectivityManager) {
                connectivityManager = (ConnectivityManager) systemService;
            } else {
                connectivityManager = null;
            }
            if (!(connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable())) {
                WifiUtils wifiUtils = f68095a;
                WifiInfo connectionInfo = wifiUtils.m().getConnectionInfo();
                Intrinsics.g(connectionInfo, "getConnectionInfo(...)");
                String ssid = connectionInfo.getSSID();
                Intrinsics.g(ssid, "getSSID(...)");
                if (wifiUtils.o(ssid)) {
                    wifiUtils.m().removeNetwork(connectionInfo.getNetworkId());
                    g.b(g.f68105a, wifiUtils.e() + " --> removeMbNet() --> success", false, 2, (Object) null);
                }
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null) {
            g.b(g.f68105a, f68095a.e() + " --> removeMbNet() --> 异常 it = " + r32, false, 2, (Object) null);
        }
    }
}
