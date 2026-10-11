package com.transsion.ad.strategy;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import nh.n;
import oi.a;

/* compiled from: source */
public final class AdObserveNetworkState implements n {

    /* renamed from: a  reason: collision with root package name */
    public static final AdObserveNetworkState f51564a = new AdObserveNetworkState();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static String f51565b = "";
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static AtomicBoolean f51566c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static AtomicBoolean f51567d = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static boolean f51568e;

    private AdObserveNetworkState() {
    }

    /* access modifiers changed from: private */
    public final String e() {
        String simpleName = AdObserveNetworkState.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void f(String str) {
        Intrinsics.h(str, "adConfigUrl");
        f51565b = str;
        if (!f51567d.compareAndSet(false, true)) {
            a aVar = a.f62864a;
            String e11 = e();
            a.c(aVar, e11 + " --> registerNetworkStatusChangedListener() --> 网络变化监听已注册，跳过", 0, false, 6, (Object) null);
            return;
        }
        a aVar2 = a.f62864a;
        String e12 = e();
        a.c(aVar2, e12 + " --> registerNetworkStatusChangedListener() --> 网络变化监听 success", 0, false, 6, (Object) null);
        m.f34545a.l(this);
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AdObserveNetworkState$onConnected$1((Continuation<? super AdObserveNetworkState$onConnected$1>) null), 3, (Object) null);
        AttributionConsumeManager.f51535c.n();
        if (!f51566c.compareAndSet(false, true)) {
            a aVar = a.f62864a;
            String e11 = e();
            a.g(aVar, (String) null, e11 + " --> onConnected() --> isLoading == true", 5, false, 9, (Object) null);
        } else if (f51568e) {
            a aVar2 = a.f62864a;
            String e12 = e();
            a.g(aVar2, (String) null, e12 + " --> onConnected() --> result == true --> 生命周期内已经请求成功", 5, false, 9, (Object) null);
        } else {
            t1 unused2 = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new AdObserveNetworkState$onConnected$2((Continuation<? super AdObserveNetworkState$onConnected$2>) null), 3, (Object) null);
        }
    }

    public void onDisconnected() {
    }
}
