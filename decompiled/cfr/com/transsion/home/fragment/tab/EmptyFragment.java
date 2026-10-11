/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.LayoutInflater;
import androidx.recyclerview.widget.RecyclerView;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import gl.m;
import kotlin.jvm.internal.Intrinsics;

public final class EmptyFragment
extends BaseHomeSubFragment {
    public RecyclerView f0() {
        return null;
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
    }

    public m r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = m.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

