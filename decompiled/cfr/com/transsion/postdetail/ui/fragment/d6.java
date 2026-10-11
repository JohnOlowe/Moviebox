/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import com.transsion.postdetail.ui.fragment.VideoFragment;

public final class d6
implements Runnable {
    public final /* synthetic */ VideoFragment a;
    public final /* synthetic */ Integer b;

    public /* synthetic */ d6(VideoFragment videoFragment, Integer n8) {
        this.a = videoFragment;
        this.b = n8;
    }

    public final void run() {
        VideoFragment videoFragment = this.a;
        Integer n8 = this.b;
        VideoFragment.o0(videoFragment, n8);
    }
}

