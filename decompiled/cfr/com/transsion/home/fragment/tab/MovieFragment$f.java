/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.MovieItem;
import com.transsion.home.fragment.tab.MovieFragment;
import java.util.Map;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class MovieFragment$f
implements n {
    final /* synthetic */ MovieFragment a;

    MovieFragment$f(MovieFragment movieFragment) {
        this.a = movieFragment;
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
        object = MovieFragment.H0(this.a);
        boolean bl3 = true;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null && (bl = object.isEmpty()) == bl3) {
            object = MovieFragment.M0(this.a);
            if (object != null) {
                c.g((View)object);
            }
            object = this.a;
            MovieFragment.Q0((MovieFragment)object);
            return;
        }
        object = MovieFragment.H0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            int n8 = object.size();
        } else {
            boolean bl4 = false;
            object = null;
        }
        if (var4_8 <= 0) {
            object = this.a;
            object2 = MovieFragment.I0((MovieFragment)object);
            Map map2 = MovieFragment.L0(this.a);
            MovieFragment.F0((MovieFragment)object, (String)object2, map2, bl3);
            return;
        }
        object2 = MovieFragment.H0(this.a);
        Map map3 = null;
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            void var4_9 = var4_8 - bl3;
            object = (MovieItem)object2.get((int)var4_9);
        } else {
            boolean bl5 = false;
            object = null;
        }
        object2 = MovieFragment.I0(this.a);
        String string2 = object != null ? ((MovieItem)object).getChannelId() : null;
        boolean bl6 = Intrinsics.c(object2, string2);
        if (bl6) {
            boolean bl7;
            object2 = MovieFragment.L0(this.a);
            if (object != null) {
                map3 = ((MovieItem)object).getSelectItems();
            }
            if (bl7 = Intrinsics.c(object2, map3)) {
                object = MovieFragment.H0(this.a);
                if (object == null) return;
                if ((object = ((BaseQuickAdapter)object).h0()) == null) return;
                ((f)object).w();
                return;
            }
        }
        object = this.a;
        object2 = MovieFragment.I0((MovieFragment)object);
        map3 = MovieFragment.L0(this.a);
        MovieFragment.F0((MovieFragment)object, (String)object2, map3, bl3);
    }

    public void onDisconnected() {
    }
}

