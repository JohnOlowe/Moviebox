/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.transsion.shorttv.ui.widget.z0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvVideoProgressDragGestureView
extends View {
    private final List a;

    public ShortTvVideoProgressDragGestureView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvVideoProgressDragGestureView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ShortTvVideoProgressDragGestureView(Context arrayList, AttributeSet attributeSet, int n8) {
        Intrinsics.h(arrayList, "context");
        super((Context)((Object)arrayList), attributeSet, n8);
        this.a = arrayList = new ArrayList();
    }

    private final void a(boolean bl) {
        this.getParent().requestDisallowInterceptTouchEvent(bl);
    }

    private final void b() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9) {
            this.a.clear();
            Object object = this.getBackground();
            if (object != null) {
                object = ((Drawable)object).copyBounds();
                Intrinsics.g(object, "copyBounds(...)");
                List list2 = this.a;
                list2.add(object);
            }
            object = this.a;
            z0.a(this, (List)object);
        }
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        if (motionEvent != null && !(bl = motionEvent.getAction())) {
            bl = true;
            this.a(bl);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    protected void onDraw(Canvas canvas) {
        Intrinsics.h(canvas, "canvas");
        super.onDraw(canvas);
        this.b();
    }

    protected void onLayout(boolean bl, int n8, int n9, int n10, int n11) {
        super.onLayout(bl, n8, n9, n10, n11);
        if (bl) {
            this.b();
        }
    }
}

