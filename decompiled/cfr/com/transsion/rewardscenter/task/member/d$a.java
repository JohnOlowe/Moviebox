/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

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
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.task.member.d;
import com.transsion.rewardscenterapi.MemberTaskItem;
import com.transsion.rewardscenterapi.TaskType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class d$a
extends RecyclerView$l {
    private final int a;
    private final Paint b;
    private final int c;
    private final int d;
    private final int e;

    public d$a() {
        this(0, 1, null);
    }

    public d$a(int n8) {
        Paint paint;
        this.a = n8;
        this.b = paint = new Paint();
        this.c = n8 = a0.a(24.0f);
        this.d = n8 = a0.a(8.0f);
    }

    public /* synthetic */ d$a(int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = 1;
        if ((n9 &= n10) != 0) {
            n8 = n10;
        }
        this(n8);
    }

    public void getItemOffsets(Rect rect, View view, RecyclerView object, RecyclerView$y recyclerView$y) {
        int n8;
        int n9;
        Intrinsics.h(rect, "outRect");
        Intrinsics.h(view, "view");
        Intrinsics.h(object, "parent");
        Intrinsics.h(recyclerView$y, "state");
        int n10 = ((RecyclerView)object).getChildAdapterPosition(view);
        Object object2 = ((RecyclerView)object).getAdapter();
        String string2 = "null cannot be cast to non-null type com.transsion.rewardscenter.task.member.MemberTaskAdapter";
        Intrinsics.f(object2, string2);
        object2 = ((MemberTaskItem)((d)object2).getItem(n10)).getTaskSubType();
        TaskType taskType = TaskType.TITLE;
        int n11 = taskType.getValue();
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == n11) {
            rect.top = n8 = this.c;
        } else if (n10 > 0) {
            object = ((RecyclerView)object).getAdapter();
            Intrinsics.f(object, string2);
            object = (d)object;
            n9 = n10 + -1;
            object = ((MemberTaskItem)((BaseQuickAdapter)object).getItem(n9)).getTaskSubType();
            n9 = taskType.getValue();
            rect.top = object != null && (n8 = ((Integer)object).intValue()) == n9 ? (n8 = this.d) : (n8 = this.e);
        }
        n8 = recyclerView$y.b() + -1;
        if (n10 == n8) {
            float f9 = 12.0f;
            rect.bottom = n10 = a0.a(f9);
        }
    }

    public void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView$y object) {
        Intrinsics.h(canvas, "c");
        Intrinsics.h(recyclerView, "parent");
        Intrinsics.h(object, "state");
        object = recyclerView.getContext();
        int n8 = R$color.prize_list_divider;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        this.b.setColor(n9);
        n9 = recyclerView.getChildCount() + -1;
        for (n8 = 0; n8 < n9; ++n8) {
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
            n14 = this.a + n13;
            float f9 = n10;
            float f10 = n13;
            float f11 = n11;
            float f12 = n14;
            Paint paint = this.b;
            canvas.drawRect(f9, f10, f11, f12, paint);
        }
    }
}

