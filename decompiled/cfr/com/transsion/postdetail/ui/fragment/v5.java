/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.VideoFragment;

public final class v5
implements Runnable {
    public final /* synthetic */ VideoFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ v5(VideoFragment videoFragment, int n8) {
        this.a = videoFragment;
        this.b = n8;
    }

    public final void run() {
        VideoFragment videoFragment = this.a;
        int n8 = this.b;
        VideoFragment.n0(videoFragment, n8);
    }
}

