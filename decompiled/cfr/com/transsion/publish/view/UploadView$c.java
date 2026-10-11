/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.net.Network;
import android.net.NetworkCapabilities;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.n;
import nh.n$a;

public final class UploadView$c
implements n {
    UploadView$c() {
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        a$a.f(a.a, "TNPublish", "uploadview retry", false, 4, null);
    }

    public void onDisconnected() {
    }
}

