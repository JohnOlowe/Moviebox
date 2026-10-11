/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.prize;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import com.blankj.utilcode.util.a0;
import com.transsion.rewardscenter.prize.g;
import com.transsion.rewardscenter.prize.g$b;
import com.transsion.rewardscenter.prize.h;
import com.transsion.rewardscenter.prize.i;
import com.transsion.rewardscenterapi.UserPrize;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class PrizeListView
extends ConstraintLayout {
    public static final int $stable = 8;
    private RecyclerView a;
    private g b;

    public PrizeListView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public PrizeListView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public PrizeListView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = new RecyclerView((Context)object);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager((Context)object);
        ((RecyclerView)object2).setLayoutManager(linearLayoutManager);
        object = new g$b(0, 0, 3, null);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
        ((RecyclerView)object2).setNestedScrollingEnabled(false);
        int n9 = a0.a(12.0f);
        ((View)object2).setPadding(n9, 0, n9, 0);
        this.a = object2;
        object = new ConstraintLayout$b(-1, -2);
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
    }

    public /* synthetic */ PrizeListView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void h(PrizeListView prizeListView) {
        PrizeListView.k(prizeListView);
    }

    public static /* synthetic */ Unit i(PrizeListView prizeListView) {
        return PrizeListView.l(prizeListView);
    }

    private final void j() {
        i i8 = new i(this);
        this.post(i8);
    }

    private static final void k(PrizeListView prizeListView) {
        int n8 = prizeListView.getTop();
        float f9 = 10.0f;
        int n9 = a0.a(f9);
        n8 -= n9;
        for (Object object = prizeListView.getParent(); object != null; object = ((View)object).getParent()) {
            n9 = object instanceof NestedScrollView;
            if (n9 != 0) {
                ((NestedScrollView)object).smoothScrollTo(0, n8);
                return;
            }
            n9 = object instanceof View;
            if (n9 == 0) break;
            object = (View)object;
            n9 = ((View)object).getTop();
            n8 += n9;
        }
    }

    private static final Unit l(PrizeListView prizeListView) {
        prizeListView.j();
        return Unit.a;
    }

    public final void markClaimed(String string2) {
        Intrinsics.h(string2, "drawResultId");
        g g9 = this.b;
        if (g9 != null) {
            g9.T1(string2);
        }
    }

    public final void markTopUp(String string2) {
        Intrinsics.h(string2, "drawResultId");
        g g9 = this.b;
        if (g9 != null) {
            g9.U1(string2);
        }
    }

    public final void setCtxConfig(a object) {
        Intrinsics.h(object, "config");
        g g9 = new g((a)object);
        object = new h(this);
        g9.X1((Function0)object);
        this.b = g9;
        object = this.a;
        if (object != null) {
            ((RecyclerView)object).setAdapter(g9);
        }
    }

    public final void setData(UserPrize userPrize) {
        g g9 = this.b;
        if (g9 != null) {
            g9.W1(userPrize);
        }
    }
}

