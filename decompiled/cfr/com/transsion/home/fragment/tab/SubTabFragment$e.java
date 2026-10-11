/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.fragment.tab.SubTabFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class SubTabFragment$e
implements n {
    final /* synthetic */ SubTabFragment a;

    SubTabFragment$e(SubTabFragment subTabFragment) {
        this.a = subTabFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.a;
        boolean bl2 = ((Fragment)object).isResumed();
        if (!bl2) {
            return;
        }
        object = SubTabFragment.R0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl2 = object.isEmpty()) == (bl = true)) {
            object = this.a;
            SubTabFragment.S0((SubTabFragment)object);
        }
    }

    public void onDisconnected() {
    }
}

