/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.view.View;
import com.transsion.baseui.music.MusicFloatView;

public final class i
implements View.OnClickListener {
    public final /* synthetic */ MusicFloatView a;

    public /* synthetic */ i(MusicFloatView musicFloatView) {
        this.a = musicFloatView;
    }

    public final void onClick(View view) {
        MusicFloatView.f(this.a, view);
    }
}

