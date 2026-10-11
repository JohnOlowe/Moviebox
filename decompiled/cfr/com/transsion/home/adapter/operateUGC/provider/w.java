/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$r;
import androidx.recyclerview.widget.r;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.e;
import com.transsion.home.adapter.operateUGC.provider.u;
import com.transsion.home.adapter.operateUGC.provider.v;
import com.transsion.home.adapter.operateUGC.provider.w$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import ig.f;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import p6.d;

public final class w
extends BaseItemProvider {
    private final int e;
    private OperateItem f;
    private com.transsion.home.adapter.operateUGC.adapter.d g;
    private e h;
    private int i;

    public w(int n8) {
        this.e = n8;
    }

    public static final /* synthetic */ e A(w w8) {
        return w8.h;
    }

    public static final /* synthetic */ void B(w w8, RecyclerView recyclerView, int n8) {
        w8.K(recyclerView, n8);
    }

    public static final /* synthetic */ void C(w w8, int n8) {
        w8.i = n8;
    }

    private static final void E(OperateItem operateItem, w w8, View object) {
        object = operateItem.getDeepLink();
        if (object != null) {
            int n8 = 1;
            k.h((String)object, null, n8, null);
        }
        w8.J(operateItem);
    }

    private final void F(RecyclerView recyclerView, RecyclerView recyclerView2, OperateItem operateItem) {
        w w8 = this;
        RecyclerView recyclerView3 = recyclerView;
        Object object = this.k();
        float f9 = 0.0f;
        Object object2 = new LinearLayoutManager((Context)object, 0, false);
        int n8 = 1;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(n8 != 0);
        recyclerView.setLayoutManager((RecyclerView$m)object2);
        int n9 = recyclerView.getItemDecorationCount();
        if (n9 == 0) {
            int n10 = 2;
            f9 = 8.0f;
            float f10 = 12.0f;
            object = object2;
            object2 = new f(f9, 0.0f, f10, n10, null);
            recyclerView.addItemDecoration((RecyclerView$l)object2);
        }
        int n11 = w8.e;
        int n12 = 1;
        w8.g = object2 = new com.transsion.home.adapter.operateUGC.adapter.d(0, operateItem, n11, n12, null);
        object = operateItem.getRankingListData();
        f9 = 0.0f;
        if (object != null) {
            object = ((RankingListData)object).getItems();
        } else {
            n8 = 0;
            object = null;
        }
        object = (Collection)object;
        ((BaseQuickAdapter)object2).n1((Collection)object);
        object2 = w8.g;
        recyclerView3.setAdapter((RecyclerView$Adapter)object2);
        n9 = w8.i;
        recyclerView3.scrollToPosition(n9);
        recyclerView3.setOnFlingListener(null);
        n8 = a0.a(12.0f);
        object2 = new com.transsion.home.view.d(n8);
        ((r)object2).attachToRecyclerView(recyclerView3);
        object = new w$a((com.transsion.home.view.d)object2, this, recyclerView2);
        recyclerView3.addOnScrollListener((RecyclerView$r)object);
    }

    private final void G(RecyclerView recyclerView, RecyclerView object, OperateItem object2) {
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
        this.h = object4 = new e(0, n8, null);
        n8 = this.i;
        ((e)object4).C1(n8);
        object4 = this.h;
        if (object4 != null) {
            if ((object2 = ((OperateItem)object2).getRankingListData()) != null) {
                object3 = ((RankingListData)object2).getItems();
            }
            object3 = (Collection)object3;
            ((BaseQuickAdapter)object4).n1((Collection)object3);
        }
        if ((object2 = this.h) != null) {
            object4 = new v(this, (RecyclerView)object, recyclerView);
            ((BaseQuickAdapter)object2).w1((d)object4);
        }
        object = this.h;
        recyclerView.setAdapter((RecyclerView$Adapter)object);
        int n11 = this.i;
        recyclerView.scrollToPosition(n11);
    }

    /*
     * Unable to fully structure code
     */
    private static final void H(w var0, RecyclerView var1_1, RecyclerView var2_2, BaseQuickAdapter var3_3, View var4_4, int var5_5) {
        var6_6 = "<unused var>";
        Intrinsics.h(var3_3, var6_6);
        Intrinsics.h(var4_4, var6_6);
        var0.i = var5_5;
        if (var5_5 == 0) ** GOTO lbl-1000
        var3_3 = var0.g;
        var7_7 = var3_3 != null && (var3_3 = var3_3.getData()) != null ? var3_3.size() : -1;
        if (var5_5 != (var7_7 += -1)) {
            var0.K((RecyclerView)var1_1, var5_5);
        } else lbl-1000:
        // 2 sources

        {
            var1_1.scrollToPosition(var5_5);
        }
        var1_1 = var0.h;
        if (var1_1 != null) {
            var8_8 = var0.i;
            var1_1.C1(var8_8);
        }
        var2_2.scrollToPosition(var5_5);
    }

    private final void I(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "all";
        hashMap.put("module_name", string2);
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(object);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string2 = "position";
        hashMap.put(string2, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = hj.i.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((i)object).D((String)object2, hashMap);
    }

    private final void J(OperateItem object) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        String string2 = "all";
        hashMap.put("module_name", string2);
        Object object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            int n8 = object2.indexOf(object);
            object2 = n8;
        } else {
            boolean bl = false;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        string2 = "position";
        hashMap.put(string2, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = hj.i.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((i)object).p((String)object2, hashMap);
    }

    private final void K(RecyclerView recyclerView, int n8) {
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

    public static /* synthetic */ void y(w w8, RecyclerView recyclerView, RecyclerView recyclerView2, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        w.H(w8, recyclerView, recyclerView2, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void z(OperateItem operateItem, w w8, View view) {
        w.E(operateItem, w8, view);
    }

    public void D(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        this.f = operateItem;
        int n9 = R$id.sub_operation_ranklist_title_text;
        Object object2 = operateItem.getTitle();
        ((BaseViewHolder)object).setText(n9, (CharSequence)object2);
        n9 = R$id.sub_operation_ranklist_title_linear;
        View view = ((BaseViewHolder)object).getView(n9);
        object2 = new u(operateItem, this);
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
        this.F((RecyclerView)view, (RecyclerView)object, operateItem);
        this.G((RecyclerView)object, (RecyclerView)view, operateItem);
        this.I(operateItem);
    }

    public int l() {
        return PostItemType.UGC_RANKING_LIST.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_rank_list;
    }
}

