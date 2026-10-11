/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;

public final class l5
implements Runnable {
    public final /* synthetic */ ShortTvVideoFragment a;
    public final /* synthetic */ Integer b;

    public /* synthetic */ l5(ShortTvVideoFragment shortTvVideoFragment, Integer n8) {
        this.a = shortTvVideoFragment;
        this.b = n8;
    }

    public final void run() {
        ShortTvVideoFragment shortTvVideoFragment = this.a;
        Integer n8 = this.b;
        ShortTvVideoFragment.d0(shortTvVideoFragment, n8);
    }
}

