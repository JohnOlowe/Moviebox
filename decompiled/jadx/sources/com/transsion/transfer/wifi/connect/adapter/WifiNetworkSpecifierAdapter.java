package com.transsion.transfer.wifi.connect.adapter;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.wifi.WifiNetworkSpecifier;
import android.text.TextUtils;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.bridge.w;
import com.cloud.tmc.integration.bridge.y;
import com.transsion.transfer.wifi.util.g;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class WifiNetworkSpecifierAdapter extends BaseWifiConnectAdapter {

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f68008e = LazyKt.b(new e());

    /* renamed from: f  reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f68009f = new a(this);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f68010g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final b f68011h = new b(this);

    /* compiled from: source */
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiNetworkSpecifierAdapter f68012a;

        a(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
            this.f68012a = wifiNetworkSpecifierAdapter;
        }

        public void onAvailable(Network network) {
            Object obj;
            Unit unit;
            Intrinsics.h(network, "network");
            super.onAvailable(network);
            g.b(g.f68105a, this.f68012a.e() + " --> connect() --> onAvailable() --> WifiNetworkSpecifier connect success", false, 2, (Object) null);
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.f68012a;
            try {
                Result.Companion companion = Result.Companion;
                wifiNetworkSpecifierAdapter.q().bindProcessToNetwork(network);
                com.transsion.transfer.wifi.connect.b h11 = wifiNetworkSpecifierAdapter.h();
                if (h11 != null) {
                    h11.c((InetAddress) null);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                obj = Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter2 = this.f68012a;
            Throwable r82 = Result.m4exceptionOrNullimpl(obj);
            if (r82 != null) {
                g.d(g.f68105a, wifiNetworkSpecifierAdapter2.e() + " --> connect() --> onAvailable() --> it = " + r82, false, 2, (Object) null);
                com.transsion.transfer.wifi.connect.b h12 = wifiNetworkSpecifierAdapter2.h();
                if (h12 != null) {
                    h12.b(Sdk$SDKMetric.SDKMetricType.AD_WILL_CLOSE_VALUE);
                }
            }
        }

        public void onLost(Network network) {
            Object obj;
            Intrinsics.h(network, "network");
            super.onLost(network);
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter = this.f68012a;
            try {
                Result.Companion companion = Result.Companion;
                wifiNetworkSpecifierAdapter.q().bindProcessToNetwork((Network) null);
                g gVar = g.f68105a;
                String e11 = wifiNetworkSpecifierAdapter.e();
                g.b(gVar, e11 + " --> connect() --> onLost() --> bindProcessToNetwork(null) --> success", false, 2, (Object) null);
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter2 = this.f68012a;
            Throwable r02 = Result.m4exceptionOrNullimpl(obj);
            if (r02 != null) {
                g gVar2 = g.f68105a;
                String e12 = wifiNetworkSpecifierAdapter2.e();
                g.b(gVar2, e12 + " --> connect() --> onLost() --> bindProcessToNetwork() --> 发生异常 --> it = " + r02, false, 2, (Object) null);
            }
            com.transsion.transfer.wifi.connect.b h11 = this.f68012a.h();
            if (h11 != null) {
                h11.a(network);
            }
        }

        public void onUnavailable() {
            super.onUnavailable();
            g gVar = g.f68105a;
            String e11 = this.f68012a.e();
            g.b(gVar, e11 + " --> connect() --> onUnavailable() --> 如果在指定的超时时间内没有找到网络，则调用,用户主动取消也调用这个。", false, 2, (Object) null);
            com.transsion.transfer.wifi.connect.b h11 = this.f68012a.h();
            if (h11 != null) {
                h11.b(Sdk$SDKMetric.SDKMetricType.APP_TERM_DURING_AD_BEFORE_IMPRESSION_VALUE);
            }
        }
    }

    /* compiled from: source */
    public static final class b implements f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiNetworkSpecifierAdapter f68013a;

        b(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
            this.f68013a = wifiNetworkSpecifierAdapter;
        }

        public /* synthetic */ void onCreate(u uVar) {
            e.a(this, uVar);
        }

        public /* synthetic */ void onDestroy(u uVar) {
            e.b(this, uVar);
        }

        public /* synthetic */ void onPause(u uVar) {
            e.c(this, uVar);
        }

        public void onResume(u uVar) {
            com.transsion.transfer.wifi.connect.b h11;
            Intrinsics.h(uVar, "owner");
            e.d(this, uVar);
            if (this.f68013a.f68010g && (h11 = this.f68013a.h()) != null) {
                h11.b(2012);
            }
        }

        public /* synthetic */ void onStart(u uVar) {
            e.e(this, uVar);
        }

        public void onStop(u uVar) {
            Intrinsics.h(uVar, "owner");
            e.f(this, uVar);
            this.f68013a.f68010g = true;
            g gVar = g.f68105a;
            String e11 = this.f68013a.e();
            boolean o11 = this.f68013a.f68010g;
            g.h(gVar, e11 + " --> observer --> onStop() -- isStop = " + o11, false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final ConnectivityManager q() {
        return (ConnectivityManager) this.f68008e.getValue();
    }

    /* access modifiers changed from: private */
    public static final ConnectivityManager r() {
        Object systemService = Utils.a().getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    public void c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            n0 g11 = g();
            if (g11 != null) {
                t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new WifiNetworkSpecifierAdapter$doClose$1$1(this, (Continuation<? super WifiNetworkSpecifierAdapter$doClose$1$1>) null), 3, (Object) null);
            }
            q().unregisterNetworkCallback(this.f68009f);
            q().bindProcessToNetwork((Network) null);
            g gVar = g.f68105a;
            String e11 = e();
            g.h(gVar, e11 + " --> close() --> end", false, 2, (Object) null);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r32 = Result.m4exceptionOrNullimpl(obj);
        if (r32 != null) {
            g gVar2 = g.f68105a;
            String e12 = e();
            g.d(gVar2, e12 + " --> close() --> 发生异常 --> it = " + r32, false, 2, (Object) null);
        }
    }

    public void d() {
        String str;
        String o11;
        g gVar = g.f68105a;
        String e11 = e();
        String str2 = null;
        g.b(gVar, e11 + " --> connect() --> start connect with WifiNetworkSpecifier --> start ....", false, 2, (Object) null);
        n0 g11 = g();
        if (g11 != null) {
            t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new WifiNetworkSpecifierAdapter$doConnect$1(this, (Continuation<? super WifiNetworkSpecifierAdapter$doConnect$1>) null), 3, (Object) null);
        }
        WifiNetworkSpecifier.Builder a11 = y.a();
        lv.a i11 = i();
        String str3 = "";
        if (i11 == null || (str = i11.p()) == null) {
            str = str3;
        }
        WifiNetworkSpecifier.Builder a12 = a11.setSsid(str);
        Intrinsics.g(a12, "setSsid(...)");
        lv.a i12 = i();
        if (i12 != null) {
            str2 = i12.o();
        }
        if (!TextUtils.isEmpty(str2)) {
            lv.a i13 = i();
            if (!(i13 == null || (o11 = i13.o()) == null)) {
                str3 = o11;
            }
            WifiNetworkSpecifier.Builder unused2 = a12.setWpa2Passphrase(str3);
        }
        q().requestNetwork(new NetworkRequest.Builder().addTransportType(1).removeCapability(12).setNetworkSpecifier(w.a(a12.build())).build(), this.f68009f);
    }
}
