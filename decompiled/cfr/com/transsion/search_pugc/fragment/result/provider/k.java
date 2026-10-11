/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.fragment.result.provider;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import androidx.recyclerview.widget.RecyclerView$n;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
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
import com.transsion.search_pugc.fragment.result.provider.e;
import com.transsion.search_pugc.fragment.result.provider.f;
import com.transsion.search_pugc.fragment.result.provider.h;
import com.transsion.search_pugc.fragment.result.provider.i;
import com.transsion.search_pugc.fragment.result.provider.j;
import com.transsion.search_pugc.fragment.result.provider.t;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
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
import p6.d;

public final class k
extends BaseItemProvider
implements t {
    private final /* synthetic */ t e;
    private final Lazy f;
    private final Lazy g;
    private final float h;

    public k(t object) {
        Intrinsics.h(object, "reportable");
        this.e = object;
        object = new h();
        this.f = object = LazyKt.b((Function0)object);
        object = new i();
        this.g = object = LazyKt.b((Function0)object);
        this.h = 0.95f;
    }

    public static /* synthetic */ int A() {
        return k.M();
    }

    public static /* synthetic */ void B(View view, ValueAnimator valueAnimator) {
        k.F(view, valueAnimator);
    }

    public static /* synthetic */ void C(SearchResultItem searchResultItem, k k8, BaseViewHolder baseViewHolder, View view) {
        k.J(searchResultItem, k8, baseViewHolder, view);
    }

    public static /* synthetic */ int D() {
        return k.N();
    }

    private final void E(View view, int n8, int n9) {
        ValueAnimator valueAnimator = ValueAnimator.ofInt(n8, n9);
        valueAnimator.setDuration(200L);
        j j8 = new j(view);
        valueAnimator.addUpdateListener(j8);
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

    private static final void H(com.transsion.search_pugc.fragment.result.adapter.a object, k k8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        object = ((ResultCollectItemWrapper)((BaseQuickAdapter)object).getData().get(n8)).a();
        if (object != null) {
            boolean bl = true;
            com.transsion.search_pugc.constant.a.g((UGCVideo)object, bl);
            k8.c((UGCVideo)object, n8);
        }
    }

    private static final boolean I(FooterStretchRecyclerView object, com.transsion.search_pugc.fragment.result.adapter.a object2, Ref$FloatRef object3, Ref$BooleanRef serializable, k object4, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder, View object5, MotionEvent object6) {
        block12: {
            float f9;
            Integer n8;
            View view;
            int n9;
            block9: {
                int n10;
                int n11;
                block10: {
                    String string2;
                    block11: {
                        object5 = ((RecyclerView)object).getLayoutManager();
                        string2 = "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager";
                        Intrinsics.f(object5, string2);
                        object5 = (LinearLayoutManager)object5;
                        n9 = ((BaseQuickAdapter)object2).getItemCount();
                        n11 = 1;
                        view = ((LinearLayoutManager)object5).findViewByPosition(n9 -= n11);
                        int n12 = ((MotionEvent)object6).getAction();
                        n8 = null;
                        if (n12 == 0) break block9;
                        if (n12 == n11) break block10;
                        int n13 = 2;
                        if (n12 == n13) break block11;
                        int n14 = 3;
                        float f10 = 4.2E-45f;
                        if (n12 == n14) break block10;
                        break block12;
                    }
                    boolean bl = ((View)object).canScrollHorizontally(n11);
                    if (!bl && view != null) {
                        float f11 = ((Ref$FloatRef)object3).element;
                        float f12 = ((MotionEvent)object6).getX();
                        f11 -= f12;
                        f12 = 20.0f;
                        n9 = com.blankj.utilcode.util.i.e(f12);
                        double d9 = n11;
                        double d10 = -((double)f11);
                        double d11 = n9;
                        d11 = Math.exp(d10 / d11);
                        n9 = ((k)object4).L();
                        int n15 = ((k)object4).K();
                        int n16 = ((k)object4).L();
                        d10 = (double)(n15 - n16) * (d9 -= d11);
                        n15 = (int)d10;
                        if ((n9 += n15) > (n15 = ((k)object4).K())) {
                            n9 = ((k)object4).K();
                        }
                        n15 = ((k)object4).L();
                        int n17 = ((k)object4).K();
                        int n18 = ((k)object4).L();
                        float f13 = n17 -= n18;
                        float f14 = ((k)object4).h;
                        int n19 = (int)(f13 *= f14);
                        if (n9 < (n15 += n19)) {
                            n11 = 0;
                            string2 = null;
                        }
                        ((Ref$BooleanRef)serializable).element = n11;
                        object3 = view.getLayoutParams();
                        Intrinsics.f(object3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                        object3 = (RecyclerView$n)object3;
                        ((ViewGroup.MarginLayoutParams)object3).width = n9;
                        view.setLayoutParams((ViewGroup.LayoutParams)object3);
                        n15 = ((Ref$BooleanRef)serializable).element ? 1 : 0;
                        serializable = new StringBuilder();
                        object4 = "MOVE dist=";
                        ((StringBuilder)serializable).append((String)object4);
                        ((StringBuilder)serializable).append(f11);
                        ((StringBuilder)serializable).append(", width=");
                        ((StringBuilder)serializable).append(n9);
                        object = ", atMax=";
                        ((StringBuilder)serializable).append((String)object);
                        ((StringBuilder)serializable).append(n15 != 0);
                    }
                    return false;
                }
                object = ((LinearLayoutManager)object5).findViewByPosition(n9);
                n9 = ((Ref$BooleanRef)serializable).element ? 1 : 0;
                if (object != null) {
                    n10 = ((View)object).getWidth();
                    object3 = n10;
                } else {
                    n10 = 0;
                    object3 = null;
                }
                object5 = new StringBuilder();
                object6 = "UP atMax=";
                ((StringBuilder)object5).append((String)object6);
                ((StringBuilder)object5).append(n9 != 0);
                object2 = ", \u5bbd=";
                ((StringBuilder)object5).append((String)object2);
                ((StringBuilder)object5).append(object3);
                if (object != null) {
                    n9 = ((Ref$BooleanRef)serializable).element ? 1 : 0;
                    if (n9 != 0) {
                        object2 = searchResultItem.getCollection();
                        if (object2 != null && (object2 = ((UGCCollection)object2).getVideos()) != null && (object2 = (UGCVideo)CollectionsKt.k0((List)object2)) != null) {
                            com.transsion.search_pugc.constant.a.h((UGCVideo)object2, false, n11, null);
                        }
                        n9 = baseViewHolder.getBindingAdapterPosition();
                        ((k)object4).d(searchResultItem, n9);
                    }
                    n9 = ((View)object).getWidth();
                    n10 = ((k)object4).L();
                    ((k)object4).E((View)object, n9, n10);
                }
                ((Ref$BooleanRef)serializable).element = false;
                break block12;
            }
            ((Ref$FloatRef)object3).element = f9 = ((MotionEvent)object6).getX();
            ((Ref$BooleanRef)serializable).element = false;
            if (view != null) {
                n9 = view.getWidth();
                n8 = n9;
            }
            object2 = new StringBuilder();
            object3 = "DOWN startX=";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(f9);
            object = " \u521d\u59cb\u5bbd=";
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(n8);
        }
        return false;
    }

    private static final void J(SearchResultItem searchResultItem, k k8, BaseViewHolder baseViewHolder, View object) {
        object = searchResultItem.getCollection();
        if (object != null && (object = ((UGCCollection)object).getVideos()) != null && (object = (UGCVideo)CollectionsKt.k0((List)object)) != null) {
            int n8 = 1;
            com.transsion.search_pugc.constant.a.h((UGCVideo)object, false, n8, null);
        }
        int n9 = baseViewHolder.getBindingAdapterPosition();
        k8.d(searchResultItem, n9);
    }

    private final int K() {
        return ((Number)this.g.getValue()).intValue();
    }

    private final int L() {
        return ((Number)this.f.getValue()).intValue();
    }

    private static final int M() {
        return com.blankj.utilcode.util.i.e(52.0f);
    }

    private static final int N() {
        return com.blankj.utilcode.util.i.e(26.0f);
    }

    private final void O(SearchResultItem iterator) {
        if ((iterator = ((SearchResultItem)((Object)iterator)).getCollection()) != null && (iterator = ((UGCCollection)((Object)iterator)).getVideos()) != null) {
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

    public static /* synthetic */ boolean y(FooterStretchRecyclerView footerStretchRecyclerView, com.transsion.search_pugc.fragment.result.adapter.a a9, Ref$FloatRef ref$FloatRef, Ref$BooleanRef ref$BooleanRef, k k8, SearchResultItem searchResultItem, BaseViewHolder baseViewHolder, View view, MotionEvent motionEvent) {
        return k.I(footerStretchRecyclerView, a9, ref$FloatRef, ref$BooleanRef, k8, searchResultItem, baseViewHolder, view, motionEvent);
    }

    public static /* synthetic */ void z(com.transsion.search_pugc.fragment.result.adapter.a a9, k k8, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        k.H(a9, k8, baseQuickAdapter, view, n8);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void G(BaseViewHolder var1_1, SearchResultItem var2_2) {
        var3_3 = null;
        var4_4 = 1;
        Intrinsics.h(var1_1, "helper");
        Intrinsics.h(var2_2, "item");
        var5_5 = var2_2.getCollection();
        var6_6 = null;
        if (var5_5 != null && (var5_5 = var5_5.getVideos()) != null && (var5_5 = (UGCVideo)CollectionsKt.k0((List)var5_5)) != null) {
            var7_7 = R$id.iv_ic;
            var8_8 = (ImageView)var1_1.getView(var7_7);
            var9_9 = 4;
            UGCVideoTypeKt.i((ImageView)var8_8, (UGCVideo)var5_5, null, var9_9, null);
        } else {
            var10_10 = R$id.iv_ic;
            var7_7 = UGCVideoTypeKt.e(null);
            var1_1.setImageResource(var10_10, var7_7);
        }
        var10_10 = R$id.tv_collection_info;
        var8_8 = var2_2.getCollection();
        if (var8_8 != null && (var8_8 = var8_8.getTitle()) != null) {
            var11_11 = this.k();
            var12_12 = com.transsion.search_pugc.g.h;
            var13_13 /* !! */  = this.k();
            var12_12 = var12_12.a((Context)var13_13 /* !! */ ).e();
            var8_8 = com.transsion.search_pugc.constant.a.d((String)var8_8, (Context)var11_11, (String)var12_12);
        } else {
            var7_7 = 0;
            var8_8 = null;
        }
        var1_1.setText(var10_10, (CharSequence)var8_8);
        var5_5 = new SpannableStringBuilder();
        var8_8 = var2_2.getCollection();
        if (var8_8 != null && (var8_8 = var8_8.getVideoNum()) != null) {
            var7_7 = var8_8.intValue();
            var11_11 = this.k().getResources();
            var14_14 = R$plurals.videos_count_text;
            var13_13 /* !! */  = var7_7;
            var15_15 /* !! */  = new Object[var4_4];
            var15_15 /* !! */ [0] = var13_13 /* !! */ ;
            var8_8 = var11_11.getQuantityString(var14_14, var7_7, var15_15 /* !! */ );
            var5_5.append((CharSequence)var8_8);
        }
        var5_5.append("\ufffc");
        var8_8 = com.transsion.search_pugc.h.a(this.k());
        var9_9 = var5_5.length() - var4_4;
        var14_14 = var5_5.length();
        var16_16 = 33;
        var5_5.setSpan(var8_8, var9_9, var14_14, var16_16);
        var8_8 = var2_2.getCollection();
        if (var8_8 != null && (var8_8 = var8_8.getWatchNum()) != null) {
            var8_8 = com.transsion.search_pugc.constant.a.l((String)var8_8);
        } else {
            var7_7 = 0;
            var8_8 = null;
        }
        var11_11 = this.k();
        var14_14 = R$string.views;
        var11_11 = var11_11.getString(var14_14);
        var12_12 = new StringBuilder();
        var12_12.append((String)var8_8);
        var12_12.append(" ");
        var12_12.append((String)var11_11);
        var8_8 = var12_12.toString();
        var5_5.append((CharSequence)var8_8);
        var7_7 = R$id.tv_info;
        ((TextView)var1_1.getView(var7_7)).setText((CharSequence)var5_5);
        var10_10 = R$id.view_into;
        var5_5 = var1_1.getView(var10_10);
        var8_8 = new e(var2_2, this, var1_1);
        var5_5.setOnClickListener((View.OnClickListener)var8_8);
        var10_10 = R$id.rv;
        var5_5 = (FooterStretchRecyclerView)var1_1.getView(var10_10);
        var11_11 = var5_5.getContext();
        var8_8 = new LinearLayoutManager((Context)var11_11, 0, false);
        var5_5.setLayoutManager((RecyclerView$m)var8_8);
        var12_12 = new com.transsion.search_pugc.fragment.result.adapter.a((boolean)var4_4);
        var8_8 = var2_2.getCollection();
        if (var8_8 != null) {
            var8_8 = var8_8.getVideos();
        } else {
            var7_7 = 0;
            var8_8 = null;
        }
        var11_11 = var8_8;
        var11_11 = (Collection)var8_8;
        var16_16 = 5;
        if (var11_11 == null || (var9_9 = (int)var11_11.isEmpty()) != 0) ** GOTO lbl-1000
        if (var8_8 != null) {
            var9_9 = var8_8.size();
        } else {
            var9_9 = 0;
            var11_11 = null;
        }
        if (var9_9 > var16_16) {
            var9_9 = var4_4;
        } else lbl-1000:
        // 2 sources

        {
            var9_9 = 0;
            var11_11 = null;
        }
        if (var9_9 != 0) {
            if (var8_8 != null) {
                var8_8 = var8_8.subList(0, var16_16);
            } else {
                var7_7 = 0;
                var8_8 = null;
            }
        }
        if (var8_8 != null && (var3_3 = com.transsion.search_pugc.constant.a.k((List)var8_8)) != null && (var3_3 = CollectionsKt.U0((Collection)var3_3)) != null) {
            if (var9_9 != 0) {
                var13_13 /* !! */  = ResultCollectItemWrapper$Type.FOOTER;
                var8_8 = new ResultCollectItemWrapper(null, (ResultCollectItemWrapper$Type)var13_13 /* !! */ , var4_4, null);
                var3_3.add(var8_8);
            }
            var6_6 = var3_3;
        }
        var6_6 = (Collection)var6_6;
        var12_12.n1((Collection)var6_6);
        var3_3 = new f((com.transsion.search_pugc.fragment.result.adapter.a)var12_12, this);
        var12_12.w1((d)var3_3);
        var5_5.setAdapter((RecyclerView$Adapter)var12_12);
        var13_13 /* !! */  = new Ref$FloatRef();
        var15_15 /* !! */  = new Ref$BooleanRef();
        if (var9_9 != 0) {
            var8_8 = var3_3;
            var11_11 = var5_5;
            var3_3 = new com.transsion.search_pugc.fragment.result.provider.g((FooterStretchRecyclerView)var5_5, (com.transsion.search_pugc.fragment.result.adapter.a)var12_12, (Ref$FloatRef)var13_13 /* !! */ , (Ref$BooleanRef)var15_15 /* !! */ , this, var2_2, var1_1);
            var5_5.setOnTouchListener((View.OnTouchListener)var3_3);
        }
        this.O(var2_2);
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
        return SearchType.UGC_COLLECTION.ordinal();
    }

    public int m() {
        return R$layout.provider_result_collection;
    }
}

