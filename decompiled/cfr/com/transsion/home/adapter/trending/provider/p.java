/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import ak.k;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.adapter.OpMovieRankAdapter;
import com.transsion.home.adapter.trending.provider.m;
import com.transsion.home.adapter.trending.provider.n;
import com.transsion.home.adapter.trending.provider.p$a;
import com.transsion.home.bean.AppointSubject;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import ig.f;
import il.b;
import java.util.Collection;
import java.util.HashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import p6.d;
import rl.h;

public final class p
extends BaseItemProvider {
    public static final p$a i;
    public static final int j;
    private final int e;
    private final com.transsion.home.preload.b f;
    private final boolean g;
    private final boolean h;

    static {
        p$a p$a;
        i = p$a = new p$a(null);
        j = 8;
    }

    public p(int n8, com.transsion.home.preload.b b9, boolean bl, boolean bl2) {
        this.e = n8;
        this.f = b9;
        this.g = bl;
        this.h = bl2;
    }

    public static /* synthetic */ void A(p p8, OperateItem operateItem, boolean bl, View view) {
        p.C(p8, operateItem, bl, view);
    }

    private static final void C(p p8, OperateItem operateItem, boolean bl, View view) {
        p8.F(operateItem, bl);
    }

    private static final void D(p p8, OperateItem operateItem, boolean bl, View view) {
        p8.F(operateItem, bl);
    }

    private static final void E(OperateItem operateItem, OpMovieRankAdapter opMovieRankAdapter, p p8, boolean bl, BaseQuickAdapter object, View view, int n8) {
        int n9;
        String string2 = "<unused var>";
        Intrinsics.h(object, string2);
        Intrinsics.h(view, string2);
        object = operateItem.getSubjects();
        if (object != null) {
            n9 = object.size();
        } else {
            n9 = 0;
            object = null;
        }
        if (n8 >= n9) {
            return;
        }
        object = operateItem.getSubjects();
        if (object != null && (object = (AppointSubject)object.get(n8)) != null) {
            int n10;
            int n11 = opMovieRankAdapter.getItemViewType(n8);
            if (n11 == (n10 = 100)) {
                p8.F(operateItem, bl);
            } else {
                p8.G((Subject)object, n8, operateItem, bl);
            }
        }
    }

    private final void F(OperateItem object, boolean bl) {
        int n8;
        HashMap<String, String> hashMap = ((OperateItem)object).getDeepLink();
        int n9 = 0;
        Object object2 = null;
        if (hashMap != null) {
            int n10 = 1;
            k.h((String)((Object)hashMap), null, n10, null);
        }
        if ((hashMap = this.g()) != null && (hashMap = ((BaseQuickAdapter)((Object)hashMap)).getData()) != null) {
            n8 = hashMap.indexOf(object);
            object2 = n8;
        }
        if ((n8 = this.g) != 0) {
            hashMap = new HashMap<String, String>();
            Object c9 = bl ? "click_rank_horiz_more" : "click_rank_more";
            String string2 = "event_type";
            hashMap.put(string2, (String)c9);
            c9 = String.valueOf(object2);
            hashMap.put("sequence", (String)c9);
            c9 = ((OperateItem)object).getDeepLink();
            object2 = "";
            if (c9 == null) {
                c9 = object2;
            }
            string2 = "deepLink";
            hashMap.put(string2, (String)c9);
            c9 = ((OperateItem)object).getTitle();
            if (c9 != null) {
                object2 = c9;
            }
            hashMap.put("title", (String)object2);
            int n11 = this.e;
            c9 = String.valueOf(n11);
            object2 = "tabId";
            hashMap.put((String)object2, (String)c9);
            b.a((OperateItem)object, hashMap);
            object = ((OperateItem)object).getType();
            c9 = new StringBuilder();
            ((StringBuilder)c9).append((String)object);
            ((StringBuilder)c9).append("_RANK_MORE");
            object = ((StringBuilder)c9).toString();
            hashMap.put("opt_type", (String)object);
            object = com.transsion.baselib.helper.a.a;
            c9 = SubTabFragment.u;
            n9 = this.e;
            c9 = ((SubTabFragment$a)c9).a(n9);
            ((a)object).f((String)c9, hashMap);
        } else {
            rl.c c9 = rl.c.a;
            c9.i((OperateItem)object, (Integer)object2);
        }
    }

    private final void G(Subject object, int n8, OperateItem operateItem, boolean bl) {
        HashMap<String, String> hashMap = "opt_movie_rank";
        rl.h.f((Subject)object, (String)((Object)hashMap));
        boolean bl2 = this.g;
        if (bl2) {
            hashMap = new HashMap<String, String>();
            String string2 = bl ? "click_rank_horiz_item" : "click_rank_item";
            String string3 = "event_type";
            hashMap.put(string3, string2);
            Object object2 = String.valueOf(n8);
            hashMap.put("sequence", (String)object2);
            n8 = this.e;
            object2 = String.valueOf(n8);
            string2 = "tabId";
            hashMap.put(string2, (String)object2);
            if (operateItem != null) {
                b.a(operateItem, hashMap);
            }
            b.e((Subject)object, hashMap);
            object = com.transsion.baselib.helper.a.a;
            object2 = SubTabFragment.u;
            int n9 = this.e;
            object2 = ((SubTabFragment$a)object2).a(n9);
            ((a)object).f((String)object2, hashMap);
        } else {
            rl.c c9 = rl.c.a;
            c9.h((Subject)object, n8, operateItem);
        }
    }

    public static /* synthetic */ void y(p p8, OperateItem operateItem, boolean bl, View view) {
        p.D(p8, operateItem, bl, view);
    }

    public static /* synthetic */ void z(OperateItem operateItem, OpMovieRankAdapter opMovieRankAdapter, p p8, boolean bl, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        p.E(operateItem, opMovieRankAdapter, p8, bl, baseQuickAdapter, view, n8);
    }

    public void B(BaseViewHolder hashMap, OperateItem object) {
        Object object2;
        OpMovieRankAdapter opMovieRankAdapter;
        int n8;
        int n9;
        Intrinsics.h(hashMap, "helper");
        Intrinsics.h(object, "item");
        Object object3 = ((OperateItem)object).getRankingData();
        int n10 = 1;
        float f9 = Float.MIN_VALUE;
        String string2 = null;
        if (object3 != null && (n9 = ((RankingData)object3).getRankingHorizontal()) == n10) {
            n9 = n10;
        } else {
            n9 = 0;
            object3 = null;
        }
        int n11 = R$id.main_operation_movie_rank_title;
        Object object4 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n11);
        Object object5 = ((OperateItem)object).getTitle();
        ((TextView)object4).setText((CharSequence)object5);
        int n12 = R$id.main_operation_movie_more_text;
        object5 = (TextView)((BaseViewHolder)((Object)hashMap)).getView(n12);
        Object object6 = ((OperateItem)object).getDeepLink();
        if (object6 != null && (n8 = object6.length()) != 0) {
            c.k((View)object5);
            object6 = new m(this, (OperateItem)object, n9 != 0);
            ((View)object4).setOnClickListener((View.OnClickListener)object6);
            object4 = new n(this, (OperateItem)object, n9 != 0);
            ((View)object5).setOnClickListener((View.OnClickListener)object4);
        } else {
            c.h((View)object5);
        }
        n11 = R$id.main_operation_movie_rank_recycler;
        hashMap = (RecyclerView)((BaseViewHolder)((Object)hashMap)).getView(n11);
        int n13 = this.g;
        int n14 = this.e;
        boolean bl = this.h;
        int n15 = 1;
        n12 = 0;
        float f10 = 0.0f;
        object4 = opMovieRankAdapter;
        object6 = object;
        opMovieRankAdapter = new OpMovieRankAdapter(0, (OperateItem)object, n13 != 0, n14, n9 != 0, bl, n15, null);
        ((RecyclerView)((Object)hashMap)).setAdapter(opMovieRankAdapter);
        object5 = this.k();
        object4 = new LinearLayoutManager((Context)object5, 0, false);
        ((RecyclerView$m)object4).setItemPrefetchEnabled(n10 != 0);
        ((RecyclerView)((Object)hashMap)).setLayoutManager((RecyclerView$m)object4);
        n10 = ((RecyclerView)((Object)hashMap)).getItemDecorationCount();
        if (n10 == 0) {
            n14 = 2;
            n12 = 0x41000000;
            f10 = 8.0f;
            n8 = 0;
            object6 = null;
            n13 = 0x41400000;
            float f11 = 12.0f;
            object4 = object2;
            object2 = new f(f10, 0.0f, f11, n14, null);
            ((RecyclerView)((Object)hashMap)).addItemDecoration((RecyclerView$l)object2);
        }
        if ((hashMap = ((OperateItem)object).getSubjects()) == null) {
            hashMap = new HashMap<Object, Object>();
        }
        if ((n10 = hashMap.size()) > (n11 = 30)) {
            n10 = 31;
            f9 = 4.3E-44f;
            hashMap = hashMap.subList(0, n10);
        }
        hashMap = (Collection)((Object)hashMap);
        opMovieRankAdapter.n1((Collection)((Object)hashMap));
        hashMap = new HashMap<Object, Object>((OperateItem)object, opMovieRankAdapter, this, n9 != 0);
        opMovieRankAdapter.w1((d)((Object)hashMap));
        boolean bl2 = this.g;
        if (bl2) {
            hashMap = new HashMap<Object, Object>();
            object3 = n9 != 0 ? "browse_rank_horiz_more" : "browse_rank_more";
            object2 = "event_type";
            hashMap.put(object2, object3);
            object3 = this.g();
            if (object3 != null && (object3 = ((BaseQuickAdapter)object3).getData()) != null) {
                n9 = object3.indexOf(object);
                object3 = n9;
            } else {
                n9 = 0;
                object3 = null;
            }
            object3 = String.valueOf(object3);
            hashMap.put("sequence", object3);
            object3 = ((OperateItem)object).getDeepLink();
            object2 = "";
            if (object3 == null) {
                object3 = object2;
            }
            string2 = "deepLink";
            hashMap.put(string2, object3);
            object3 = ((OperateItem)object).getTitle();
            if (object3 != null) {
                object2 = object3;
            }
            hashMap.put("title", object2);
            n9 = this.e;
            object3 = String.valueOf(n9);
            object2 = "tabId";
            hashMap.put(object2, object3);
            b.a((OperateItem)object, hashMap);
            object = ((OperateItem)object).getType();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object);
            ((StringBuilder)object3).append("_RANK_MORE");
            object = ((StringBuilder)object3).toString();
            hashMap.put("opt_type", object);
            object = com.transsion.baselib.helper.a.a;
            object3 = SubTabFragment.u;
            n10 = this.e;
            object3 = ((SubTabFragment$a)object3).a(n10);
            ((a)object).e((String)object3, hashMap);
        }
    }

    public int l() {
        return PostItemType.OP_SUBJECTS_MOVIE.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_op_movie_rank;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        boolean bl;
        Intrinsics.h(object, "parent");
        Object object2 = this.f;
        if (object2 != null && !(bl = object2.a()) && (object2 = this.f.c()) != null) {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string2 = "MainXMLPreload";
            String string3 = "subjectOpView";
            a$a.f(a$a, string2, string3, false, n9, null);
            object2 = this.f.c();
            if (object2 == null) {
                object = super.r((ViewGroup)object, n8);
            } else {
                n8 = -1;
                int n10 = -2;
                object = new FrameLayout.LayoutParams(n8, n10);
                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
                object = new BaseViewHolder((View)object2);
            }
        } else {
            object = super.r((ViewGroup)object, n8);
        }
        return object;
    }
}

