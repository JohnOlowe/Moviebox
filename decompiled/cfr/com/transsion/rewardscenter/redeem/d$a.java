/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$n;
import androidx.recyclerview.widget.RecyclerView$y;
import com.transsion.rewardscenter.R$color;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d$a
extends RecyclerView$l {
    private final int a;
    private final int b;
    private final Paint c;

    public d$a() {
        this(0, 0, 3, null);
    }

    public d$a(int n8, int n9) {
        Paint paint;
        this.a = n8;
        this.b = n9;
        this.c = paint = new Paint();
    }

    public /* synthetic */ d$a(int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n10 &= 2) != 0) {
            n9 = 1;
        }
        this(n8, n9);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView$y recyclerView$y) {
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(recyclerView, "parent");
        String string2 = "state";
        Intrinsics.h(recyclerView$y, string2);
        int n8 = recyclerView.getChildAdapterPosition(view);
        int n9 = recyclerView$y.b() + -1;
        if (n8 < n9) {
            n8 = this.a;
            n9 = this.b;
            n8 += n9;
        } else {
            n8 = this.a;
        }
        rect.set(0, 0, 0, n8);
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView$y object) {
        Intrinsics.h(canvas, "c");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(object, "state");
        object = recyclerView.getContext();
        int n8 = R$color.prize_list_divider;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        Paint paint = this.c;
        paint.setColor(n9);
        n9 = recyclerView.getChildCount();
        n9 -= n8;
        for (n8 = 1; n8 < n9; ++n8) {
            View view = recyclerView.getChildAt(n8);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            String string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams";
            Intrinsics.f(layoutParams, string2);
            layoutParams = (RecyclerView$n)layoutParams;
            int n10 = recyclerView.getPaddingLeft();
            int n11 = recyclerView.getWidth();
            int n12 = recyclerView.getPaddingRight();
            n11 -= n12;
            int n13 = view.getBottom();
            int n14 = ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin;
            n13 += n14;
            n14 = this.b + n13;
            float f9 = n10;
            float f10 = n13;
            float f11 = n11;
            float f12 = n14;
            Paint paint2 = this.c;
            canvas.drawRect(f9, f10, f11, f12, paint2);
        }
    }
}

