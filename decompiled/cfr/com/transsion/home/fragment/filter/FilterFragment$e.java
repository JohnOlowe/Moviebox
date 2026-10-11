/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.fragment.filter.FilterFragment;
import java.util.HashMap;
import java.util.Map;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class FilterFragment$e
implements n {
    final /* synthetic */ FilterFragment a;

    FilterFragment$e(FilterFragment filterFragment) {
        this.a = filterFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        void var4_8;
        boolean bl;
        Object object2 = "network";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.a;
        boolean bl2 = ((Fragment)object).isResumed();
        if (!bl2) {
            return;
        }
        object = FilterFragment.H0(this.a);
        boolean bl3 = true;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl3) {
            object = FilterFragment.L0(this.a);
            if (object != null) {
                c.g((View)object);
            }
            object = this.a;
            FilterFragment.M0((FilterFragment)object);
            return;
        }
        object = FilterFragment.H0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n8 = object.size();
        } else {
            boolean bl4 = false;
            object = null;
        }
        if (var4_8 <= 0) {
            object = this.a;
            object2 = FilterFragment.I0((FilterFragment)object);
            HashMap hashMap = FilterFragment.K0(this.a);
            FilterFragment.F0((FilterFragment)object, (String)object2, hashMap, bl3);
            return;
        }
        object2 = FilterFragment.H0(this.a);
        Map map2 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            void var4_9 = var4_8 - bl3;
            object = (MovieItem)object2.get((int)var4_9);
        } else {
            boolean bl5 = false;
            object = null;
        }
        object2 = FilterFragment.I0(this.a);
        String string2 = object != null ? ((MovieItem)object).getChannelId() : null;
        boolean bl6 = Intrinsics.c(object2, string2);
        if (bl6) {
            boolean bl7;
            object2 = FilterFragment.K0(this.a);
            if (object != null) {
                map2 = ((MovieItem)object).getSelectItems();
            }
            if (bl7 = Intrinsics.c(object2, map2)) {
                object = FilterFragment.H0(this.a);
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                ((f)object).w();
                return;
            }
        }
        object = this.a;
        object2 = FilterFragment.I0((FilterFragment)object);
        map2 = FilterFragment.K0(this.a);
        FilterFragment.F0((FilterFragment)object, (String)object2, (HashMap)map2, bl3);
    }

    public void onDisconnected() {
    }
}

