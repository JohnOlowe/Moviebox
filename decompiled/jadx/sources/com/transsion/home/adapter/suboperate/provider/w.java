package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubFilterAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import ig.f;
import java.util.ArrayList;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class w extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final Integer f53767e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f53768f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f53769g = LazyKt.b(new v());

    /* compiled from: source */
    public static final class a extends RecyclerView.s {
        a() {
            m(0, 4);
        }

        public void k(RecyclerView.b0 b0Var) {
            super.k(b0Var);
        }
    }

    public w(Integer num, boolean z10) {
        this.f53767e = num;
        this.f53768f = z10;
    }

    /* access modifiers changed from: private */
    public static final a A() {
        return new a();
    }

    private final a B() {
        return (a) this.f53769g.getValue();
    }

    public int l() {
        return PostItemType.FILTER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_filter;
    }

    /* renamed from: z */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        SubFilterAdapter subFilterAdapter;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        List filters = operateItem.getFilters();
        if (filters == null) {
            filters = new ArrayList();
        }
        if (filters.isEmpty()) {
            View view = baseViewHolder.itemView;
            Intrinsics.g(view, "itemView");
            c.g(view);
            return;
        }
        View view2 = baseViewHolder.itemView;
        Intrinsics.g(view2, "itemView");
        c.k(view2);
        TextView textView = (TextView) baseViewHolder.getView(R$id.sub_operation_filter_title);
        String title = operateItem.getTitle();
        if (title == null || title.length() == 0) {
            c.g(textView);
        } else {
            textView.setText(operateItem.getTitle());
            c.k(textView);
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.itemView.findViewById(R$id.sub_operation_filter_recycler);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(k(), 0, false);
        linearLayoutManager.setItemPrefetchEnabled(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new f(8.0f, 0.0f, 12.0f, 2, (DefaultConstructorMarker) null));
        }
        if (!Intrinsics.c(recyclerView.getRecycledViewPool(), B())) {
            recyclerView.setRecycledViewPool(B());
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter instanceof SubFilterAdapter) {
            subFilterAdapter = (SubFilterAdapter) adapter;
        } else {
            subFilterAdapter = null;
        }
        if (subFilterAdapter == null) {
            subFilterAdapter = new SubFilterAdapter(0, this.f53767e, operateItem, this.f53768f, 1, (DefaultConstructorMarker) null);
            recyclerView.setAdapter(subFilterAdapter);
        }
        subFilterAdapter.n1(filters);
    }
}
