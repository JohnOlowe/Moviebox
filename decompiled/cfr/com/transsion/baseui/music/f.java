/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.view.View;
import com.transsion.baseui.music.MusicFloatView;

public final class f
implements View.OnClickListener {
    public final /* synthetic */ MusicFloatView a;

    public /* synthetic */ f(MusicFloatView musicFloatView) {
        this.a = musicFloatView;
    }

    public final void onClick(View view) {
        MusicFloatView.g(this.a, view);
    }
}

