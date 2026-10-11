/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.postdetail.ad.VideoFloatingView;

public final class x
implements Runnable {
    public final /* synthetic */ VideoFloatingView a;

    public /* synthetic */ x(VideoFloatingView videoFloatingView) {
        this.a = videoFloatingView;
    }

    public final void run() {
        VideoFloatingView.c(this.a);
    }
}

