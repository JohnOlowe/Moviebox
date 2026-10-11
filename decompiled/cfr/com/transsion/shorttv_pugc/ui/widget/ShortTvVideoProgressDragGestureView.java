/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.transsion.shorttv_pugc.ui.widget.j0;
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
            List list2 = this.a;
            int n10 = this.getWidth();
            int n11 = this.getHeight();
            Rect rect = new Rect(0, 0, n10, n11);
            list2.add(rect);
            list2 = this.a;
            j0.a(this, list2);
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

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int n8;
        block0: {
            block1: {
                int n9;
                block2: {
                    block3: {
                        n8 = 1;
                        if (motionEvent == null) break block0;
                        n9 = motionEvent.getAction();
                        if (!n9) break block1;
                        if (n9 == n8) break block2;
                        int n10 = 2;
                        if (n9 == n10) break block3;
                        n10 = 3;
                        if (n9 == n10) break block2;
                        break block0;
                    }
                    this.a(n8 != 0);
                    break block0;
                }
                n9 = 0;
                motionEvent = null;
                this.a(false);
                break block0;
            }
            this.a(n8 != 0);
        }
        return n8 != 0;
    }
}

