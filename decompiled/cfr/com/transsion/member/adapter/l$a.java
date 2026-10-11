/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.adapter;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$y;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.member.adapter.l;
import com.transsion.member.constants.TaskType;
import com.transsion.memberapi.MemberTaskItem;
import kotlin.jvm.internal.Intrinsics;

public final class l$a
extends RecyclerView$l {
    private final int a;
    private final int b;
    private final int c;

    public l$a() {
        int n8;
        this.a = n8 = a0.a(24.0f);
        this.b = n8 = a0.a(8.0f);
        this.c = n8 = a0.a(12.0f);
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
        String string2 = "null cannot be cast to non-null type com.transsion.member.adapter.TaskAdapter";
        Intrinsics.f(object2, string2);
        object2 = ((MemberTaskItem)((l)object2).getItem(n10)).getTaskSubType();
        TaskType taskType = TaskType.TITLE;
        int n11 = taskType.getValue();
        if (object2 != null && (n9 = ((Integer)object2).intValue()) == n11) {
            rect.top = n8 = this.a;
        } else if (n10 > 0) {
            object = ((RecyclerView)object).getAdapter();
            Intrinsics.f(object, string2);
            object = (l)object;
            n9 = n10 + -1;
            object = ((MemberTaskItem)((BaseQuickAdapter)object).getItem(n9)).getTaskSubType();
            n9 = taskType.getValue();
            rect.top = object != null && (n8 = ((Integer)object).intValue()) == n9 ? (n8 = this.b) : (n8 = this.c);
        }
        n8 = recyclerView$y.b() + -1;
        if (n10 == n8) {
            float f9 = 20.0f;
            rect.bottom = n10 = a0.a(f9);
        }
    }
}

