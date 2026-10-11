/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.trigger;

import android.net.ConnectivityManager;
import android.net.Network;
import com.transsion.mpush.core.trigger.b;
import kotlin.jvm.internal.Intrinsics;

public final class b$a
extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ b a;

    b$a(b b9) {
        this.a = b9;
    }

    public void onAvailable(Network network) {
        Intrinsics.h(network, "network");
        super.onAvailable(network);
        b.b(this.a).invoke();
    }
}

