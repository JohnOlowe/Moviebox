/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$s;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.AppointSubject;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.RankingData;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTvOpRankingAdapter;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView$a;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView$b;
import com.transsion.shorttv.ui.widget.r;
import com.transsion.shorttv.ui.widget.s;
import com.transsion.shorttv.ui.widget.t;
import com.transsion.shorttv.ui.widget.v;
import com.transsion.shorttv.ui.widget.w;
import com.transsion.shorttv.utils.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ks.b;
import ls.a;
import ms.o0;
import p6.d;

public final class ShortTvOpRankingView
extends ConstraintLayout {
    public static final ShortTvOpRankingView$a Companion;
    public static final int MAX_COUNT = 30;
    public static final int VIEW_TYPE_MORE = 100;
    private final String a;
    private final OperateItem b;
    private final int c;
    private final boolean d;
    private final o0 e;
    private ShortTvOpRankingAdapter f;
    private final Lazy g;

    static {
        ShortTvOpRankingView$a shortTvOpRankingView$a;
        Companion = shortTvOpRankingView$a = new ShortTvOpRankingView$a(null);
    }

    public ShortTvOpRankingView(String string2, OperateItem operateItem, int n8, boolean bl, Context context) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, null);
    }

    public ShortTvOpRankingView(String string2, OperateItem operateItem, int n8, boolean bl, Context context, AttributeSet attributeSet) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(operateItem, "item");
        Intrinsics.h(context, "context");
        this(string2, operateItem, n8, bl, context, attributeSet, 0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public ShortTvOpRankingView(String var1_1, OperateItem var2_2, int var3_3, boolean var4_4, Context var5_5, AttributeSet var6_6, int var7_7) {
        var8_8 = this;
        var9_9 = var1_1;
        var10_10 = var2_2;
        var11_11 = var5_5;
        Intrinsics.h(var1_1, "pageName");
        Intrinsics.h(var2_2, "item");
        Intrinsics.h(var5_5, "context");
        var12_12 = var6_6;
        var13_13 = var7_7;
        super(var5_5, var6_6, var7_7);
        this.a = var1_1;
        this.b = var2_2;
        this.c = var3_3;
        var14_14 = var4_4;
        this.d = var4_4;
        var12_12 = new r();
        this.g = var12_12 = LazyKt.b((Function0)var12_12);
        var15_15 = R$layout.short_tv_op_ranking;
        View.inflate(var5_5, var15_15, this);
        var12_12 = o0.a(this);
        Intrinsics.g(var12_12, "bind(...)");
        this.e = var12_12;
        var16_16 = var2_2.getRankingData();
        if (var16_16 == null) ** GOTO lbl-1000
        var13_13 = var16_16.getRankingHorizontal();
        var17_17 = true;
        var18_18 = 1.4E-45f;
        if (var13_13 == var17_17) {
            var19_19 = var17_17;
            var20_20 = var18_18;
        } else lbl-1000:
        // 2 sources

        {
            var19_19 = false;
            var20_20 = 0.0f;
        }
        var16_16 = var12_12.d;
        Intrinsics.g(var16_16, "mainOperationMovieRankTitle");
        var21_21 = var2_2.getTitle();
        var16_16.setText((CharSequence)var21_21);
        var21_21 = var12_12.b;
        Intrinsics.g(var21_21, "mainOperationMovieMoreText");
        var22_22 = var2_2.getDeepLink();
        if (var22_22 != null && (var23_23 = var22_22.length()) != 0) {
            yr.b.e((View)var21_21);
            var22_22 = new s(var8_8, var19_19);
            var16_16.setOnClickListener((View.OnClickListener)var22_22);
            var16_16 = new t(var8_8, var19_19);
            var21_21.setOnClickListener((View.OnClickListener)var16_16);
        } else {
            yr.b.c((View)var21_21);
        }
        var24_24 = var12_12.c;
        Intrinsics.g(var24_24, "mainOperationMovieRankRecycler");
        var26_26 = 1;
        var12_12 = var25_25;
        var17_17 = var3_3;
        var22_22 = var1_1;
        var27_27 = var20_20;
        var14_14 = var4_4;
        var28_28 = var25_25;
        var25_25 = null;
        var8_8.f = var12_12 = new ShortTvOpRankingAdapter(0, var3_3, var1_1, var19_19, (boolean)var4_4, var26_26, null);
        var24_24.setAdapter((RecyclerView$Adapter)var12_12);
        var13_13 = false;
        var12_12 = new LinearLayoutManager(var11_11, 0, false);
        var24_24.setLayoutManager((RecyclerView$m)var12_12);
        var12_12 = var24_24.getRecycledViewPool();
        var16_16 = this.getCustomRecycledViewPool();
        var15_15 = (int)Intrinsics.c(var12_12, var16_16);
        if (var15_15 == 0) {
            var12_12 = this.getCustomRecycledViewPool();
            var24_24.setRecycledViewPool((RecyclerView$s)var12_12);
        }
        if ((var15_15 = var24_24.getItemDecorationCount()) == 0) {
            var14_14 = 2;
            var26_26 = 0;
            var17_17 = 1090519040 != 0;
            var18_18 = 8.0f;
            var23_23 = 0;
            var22_22 = null;
            var27_27 = 12.0f;
            var16_16 = var12_12;
            super(var18_18, 0.0f, var27_27, var14_14, null);
            var24_24.addItemDecoration((RecyclerView$l)var12_12);
        }
        if ((var12_12 = var2_2.getSubjects()) == null) {
            var12_12 = new ArrayList();
        }
        var13_13 = var12_12.size();
        var17_17 = 30 != 0;
        var18_18 = 4.2E-44f;
        if (var13_13 > var17_17) {
            var13_13 = 31 != 0;
            var17_17 = false;
            var18_18 = 0.0f;
            var21_21 = null;
            var12_12 = var12_12.subList(0, (int)var13_13);
        }
        var12_12 = (Collection)var12_12;
        var28_28.n1((Collection)var12_12);
        super(var8_8, var28_28, var19_19);
        var28_28.w1((d)var12_12);
        var12_12 = new HashMap();
        var16_16 = var19_19 != false ? "browse_rank_horiz_more" : "browse_rank_more";
        var12_12.put("event_type", var16_16);
        var16_16 = var2_2.getDeepLink();
        var21_21 = "";
        if (var16_16 == null) {
            var16_16 = var21_21;
        }
        var22_22 = "deepLink";
        var12_12.put(var22_22, var16_16);
        var16_16 = var2_2.getTitle();
        if (var16_16 != null) {
            var21_21 = var16_16;
        }
        var12_12.put("title", var21_21);
        var21_21 = String.valueOf(var3_3);
        var12_12.put("tabId", var21_21);
        i.a(var10_10, var12_12);
        var16_16 = var2_2.getType();
        var21_21 = new StringBuilder();
        var21_21.append((String)var16_16);
        var21_21.append("_RANK_MORE");
        var16_16 = var21_21.toString();
        var21_21 = "opt_type";
        var12_12.put(var21_21, var16_16);
        var16_16 = hj.i.a;
        var16_16.p(var9_9, (Map)var12_12);
        var12_12 = var8_8.f;
        if (var12_12 != null) {
            var12_12.D1(var10_10);
        }
    }

    private final ShortTvOpRankingView$b getCustomRecycledViewPool() {
        return (ShortTvOpRankingView$b)this.g.getValue();
    }

    public static /* synthetic */ void h(ShortTvOpRankingView shortTvOpRankingView, boolean bl, View view) {
        ShortTvOpRankingView.o(shortTvOpRankingView, bl, view);
    }

    public static /* synthetic */ void i(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter shortTvOpRankingAdapter, boolean bl, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvOpRankingView.p(shortTvOpRankingView, shortTvOpRankingAdapter, bl, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void j(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl, View view) {
        ShortTvOpRankingView.t(shortTvOpRankingView, operateItem, bl, view);
    }

    public static /* synthetic */ void k(ShortTvOpRankingView shortTvOpRankingView, boolean bl, View view) {
        ShortTvOpRankingView.n(shortTvOpRankingView, bl, view);
    }

    public static /* synthetic */ ShortTvOpRankingView$b l() {
        return ShortTvOpRankingView.q();
    }

    public static /* synthetic */ void m(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl, View view) {
        ShortTvOpRankingView.u(shortTvOpRankingView, operateItem, bl, view);
    }

    private static final void n(ShortTvOpRankingView shortTvOpRankingView, boolean bl, View object) {
        object = shortTvOpRankingView.b;
        shortTvOpRankingView.r((OperateItem)object, bl);
    }

    private static final void o(ShortTvOpRankingView shortTvOpRankingView, boolean bl, View object) {
        object = shortTvOpRankingView.b;
        shortTvOpRankingView.r((OperateItem)object, bl);
    }

    private static final void p(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter object, boolean bl, BaseQuickAdapter object2, View view, int n8) {
        int n9;
        String string2 = "<unused var>";
        Intrinsics.h(object2, string2);
        Intrinsics.h(view, string2);
        object2 = shortTvOpRankingView.b.getSubjects();
        if (object2 != null) {
            n9 = object2.size();
        } else {
            n9 = 0;
            object2 = null;
        }
        if (n8 >= n9) {
            return;
        }
        object2 = shortTvOpRankingView.b.getSubjects();
        if (object2 != null && (object2 = (AppointSubject)object2.get(n8)) != null) {
            int n10;
            int n11 = ((BaseQuickAdapter)object).getItemViewType(n8);
            if (n11 == (n10 = 100)) {
                object = shortTvOpRankingView.b;
                shortTvOpRankingView.r((OperateItem)object, bl);
            } else {
                object = shortTvOpRankingView.b;
                shortTvOpRankingView.s((Subject)object2, n8, (OperateItem)object, bl);
            }
        }
    }

    private static final ShortTvOpRankingView$b q() {
        ShortTvOpRankingView$b shortTvOpRankingView$b = new ShortTvOpRankingView$b();
        return shortTvOpRankingView$b;
    }

    private final void r(OperateItem object, boolean bl) {
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        CharSequence charSequence = bl ? "click_rank_horiz_more" : "click_rank_more";
        hashMap.put("event_type", charSequence);
        charSequence = ((OperateItem)object).getDeepLink();
        String string2 = "";
        if (charSequence == null) {
            charSequence = string2;
        }
        String string3 = "deepLink";
        hashMap.put(string3, charSequence);
        charSequence = ((OperateItem)object).getTitle();
        if (charSequence != null) {
            string2 = charSequence;
        }
        hashMap.put("title", string2);
        charSequence = String.valueOf(this.c);
        hashMap.put("tabId", charSequence);
        i.a((OperateItem)object, hashMap);
        object = ((OperateItem)object).getType();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object);
        ((StringBuilder)charSequence).append("_RANK_MORE");
        object = ((StringBuilder)charSequence).toString();
        hashMap.put("opt_type", object);
        object = hj.i.a;
        charSequence = this.a;
        ((hj.i)object).p((String)charSequence, hashMap);
    }

    private final void s(Subject object, int n8, OperateItem operateItem, boolean bl) {
        HashMap<Object, String> hashMap = TheRouter.c(ls.a.a.b());
        Object object2 = ((Subject)object).getSubjectId();
        hashMap = ((Navigator)((Object)hashMap)).K("id", (String)object2);
        object2 = ((Subject)object).getOps();
        String string2 = "ops";
        hashMap = ((Navigator)((Object)hashMap)).K(string2, (String)object2);
        object2 = this.getContext();
        int n9 = 2;
        Navigator.x((Navigator)((Object)hashMap), (Context)object2, null, n9, null);
        hashMap = new HashMap<Object, String>();
        String string3 = bl ? "click_rank_horiz_item" : "click_rank_item";
        object2 = "event_type";
        hashMap.put(object2, string3);
        String string4 = String.valueOf(n8);
        hashMap.put("sequence", string4);
        n8 = this.c;
        string4 = String.valueOf(n8);
        string3 = "tabId";
        hashMap.put(string3, string4);
        string4 = ((Subject)object).getOps();
        if (string4 != null) {
            hashMap.put(string2, string4);
        }
        if (operateItem != null) {
            i.a(operateItem, hashMap);
        }
        i.c((Subject)object, hashMap);
        ks.b.a.a();
        object = hj.i.a;
        string4 = this.a;
        ((hj.i)object).p(string4, hashMap);
    }

    private static final void t(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl, View view) {
        shortTvOpRankingView.r(operateItem, bl);
    }

    private static final void u(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl, View view) {
        shortTvOpRankingView.r(operateItem, bl);
    }

    public final void updateData(OperateItem collection) {
        boolean bl;
        int n8;
        boolean bl2;
        boolean bl22;
        Intrinsics.h(collection, "item");
        Object object = this.f;
        if (object != null) {
            ((ShortTvOpRankingAdapter)object).D1((OperateItem)((Object)collection));
        }
        if ((object = ((OperateItem)((Object)collection)).getRankingData()) == null || (bl22 = ((RankingData)object).getRankingHorizontal()) != (bl2 = true)) {
            bl2 = false;
        }
        object = this.e.d;
        Intrinsics.g(object, "mainOperationMovieRankTitle");
        Object object2 = ((OperateItem)((Object)collection)).getTitle();
        ((TextView)object).setText((CharSequence)object2);
        object2 = this.e.b;
        Intrinsics.g(object2, "mainOperationMovieMoreText");
        Object object3 = ((OperateItem)((Object)collection)).getDeepLink();
        if (object3 != null && (n8 = object3.length()) != 0) {
            yr.b.e((View)object2);
            object3 = new v(this, (OperateItem)((Object)collection), bl2);
            ((View)object).setOnClickListener((View.OnClickListener)object3);
            object = new w(this, (OperateItem)((Object)collection), bl2);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        } else {
            yr.b.c((View)object2);
        }
        collection = ((OperateItem)((Object)collection)).getSubjects();
        if (collection == null) {
            collection = new Collection();
        }
        if ((bl = collection.size()) > (bl2 = 30 != 0)) {
            int n9 = 31;
            collection = collection.subList(0, n9);
        }
        if ((object = this.f) != null) {
            ((BaseQuickAdapter)object).n1(collection);
        }
    }
}

