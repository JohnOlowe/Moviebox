/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

public final class InterceptView
extends View {
    public static final int $stable = 8;
    private View a;

    public InterceptView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public InterceptView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public InterceptView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View view = this.a;
        if (view != null) {
            view.dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    public final View getPostView() {
        return this.a;
    }

    public final void setPostView(View view) {
        this.a = view;
    }
}

