/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.MovieRankUGCAdapter;
import com.transsion.home.adapter.operateUGC.provider.m;
import com.transsion.home.adapter.operateUGC.provider.n;
import com.transsion.home.adapter.operateUGC.provider.o;
import com.transsion.home.adapter.operateUGC.provider.p$a;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import hj.i;
import ig.f;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class p
extends BaseItemProvider {
    private final int e;
    private final boolean f;
    private final Lazy g;

    public p(int n8, boolean bl) {
        this.e = n8;
        this.f = bl;
        Object object = new m();
        this.g = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ p$a A() {
        return p.E();
    }

    private static final void C(p p8, OperateItem operateItem, View view) {
        p8.G(operateItem);
    }

    private static final void D(p p8, OperateItem operateItem, View view) {
        p8.G(operateItem);
    }

    private static final p$a E() {
        p$a p$a = new p$a();
        return p$a;
    }

    private final p$a F() {
        return (p$a)this.g.getValue();
    }

    private final void G(OperateItem object) {
        int n8;
        HashMap<String, String> hashMap = ((OperateItem)object).getDeepLink();
        Object object2 = null;
        if (hashMap != null) {
            n8 = 1;
            k.h((String)((Object)hashMap), null, n8, null);
        }
        if ((hashMap = this.g()) != null && (hashMap = ((BaseQuickAdapter)((Object)hashMap)).getData()) != null) {
            int n9 = hashMap.indexOf(object);
            object2 = n9;
        }
        hashMap = new HashMap<String, String>();
        String string2 = "all";
        hashMap.put("module_name", string2);
        object2 = String.valueOf(object2);
        String string3 = "position";
        hashMap.put(string3, (String)object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", (String)object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", (String)object2);
        b.a((OperateItem)object, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        n8 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n8);
        ((i)object).p((String)object2, hashMap);
    }

    public static /* synthetic */ void y(p p8, OperateItem operateItem, View view) {
        p.C(p8, operateItem, view);
    }

    public static /* synthetic */ void z(p p8, OperateItem operateItem, View view) {
        p.D(p8, operateItem, view);
    }

    public void B(BaseViewHolder hashMap, OperateItem object) {
        MovieRankUGCAdapter movieRankUGCAdapter;
        int n8;
        Intrinsics.h(hashMap, "helper");
        Intrinsics.h(object, "item");
        int n9 = R$id.provider_ugc_common_title;
        Object object2 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n9);
        Object object3 = ((OperateItem)object).getTitle();
        ((TextView)object2).setText((CharSequence)object3);
        int n10 = R$id.provider_ugc_common_more_text;
        object3 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n10);
        Object object4 = ((OperateItem)object).getDeepLink();
        if (object4 != null && (n8 = object4.length()) != 0) {
            c.k((View)object3);
            object4 = new n(this, (OperateItem)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object4);
            object2 = new o(this, (OperateItem)object);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        } else {
            c.h((View)object3);
        }
        n9 = R$id.provider_ugc_common_recycler;
        hashMap = (RecyclerView)((BaseViewHolder)((Object)hashMap)).getView(n9);
        int n11 = this.e;
        int n12 = this.f;
        int n13 = 1;
        object2 = movieRankUGCAdapter;
        object4 = object;
        movieRankUGCAdapter = new MovieRankUGCAdapter(0, (OperateItem)object, n11, n12 != 0, n13, null);
        ((RecyclerView)((Object)hashMap)).setAdapter(movieRankUGCAdapter);
        object3 = this.k();
        n8 = 0;
        float f9 = 0.0f;
        object4 = null;
        object2 = new LinearLayoutManager((Context)object3, 0, false);
        n10 = 1;
        ((RecyclerView$m)object2).setItemPrefetchEnabled(n10 != 0);
        ((RecyclerView)((Object)hashMap)).setLayoutManager((RecyclerView$m)object2);
        object2 = ((RecyclerView)((Object)hashMap)).getRecycledViewPool();
        object3 = this.F();
        Intrinsics.c(object2, object3);
        n9 = ((RecyclerView)((Object)hashMap)).getItemDecorationCount();
        if (n9 == 0) {
            n13 = 2;
            n8 = 0x41000000;
            f9 = 8.0f;
            n11 = 0;
            n12 = 0x41400000;
            float f10 = 12.0f;
            object3 = object2;
            object2 = new f(f9, 0.0f, f10, n13, null);
            ((RecyclerView)((Object)hashMap)).addItemDecoration((RecyclerView$l)object2);
        }
        hashMap = ((OperateItem)object).getContentList();
        movieRankUGCAdapter.n1((Collection)((Object)hashMap));
        hashMap = new HashMap<String, Object>();
        object3 = "all";
        hashMap.put("module_name", object3);
        object2 = this.g();
        if (object2 != null && (object2 = ((BaseQuickAdapter)object2).getData()) != null) {
            n9 = object2.indexOf(object);
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        object2 = String.valueOf(object2);
        object3 = "position";
        hashMap.put((String)object3, object2);
        object2 = ((OperateItem)object).getTitle();
        if (object2 == null) {
            object2 = "";
        }
        hashMap.put("title", object2);
        object2 = String.valueOf(this.e);
        hashMap.put("tabId", object2);
        b.a((OperateItem)object, hashMap);
        object = i.a;
        object2 = SubTabFragment.u;
        n10 = this.e;
        object2 = ((SubTabFragment$a)object2).a(n10);
        ((i)object).D((String)object2, hashMap);
    }

    public int l() {
        return PostItemType.UGC_MOVIE_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_op_common;
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
    }
}

