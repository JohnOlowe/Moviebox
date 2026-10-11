/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import bk.h;
import com.transsion.baseui.widget.ResourcesRequestView;
import kotlin.jvm.internal.Intrinsics;

public final class ResourcesRequestView$a
implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ResourcesRequestView a;

    ResourcesRequestView$a(ResourcesRequestView resourcesRequestView) {
        this.a = resourcesRequestView;
    }

    public void onGlobalLayout() {
        int n8;
        int n9;
        Object object = this.a.getMViewBinding();
        if (object != null && (object = ((h)object).e) != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnGlobalLayoutListener(this);
        }
        if ((object = this.a.getMViewBinding()) != null) {
            object = ((h)object).e;
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n8 = ((View)object).getMeasuredWidth()) != 0) {
            TextPaint textPaint = ((TextView)object).getPaint();
            Intrinsics.e(textPaint);
            Object object2 = ((Object)((AppCompatTextView)object).getText()).toString();
            float f9 = textPaint.measureText((String)object2);
            int n10 = ((TextView)object).getCompoundDrawablePadding();
            Object object3 = ((TextView)object).getCompoundDrawables();
            Intrinsics.g(object3, "getCompoundDrawables(...)");
            Object object4 = this.a;
            boolean bl = ResourcesRequestView.access$isDirectionLtr$p((ResourcesRequestView)object4);
            String string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            int n11 = 2;
            if (bl) {
                bl = false;
                object4 = null;
                if ((object3 = object3[0]) != null && (object4 = this.a.getMViewBinding()) != null && (object4 = ((h)object4).f) != null) {
                    int n12 = ((Drawable)object3).getIntrinsicWidth();
                    float f10 = (float)(n10 += n12) + f9;
                    n8 = (int)f10;
                    object2 = ((View)object4).getLayoutParams();
                    Intrinsics.f(object2, string2);
                    object2 = (ConstraintLayout$b)object2;
                    n9 = ((View)object).getMeasuredWidth() / n11;
                    n9 += (n8 /= n11);
                    ((ViewGroup.MarginLayoutParams)object2).rightMargin = n9 -= (n12 /= 3);
                    ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object2);
                }
            } else if ((object3 = object3[n11]) != null && (object4 = this.a.getMViewBinding()) != null && (object4 = ((h)object4).f) != null) {
                int n13 = ((Drawable)object3).getIntrinsicWidth();
                float f11 = (float)(n10 += n13) + f9;
                n8 = (int)f11;
                object2 = ((View)object4).getLayoutParams();
                Intrinsics.f(object2, string2);
                object2 = (ConstraintLayout$b)object2;
                n9 = ((View)object).getMeasuredWidth() / n11;
                n9 += (n8 /= n11);
                ((ViewGroup.MarginLayoutParams)object2).leftMargin = n9 -= (n13 /= 3);
                ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object2);
            }
        }
    }
}

