/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubFilterAdapter;
import com.transsion.home.adapter.suboperate.provider.v;
import com.transsion.home.adapter.suboperate.provider.w$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import ig.f;
import java.util.Collection;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class w
extends BaseItemProvider {
    private final Integer e;
    private final boolean f;
    private final Lazy g;

    public w(Integer object, boolean bl) {
        this.e = object;
        this.f = bl;
        object = new v();
        this.g = object = LazyKt.b((Function0)object);
    }

    private static final w$a A() {
        w$a w$a = new w$a();
        return w$a;
    }

    private final w$a B() {
        return (w$a)this.g.getValue();
    }

    public static /* synthetic */ w$a y() {
        return w.A();
    }

    public int l() {
        return PostItemType.FILTER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_filter;
    }

    public void z(BaseViewHolder object, OperateItem operateItem) {
        Integer n8;
        int n9;
        boolean bl2;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Collection collection = operateItem.getFilters();
        if (collection == null) {
            collection = new Collection();
        }
        int n10 = collection.isEmpty();
        Object object2 = "itemView";
        if (n10 != 0) {
            object = ((RecyclerView$b0)object).itemView;
            Intrinsics.g(object, (String)object2);
            c.g((View)object);
            return;
        }
        Object object3 = ((RecyclerView$b0)object).itemView;
        Intrinsics.g(object3, (String)object2);
        c.k((View)object3);
        n10 = R$id.sub_operation_filter_title;
        object3 = (TextView)((BaseViewHolder)object).getView(n10);
        object2 = operateItem.getTitle();
        if (object2 != null && (bl2 = object2.length())) {
            object2 = operateItem.getTitle();
            ((TextView)object3).setText((CharSequence)object2);
            c.k((View)object3);
        } else {
            c.g((View)object3);
        }
        object = ((RecyclerView$b0)object).itemView;
        n10 = R$id.sub_operation_filter_recycler;
        object = (RecyclerView)((View)object).findViewById(n10);
        object2 = this.k();
        float f9 = 0.0f;
        object3 = new LinearLayoutManager((Context)object2, 0, false);
        bl2 = true;
        ((RecyclerView$m)object3).setItemPrefetchEnabled(bl2);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        n10 = ((RecyclerView)object).getItemDecorationCount();
        if (n10 == 0) {
            int bl = 2;
            n9 = 0;
            f9 = 8.0f;
            n8 = null;
            float f10 = 12.0f;
            object2 = object3;
            object3 = new f(f9, 0.0f, f10, bl, null);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
        if ((n10 = (int)(Intrinsics.c(object3 = ((RecyclerView)object).getRecycledViewPool(), object2 = this.B()) ? 1 : 0)) == 0) {
            object3 = this.B();
            ((RecyclerView)object).setRecycledViewPool((RecyclerView$s)object3);
        }
        if (bl2 = (object3 = ((RecyclerView)object).getAdapter()) instanceof SubFilterAdapter) {
            object3 = (SubFilterAdapter)object3;
        } else {
            n10 = 0;
            object3 = null;
        }
        if (object3 == null) {
            n8 = this.e;
            boolean bl = this.f;
            n9 = 1;
            f9 = 0.0f;
            object2 = object3;
            object3 = new SubFilterAdapter(0, n8, operateItem, bl, n9, null);
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        }
        collection = collection;
        ((BaseQuickAdapter)object3).n1(collection);
    }
}

