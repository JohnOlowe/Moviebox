package com.transsion.subtitle_download.utils;

import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;
import nh.n;

/* compiled from: source */
public final class ObserveNetworkState implements n {

    /* renamed from: a  reason: collision with root package name */
    public static final ObserveNetworkState f2122a = new ObserveNetworkState();

    private ObserveNetworkState() {
    }

    /* access modifiers changed from: private */
    public final String b() {
        String simpleName = ObserveNetworkState.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void c(String str) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new ObserveNetworkState$retryDownload$1(str, (Continuation<? super ObserveNetworkState$retryDownload$1>) null), 3, (Object) null);
    }

    public final void d() {
        m.f34545a.l(this);
        c("冷启动");
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onDisconnected() {
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        b bVar = b.f67179a;
        String b11 = b();
        bVar.a(b11 + " --> onConnected() --> 网络重新链接的时候检查一下字幕下载 --> 延迟5秒，优化网络抖动 .....");
        c("网络重新连接");
    }
}
