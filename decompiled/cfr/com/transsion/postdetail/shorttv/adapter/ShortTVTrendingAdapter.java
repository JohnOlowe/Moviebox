/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.adapter;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tn.lib.widget.R$color;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.shorttv.adapter.ShortTVTrendingAdapter$loadBuiltInCover$1;
import com.transsion.postdetail.shorttv.adapter.a;
import com.transsion.postdetail.shorttv.adapter.b;
import com.transsnet.downloader.R$string;
import ej.f;
import ej.f$a;
import ej.f$b;
import ig.d;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class ShortTVTrendingAdapter
extends BaseQuickAdapter
implements r6.i {
    private final String F;
    private final boolean G;

    public ShortTVTrendingAdapter(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        int n8 = R$layout.item_short_tv_trending;
        super(n8, null, 2, null);
        this.F = string2;
        this.G = bl;
    }

    public static /* synthetic */ void B1(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTVTrendingAdapter.D1(baseViewHolder, baseQuickAdapter, view, n8);
    }

    private static final void D1(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        baseViewHolder.itemView.performClick();
    }

    private final void E1(AppCompatImageView appCompatImageView, Subject subject) {
        n0 n02 = o0.a(y0.c());
        ShortTVTrendingAdapter$loadBuiltInCover$1 shortTVTrendingAdapter$loadBuiltInCover$1 = new ShortTVTrendingAdapter$loadBuiltInCover$1(subject, appCompatImageView, null);
        i.d(n02, null, null, shortTVTrendingAdapter$loadBuiltInCover$1, 3, null);
    }

    private final void F1(AppCompatImageView appCompatImageView, Subject object) {
        Object object2 = f.a;
        Object object3 = appCompatImageView.getContext();
        Intrinsics.g(object3, "getContext(...)");
        object2 = ((f$a)object2).m((Context)object3);
        object3 = ((Subject)object).getCover();
        Object object4 = "";
        if (object3 == null || (object3 = ((Cover)object3).getUrl()) == null) {
            object3 = object4;
        }
        object2 = ((f$b)object2).g((String)object3);
        int n8 = R$color.module_04;
        object2 = ((f$b)object2).i(n8);
        if ((object = ((Subject)object).getCover()) != null && (object = ((Cover)object).getThumbnail()) != null) {
            object4 = object;
        }
        ((f$b)object2).l((String)object4).d(appCompatImageView);
    }

    protected void C1(BaseViewHolder object, Subject object2) {
        int n8;
        Object object3;
        int n9;
        Intrinsics.h(object, "holder");
        Intrinsics.h(object2, "item");
        Object object4 = ((Subject)object2).getNonAdDelegate();
        int n10 = 8;
        Object object5 = null;
        if (object4 != null) {
            int n11 = R$id.flAdContainer;
            ((FrameLayout)((BaseViewHolder)object).getView(n11)).setVisibility(0);
            n11 = R$id.group;
            ((Group)((BaseViewHolder)object).getView(n11)).setVisibility(n10);
            object4 = cy.b.a;
            Object object6 = this.getContext();
            object5 = ((Subject)object2).getNonAdDelegate();
            boolean bl = false;
            float f9 = 0.0f;
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
            object5 = object5 != null ? ((AbsAdBidding)object5).getSceneId() : null;
            object4 = ((cy.b)object4).a((Context)object6, (String)object5);
            n10 = R$id.flAdContainer;
            object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n10);
            if (object != null) {
                object6 = ((Subject)object2).getNonAdDelegate();
                if ((object2 = ((Subject)object2).getNonAdDelegate()) != null) {
                    biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
                }
                ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object6, (r)object4, biddingIntermediateMaterialBean);
            }
            return;
        }
        int n12 = R$id.flAdContainer;
        ((FrameLayout)((BaseViewHolder)object).getView(n12)).setVisibility(n10);
        n12 = R$id.group;
        ((Group)((BaseViewHolder)object).getView(n12)).setVisibility(0);
        n12 = R$id.iv_cover;
        object4 = (AppCompatImageView)((BaseViewHolder)object).getView(n12);
        n10 = ((Subject)object2).getBuiltIn() ? 1 : 0;
        if (n10 != 0) {
            this.E1((AppCompatImageView)object4, (Subject)object2);
        } else {
            this.F1((AppCompatImageView)object4, (Subject)object2);
        }
        n12 = R$id.tv_title;
        object4 = (TextView)((BaseViewHolder)object).getView(n12);
        Object object7 = ((Subject)object2).getTitle();
        ((TextView)object4).setText((CharSequence)object7);
        Object object8 = ((Subject)object2).getTitle();
        Object object9 = ((TextView)object4).getPaint();
        n12 = y.e();
        float f10 = 139.0f;
        int n13 = a0.a(f10);
        int n14 = n12 - n13;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Object object10 = null;
        SpannableStringBuilder spannableStringBuilder = null;
        int n15 = 1065353216;
        float f11 = 1.0f;
        Object object11 = object7;
        object7 = new StaticLayout((CharSequence)object8, (TextPaint)object9, n14, alignment, f11, 0.0f, false);
        n12 = ((StaticLayout)object7).getLineCount();
        n10 = 1;
        if (n12 > n10) {
            n12 = n10;
        } else {
            n12 = 0;
            object4 = null;
        }
        n13 = R$id.tv_type;
        object11 = (TextView)((BaseViewHolder)object).getView(n13);
        object8 = new SpannableStringBuilder();
        object9 = ((Subject)object2).getReleaseDate();
        if (object9 != null && (n9 = object9.length()) != 0) {
            object9 = c0.l(((Subject)object2).getReleaseDate(), "yyyy-MM-dd");
            object3 = Calendar.getInstance();
            ((Calendar)object3).setTime((Date)object9);
            n9 = ((Calendar)object3).get(n10);
            object9 = String.valueOf(n9);
            ((SpannableStringBuilder)object8).append((CharSequence)object9);
        }
        object9 = u.a(((Subject)object2).getGenre(), ",");
        object3 = " \u00b7 ";
        if (object9 != null) {
            int n16 = ((String[])object9).length;
            f11 = 0.0f;
            for (n15 = 0; n15 < n16; ++n15) {
                object10 = object9[n15];
                spannableStringBuilder = ((SpannableStringBuilder)object8).append((CharSequence)object3);
                spannableStringBuilder.append((CharSequence)object10);
            }
        }
        if ((object9 = ((Subject)object2).getCountryName()) != null && (n9 = object9.length()) != 0) {
            object9 = ((SpannableStringBuilder)object8).append((CharSequence)object3);
            object3 = ((Subject)object2).getCountryName();
            ((SpannableStringBuilder)object9).append((CharSequence)object3);
        }
        ((TextView)object11).setText((CharSequence)object8);
        object11 = ((Subject)object2).getTags();
        if (object11 == null) {
            object11 = new ArrayList();
        }
        int n17 = R$id.rv_list;
        object8 = (RecyclerView)((BaseViewHolder)object).getView(n17);
        n9 = object11.isEmpty() ? 1 : 0;
        if (n9 != 0) {
            c.g((View)object8);
        } else {
            object11 = CollectionsKt.U0((Collection)object11);
            object9 = new a((List)object11);
            object11 = new b((BaseViewHolder)object);
            ((BaseQuickAdapter)object9).w1((p6.d)object11);
            object3 = ((View)object8).getContext();
            object11 = new FlexboxLayoutManager((Context)object3);
            ((FlexboxLayoutManager)object11).c0(0);
            ((FlexboxLayoutManager)object11).d0(n10);
            ((FlexboxLayoutManager)object11).e0(0);
            ((RecyclerView)object8).setLayoutManager((RecyclerView$m)object11);
            n13 = ((RecyclerView)object8).getItemDecorationCount();
            if (n13 <= 0) {
                float f12 = 4.0f;
                n14 = a0.a(f12);
                object11 = new d(n14);
                ((RecyclerView)object8).addItemDecoration((RecyclerView$l)object11);
            }
            ((RecyclerView)object8).setAdapter((RecyclerView$Adapter)object9);
            c.k((View)object8);
        }
        n13 = R$id.tv_desc;
        object11 = (TextView)((BaseViewHolder)object).getView(n13);
        if (n12 == 0) {
            n10 = 2;
        }
        ((TextView)object11).setMaxLines(n10);
        object4 = this.F;
        object7 = "minitv_explore";
        n10 = Intrinsics.c(object4, object7) ? 1 : 0;
        if (n10 != 0) {
            object2 = ((Subject)object2).getDescription();
            ((TextView)object11).setText((CharSequence)object2);
        } else {
            object7 = "minitv_favorite";
            n12 = Intrinsics.c(object4, object7) ? 1 : 0;
            if (n12 != 0) {
                object4 = new StringBuilder();
                n8 = ((Subject)object2).getTotalEpisode();
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append(" EPs");
                object2 = ((StringBuilder)object4).toString();
                ((TextView)object11).setText((CharSequence)object2);
            }
        }
        n8 = R$id.btn_download;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        n8 = this.G ? 1 : 0;
        if (n8 != 0) {
            object2 = Utils.a();
            n12 = R$string.str_download;
            object2 = ((Context)object2).getString(n12);
        } else {
            object2 = Utils.a();
            n12 = com.transsion.baseui.R$string.play;
            object2 = ((Context)object2).getString(n12);
        }
        ((TextView)object).setText((CharSequence)object2);
        n8 = this.G ? 1 : 0;
        n8 = n8 != 0 ? com.transsnet.downloader.R$mipmap.ic_download_white : R$mipmap.ic_play_white_trending;
        ((TextView)object).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
    }
}

