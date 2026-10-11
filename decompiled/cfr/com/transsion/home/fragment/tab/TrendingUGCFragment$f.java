/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.n;
import nh.n$a;

public final class TrendingUGCFragment$f
implements n {
    final /* synthetic */ TrendingUGCFragment a;

    TrendingUGCFragment$f(TrendingUGCFragment trendingUGCFragment) {
        this.a = trendingUGCFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        block7: {
            Object object3;
            block6: {
                object3 = "network";
                Intrinsics.h(object, (String)object3);
                Intrinsics.h(object2, "networkCapabilities");
                TrendingUGCFragment.Q0(this.a);
                object = this.a;
                boolean bl = ((Fragment)object).isResumed();
                if (!bl) {
                    return;
                }
                object = TrendingUGCFragment.K0(this.a);
                object2 = null;
                if (object == null) {
                    Intrinsics.z("mainAdapter");
                    bl = false;
                    object = null;
                }
                if (bl = (object = ((BaseQuickAdapter)object).getData()).isEmpty()) break block6;
                object = TrendingUGCFragment.M0(this.a);
                if (object != null && (object = ((TrendingUGCViewModel)object).E()) != null) {
                    object2 = object = ((LiveData)object).f();
                    object2 = (TrendingRespData)object;
                }
                if (object2 != null) break block7;
            }
            object3 = lg.a.a;
            int n8 = 4;
            String string2 = "TrendingFragment";
            String string3 = "onConnected";
            a$a.f((a$a)object3, string2, string3, false, n8, null);
            object = this.a;
            object2 = null;
            TrendingUGCFragment.P0((TrendingUGCFragment)object, false);
        }
    }

    public void onDisconnected() {
        TrendingUGCFragment.O0(this.a);
    }
}

