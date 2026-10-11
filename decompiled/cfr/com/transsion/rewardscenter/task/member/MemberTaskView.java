/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.task.member;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.transsion.rewardscenter.task.member.d;
import com.transsion.rewardscenter.task.member.d$a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class MemberTaskView
extends ConstraintLayout {
    public static final int $stable = 8;
    private d a;
    private RecyclerView b;

    public MemberTaskView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public MemberTaskView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public MemberTaskView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.h();
    }

    public /* synthetic */ MemberTaskView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    private final void h() {
        Object object = this.getContext();
        Object object2 = new RecyclerView((Context)object);
        this.b = object2;
        int n8 = -1;
        object2 = new ConstraintLayout$b(n8, n8);
        object = this.b;
        Object object3 = "recyclerTaskAd";
        if (object == null) {
            Intrinsics.z((String)object3);
            n8 = 0;
            object = null;
        }
        this.addView((View)object, (ViewGroup.LayoutParams)object2);
        object2 = this.b;
        if (object2 == null) {
            Intrinsics.z((String)object3);
            object2 = null;
        }
        object3 = ((View)object2).getContext();
        int n9 = 1;
        object = new LinearLayoutManager((Context)object3, n9, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        object = new d$a(0, n9, null);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
    }

    public final void destroy() {
    }

    public final void onResume() {
        d d9 = this.a;
        if (d9 != null) {
            d9.notifyDataSetChanged();
        }
    }

    public final void setCtxConfig(a object) {
        d d9;
        Intrinsics.h(object, "config");
        this.a = d9 = new d((a)object);
        object = this.b;
        if (object == null) {
            Intrinsics.z("recyclerTaskAd");
            object = null;
        }
        d9 = this.a;
        ((RecyclerView)object).setAdapter(d9);
    }

    public final void setTaskData(List collection) {
        Intrinsics.h(collection, "tasks");
        d d9 = this.a;
        if (d9 != null) {
            collection = collection;
            d9.n1(collection);
        }
    }
}

