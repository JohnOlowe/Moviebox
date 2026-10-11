/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.provider.h;
import com.transsion.home.adapter.operateUGC.provider.j$a;
import com.transsion.home.adapter.operateUGC.provider.j$b;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import ig.b;
import java.util.Collection;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class j
extends BaseItemProvider {
    private final Integer e;
    private final boolean f;
    private final Lazy g;

    public j(Integer object, boolean bl) {
        this.e = object;
        this.f = bl;
        object = new h();
        this.g = object = LazyKt.b((Function0)object);
    }

    private static final j$b A() {
        j$b j$b = new j$b();
        return j$b;
    }

    private final j$b B() {
        return (j$b)this.g.getValue();
    }

    public static /* synthetic */ j$b y() {
        return j.A();
    }

    public int l() {
        return PostItemType.UGC_FILTER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_filter;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        float f9;
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Collection collection = operateItem.getFilters();
        if (collection == null) {
            collection = new Collection();
        }
        int n9 = collection.isEmpty();
        Object object2 = "itemView";
        if (n9 != 0) {
            object = ((RecyclerView$b0)object).itemView;
            Intrinsics.g(object, (String)object2);
            c.g((View)object);
            return;
        }
        Object object3 = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(object3, (String)object2);
        c.k((View)object3);
        n9 = R$id.sub_operation_filter_title;
        object3 = (TextView)((BaseViewHolder)object).getView(n9);
        object2 = operateItem.getTitle();
        if (object2 != null) {
            object2 = ((Object)StringsKt.n1((CharSequence)object2)).toString();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object2 = null;
        }
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = operateItem.getTitle();
            ((TextView)object3).setText((CharSequence)object2);
            c.k((View)object3);
        } else {
            c.g((View)object3);
        }
        object = ((RecyclerView$b0)object).itemView;
        n9 = R$id.sub_operation_filter_recycler;
        object = (RecyclerView)((View)object).findViewById(n9);
        object2 = this.k();
        int n10 = 5;
        float f10 = 7.0E-45f;
        object3 = new GridLayoutManager((Context)object2, n10);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        n9 = ((RecyclerView)object).getItemDecorationCount();
        if (n9 == 0) {
            f9 = 12.0f;
            n8 = a0.a(f9);
            f10 = 4.0f;
            n10 = a0.a(f10);
            float f11 = 8.0f;
            int n11 = a0.a(f11);
            int n12 = a0.a(f11);
            object3 = new b(n8, n10, n11, n12);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
        if ((n9 = (int)(Intrinsics.c(object3 = ((RecyclerView)object).getRecycledViewPool(), object2 = this.B()) ? 1 : 0)) == 0) {
            object3 = this.B();
            ((RecyclerView)object).setRecycledViewPool((RecyclerView$s)object3);
        }
        object2 = this.e;
        object3 = new j$a((Integer)object2, operateItem);
        collection = collection;
        ((BaseQuickAdapter)object3).n1(collection);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
    }
}

