package com.transsion.lib_web.download_render.init;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;
import nh.l;
import om.e;

/* compiled from: source */
public final class d implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f55139a;

    public d(Context context) {
        Intrinsics.h(context, "context");
        this.f55139a = context;
    }

    public void invoke() {
        Object systemService = this.f55139a.getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        if (Build.VERSION.SDK_INT >= 24) {
            connectivityManager.registerDefaultNetworkCallback(l.f2474g.a());
        } else {
            connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), l.f2474g.a());
        }
        com.transsion.lib_web.download_render.utils.d.f55145a.d();
        e.f62878a.d();
    }
}
