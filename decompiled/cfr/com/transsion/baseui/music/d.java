/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import com.transsion.baseui.music.MusicFloatView;

public final class d
implements Runnable {
    public final /* synthetic */ MusicFloatView a;

    public /* synthetic */ d(MusicFloatView musicFloatView) {
        this.a = musicFloatView;
    }

    public final void run() {
        MusicFloatView.h(this.a);
    }
}

