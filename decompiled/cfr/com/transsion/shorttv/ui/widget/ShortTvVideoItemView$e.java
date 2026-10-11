/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvVideoItemView$e
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$e(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        ShortTvVideoItemView.access$onDoubleClick(this.a);
        return super.onSingleTapUp(motionEvent);
    }
}

