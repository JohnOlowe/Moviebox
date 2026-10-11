/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$m;
import kotlin.jvm.internal.Intrinsics;

public final class HorizontalRecyclerview2
extends RecyclerView {
    private int a;
    private int b;

    public HorizontalRecyclerview2(Context context) {
        Intrinsics.h(context, "context");
        super(context);
    }

    public HorizontalRecyclerview2(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet);
    }

    public HorizontalRecyclerview2(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet, n8);
    }

    private final void a(boolean bl) {
        this.getParent().requestDisallowInterceptTouchEvent(bl);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null) {
            int n8 = motionEvent.getAction();
            int n9 = 1;
            if (n8 != 0) {
                int n10 = 2;
                float f9 = 2.8E-45f;
                if (n8 == n10) {
                    float f10 = motionEvent.getX();
                    n8 = (int)f10;
                    f9 = motionEvent.getY();
                    n10 = (int)f9;
                    int n11 = this.a;
                    n11 = Math.abs(n8 - n11);
                    int n12 = this.b;
                    n10 = Math.abs(n10 - n12);
                    RecyclerView$m recyclerView$m = this.getLayoutManager();
                    String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
                    Intrinsics.f(recyclerView$m, string2);
                    recyclerView$m = (LinearLayoutManager)recyclerView$m;
                    int n13 = ((LinearLayoutManager)recyclerView$m).findLastCompletelyVisibleItemPosition();
                    int n14 = ((LinearLayoutManager)recyclerView$m).findFirstCompletelyVisibleItemPosition();
                    n12 = recyclerView$m.getItemCount();
                    if (n11 > n10) {
                        if (n13 == (n12 -= n9) && (n10 = this.a) > n8) {
                            this.a(false);
                        } else if (n14 == 0 && (n10 = this.a) < n8) {
                            this.a(false);
                        } else {
                            this.a(n9 != 0);
                        }
                    } else {
                        this.a(false);
                    }
                }
            } else {
                this.a = n8 = (int)motionEvent.getX();
                float f11 = motionEvent.getY();
                this.b = n8 = (int)f11;
                this.a(n9 != 0);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }
}

