/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.init;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import com.transsion.lib_web.download_render.init.c;
import f2.b;
import kotlin.jvm.internal.Intrinsics;
import nh.l;
import om.e;

public final class d
implements c {
    private final Context a;

    public d(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
    }

    public void invoke() {
        Object object = this.a.getSystemService("connectivity");
        Object object2 = "null cannot be cast to non-null type android.net.ConnectivityManager";
        Intrinsics.f(object, (String)object2);
        object = (ConnectivityManager)object;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            object2 = l.g.a();
            b.a((ConnectivityManager)object, (ConnectivityManager.NetworkCallback)object2);
        } else {
            object2 = new NetworkRequest.Builder();
            n9 = 12;
            object2 = ((NetworkRequest.Builder)object2).addCapability(n9).build();
            l l8 = l.g.a();
            ((ConnectivityManager)object).registerNetworkCallback((NetworkRequest)object2, l8);
        }
        com.transsion.lib_web.download_render.utils.d.a.d();
        e.a.d();
    }
}

