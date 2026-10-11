/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import com.transsion.player.longvideo.intercept.VideoContentInterceptManager;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.ui.longvideo.a;
import ho.j;

public final class k0
implements Runnable {
    public final /* synthetic */ j a;
    public final /* synthetic */ d b;
    public final /* synthetic */ a c;

    public /* synthetic */ k0(j j8, d d9, a a9) {
        this.a = j8;
        this.b = d9;
        this.c = a9;
    }

    public final void run() {
        j j8 = this.a;
        d d9 = this.b;
        a a9 = this.c;
        VideoContentInterceptManager.b(j8, d9, a9);
    }
}

