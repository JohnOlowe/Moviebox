package com.transsion.mpush.core.trigger;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f56492a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Function0 f56493b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f56494c = LazyKt.b(new a(this));

    /* renamed from: d  reason: collision with root package name */
    private final a f56495d = new a(this);

    /* compiled from: source */
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f56496a;

        a(b bVar) {
            this.f56496a = bVar;
        }

        public void onAvailable(Network network) {
            Intrinsics.h(network, "network");
            super.onAvailable(network);
            this.f56496a.f56493b.invoke();
        }
    }

    public b(Context context, Function0 function0) {
        Intrinsics.h(context, "context");
        Intrinsics.h(function0, "onNetworkAvailable");
        this.f56492a = context;
        this.f56493b = function0;
    }

    /* access modifiers changed from: private */
    public static final ConnectivityManager c(b bVar) {
        Object systemService = bVar.f56492a.getSystemService("connectivity");
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager) systemService;
    }

    private final ConnectivityManager d() {
        return (ConnectivityManager) this.f56494c.getValue();
    }

    public final void e() {
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                d().registerDefaultNetworkCallback(this.f56495d);
                return;
            }
            d().registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), this.f56495d);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
