/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.WifiConnectionManager$connect$1;
import com.transsion.transfer.wifi.connect.WifiConnectionManager$getCorrectAddNetAddress$2;
import com.transsion.transfer.wifi.connect.WifiConnectionManager$onFail$1;
import com.transsion.transfer.wifi.connect.WifiConnectionManager$resolveIP$1;
import com.transsion.transfer.wifi.connect.WifiConnectionManager$resolveIP$2;
import com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.connect.b$a;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import kv.c;
import lv.a;

public final class WifiConnectionManager
implements b {
    public static final WifiConnectionManager a;
    private static AppCompatActivity b;
    private static n0 c;
    private static a d;
    private static b e;
    private static DirectConnectAdapter f;
    private static WifiNetworkSpecifierAdapter g;
    private static AddNetWorkConnectAdapter h;
    private static long i;
    private static volatile boolean j;

    static {
        WifiConnectionManager wifiConnectionManager;
        a = wifiConnectionManager = new WifiConnectionManager();
    }

    private WifiConnectionManager() {
    }

    public static final /* synthetic */ String f(WifiConnectionManager wifiConnectionManager) {
        return wifiConnectionManager.o();
    }

    public static final /* synthetic */ Object g(WifiConnectionManager wifiConnectionManager, Continuation continuation) {
        return wifiConnectionManager.p(continuation);
    }

    public static final /* synthetic */ b h() {
        return e;
    }

    public static final /* synthetic */ long i() {
        return i;
    }

    public static final /* synthetic */ void j(WifiConnectionManager wifiConnectionManager) {
        wifiConnectionManager.q();
    }

    public static final /* synthetic */ void k(WifiConnectionManager wifiConnectionManager) {
        wifiConnectionManager.t();
    }

    public static final /* synthetic */ void l(boolean bl) {
        j = bl;
    }

    private final void m() {
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> connect() --> SDK_INT\u6216targetSdkVersion\u7248\u672c < (Q = 29) Android 10");
        object2 = stringBuilder.toString();
        int n8 = 2;
        a a9 = null;
        n0 n02 = null;
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        object = h;
        if (object == null) {
            h = object = new AddNetWorkConnectAdapter();
        }
        if ((object2 = h) != null) {
            a9 = d;
            n02 = c;
            int n9 = 1;
            n8 = 0;
            stringBuilder = null;
            BaseWifiConnectAdapter.b((BaseWifiConnectAdapter)object2, null, a9, n02, this, n9, null);
        }
    }

    private final String o() {
        String string2 = WifiConnectionManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final Object p(Continuation continuation) {
        i0 i02 = y0.b();
        WifiConnectionManager$getCorrectAddNetAddress$2 wifiConnectionManager$getCorrectAddNetAddress$2 = new WifiConnectionManager$getCorrectAddNetAddress$2(null);
        return kotlinx.coroutines.i.g(i02, wifiConnectionManager$getCorrectAddNetAddress$2, continuation);
    }

    private final void q() {
        boolean bl;
        CharSequence charSequence;
        boolean bl2;
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.o();
        CharSequence charSequence2 = new StringBuilder();
        charSequence2.append((String)object2);
        charSequence2.append(" --> innerConnect() --> \u5efa\u7acb Wi-Fi \u8fde\u63a5 --> start ....");
        object2 = charSequence2.toString();
        charSequence2 = null;
        int n8 = 2;
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        object2 = d;
        if (object2 == null || (object2 = ((a)object2).p()) == null || (bl2 = StringsKt.W((String)object2, (String)(charSequence = "DIRECT-"), false, n8, null)) != (bl = true) || !(bl2 = ((WifiUtils)(object2 = WifiUtils.a)).q())) {
            bl = false;
            charSequence = null;
        }
        object2 = d;
        if (object2 != null) {
            object2 = ((a)object2).p();
        } else {
            bl2 = false;
            object2 = null;
        }
        bl2 = TextUtils.isEmpty((CharSequence)object2);
        if (!bl2) {
            object = WifiUtils.a;
            object2 = Utils.a();
            charSequence2 = "getApp(...)";
            Intrinsics.g(object2, (String)charSequence2);
            boolean bl3 = ((WifiUtils)object).r((Context)object2);
            if (bl && !bl3) {
                this.r();
            } else if (!bl3) {
                this.w();
            } else {
                this.m();
            }
        } else {
            object2 = this.o();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object2);
            ((StringBuilder)charSequence).append(" --> innerConnect() --> wifiInfoModel.wifiSsid is empty --> return");
            object2 = ((StringBuilder)charSequence).toString();
            com.transsion.transfer.wifi.util.g.d((g)object, (String)object2, false, n8, null);
            int n9 = 2000;
            this.b(n9);
        }
    }

    private final void r() {
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> connect() --> \u652f\u6301(Wi-Fi P2P) \u4e14SDK_INT\u6216targetSdkVersion\u7248\u672c >= (Q = 29) -- Android 10");
        object2 = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        n0 n02 = null;
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        object = ((Context)Utils.a()).getApplicationContext().getSystemService("connectivity");
        object2 = "null cannot be cast to non-null type android.net.ConnectivityManager";
        Intrinsics.f(object, (String)object2);
        ((ConnectivityManager)object).bindProcessToNetwork(null);
        object = f;
        if (object == null) {
            f = object = new DirectConnectAdapter();
        }
        if ((object2 = f) != null) {
            a a9 = d;
            n02 = c;
            int n9 = 1;
            stringBuilder = null;
            BaseWifiConnectAdapter.b((BaseWifiConnectAdapter)object2, null, a9, n02, this, n9, null);
        }
    }

    private final void t() {
        com.transsion.transfer.wifi.util.f.a.c();
        WifiUtils.a.x();
        DirectConnectAdapter directConnectAdapter = f;
        if (directConnectAdapter != null) {
            directConnectAdapter.k();
        }
        directConnectAdapter = null;
        f = null;
        BaseWifiConnectAdapter baseWifiConnectAdapter = h;
        if (baseWifiConnectAdapter != null) {
            baseWifiConnectAdapter.k();
        }
        h = null;
        baseWifiConnectAdapter = g;
        if (baseWifiConnectAdapter != null) {
            baseWifiConnectAdapter.k();
        }
        g = null;
    }

    private final void u(int n8) {
        g g9 = com.transsion.transfer.wifi.util.g.a;
        String string2 = this.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> resolveIP(netId: Int) --> \u6210\u529f\u5efa\u7acb\u8fde\u63a5 --> \u5f00\u59cb\u89e3\u6790IP\u5730\u5740 -- netId = ");
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        string2 = null;
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.b(g9, string3, false, n9, null);
        n0 n02 = c;
        if (n02 != null) {
            a2 a22 = y0.c();
            WifiConnectionManager$resolveIP$2 wifiConnectionManager$resolveIP$2 = new WifiConnectionManager$resolveIP$2(null);
            int n10 = 2;
            kotlinx.coroutines.i.d(n02, a22, null, wifiConnectionManager$resolveIP$2, n10, null);
        }
    }

    private final void v(InetAddress object) {
        boolean bl;
        Object object2 = com.transsion.transfer.wifi.util.g.a;
        Object object3 = this.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> resolveIP(address: InetAddress?) --> \u6210\u529f\u5efa\u7acb\u8fde\u63a5 --> \u5f00\u59cb\u89e3\u6790IP\u5730\u5740");
        object3 = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        int n9 = 0;
        com.transsion.transfer.wifi.util.g.b((g)object2, (String)object3, false, n8, null);
        if (object != null) {
            object3 = ((InetAddress)object).getHostAddress();
        } else {
            bl = false;
            object3 = null;
        }
        bl = TextUtils.isEmpty((CharSequence)object3);
        if (!bl) {
            long l8 = System.currentTimeMillis();
            long l9 = i;
            l8 -= l9;
            object3 = this.o();
            String string2 = object != null ? ((InetAddress)object).getHostAddress() : null;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append((String)object3);
            stringBuilder2.append(" --> resolveIP(address: InetAddress?) --> \u975e\u7cfb\u7edf\u7ea7\u5e94\u7528P2P\u8fde\u63a5\u6210\u529f\u8017\u65f6 = ");
            stringBuilder2.append(l8);
            stringBuilder2.append(" -- ip = ");
            stringBuilder2.append(string2);
            object3 = stringBuilder2.toString();
            com.transsion.transfer.wifi.util.g.b((g)object2, (String)object3, false, n8, null);
            if (object == null || (object = ((InetAddress)object).getHostAddress()) == null) {
                object = "";
            }
            this.e((String)object);
        } else {
            object2 = c;
            if (object2 != null) {
                object3 = y0.c();
                WifiConnectionManager$resolveIP$1 wifiConnectionManager$resolveIP$1 = new WifiConnectionManager$resolveIP$1(null);
                n9 = 2;
                stringBuilder = null;
                kotlinx.coroutines.i.d((n0)object2, (CoroutineContext)object3, null, wifiConnectionManager$resolveIP$1, n9, null);
            }
        }
    }

    private final void w() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            Object object = com.transsion.transfer.wifi.util.g.a;
            Object object2 = this.o();
            Object object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> connect() --> \u4e0d\u652f\u6301(Wi-Fi P2P) \u4e14SDK_INT\u6216targetSdkVersion\u7248\u672c >= (Q = 29) -- Android 10");
            object2 = ((StringBuilder)object3).toString();
            int n10 = 2;
            AppCompatActivity appCompatActivity = null;
            com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n10, null);
            object = g;
            if (object == null) {
                g = object = new WifiNetworkSpecifierAdapter();
            }
            if ((object = g) != null) {
                object2 = d;
                object3 = c;
                appCompatActivity = b;
                ((BaseWifiConnectAdapter)object).a(appCompatActivity, (a)object2, (n0)object3, this);
            }
        }
    }

    public void a(Network network) {
        b$a.b(this, network);
    }

    public void b(int n8) {
        Object object = com.transsion.transfer.wifi.util.g.a;
        String string2 = this.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onFail() --> code = ");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        stringBuilder = null;
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.d((g)object, string2, false, n9, null);
        int n10 = 2001;
        if (n8 != n10 && n8 != (n10 = 2012)) {
            object = kv.c.a;
            ((c)object).e(n8);
        } else {
            object = kv.c.a;
            ((c)object).d();
        }
        n0 n02 = c;
        if (n02 != null) {
            WifiConnectionManager$onFail$1 wifiConnectionManager$onFail$1 = new WifiConnectionManager$onFail$1(n8, null);
            int n11 = 3;
            kotlinx.coroutines.i.d(n02, null, null, wifiConnectionManager$onFail$1, n11, null);
        }
    }

    public void c(InetAddress inetAddress) {
        this.v(inetAddress);
    }

    public void d(int n8) {
        this.u(n8);
    }

    public void e(String string2) {
        Intrinsics.h(string2, "ip");
        b$a.c(this, string2);
        long l8 = System.currentTimeMillis();
        long l9 = i;
        c c9 = kv.c.a;
        c9.f(l8 -= l9);
        j = false;
        b b9 = e;
        if (b9 != null) {
            b9.e(string2);
        }
    }

    public final void n(AppCompatActivity object, a a9, n0 object2, b object3) {
        long l8;
        boolean bl = j;
        if (bl) {
            object = ((Context)Utils.a()).getResources();
            int n8 = R$string.transfer_wifi_connect_error_tip;
            object = ((Resources)object).getString(n8);
            object2 = new Object[]{};
            ToastUtils.s((String)object, object2);
            object = com.transsion.transfer.wifi.util.g.a;
            object2 = this.o();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> connectWifi() --> \u5df2\u7ecf\u6709\u4e00\u4e2a\u4efb\u52a1\u5728\u8fde\u63a5\u4e86\uff0c\u8bf7\u7a0d\u540e");
            object2 = ((StringBuilder)object3).toString();
            com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, 2, null);
            return;
        }
        j = bl = true;
        i = l8 = System.currentTimeMillis();
        c = object2;
        d = a9;
        b = object;
        e = object3;
        this.onStart();
        n0 n02 = c;
        if (n02 != null) {
            WifiConnectionManager$connect$1 wifiConnectionManager$connect$1 = new WifiConnectionManager$connect$1(null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, wifiConnectionManager$connect$1, n9, null);
        }
    }

    public void onStart() {
        kv.c.a.g();
        b b9 = e;
        if (b9 != null) {
            b9.onStart();
        }
    }

    public final void s() {
        int n8 = 2;
        Object object = Result.Companion;
        object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = a;
        String string2 = super.o();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> release() --> \u63a5\u6536\u7aef\u5f00\u59cb\u91ca\u653e\u8d44\u6e90";
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.h((g)object, string2, false, n8, null);
        e = null;
        c = null;
        j = false;
        long l8 = 0L;
        i = l8;
        super.t();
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
            string2 = a.o();
            stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " --> release() --> it = ";
            stringBuilder.append(string2);
            stringBuilder.append(object);
            object = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.d((g)object2, (String)object, false, n8, null);
        }
    }
}

