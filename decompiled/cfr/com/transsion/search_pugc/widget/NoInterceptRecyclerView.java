/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NoInterceptRecyclerView
extends RecyclerView {
    public NoInterceptRecyclerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public NoInterceptRecyclerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public NoInterceptRecyclerView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    public /* synthetic */ NoInterceptRecyclerView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        block7: {
            int n8;
            Object object;
            block5: {
                block6: {
                    object = "e";
                    Intrinsics.h(motionEvent, (String)object);
                    int n9 = motionEvent.getAction();
                    n8 = 1;
                    if (n9 == 0) break block5;
                    if (n9 == n8) break block6;
                    int n10 = 2;
                    if (n9 == n10) break block5;
                    n8 = 3;
                    if (n9 != n8) break block7;
                }
                if ((object = this.getParent()) != null) {
                    n8 = 0;
                    object.requestDisallowInterceptTouchEvent(false);
                }
                break block7;
            }
            if ((object = this.getParent()) != null) {
                object.requestDisallowInterceptTouchEvent(n8 != 0);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return super.onTouchEvent(motionEvent);
    }
}

