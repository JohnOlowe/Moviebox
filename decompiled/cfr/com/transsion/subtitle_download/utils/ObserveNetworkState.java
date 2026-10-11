/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle_download.utils;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.subtitle_download.utils.ObserveNetworkState$retryDownload$1;
import com.transsion.subtitle_download.utils.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import nh.m;
import nh.n;
import nh.n$a;

public final class ObserveNetworkState
implements n {
    public static final ObserveNetworkState a;

    static {
        ObserveNetworkState observeNetworkState;
        a = observeNetworkState = new ObserveNetworkState();
    }

    private ObserveNetworkState() {
    }

    public static final /* synthetic */ String a(ObserveNetworkState observeNetworkState) {
        return observeNetworkState.b();
    }

    private final String b() {
        String string2 = ObserveNetworkState.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void c(String string2) {
        n0 n02 = o0.a(y0.b());
        ObserveNetworkState$retryDownload$1 observeNetworkState$retryDownload$1 = new ObserveNetworkState$retryDownload$1(string2, null);
        i.d(n02, null, null, observeNetworkState$retryDownload$1, 3, null);
    }

    public final void d() {
        m.a.l(this);
        this.c("\u51b7\u542f\u52a8");
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        Intrinsics.h(object, "network");
        Intrinsics.h(object2, "networkCapabilities");
        object = b.a;
        object2 = this.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onConnected() --> \u7f51\u7edc\u91cd\u65b0\u94fe\u63a5\u7684\u65f6\u5019\u68c0\u67e5\u4e00\u4e0b\u5b57\u5e55\u4e0b\u8f7d --> \u5ef6\u8fdf5\u79d2\uff0c\u4f18\u5316\u7f51\u7edc\u6296\u52a8 .....");
        object2 = stringBuilder.toString();
        ((b)object).a((String)object2);
        this.c("\u7f51\u7edc\u91cd\u65b0\u8fde\u63a5");
    }

    public void onDisconnected() {
    }
}

