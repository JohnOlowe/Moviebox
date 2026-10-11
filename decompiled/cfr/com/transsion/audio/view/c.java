/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import com.transsion.audio.view.FloatingMagnetView;

public final class c
implements Runnable {
    public final /* synthetic */ FloatingMagnetView a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ c(FloatingMagnetView floatingMagnetView, boolean bl) {
        this.a = floatingMagnetView;
        this.b = bl;
    }

    public final void run() {
        FloatingMagnetView floatingMagnetView = this.a;
        boolean bl = this.b;
        FloatingMagnetView.a(floatingMagnetView, bl);
    }
}

