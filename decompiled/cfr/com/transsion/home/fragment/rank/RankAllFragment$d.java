/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.rank.RankAllFragment;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;

public final class RankAllFragment$d
implements n {
    final /* synthetic */ RankAllFragment a;

    RankAllFragment$d(RankAllFragment rankAllFragment) {
        this.a = rankAllFragment;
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
        object = RankAllFragment.q0(this.a);
        if (object != null && (bl2 = c.i((View)object)) == (bl = true)) {
            object = RankAllFragment.q0(this.a);
            if (object != null) {
                c.g((View)object);
            }
            object = this.a;
            ((RankAllFragment)object).lazyLoadData();
        }
    }

    public void onDisconnected() {
    }
}

