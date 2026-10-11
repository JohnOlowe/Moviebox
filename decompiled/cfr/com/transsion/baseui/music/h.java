/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.view.View;
import com.transsion.baseui.music.MusicFloatView;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ MusicFloatView a;

    public /* synthetic */ h(MusicFloatView musicFloatView) {
        this.a = musicFloatView;
    }

    public final void onClick(View view) {
        MusicFloatView.b(this.a, view);
    }
}

