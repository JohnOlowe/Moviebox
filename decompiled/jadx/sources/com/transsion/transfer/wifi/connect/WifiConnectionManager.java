package com.transsion.transfer.wifi.connect;

import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.f;
import com.transsion.transfer.wifi.util.g;
import java.net.InetAddress;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import kv.c;
import lv.a;

/* compiled from: source */
public final class WifiConnectionManager implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final WifiConnectionManager f67967a = new WifiConnectionManager();

    /* renamed from: b  reason: collision with root package name */
    private static AppCompatActivity f67968b;

    /* renamed from: c  reason: collision with root package name */
    private static n0 f67969c;

    /* renamed from: d  reason: collision with root package name */
    private static a f67970d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static b f67971e;

    /* renamed from: f  reason: collision with root package name */
    private static DirectConnectAdapter f67972f;

    /* renamed from: g  reason: collision with root package name */
    private static WifiNetworkSpecifierAdapter f67973g;

    /* renamed from: h  reason: collision with root package name */
    private static AddNetWorkConnectAdapter f67974h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static long f67975i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static volatile boolean f67976j;

    private WifiConnectionManager() {
    }

    private final void m() {
        g gVar = g.f68105a;
        String o11 = o();
        g.b(gVar, o11 + " --> connect() --> SDK_INT或targetSdkVersion版本 < (Q = 29) Android 10", false, 2, (Object) null);
        if (f67974h == null) {
            f67974h = new AddNetWorkConnectAdapter();
        }
        AddNetWorkConnectAdapter addNetWorkConnectAdapter = f67974h;
        if (addNetWorkConnectAdapter != null) {
            BaseWifiConnectAdapter.b(addNetWorkConnectAdapter, (AppCompatActivity) null, f67970d, f67969c, this, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final String o() {
        String simpleName = WifiConnectionManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final Object p(Continuation continuation) {
        return i.g(y0.b(), new WifiConnectionManager$getCorrectAddNetAddress$2((Continuation<? super WifiConnectionManager$getCorrectAddNetAddress$2>) null), continuation);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0036, code lost:
        if (com.transsion.transfer.wifi.util.WifiUtils.f68095a.q() != false) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q() {
        /*
            r6 = this;
            com.transsion.transfer.wifi.util.g r0 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r1 = r6.o()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> innerConnect() --> 建立 Wi-Fi 连接 --> start ...."
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r2 = 0
            r3 = 2
            r4 = 0
            com.transsion.transfer.wifi.util.g.b(r0, r1, r2, r3, r4)
            lv.a r1 = f67970d
            if (r1 == 0) goto L_0x0039
            java.lang.String r1 = r1.p()
            if (r1 == 0) goto L_0x0039
            java.lang.String r5 = "DIRECT-"
            boolean r1 = kotlin.text.StringsKt.W(r1, r5, r2, r3, r4)
            r5 = 1
            if (r1 != r5) goto L_0x0039
            com.transsion.transfer.wifi.util.WifiUtils r1 = com.transsion.transfer.wifi.util.WifiUtils.f68095a
            boolean r1 = r1.q()
            if (r1 == 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r5 = r2
        L_0x003a:
            lv.a r1 = f67970d
            if (r1 == 0) goto L_0x0043
            java.lang.String r1 = r1.p()
            goto L_0x0044
        L_0x0043:
            r1 = r4
        L_0x0044:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x006b
            com.transsion.transfer.wifi.util.WifiUtils r0 = com.transsion.transfer.wifi.util.WifiUtils.f68095a
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            java.lang.String r2 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r2)
            boolean r0 = r0.r(r1)
            if (r5 == 0) goto L_0x0061
            if (r0 != 0) goto L_0x0061
            r6.r()
            goto L_0x0088
        L_0x0061:
            if (r0 != 0) goto L_0x0067
            r6.w()
            goto L_0x0088
        L_0x0067:
            r6.m()
            goto L_0x0088
        L_0x006b:
            java.lang.String r1 = r6.o()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r1)
            java.lang.String r1 = " --> innerConnect() --> wifiInfoModel.wifiSsid is empty --> return"
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            com.transsion.transfer.wifi.util.g.d(r0, r1, r2, r3, r4)
            r0 = 2000(0x7d0, float:2.803E-42)
            r6.b(r0)
        L_0x0088:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.connect.WifiConnectionManager.q():void");
    }

    private final void r() {
        g gVar = g.f68105a;
        String o11 = o();
        g.b(gVar, o11 + " --> connect() --> 支持(Wi-Fi P2P) 且SDK_INT或targetSdkVersion版本 >= (Q = 29) -- Android 10", false, 2, (Object) null);
        Object systemService = Utils.a().getApplicationContext().getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).bindProcessToNetwork((Network) null);
        if (f67972f == null) {
            f67972f = new DirectConnectAdapter();
        }
        DirectConnectAdapter directConnectAdapter = f67972f;
        if (directConnectAdapter != null) {
            BaseWifiConnectAdapter.b(directConnectAdapter, (AppCompatActivity) null, f67970d, f67969c, this, 1, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void t() {
        f.f68102a.c();
        WifiUtils.f68095a.x();
        DirectConnectAdapter directConnectAdapter = f67972f;
        if (directConnectAdapter != null) {
            directConnectAdapter.k();
        }
        f67972f = null;
        AddNetWorkConnectAdapter addNetWorkConnectAdapter = f67974h;
        if (addNetWorkConnectAdapter != null) {
            addNetWorkConnectAdapter.k();
        }
        f67974h = null;
        WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = f67973g;
        if (wifiNetworkSpecifierAdapter != null) {
            wifiNetworkSpecifierAdapter.k();
        }
        f67973g = null;
    }

    private final void u(int i11) {
        g gVar = g.f68105a;
        String o11 = o();
        g.b(gVar, o11 + " --> resolveIP(netId: Int) --> 成功建立连接 --> 开始解析IP地址 -- netId = " + i11, false, 2, (Object) null);
        n0 n0Var = f67969c;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, y0.c(), (CoroutineStart) null, new WifiConnectionManager$resolveIP$2((Continuation<? super WifiConnectionManager$resolveIP$2>) null), 2, (Object) null);
        }
    }

    private final void v(InetAddress inetAddress) {
        String str;
        String str2;
        String str3;
        g gVar = g.f68105a;
        g.b(gVar, o() + " --> resolveIP(address: InetAddress?) --> 成功建立连接 --> 开始解析IP地址", false, 2, (Object) null);
        if (inetAddress != null) {
            str = inetAddress.getHostAddress();
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            long currentTimeMillis = System.currentTimeMillis() - f67975i;
            String o11 = o();
            if (inetAddress != null) {
                str2 = inetAddress.getHostAddress();
            } else {
                str2 = null;
            }
            g.b(gVar, o11 + " --> resolveIP(address: InetAddress?) --> 非系统级应用P2P连接成功耗时 = " + currentTimeMillis + " -- ip = " + str2, false, 2, (Object) null);
            if (inetAddress == null || (str3 = inetAddress.getHostAddress()) == null) {
                str3 = "";
            }
            e(str3);
            return;
        }
        n0 n0Var = f67969c;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, y0.c(), (CoroutineStart) null, new WifiConnectionManager$resolveIP$1((Continuation<? super WifiConnectionManager$resolveIP$1>) null), 2, (Object) null);
        }
    }

    private final void w() {
        if (Build.VERSION.SDK_INT >= 29) {
            g gVar = g.f68105a;
            String o11 = o();
            g.b(gVar, o11 + " --> connect() --> 不支持(Wi-Fi P2P) 且SDK_INT或targetSdkVersion版本 >= (Q = 29) -- Android 10", false, 2, (Object) null);
            if (f67973g == null) {
                f67973g = new WifiNetworkSpecifierAdapter();
            }
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = f67973g;
            if (wifiNetworkSpecifierAdapter != null) {
                wifiNetworkSpecifierAdapter.a(f67968b, f67970d, f67969c, this);
            }
        }
    }

    public void a(Network network) {
        b.a.b(this, network);
    }

    public void b(int i11) {
        g gVar = g.f68105a;
        String o11 = o();
        g.d(gVar, o11 + " --> onFail() --> code = " + i11, false, 2, (Object) null);
        if (i11 == 2001 || i11 == 2012) {
            c.f75614a.d();
        } else {
            c.f75614a.e(i11);
        }
        n0 n0Var = f67969c;
        if (n0Var != null) {
            t1 unused = k.d(n0Var, (CoroutineContext) null, (CoroutineStart) null, new WifiConnectionManager$onFail$1(i11, (Continuation<? super WifiConnectionManager$onFail$1>) null), 3, (Object) null);
        }
    }

    public void c(InetAddress inetAddress) {
        v(inetAddress);
    }

    public void d(int i11) {
        u(i11);
    }

    public void e(String str) {
        Intrinsics.h(str, "ip");
        b.a.c(this, str);
        c.f75614a.f(System.currentTimeMillis() - f67975i);
        f67976j = false;
        b bVar = f67971e;
        if (bVar != null) {
            bVar.e(str);
        }
    }

    public final void n(AppCompatActivity appCompatActivity, a aVar, n0 n0Var, b bVar) {
        if (f67976j) {
            ToastUtils.s(Utils.a().getResources().getString(R$string.transfer_wifi_connect_error_tip), new Object[0]);
            g gVar = g.f68105a;
            String o11 = o();
            g.b(gVar, o11 + " --> connectWifi() --> 已经有一个任务在连接了，请稍后", false, 2, (Object) null);
            return;
        }
        f67976j = true;
        f67975i = System.currentTimeMillis();
        f67969c = n0Var;
        f67970d = aVar;
        f67968b = appCompatActivity;
        f67971e = bVar;
        onStart();
        n0 n0Var2 = f67969c;
        if (n0Var2 != null) {
            t1 unused = k.d(n0Var2, (CoroutineContext) null, (CoroutineStart) null, new WifiConnectionManager$connect$1((Continuation<? super WifiConnectionManager$connect$1>) null), 3, (Object) null);
        }
    }

    public void onStart() {
        c.f75614a.g();
        b bVar = f67971e;
        if (bVar != null) {
            bVar.onStart();
        }
    }

    public final void s() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            g gVar = g.f68105a;
            WifiConnectionManager wifiConnectionManager = f67967a;
            String o11 = wifiConnectionManager.o();
            g.h(gVar, o11 + " --> release() --> 接收端开始释放资源", false, 2, (Object) null);
            f67971e = null;
            f67969c = null;
            f67976j = false;
            f67975i = 0;
            wifiConnectionManager.t();
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null) {
            g gVar2 = g.f68105a;
            String o12 = f67967a.o();
            g.d(gVar2, o12 + " --> release() --> it = " + r32, false, 2, (Object) null);
        }
    }
}
