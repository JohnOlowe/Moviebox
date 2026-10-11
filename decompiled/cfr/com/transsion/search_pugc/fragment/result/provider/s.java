/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$n;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$plurals;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search_pugc.bean.SearchResultItem;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.search_pugc.constant.a;
import com.transsion.search_pugc.fragment.result.provider.FooterStretchRecyclerView;
import com.transsion.search_pugc.fragment.result.provider.m;
import com.transsion.search_pugc.fragment.result.provider.n;
import com.transsion.search_pugc.fragment.result.provider.o;
import com.transsion.search_pugc.fragment.result.provider.p;
import com.transsion.search_pugc.fragment.result.provider.q;
import com.transsion.search_pugc.fragment.result.provider.r;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.text.StringsKt;
import p6.d;

public final class s
extends BaseItemProvider
implements t {
    private final /* synthetic */ t e;
    private final Lazy f;
    private final Lazy g;
    private final float h;

    public s(t object) {
        Intrinsics.h(object, "reportable");
        this.e = object;
        object = new m();
        this.f = object = LazyKt.b((Function0)object);
        object = new n();
        this.g = object = LazyKt.b((Function0)object);
        this.h = 0.95f;
    }

    public static /* synthetic */ void A(View view, ValueAnimator valueAnimator) {
        s.F(view, valueAnimator);
    }

    public static /* synthetic */ boolean B(FooterStretchRecyclerView footerStretchRecyclerView, com.transsion.search_pugc.fragment.result.adapter.a a9, Ref$FloatRef ref$FloatRef, Ref$BooleanRef ref$BooleanRef, s s8, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder, View view, MotionEvent motionEvent) {
        return s.J(footerStretchRecyclerView, a9, ref$FloatRef, ref$BooleanRef, s8, searchResultItem, baseViewHolder, view, motionEvent);
    }

    public static /* synthetic */ int C() {
        return s.O();
    }

    public static /* synthetic */ void D(SearchResultItem searchResultItem, s s8, BaseViewHolder baseViewHolder, View view) {
        s.H(searchResultItem, s8, baseViewHolder, view);
    }

    private final void E(View view, int n8, int n9) {
        ValueAnimator valueAnimator = ValueAnimator.ofInt(n8, n9);
        valueAnimator.setDuration(200L);
        r r8 = new r(view);
        valueAnimator.addUpdateListener(r8);
        valueAnimator.start();
    }

    private static final void F(View view, ValueAnimator object) {
        int n8;
        Intrinsics.h(object, "animation");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        layoutParams = (RecyclerView$n)layoutParams;
        object = ((ValueAnimator)object).getAnimatedValue();
        Intrinsics.f(object, "null cannot be cast to non-null type kotlin.Number");
        ((ViewGroup.MarginLayoutParams)layoutParams).width = n8 = ((Number)object).intValue();
        view.setLayoutParams(layoutParams);
    }

    private static final void H(SearchResultItem searchResultItem, s s8, BaseViewHolder baseViewHolder, View object) {
        object = searchResultItem.getVerticalRank();
        if (object != null) {
            String string2 = searchResultItem.getOps();
            com.transsion.search_pugc.constant.a.f((UGCVerticalRank)object, string2);
        }
        int n8 = baseViewHolder.getBindingAdapterPosition();
        s8.d(searchResultItem, n8);
    }

    private static final void I(com.transsion.search_pugc.fragment.result.adapter.a object, s s8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        object = ((ResultCollectItemWrapper)((BaseQuickAdapter)object).getData().get(n8)).a();
        if (object != null) {
            int n9 = 1;
            view = null;
            string2 = null;
            com.transsion.search_pugc.constant.a.h((UGCVideo)object, false, n9, null);
            s8.a((UGCVideo)object, n8);
        }
    }

    private static final boolean J(FooterStretchRecyclerView object, com.transsion.search_pugc.fragment.result.adapter.a object2, Ref$FloatRef object3, Ref$BooleanRef serializable, s object4, SearchResultItem object5, BaseViewHolder object6, View object7, MotionEvent motionEvent) {
        block12: {
            float f9;
            Integer n8;
            View view;
            int n9;
            block9: {
                int n10;
                block10: {
                    int n11;
                    String string2;
                    block11: {
                        object7 = ((RecyclerView)object).getLayoutManager();
                        string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
                        Intrinsics.f(object7, string2);
                        object7 = (LinearLayoutManager)object7;
                        n9 = ((BaseQuickAdapter)object2).getItemCount();
                        n11 = 1;
                        view = ((LinearLayoutManager)object7).findViewByPosition(n9 -= n11);
                        int n12 = motionEvent.getAction();
                        n8 = null;
                        if (n12 == 0) break block9;
                        if (n12 == n11) break block10;
                        int n13 = 2;
                        if (n12 == n13) break block11;
                        int n14 = 3;
                        float f11 = 4.2E-45f;
                        if (n12 == n14) break block10;
                        break block12;
                    }
                    boolean n15 = ((View)object).canScrollHorizontally(n11);
                    if (!n15 && view != null) {
                        float f92 = ((Ref$FloatRef)object3).element;
                        n9 = 0;
                        float f10 = 0.0f;
                        object2 = null;
                        float f11 = f92 - 0.0f;
                        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
                        if (f12 == false) {
                            ((Ref$FloatRef)object3).element = f92 = motionEvent.getX();
                            ((Ref$BooleanRef)serializable).element = false;
                        }
                        f92 = ((Ref$FloatRef)object3).element;
                        f10 = motionEvent.getX();
                        object5 = new StringBuilder();
                        object6 = "startX = ";
                        ((StringBuilder)object5).append((String)object6);
                        ((StringBuilder)object5).append(f92);
                        object = ", event.x= ";
                        ((StringBuilder)object5).append((String)object);
                        ((StringBuilder)object5).append(f10);
                        f92 = ((Ref$FloatRef)object3).element;
                        f10 = motionEvent.getX();
                        f92 -= f10;
                        f10 = 20.0f;
                        n9 = i.e(f10);
                        double d9 = n11;
                        double d10 = -((double)f92);
                        double d11 = n9;
                        d11 = Math.exp(d10 / d11);
                        n9 = super.L();
                        int n102 = super.K();
                        int n12 = super.L();
                        d10 = (double)(n102 - n12) * (d9 -= d11);
                        n102 = (int)d10;
                        n9 += n102;
                        n102 = super.K();
                        if (n9 > n102) {
                            n9 = super.K();
                        }
                        n102 = super.L();
                        int n13 = super.K();
                        int n14 = super.L();
                        float f13 = n13 - n14;
                        float f14 = ((s)object4).h;
                        n13 = (int)(f13 *= f14);
                        if (n9 < (n102 += n13)) {
                            n11 = 0;
                            string2 = null;
                        }
                        ((Ref$BooleanRef)serializable).element = n11;
                        object3 = view.getLayoutParams();
                        object5 = "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams";
                        Intrinsics.f(object3, (String)object5);
                        object3 = (RecyclerView$n)object3;
                        int n16 = super.L();
                        ((ViewGroup.MarginLayoutParams)object3).width = n16 = Math.max(n9, n16);
                        view.setLayoutParams((ViewGroup.LayoutParams)object3);
                        n102 = ((Ref$BooleanRef)serializable).element ? 1 : 0;
                        serializable = new StringBuilder();
                        object4 = "MOVE dist=";
                        ((StringBuilder)serializable).append((String)object4);
                        ((StringBuilder)serializable).append(f92);
                        ((StringBuilder)serializable).append(", width=");
                        ((StringBuilder)serializable).append(n9);
                        object = ", atMax=";
                        ((StringBuilder)serializable).append((String)object);
                        ((StringBuilder)serializable).append(n102 != 0);
                    }
                    return false;
                }
                object = ((LinearLayoutManager)object7).findViewByPosition(n9);
                n9 = ((Ref$BooleanRef)serializable).element ? 1 : 0;
                if (object != null) {
                    n10 = ((View)object).getWidth();
                    n8 = n10;
                }
                object3 = new StringBuilder();
                object7 = "UP atMax=";
                ((StringBuilder)object3).append((String)object7);
                ((StringBuilder)object3).append(n9 != 0);
                object2 = ", \u5bbd=";
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(n8);
                if (object != null) {
                    n9 = ((Ref$BooleanRef)serializable).element;
                    if (n9 != 0) {
                        object2 = ((SearchResultItem)object5).getVerticalRank();
                        if (object2 != null) {
                            object3 = ((SearchResultItem)object5).getOps();
                            com.transsion.search_pugc.constant.a.f((UGCVerticalRank)object2, (String)object3);
                        }
                        n9 = ((RecyclerView$b0)object6).getBindingAdapterPosition();
                        ((s)object4).d((SearchResultItem)object5, n9);
                    }
                    n9 = ((View)object).getWidth();
                    n10 = super.L();
                    super.E((View)object, n9, n10);
                }
                ((Ref$BooleanRef)serializable).element = false;
                break block12;
            }
            ((Ref$FloatRef)object3).element = f9 = motionEvent.getX();
            ((Ref$BooleanRef)serializable).element = false;
            if (view != null) {
                n9 = view.getWidth();
                n8 = n9;
            }
            object2 = new StringBuilder();
            object3 = "--------------------------------DOWN startX=";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(f9);
            object = " \u521d\u59cb\u5bbd=";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(n8);
        }
        return false;
    }

    private final int K() {
        return ((Number)this.g.getValue()).intValue();
    }

    private final int L() {
        return ((Number)this.f.getValue()).intValue();
    }

    private final SpannableStringBuilder M(String string2, String string3, int n8) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
        int n9 = 6;
        Object object = string2;
        int n10 = StringsKt.o0(string2, string3, 0, false, n9, null);
        if (n10 >= 0) {
            int n11 = string3.length() + n10;
            object = new ForegroundColorSpan(n8);
            n8 = 33;
            spannableStringBuilder.setSpan(object, n10, n11, n8);
        }
        return spannableStringBuilder;
    }

    private static final int N() {
        return i.e(52.0f);
    }

    private static final int O() {
        return i.e(26.0f);
    }

    private final void P(SearchResultItem iterator) {
        if ((iterator = ((SearchResultItem)((Object)iterator)).getVerticalRank()) != null && (iterator = ((UGCVerticalRank)((Object)iterator)).getVideos()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n8 = 0;
            while (bl = iterator.hasNext()) {
                Object object = iterator.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object = (UGCVideo)object;
                this.e((UGCVideo)object, n8);
                n8 = n9;
            }
        }
    }

    public static /* synthetic */ int y() {
        return s.N();
    }

    public static /* synthetic */ void z(com.transsion.search_pugc.fragment.result.adapter.a a9, s s8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        s.I(a9, s8, baseQuickAdapter, view, n8);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void G(BaseViewHolder var1_1, SearchResultItem var2_2) {
        var3_3 /* !! */  = null;
        var4_4 = 1;
        Intrinsics.h(var1_1, "helper");
        var5_5 = "item";
        Intrinsics.h(var2_2, (String)var5_5);
        var6_6 = R$id.tv_collection_info;
        var7_7 = this.k();
        var8_8 = R$string.collection;
        var7_7 = var7_7.getString(var8_8);
        var9_9 = var2_2.getVerticalRank();
        var10_10 = null;
        if (var9_9 != null) {
            var9_9 = var9_9.getTitle();
        } else {
            var8_8 = 0;
            var9_9 = null;
        }
        var11_11 /* !! */  = new StringBuilder();
        var11_11 /* !! */ .append((String)var7_7);
        var11_11 /* !! */ .append(" \u2022 ");
        var11_11 /* !! */ .append((String)var9_9);
        var7_7 = var11_11 /* !! */ .toString();
        var9_9 = var2_2.getVerticalRank();
        if (var9_9 != null && (var9_9 = var9_9.getTitle()) != null) {
            var11_11 /* !! */  = this.k();
            var12_12 = com.transsion.search_pugc.g.h;
            var13_13 /* !! */  = this.k();
            var12_12 = var12_12.a((Context)var13_13 /* !! */ ).e();
            var9_9 = com.transsion.search_pugc.constant.a.d((String)var9_9, (Context)var11_11 /* !! */ , (String)var12_12);
        } else {
            var8_8 = 0;
            var9_9 = null;
        }
        var9_9 = String.valueOf(var9_9);
        var11_11 /* !! */  = this.k();
        var14_14 = R$color.white;
        var15_15 = var11_11 /* !! */ .getColor(var14_14);
        var7_7 = this.M((String)var7_7, (String)var9_9, var15_15);
        var1_1.setText(var6_6, (CharSequence)var7_7);
        var5_5 = new SpannableStringBuilder();
        var7_7 = var2_2.getVerticalRank();
        if (var7_7 != null && (var7_7 = var7_7.getCount()) != null) {
            var16_16 = var7_7.intValue();
            var9_9 = this.k().getResources();
            var15_15 = R$plurals.videos_count_text;
            var12_12 = var16_16;
            var13_13 /* !! */  = new Object[var4_4];
            var13_13 /* !! */ [0] = var12_12;
            var7_7 = var9_9.getQuantityString(var15_15, var16_16, var13_13 /* !! */ );
            var5_5.append((CharSequence)var7_7);
        }
        var16_16 = R$id.tv_info;
        ((TextView)var1_1.getView(var16_16)).setText((CharSequence)var5_5);
        var6_6 = R$id.view_into;
        var5_5 = var1_1.getView(var6_6);
        var7_7 = new o(var2_2, this, var1_1);
        var5_5.setOnClickListener((View.OnClickListener)var7_7);
        var6_6 = R$id.rv;
        var12_12 = var5_5 = var1_1.getView(var6_6);
        var12_12 = (FooterStretchRecyclerView)var5_5;
        var7_7 = var12_12.getContext();
        var5_5 = new LinearLayoutManager((Context)var7_7, 0, false);
        var12_12.setLayoutManager((RecyclerView$m)var5_5);
        var5_5 = new com.transsion.search_pugc.fragment.result.adapter.a(false, var4_4, null);
        var7_7 = var2_2.getVerticalRank();
        if (var7_7 != null) {
            var7_7 = var7_7.getVideos();
        } else {
            var16_16 = 0;
            var7_7 = null;
        }
        var9_9 = var7_7;
        var9_9 = (Collection)var7_7;
        var15_15 = 5;
        if (var9_9 == null || (var8_8 = (int)var9_9.isEmpty()) != 0) ** GOTO lbl-1000
        if (var7_7 != null) {
            var8_8 = var7_7.size();
        } else {
            var8_8 = 0;
            var9_9 = null;
        }
        if (var8_8 >= var15_15) {
            var8_8 = var4_4;
        } else lbl-1000:
        // 2 sources

        {
            var8_8 = 0;
            var9_9 = null;
        }
        if (var8_8 != 0) {
            if (var7_7 != null) {
                var7_7 = var7_7.subList(0, var15_15);
            } else {
                var16_16 = 0;
                var7_7 = null;
            }
        }
        if (var7_7 != null && (var3_3 /* !! */  = com.transsion.search_pugc.constant.a.k((List)var7_7)) != null && (var3_3 /* !! */  = CollectionsKt.U0((Collection)var3_3 /* !! */ )) != null) {
            if (var8_8 != 0) {
                var11_11 /* !! */  = ResultCollectItemWrapper$Type.FOOTER;
                var7_7 = new ResultCollectItemWrapper(null, (ResultCollectItemWrapper$Type)var11_11 /* !! */ , var4_4, null);
                var3_3 /* !! */ .add(var7_7);
            }
            var10_10 = var3_3 /* !! */ ;
        }
        var10_10 = (Collection)var10_10;
        var5_5.n1((Collection)var10_10);
        var3_3 /* !! */  = new p((com.transsion.search_pugc.fragment.result.adapter.a)var5_5, this);
        var5_5.w1((d)var3_3 /* !! */ );
        var12_12.setAdapter((RecyclerView$Adapter)var5_5);
        var7_7 = new Ref$FloatRef();
        var10_10 = new Ref$BooleanRef();
        if (var8_8 != 0) {
            var3_3 /* !! */  = var13_13 /* !! */ ;
            var9_9 = var10_10;
            var10_10 = this;
            var11_11 /* !! */  = var2_2;
            var13_13 /* !! */  = new q((FooterStretchRecyclerView)var12_12, (com.transsion.search_pugc.fragment.result.adapter.a)var5_5, (Ref$FloatRef)var7_7, (Ref$BooleanRef)var9_9, this, var2_2, var1_1);
            var12_12.setOnTouchListener((View.OnTouchListener)var13_13 /* !! */ );
        }
        this.P(var2_2);
    }

    public void a(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.a(uGCVideo, n8);
    }

    public void c(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.c(uGCVideo, n8);
    }

    public void d(SearchResultItem searchResultItem, int n8) {
        Intrinsics.h(searchResultItem, "item");
        this.e.d(searchResultItem, n8);
    }

    public void e(UGCVideo uGCVideo, int n8) {
        Intrinsics.h(uGCVideo, "ugcVideo");
        this.e.e(uGCVideo, n8);
    }

    public int l() {
        return SearchType.VERTICAL_RANK.ordinal();
    }

    public int m() {
        return R$layout.provider_result_collection;
    }
}

