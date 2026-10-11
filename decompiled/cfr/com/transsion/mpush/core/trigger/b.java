/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import com.transsion.mpush.core.trigger.a;
import com.transsion.mpush.core.trigger.b$a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    private final Context a;
    private final Function0 b;
    private final Lazy c;
    private final b$a d;

    public b(Context object, Function0 function0) {
        Intrinsics.h(object, "context");
        Intrinsics.h(function0, "onNetworkAvailable");
        this.a = object;
        this.b = function0;
        object = new a(this);
        this.c = object = LazyKt.b((Function0)object);
        this.d = object = new b$a(this);
    }

    public static /* synthetic */ ConnectivityManager a(b b9) {
        return com.transsion.mpush.core.trigger.b.c(b9);
    }

    public static final /* synthetic */ Function0 b(b b9) {
        return b9.b;
    }

    private static final ConnectivityManager c(b object) {
        object = ((b)object).a.getSystemService("connectivity");
        Intrinsics.f(object, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager)object;
    }

    private final ConnectivityManager d() {
        return (ConnectivityManager)this.c.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e() {
        Exception exception2;
        block3: {
            int n8;
            try {
                int n9 = Build.VERSION.SDK_INT;
                n8 = 24;
                if (n9 >= n8) {
                    ConnectivityManager connectivityManager = this.d();
                    b$a b$a = this.d;
                    f2.b.a(connectivityManager, b$a);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            Object object = new NetworkRequest.Builder();
            n8 = 12;
            object = ((NetworkRequest.Builder)object).addCapability(n8);
            object = ((NetworkRequest.Builder)object).build();
            ConnectivityManager connectivityManager = this.d();
            b$a b$a = this.d;
            connectivityManager.registerNetworkCallback((NetworkRequest)object, b$a);
            return;
        }
        exception2.printStackTrace();
    }
}

