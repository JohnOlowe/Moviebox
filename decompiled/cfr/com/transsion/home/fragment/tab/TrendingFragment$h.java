/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.n;
import nh.n$a;

public final class TrendingFragment$h
implements n {
    final /* synthetic */ TrendingFragment a;

    TrendingFragment$h(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        Object object2 = "network";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        TrendingFragment.b1(this.a);
        object = this.a;
        boolean bl = ((Fragment)object).isResumed();
        if (!bl) {
            return;
        }
        object = TrendingFragment.V0(this.a);
        if (object == null) {
            Intrinsics.z("mAdapter");
            bl = false;
            object = null;
        }
        if ((bl = (object = ((BaseQuickAdapter)object).getData()).isEmpty()) || (object = PreloadTrendingData.n.a().K().f()) == null) {
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "TrendingFragment";
            String string3 = "onConnected";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = this.a;
            networkCapabilities = null;
            TrendingFragment.a1((TrendingFragment)object, false);
        }
    }

    public void onDisconnected() {
        TrendingFragment.Z0(this.a);
    }
}

