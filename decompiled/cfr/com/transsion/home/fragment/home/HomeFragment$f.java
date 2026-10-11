/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.home.fragment.home.HomeFragment;
import com.transsion.home.fragment.home.HomeSearchViewManager;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class HomeFragment$f
implements n {
    final /* synthetic */ HomeFragment a;

    HomeFragment$f(HomeFragment homeFragment) {
        this.a = homeFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        HomeSearchViewManager homeSearchViewManager = HomeFragment.t0(this.a);
        if (homeSearchViewManager != null) {
            homeSearchViewManager.I(network, networkCapabilities);
        }
    }

    public void onDisconnected() {
    }
}

