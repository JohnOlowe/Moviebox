/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.ranking;

import android.net.Network;
import android.net.NetworkCapabilities;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.ranking.UGCRankAllFragment;
import gl.d0;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import nh.n;
import nh.n$a;

public final class UGCRankAllFragment$b
implements n {
    final /* synthetic */ UGCRankAllFragment a;

    UGCRankAllFragment$b(UGCRankAllFragment uGCRankAllFragment) {
        this.a = uGCRankAllFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        Object object2 = "network";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.a;
        boolean bl2 = ((Fragment)object).isResumed();
        if (!bl2) {
            return;
        }
        object = UGCRankAllFragment.h0(this.a);
        if (object != null && (bl2 = c.i((View)object)) == (bl = true)) {
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "UGCRankAllFragment";
            String string3 = "noNetWorkListener: network connected, hide error and reload";
            a$a.f((a$a)object2, string2, string3, false, n8, null);
            object = (d0)this.a.getMViewBinding();
            if (object != null && (object = ((d0)object).e) != null) {
                c.g((View)object);
            }
            if ((bl2 = UGCRankAllFragment.i0((UGCRankAllFragment)(object = this.a))) && (object = (d0)this.a.getMViewBinding()) != null && (object = ((d0)object).d) != null) {
                c.k((View)object);
            }
            object = this.a;
            ((UGCRankAllFragment)object).lazyLoadData();
        }
    }

    public void onDisconnected() {
    }
}

