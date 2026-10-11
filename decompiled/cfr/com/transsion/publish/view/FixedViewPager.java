/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;

public final class FixedViewPager
extends ViewPager {
    public FixedViewPager(Context context) {
        Intrinsics.e(context);
        super(context);
    }

    public FixedViewPager(Context context, AttributeSet attributeSet) {
        Intrinsics.e(context);
        super(context, attributeSet);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        String string2 = "ev";
        Intrinsics.h(motionEvent, string2);
        try {
            bl = super.onInterceptTouchEvent(motionEvent);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            bl = false;
            motionEvent = null;
        }
        return bl;
    }
}

