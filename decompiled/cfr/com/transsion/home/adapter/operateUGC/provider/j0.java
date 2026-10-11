/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.VerticalContentUGCAdapter;
import com.transsion.home.adapter.operateUGC.provider.g0;
import com.transsion.home.adapter.operateUGC.provider.h0;
import com.transsion.home.adapter.operateUGC.provider.i0;
import com.transsion.home.adapter.operateUGC.provider.j0$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import ig.a;
import il.b;
import java.util.Collection;
import java.util.Map;
import jg.c;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class j0
extends BaseItemProvider {
    public static final j0$a f;
    public static final int g;
    private final int e;

    static {
        j0$a j0$a;
        f = j0$a = new j0$a(null);
        g = 8;
    }

    public j0(int n8) {
        this.e = n8;
    }

    public static /* synthetic */ void A(Function0 function0, View view) {
        j0.D(function0, view);
    }

    private static final Unit C(OperateItem object, j0 j02) {
        int n8;
        String string2 = ((OperateItem)object).getDeepLink();
        if (string2 != null && (n8 = string2.length()) != 0) {
            j02.G((OperateItem)object);
            object = ((OperateItem)object).getDeepLink();
            if (object != null) {
                int n9 = 1;
                n8 = 0;
                string2 = null;
                k.h((String)object, null, n9, null);
            }
        }
        return Unit.a;
    }

    private static final void D(Function0 function0, View view) {
        function0.invoke();
    }

    private static final void E(Function0 function0, View view) {
        function0.invoke();
    }

    private final void F(OperateItem object) {
        Object object2 = TuplesKt.a("module_name", "all");
        Object object3 = this.g();
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            int n8 = object3.indexOf(object);
            object3 = n8;
        } else {
            boolean bl = false;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        object3 = TuplesKt.a("position", object3);
        Object object4 = ((OperateItem)object).getTitle();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("title", object4);
        Object object5 = String.valueOf(this.e);
        object5 = TuplesKt.a("tabId", object5);
        Pair[] pairArray = new Pair[]{object2, object3, object4, object5};
        object2 = MapsKt.m(pairArray);
        b.a((OperateItem)object, (Map)object2);
        object = i.a;
        object3 = SubTabFragment.u;
        int n9 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((i)object).D((String)object3, (Map)object2);
    }

    private final void G(OperateItem object) {
        Object object2 = TuplesKt.a("module_name", "all");
        Object object3 = this.g();
        if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
            int n8 = object3.indexOf(object);
            object3 = n8;
        } else {
            boolean bl = false;
            object3 = null;
        }
        object3 = String.valueOf(object3);
        object3 = TuplesKt.a("position", object3);
        Object object4 = ((OperateItem)object).getTitle();
        if (object4 == null) {
            object4 = "";
        }
        object4 = TuplesKt.a("title", object4);
        Object object5 = String.valueOf(this.e);
        object5 = TuplesKt.a("tabId", object5);
        Pair[] pairArray = new Pair[]{object2, object3, object4, object5};
        object2 = MapsKt.m(pairArray);
        b.a((OperateItem)object, (Map)object2);
        object = i.a;
        object3 = SubTabFragment.u;
        int n9 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((i)object).p((String)object3, (Map)object2);
    }

    public static /* synthetic */ Unit y(OperateItem operateItem, j0 j02) {
        return j0.C(operateItem, j02);
    }

    public static /* synthetic */ void z(Function0 function0, View view) {
        j0.E(function0, view);
    }

    public void B(BaseViewHolder object, OperateItem operateItem) {
        int n8;
        int n9;
        int n10;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        Object object2 = new g0(operateItem, this);
        int n11 = R$id.tvProviderVerticalTitle;
        Object object3 = (TextView)((BaseViewHolder)object).getView(n11);
        Object object4 = new h0((Function0)object2);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        n11 = R$id.tvProviderVerticalMore;
        object3 = (TextView)((BaseViewHolder)object).getView(n11);
        object4 = operateItem.getDeepLink();
        if (object4 != null && (n10 = object4.length()) != 0) {
            c.k((View)object3);
        } else {
            c.g((View)object3);
        }
        object4 = new i0((Function0)object2);
        ((View)object3).setOnClickListener((View.OnClickListener)object4);
        this.F(operateItem);
        object2 = operateItem.getTitle();
        if (object2 != null && (n9 = object2.length()) != 0) {
            n9 = R$id.tvProviderVerticalTitle;
            object2 = (TextView)((BaseViewHolder)object).getView(n9);
            object3 = operateItem.getTitle();
            ((TextView)object2).setText((CharSequence)object3);
        }
        int n12 = this.e;
        int n13 = 4;
        object4 = object2;
        object2 = new VerticalContentUGCAdapter(operateItem, n12, 0, n13, null);
        n11 = R$id.rvProviderVerticalPost;
        object = (RecyclerView)((BaseViewHolder)object).getView(n11);
        object4 = ((View)object).getContext();
        int n14 = 3;
        object3 = new NpaGridLayoutManager((Context)object4, n14);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        n11 = ((RecyclerView)object).getItemDecorationCount();
        if (n11 == 0) {
            n10 = dk.a.b(8);
            n12 = 0;
            object3 = new a(n10, 0, 0, 0);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object3);
        }
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        object = operateItem.getContentList();
        if (object == null || (object = CollectionsKt.K0((Iterable)object, n8 = object.size() / n14 * n14)) == null) {
            object = CollectionsKt.l();
        }
        object = (Collection)object;
        ((BaseQuickAdapter)object2).n1((Collection)object);
    }

    public int l() {
        return PostItemType.UGC_PORTRAIT_GRID.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_vertical_content;
    }
}

