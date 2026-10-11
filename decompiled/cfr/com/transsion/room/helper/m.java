/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.room.helper.n;

public final class m
implements Runnable {
    public final /* synthetic */ ObjectAnimator a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ View c;

    public /* synthetic */ m(ObjectAnimator objectAnimator, FrameLayout frameLayout, View view) {
        this.a = objectAnimator;
        this.b = frameLayout;
        this.c = view;
    }

    public final void run() {
        ObjectAnimator objectAnimator = this.a;
        FrameLayout frameLayout = this.b;
        View view = this.c;
        n.a(objectAnimator, frameLayout, view);
    }
}

