/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.redeem;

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
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.rewardscenter.redeem.d;
import com.transsion.rewardscenter.redeem.d$a;
import com.transsion.rewardscenter.redeem.e$a;
import com.transsion.rewardscenter.redeem.e$b;
import com.transsion.rewardscenterapi.LotteryPrize;
import com.transsion.rewardscenterapi.Redeem;
import com.transsion.rewardscenterapi.SkuPoint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wp.a;

public final class RedeemView
extends ConstraintLayout {
    public static final int $stable = 8;
    private d a;
    private RecyclerView b;

    public RedeemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public RedeemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public RedeemView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.h();
    }

    public /* synthetic */ RedeemView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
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
        float f9 = 8.0f;
        n8 = a0.a(f9);
        this.setPadding(n8, 0, n8, 0);
        object = this.b;
        Object object3 = "recycler";
        if (object == null) {
            Intrinsics.z((String)object3);
            n8 = 0;
            object = null;
            f9 = 0.0f;
        }
        this.addView((View)object, (ViewGroup.LayoutParams)object2);
        object2 = this.b;
        if (object2 == null) {
            Intrinsics.z((String)object3);
            object2 = null;
        }
        object3 = ((View)object2).getContext();
        object = new LinearLayoutManager((Context)object3, 1, false);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        object = new d$a(0, 0, 3, null);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object);
    }

    public final void destroy() {
    }

    public final void setCtxConfig(a object) {
        d d9;
        Intrinsics.h(object, "config");
        this.a = d9 = new d((a)object);
        object = this.b;
        if (object == null) {
            Intrinsics.z("recycler");
            object = null;
        }
        d9 = this.a;
        ((RecyclerView)object).setAdapter(d9);
    }

    public final void setRedeemData(Redeem object) {
        Intrinsics.h(object, "data");
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object2 = "Redeem Rewards";
        Iterator iterator = new Iterator((String)object2);
        arrayList.add(iterator);
        iterator = ((Redeem)object).getSkuPointList();
        if (iterator != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                object2 = (SkuPoint)iterator.next();
                boolean bl2 = ((Redeem)object).getHasPaid();
                e$b e$b = new e$b((SkuPoint)object2, bl2);
                arrayList.add(e$b);
            }
        }
        if ((iterator = ((Redeem)object).getLotteryPrize()) != null) {
            boolean bl = ((Redeem)object).getHasPaid();
            object = (object = ((Redeem)object).getSkuPointList()) != null ? (SkuPoint)CollectionsKt.k0((List)object) : null;
            object2 = new e$a((LotteryPrize)((Object)iterator), bl, (SkuPoint)object);
            arrayList.add(object2);
        }
        if ((object = this.a) != null) {
            ((BaseQuickAdapter)object).n1(arrayList);
        }
    }
}

