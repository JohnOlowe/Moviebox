/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;

public final class i5
implements Runnable {
    public final /* synthetic */ ShortTvVideoFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ i5(ShortTvVideoFragment shortTvVideoFragment, int n8) {
        this.a = shortTvVideoFragment;
        this.b = n8;
    }

    public final void run() {
        ShortTvVideoFragment shortTvVideoFragment = this.a;
        int n8 = this.b;
        ShortTvVideoFragment.l0(shortTvVideoFragment, n8);
    }
}

