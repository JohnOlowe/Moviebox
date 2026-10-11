/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.n;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.q;
import com.transsion.home.adapter.suboperate.adapter.r;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$a;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider$registerCourse$1;
import com.transsion.home.adapter.suboperate.provider.l0;
import com.transsion.home.adapter.suboperate.provider.m0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import ig.f;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import p6.d;

public final class SubRankListProvider
extends BaseItemProvider {
    private final int e;
    private t1 f;
    private OperateItem g;
    private q h;
    private r i;
    private int j;

    public SubRankListProvider(int n8) {
        this.e = n8;
    }

    public static final /* synthetic */ q A(SubRankListProvider subRankListProvider) {
        return subRankListProvider.h;
    }

    public static final /* synthetic */ OperateItem B(SubRankListProvider subRankListProvider) {
        return subRankListProvider.g;
    }

    public static final /* synthetic */ r C(SubRankListProvider subRankListProvider) {
        return subRankListProvider.i;
    }

    public static final /* synthetic */ void D(SubRankListProvider subRankListProvider, RecyclerView recyclerView, int n8) {
        subRankListProvider.L(recyclerView, n8);
    }

    public static final /* synthetic */ void E(SubRankListProvider subRankListProvider, int n8) {
        subRankListProvider.j = n8;
    }

    private static final void G(OperateItem object, View view) {
        if ((object = ((OperateItem)object).getDeepLink()) != null) {
            int n8 = 1;
            k.h((String)object, null, n8, null);
        }
    }

    private final void H(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        SubRankListProvider subRankListProvider = this;
        RecyclerView recyclerView3 = recyclerView;
        Object object = this.k();
        float f9 = 0.0f;
        Object object2 = new LinearLayoutManager((Context)object, 0, false);
        boolean bl = true;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(bl);
        recyclerView.setLayoutManager((RecyclerView$m)object2);
        int n8 = recyclerView.getItemDecorationCount();
        if (n8 == 0) {
            int n9 = 2;
            f9 = 8.0f;
            float f10 = 12.0f;
            object = object2;
            object2 = new f(f9, 0.0f, f10, n9, null);
            recyclerView.addItemDecoration((RecyclerView$l)object2);
        }
        int n10 = subRankListProvider.e;
        int n11 = 1;
        subRankListProvider.h = object2 = new q(0, operateItem, n10, n11, null);
        object = operateItem.getRankingListData();
        f9 = 0.0f;
        if (object != null) {
            object = ((RankingListData)object).getItems();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        ((BaseQuickAdapter)object2).n1((Collection)object);
        object2 = subRankListProvider.h;
        recyclerView3.setAdapter((RecyclerView$Adapter)object2);
        n8 = subRankListProvider.j;
        recyclerView3.scrollToPosition(n8);
        recyclerView3.setOnFlingListener(null);
        object2 = new n();
        ((androidx.recyclerview.widget.r)object2).attachToRecyclerView(recyclerView3);
        object = new SubRankListProvider$a((n)object2, this, recyclerView2);
        recyclerView3.addOnScrollListener((RecyclerView$r)object);
    }

    private final void I(RecyclerView recyclerView, RecyclerView object, OperateItem object2) {
        Object object3;
        Context context = this.k();
        Object object4 = new LinearLayoutManager(context, 0, false);
        int n8 = 1;
        ((RecyclerView$m)object4).setItemPrefetchEnabled(n8 != 0);
        recyclerView.setLayoutManager((RecyclerView$m)object4);
        int n9 = recyclerView.getItemDecorationCount();
        if (n9 == 0) {
            int n10 = 2;
            float f9 = 8.0f;
            float f10 = 12.0f;
            object3 = object4;
            object4 = new f(f9, 0.0f, f10, n10, null);
            recyclerView.addItemDecoration((RecyclerView$l)object4);
        }
        object3 = null;
        this.i = object4 = new r(0, n8, null);
        n8 = this.j;
        ((r)object4).C1(n8);
        object4 = this.i;
        if (object4 != null) {
            if ((object2 = ((OperateItem)object2).getRankingListData()) != null) {
                object3 = ((RankingListData)object2).getItems();
            }
            object3 = (Collection)object3;
            ((BaseQuickAdapter)object4).n1((Collection)object3);
        }
        if ((object2 = this.i) != null) {
            object4 = new m0(this, (RecyclerView)object, recyclerView);
            ((BaseQuickAdapter)object2).w1((d)object4);
        }
        object = this.i;
        recyclerView.setAdapter((RecyclerView$Adapter)object);
        int n11 = this.j;
        recyclerView.scrollToPosition(n11);
    }

    /*
     * Unable to fully structure code
     */
    private static final void J(SubRankListProvider var0, RecyclerView var1_1, RecyclerView var2_2, BaseQuickAdapter var3_3, View var4_4, int var5_5) {
        var6_6 = "<unused var>";
        Intrinsics.h(var3_3, var6_6);
        Intrinsics.h(var4_4, var6_6);
        var0.j = var5_5;
        if (var5_5 == 0) ** GOTO lbl-1000
        var3_3 = var0.h;
        var7_7 = var3_3 != null && (var3_3 = var3_3.getData()) != null ? var3_3.size() : -1;
        if (var5_5 != (var7_7 += -1)) {
            var0.L((RecyclerView)var1_1, var5_5);
        } else lbl-1000:
        // 2 sources

        {
            var1_1.scrollToPosition(var5_5);
        }
        var1_1 = var0.i;
        if (var1_1 != null) {
            var8_8 = var0.j;
            var1_1.C1(var8_8);
        }
        var2_2.scrollToPosition(var5_5);
    }

    private final void K() {
        boolean bl;
        Object object = HomeTabId.Companion;
        int n8 = this.e;
        Object object2 = n8;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, bl = true);
        if (!bl2) {
            return;
        }
        object2 = o0.a(y0.b());
        SubRankListProvider$registerCourse$1 subRankListProvider$registerCourse$1 = new SubRankListProvider$registerCourse$1(this, null);
        this.f = object = kotlinx.coroutines.i.d((n0)object2, null, null, subRankListProvider$registerCourse$1, 3, null);
    }

    private final void L(RecyclerView recyclerView, int n8) {
        int n9;
        Object object = recyclerView.getLayoutManager();
        if (object != null) {
            object = ((RecyclerView$m)object).findViewByPosition(n8);
        } else {
            n9 = 0;
            object = null;
        }
        if (object == null) {
            recyclerView.scrollToPosition(n8);
        } else {
            n8 = recyclerView.getWidth() / 2;
            int n10 = ((View)object).getWidth() / 2;
            n9 = ((View)object).getLeft() - (n8 -= n10);
            n8 = 0;
            recyclerView.scrollBy(n9, 0);
        }
    }

    private final void M() {
        t1 t12 = this.f;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.f = null;
    }

    public static /* synthetic */ void y(SubRankListProvider subRankListProvider, RecyclerView recyclerView, RecyclerView recyclerView2, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubRankListProvider.J(subRankListProvider, recyclerView, recyclerView2, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void z(OperateItem operateItem, View view) {
        SubRankListProvider.G(operateItem, view);
    }

    public void F(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        this.g = operateItem;
        int n9 = R$id.sub_operation_ranklist_title_text;
        Object object2 = operateItem.getTitle();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        n9 = R$id.sub_operation_ranklist_title_linear;
        View view = ((BaseViewHolder)object).getView(n9);
        object2 = new l0(operateItem);
        view.setOnClickListener((View.OnClickListener)object2);
        n9 = R$id.sub_operation_ranklist_all;
        view = ((BaseViewHolder)object).getView(n9);
        object2 = operateItem.getDeepLink();
        if (object2 != null && (n8 = object2.length()) != 0) {
            n8 = 0;
            object2 = null;
        } else {
            n8 = 4;
        }
        view.setVisibility(n8);
        n9 = R$id.sub_operation_ranklist_recycler;
        view = (RecyclerView)((BaseViewHolder)object).getView(n9);
        n8 = R$id.sub_operation_ranklist_title_tab_recycler;
        object = (RecyclerView)((BaseViewHolder)object).getView(n8);
        this.H((RecyclerView)view, (RecyclerView)object, operateItem);
        this.I((RecyclerView)object, (RecyclerView)view, operateItem);
    }

    public int l() {
        return PostItemType.RANKING_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_rank_list;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.K();
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.M();
    }
}

