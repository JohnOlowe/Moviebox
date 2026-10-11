/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.transsion.moviedetailapi.bean.ShortTVRespData;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import kotlin.jvm.internal.Intrinsics;
import nh.n;
import nh.n$a;
import r6.f;

public final class ShortTvVideoFragment$c
implements n {
    final /* synthetic */ ShortTvVideoFragment a;

    ShortTvVideoFragment$c(ShortTvVideoFragment shortTvVideoFragment) {
        this.a = shortTvVideoFragment;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities object2) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(object2, "networkCapabilities");
        object = (ShortTVRespData)ShortTvVideoFragment.p0(this.a).l().f();
        if (object == null) {
            object = this.a;
            ShortTvVideoFragment.q0((ShortTvVideoFragment)object);
        } else {
            object = ShortTvVideoFragment.o0(this.a);
            object = object != null && (object = ((BaseQuickAdapter)object).h0()) != null ? ((f)object).i() : null;
            if (object == (object2 = LoadMoreStatus.Fail)) {
                object = this.a;
                ShortTvVideoFragment.r0((ShortTvVideoFragment)object);
            }
        }
    }

    public void onDisconnected() {
    }
}

