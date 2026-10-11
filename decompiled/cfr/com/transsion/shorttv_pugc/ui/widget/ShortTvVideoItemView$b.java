/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvVideoItemView$b
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$b(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        ShortTvVideoItemView.access$onDoubleClick(this.a);
        return super.onSingleTapUp(motionEvent);
    }
}

