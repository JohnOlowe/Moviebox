/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.view.View;
import android.view.animation.Animation;
import com.transsion.baseui.music.MusicFloatView;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class MusicFloatView$b
implements Animation.AnimationListener {
    final /* synthetic */ View a;
    final /* synthetic */ MusicFloatView b;

    MusicFloatView$b(View view, MusicFloatView musicFloatView) {
        this.a = view;
        this.b = musicFloatView;
    }

    public void onAnimationEnd(Animation object) {
        this.a.setVisibility(8);
        object = MusicFloatView.access$getBinding$p((MusicFloatView)this.b).h;
        Intrinsics.g(object, "roundFold");
        c.k((View)object);
    }

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }
}

