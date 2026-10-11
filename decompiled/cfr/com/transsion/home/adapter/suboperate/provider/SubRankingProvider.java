/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.t;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider$a;
import com.transsion.home.adapter.suboperate.provider.SubRankingProvider$registerCourse$1;
import com.transsion.home.adapter.suboperate.provider.n0;
import com.transsion.home.adapter.suboperate.provider.o0;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.home.view.RankingAdapter;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;
import p6.d;
import rl.h;

public final class SubRankingProvider
extends BaseItemProvider {
    private final int e;
    private t1 f;
    private OperateItem g;
    private BaseQuickAdapter h;

    public SubRankingProvider(int n8) {
        this.e = n8;
    }

    public static final /* synthetic */ BaseQuickAdapter A(SubRankingProvider subRankingProvider) {
        return subRankingProvider.h;
    }

    public static final /* synthetic */ OperateItem B(SubRankingProvider subRankingProvider) {
        return subRankingProvider.g;
    }

    private final void D() {
        boolean bl;
        Object object = HomeTabId.Companion;
        int n8 = this.e;
        Object object2 = n8;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, bl = true);
        if (!bl2) {
            return;
        }
        object2 = kotlinx.coroutines.o0.a(y0.b());
        SubRankingProvider$registerCourse$1 subRankingProvider$registerCourse$1 = new SubRankingProvider$registerCourse$1(this, null);
        this.f = object = i.d((kotlinx.coroutines.n0)object2, null, null, subRankingProvider$registerCourse$1, 3, null);
    }

    private final void E(Subject object, int n8, OperateItem operateItem) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "browse_ranking";
        hashMap.put("event_type", string2);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.e;
        object2 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object2);
        if (object != null) {
            b.e((Subject)object, hashMap);
        }
        b.a(operateItem, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).a((String)object2, hashMap);
    }

    private final void F(Subject object, int n8, OperateItem operateItem) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string2 = "click_ranking";
        hashMap.put("event_type", string2);
        Object object2 = String.valueOf(n8);
        hashMap.put("sequence", (String)object2);
        n8 = this.e;
        object2 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object2);
        if (object != null) {
            b.e((Subject)object, hashMap);
        }
        b.a(operateItem, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object2 = SubTabFragment.u;
        int n9 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n9);
        ((a)object).f((String)object2, hashMap);
    }

    private final void G(BaseQuickAdapter baseQuickAdapter, OperateItem operateItem) {
        Object object = new n0(operateItem, this);
        baseQuickAdapter.w1((d)object);
        boolean bl = baseQuickAdapter instanceof t;
        if (bl) {
            object = baseQuickAdapter;
            object = (t)baseQuickAdapter;
            o0 o02 = new o0(this, operateItem);
            ((t)object).F1(o02);
        }
        this.h = baseQuickAdapter;
        this.g = operateItem;
    }

    private static final void H(OperateItem operateItem, SubRankingProvider subRankingProvider, BaseQuickAdapter object, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = operateItem.getRankings();
        object = object != null ? (Subject)object.get(n8) : null;
        rl.h.f((Subject)object, "op_ranking");
        subRankingProvider.F((Subject)object, n8, operateItem);
    }

    private static final Unit I(SubRankingProvider subRankingProvider, OperateItem operateItem, int n8, Subject subject) {
        Intrinsics.h(subject, "subject");
        subRankingProvider.E(subject, n8, operateItem);
        return Unit.a;
    }

    private final void J() {
        t1 t12 = this.f;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.f = null;
    }

    public static /* synthetic */ void y(OperateItem operateItem, SubRankingProvider subRankingProvider, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubRankingProvider.H(operateItem, subRankingProvider, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ Unit z(SubRankingProvider subRankingProvider, OperateItem operateItem, int n8, Subject subject) {
        return SubRankingProvider.I(subRankingProvider, operateItem, n8, subject);
    }

    public void C(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        int n9;
        Object object2;
        int n92;
        float f9;
        float f10;
        Intrinsics.h(object, "helper");
        List list2 = "item";
        Intrinsics.h(operateItem, (String)((Object)list2));
        int n10 = R$id.sub_operation_ranking_title;
        String string2 = operateItem.getTitle();
        ((BaseViewHolder)object).setText(n10, string2);
        n10 = R$id.sub_operation_ranking_recycler;
        object = (RecyclerView)((BaseViewHolder)object).getView(n10);
        n10 = ((RecyclerView)object).getItemDecorationCount();
        if (n10 == 0) {
            f10 = 4.0f;
            n10 = a0.a(f10);
            f9 = 12.0f;
            n92 = a0.a(f9);
            object2 = new SubRankingProvider$a(n10, n92);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        list2 = operateItem.getRankings();
        n92 = 0;
        f9 = 0.0f;
        string2 = null;
        if (list2 != null) {
            n10 = list2.size();
        } else {
            n10 = 0;
            list2 = null;
            f10 = 0.0f;
        }
        object2 = HomeTabId.Companion;
        Collection collection = this.e;
        int n11 = 1;
        boolean n12 = ((HomeTabId$a)object2).h((Integer)((Object)collection), n11 != 0);
        int n13 = 0;
        collection = null;
        if (n12 && (object2 = operateItem.getRankingData()) != null && (object2 = ((RankingData)object2).getPerRow()) != null && (n9 = ((Integer)object2).intValue()) == (n8 = 2)) {
            Context context = this.k();
            object2 = new NpaGridLayoutManager(context, n8);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            n8 = this.e;
            object2 = new t(0, n8, n11, null);
            List context2 = operateItem.getRankings();
            if (context2 != null) {
                n13 = n10 % 2;
                collection = context2.subList(0, n10 -= n13);
            }
            collection = collection;
            ((BaseQuickAdapter)object2).n1(collection);
        } else {
            Context context = this.k();
            n8 = 3;
            object2 = new NpaGridLayoutManager(context, n8);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
            object2 = operateItem.getRankings();
            if (object2 != null) {
                n13 = n10 % 3;
                collection = object2.subList(0, n10 -= n13);
            }
            if (collection == null || (list2 = CollectionsKt.U0(collection = (Collection)collection)) == null) {
                list2 = new List();
            }
            object2 = new RankingAdapter(list2);
        }
        this.G((BaseQuickAdapter)object2, operateItem);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
    }

    public int l() {
        return PostItemType.OP_RANKING.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_ranking;
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.D();
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.J();
    }
}

