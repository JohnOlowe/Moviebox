/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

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
import as.b$a;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.c0;
import com.blankj.utilcode.util.u;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$mipmap;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.base.widget.f;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.provider.ShortTvListSubjectProvider$loadBuiltInCover$1;
import com.transsion.shorttv.ui.adapter.provider.g;
import com.transsion.shorttv.ui.adapter.s;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import p6.d;
import ur.b;
import xs.a;

public final class ShortTvListSubjectProvider
extends BaseItemProvider {
    private final String e;
    private final boolean f;

    public ShortTvListSubjectProvider(String string2, boolean bl) {
        Intrinsics.h(string2, "pageName");
        this.e = string2;
        this.f = bl;
    }

    private static final void A(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        String string2 = "<unused var>";
        Intrinsics.h(baseQuickAdapter, string2);
        Intrinsics.h(view, string2);
        baseViewHolder.itemView.performClick();
    }

    private final void B(AppCompatImageView appCompatImageView, Subject subject) {
        n0 n02 = o0.a(y0.c());
        ShortTvListSubjectProvider$loadBuiltInCover$1 shortTvListSubjectProvider$loadBuiltInCover$1 = new ShortTvListSubjectProvider$loadBuiltInCover$1(subject, appCompatImageView, null);
        i.d(n02, null, null, shortTvListSubjectProvider$loadBuiltInCover$1, 3, null);
    }

    private final void C(AppCompatImageView appCompatImageView, Subject subject) {
        b$a b$a = as.b.a;
        Context context = appCompatImageView.getContext();
        Intrinsics.g(context, "getContext(...)");
        Object object = subject.getCover();
        Object object2 = "";
        Object object3 = object != null && (object = ((Cover)object).getUrl()) != null ? object : object2;
        int n8 = R$color.short_tv_module_04;
        object = subject.getCover();
        Object object4 = object != null && (object = ((Cover)object).getThumbnail()) != null ? object : object2;
        object = appCompatImageView;
        object2 = object3;
        b$a.m(b$a, context, appCompatImageView, (String)object3, n8, 0, false, (String)object4, false, false, false, false, false, 0, 8112, null);
    }

    public static /* synthetic */ void y(BaseViewHolder baseViewHolder, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvListSubjectProvider.A(baseViewHolder, baseQuickAdapter, view, n8);
    }

    public int l() {
        return 1;
    }

    public int m() {
        return R$layout.short_tv_item_trending;
    }

    /*
     * WARNING - void declaration
     */
    public void z(BaseViewHolder object, a object2) {
        int n8;
        int n9;
        int n10;
        void var5_8;
        Object object3;
        Intrinsics.h(object, "holder");
        Object object4 = "data";
        Intrinsics.h(object2, (String)object4);
        object2 = ((a)object2).b();
        if (object2 == null) {
            return;
        }
        int n102 = R$id.tv_title_trending;
        object4 = ((BaseViewHolder)object).getView(n102);
        boolean n11 = ((Subject)object2).getShowTitle();
        int n12 = 8;
        float f9 = 1.1E-44f;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (n11) {
            boolean bl = false;
            object3 = null;
        } else {
            int n13 = n12;
        }
        ((View)object4).setVisibility((int)var5_8);
        object4 = ((Subject)object2).getNonAdDelegate();
        if (object4 != null) {
            n102 = R$id.flAdContainer;
            ((FrameLayout)((BaseViewHolder)object).getView(n102)).setVisibility(0);
            n102 = R$id.group;
            ((Group)((BaseViewHolder)object).getView(n102)).setVisibility(n12);
            object4 = b.a;
            object3 = this.k();
            Object object5 = ((Subject)object2).getNonAdDelegate();
            biddingIntermediateMaterialBean = null;
            if (object5 != null) {
                object5 = ((AbsAdBidding)object5).getSceneId();
            } else {
                n12 = 0;
                object5 = null;
                f9 = 0.0f;
            }
            object4 = ((b)object4).a((Context)object3, (String)object5);
            int n14 = R$id.flAdContainer;
            object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n14);
            if (object != null) {
                object3 = ((Subject)object2).getNonAdDelegate();
                if ((object2 = ((Subject)object2).getNonAdDelegate()) != null) {
                    biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
                }
                ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object3, (r)object4, biddingIntermediateMaterialBean);
            }
            return;
        }
        n102 = R$id.flAdContainer;
        ((FrameLayout)((BaseViewHolder)object).getView(n102)).setVisibility(n12);
        n102 = R$id.group;
        ((Group)((BaseViewHolder)object).getView(n102)).setVisibility(0);
        n102 = R$id.iv_cover;
        object4 = (AppCompatImageView)((BaseViewHolder)object).getView(n102);
        boolean bl = ((Subject)object2).getBuiltIn();
        if (bl) {
            this.B((AppCompatImageView)object4, (Subject)object2);
        } else {
            this.C((AppCompatImageView)object4, (Subject)object2);
        }
        n102 = R$id.tv_title;
        object4 = (TextView)((BaseViewHolder)object).getView(n102);
        object3 = ((Subject)object2).getTitle();
        ((TextView)object4).setText((CharSequence)object3);
        Object object6 = ((Subject)object2).getTitle();
        Object object7 = ((TextView)object4).getPaint();
        n102 = y.e();
        f9 = 139.0f;
        n12 = a0.a(f9);
        int n15 = n102 - n12;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        SpannableStringBuilder spannableStringBuilder = null;
        float f10 = 1.0f;
        Object object8 = object3;
        object3 = new StaticLayout((CharSequence)object6, (TextPaint)object7, n15, alignment, f10, 0.0f, false);
        n102 = ((StaticLayout)object3).getLineCount();
        int n16 = 1;
        if (n102 > n16) {
            n102 = n16;
        } else {
            n102 = 0;
            object4 = null;
        }
        n12 = R$id.tv_type;
        Object object9 = (TextView)((BaseViewHolder)object).getView(n12);
        object8 = new SpannableStringBuilder();
        object6 = ((Subject)object2).getReleaseDate();
        if (object6 != null && (n10 = object6.length()) != 0) {
            object6 = c0.l(((Subject)object2).getReleaseDate(), "yyyy-MM-dd");
            object7 = Calendar.getInstance();
            ((Calendar)object7).setTime((Date)object6);
            n10 = ((Calendar)object7).get(n16);
            object6 = String.valueOf(n10);
            ((SpannableStringBuilder)object8).append((CharSequence)object6);
        }
        object6 = u.a(((Subject)object2).getGenre(), ",");
        object7 = " \u00b7 ";
        if (object6 != null) {
            n15 = ((String[])object6).length;
            alignment = null;
            for (int i8 = 0; i8 < n15; ++i8) {
                Object object10 = object6[i8];
                spannableStringBuilder = ((SpannableStringBuilder)object8).append((CharSequence)object7);
                spannableStringBuilder.append((CharSequence)object10);
            }
        }
        if ((object6 = ((Subject)object2).getCountryName()) != null && (n10 = object6.length()) != 0) {
            object6 = ((SpannableStringBuilder)object8).append((CharSequence)object7);
            object7 = ((Subject)object2).getCountryName();
            ((SpannableStringBuilder)object6).append((CharSequence)object7);
        }
        ((TextView)object9).setText((CharSequence)object8);
        object9 = ((Subject)object2).getTags();
        if (object9 == null) {
            object9 = new ArrayList();
        }
        int n17 = R$id.rv_list;
        object8 = (RecyclerView)((BaseViewHolder)object).getView(n17);
        n10 = object9.isEmpty() ? 1 : 0;
        if (n10 != 0) {
            yr.b.b((View)object8);
        } else {
            object9 = CollectionsKt.U0((Collection)object9);
            object6 = new s((List)object9);
            object9 = new g((BaseViewHolder)object);
            ((BaseQuickAdapter)object6).w1((d)object9);
            object7 = ((View)object8).getContext();
            object9 = new FlexboxLayoutManager((Context)object7);
            ((FlexboxLayoutManager)object9).c0(0);
            ((FlexboxLayoutManager)object9).d0(n16);
            ((FlexboxLayoutManager)object9).e0(0);
            ((RecyclerView)object8).setLayoutManager((RecyclerView$m)object9);
            n12 = ((RecyclerView)object8).getItemDecorationCount();
            if (n12 <= 0) {
                float f11 = 4.0f;
                int n18 = a0.a(f11);
                object9 = new f(n18);
                ((RecyclerView)object8).addItemDecoration((RecyclerView$l)object9);
            }
            ((RecyclerView)object8).setAdapter((RecyclerView$Adapter)object6);
            yr.b.e((View)object8);
        }
        n12 = R$id.tv_desc;
        object9 = (TextView)((BaseViewHolder)object).getView(n12);
        if (n102 == 0) {
            n9 = 2;
        }
        ((TextView)object9).setMaxLines(n9);
        object4 = this.e;
        object3 = "minitv_explore";
        boolean bl2 = Intrinsics.c(object4, object3);
        if (bl2) {
            object2 = ((Subject)object2).getDescription();
            ((TextView)object9).setText((CharSequence)object2);
        } else {
            object3 = "minitv_favorite";
            n102 = Intrinsics.c(object4, object3) ? 1 : 0;
            if (n102 != 0) {
                object4 = new StringBuilder();
                n8 = ((Subject)object2).getTotalEpisode();
                ((StringBuilder)object4).append(n8);
                ((StringBuilder)object4).append(" EPs");
                object2 = ((StringBuilder)object4).toString();
                ((TextView)object9).setText((CharSequence)object2);
            }
        }
        n8 = R$id.btn_download;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        n8 = this.f ? 1 : 0;
        if (n8 != 0) {
            object2 = Utils.a();
            n102 = R$string.short_tv_download;
            object2 = ((Context)object2).getString(n102);
        } else {
            object2 = Utils.a();
            n102 = R$string.short_tv_play;
            object2 = ((Context)object2).getString(n102);
        }
        ((TextView)object).setText((CharSequence)object2);
        n8 = this.f ? 1 : 0;
        n8 = n8 != 0 ? R$mipmap.short_tv_ic_download_white : R$mipmap.short_tv_ic_play_white_trending;
        ((TextView)object).setCompoundDrawablesWithIntrinsicBounds(n8, 0, 0, 0);
    }
}

