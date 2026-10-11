/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvImmVideoItemView$c
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ ShortTvImmVideoItemView a;

    ShortTvImmVideoItemView$c(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        this.a = shortTvImmVideoItemView;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return super.onDoubleTap(motionEvent);
    }

    public boolean onSingleTapUp(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        ShortTvImmVideoItemView.access$onSingleClick(this.a);
        return super.onSingleTapUp(motionEvent);
    }
}

