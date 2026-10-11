/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.R$mipmap;
import com.transsion.ad.bidding.banner.b;
import com.transsion.ad.bidding.banner.c;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.strategy.i;
import com.transsion.ad.view.AdTagView;
import di.a;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.g;

public final class BiddingBuyOutBannerView
extends AbsBiddingBuyOutView {
    private boolean p;
    private FrameLayout q;

    public BiddingBuyOutBannerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public BiddingBuyOutBannerView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        super(context, attributeSet);
    }

    public /* synthetic */ BiddingBuyOutBannerView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void j(BiddingBuyOutBannerView biddingBuyOutBannerView, AppCompatImageView appCompatImageView, View view) {
        BiddingBuyOutBannerView.n(biddingBuyOutBannerView, appCompatImageView, view);
    }

    public static /* synthetic */ Unit k(BiddingBuyOutBannerView biddingBuyOutBannerView, View view) {
        return BiddingBuyOutBannerView.m(biddingBuyOutBannerView, view);
    }

    private final void l() {
        Object object = this.getAdPlans();
        if (object == null) {
            object = this.getListener();
            if (object != null) {
                int n8 = 1103;
                String string2 = "adPlans is null";
                TAdErrorCode tAdErrorCode = new TAdErrorCode(n8, string2);
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = this.getMaxEcpmObject();
                ((a)object).h(tAdErrorCode, biddingIntermediateMaterialBean);
            }
            return;
        }
        object = LayoutInflater.from(Utils.a());
        int n9 = R$layout.bidding_buy_out_banner_view;
        int n10 = 0;
        i i8 = null;
        object = ((LayoutInflater)object).inflate(n9, (ViewGroup)this, false);
        n9 = R$id.flAdContainer;
        Object object2 = (FrameLayout)((View)object).findViewById(n9);
        this.q = object2;
        this.setClick((View)object);
        this.setMute((View)object);
        n9 = R$id.adIcon;
        object2 = (AdTagView)((View)object).findViewById(n9);
        if (object2 != null) {
            i8 = i.a;
            i8.a((View)object2);
        }
        this.showMedia();
        n10 = -1;
        object2 = new ViewGroup.LayoutParams(n10, n10);
        this.addView((View)object, (ViewGroup.LayoutParams)object2);
    }

    private static final Unit m(BiddingBuyOutBannerView biddingBuyOutBannerView, View view) {
        Intrinsics.h(view, "it");
        biddingBuyOutBannerView.onAdClick();
        return Unit.a;
    }

    private static final void n(BiddingBuyOutBannerView object, AppCompatImageView appCompatImageView, View object2) {
        boolean bl;
        object2 = ((AbsBiddingBuyOutView)object).getOrPlayer();
        boolean bl2 = true;
        if (object2 != null && (bl = object2.isMute()) == bl2) {
            if ((object = ((AbsBiddingBuyOutView)object).getOrPlayer()) != null) {
                bl = false;
                object2 = null;
                object.setMute(false);
            }
            int n8 = R$mipmap.ad_volumeon;
            appCompatImageView.setImageResource(n8);
        } else {
            if ((object = ((AbsBiddingBuyOutView)object).getOrPlayer()) != null) {
                object.setMute(bl2);
            }
            int n9 = R$mipmap.ad_volumeoff;
            appCompatImageView.setImageResource(n9);
        }
    }

    private final void setClick(View view) {
        if (view != null) {
            b b9 = new b(this);
            int n8 = 1;
            long l8 = 0L;
            g g9 = new g(l8, b9, n8, null);
            view.setOnClickListener(g9);
        }
    }

    private final void setMute(View view) {
        int n8;
        if (view != null && (view = (AppCompatImageView)view.findViewById(n8 = R$id.mute)) != null) {
            c c9;
            n8 = this.p ? 1 : 0;
            if (n8 != 0) {
                n8 = 0;
                c9 = null;
            } else {
                n8 = 8;
            }
            view.setVisibility(n8);
            c9 = new c(this, (AppCompatImageView)view);
            view.setOnClickListener(c9);
        }
    }

    public String getLogTag() {
        return "ad_b";
    }

    public FrameLayout getMediaContainer() {
        return this.q;
    }

    public boolean isShowVolumeIcon() {
        return true;
    }

    public final void showAd() {
        this.l();
    }
}

