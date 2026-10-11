/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment.ad;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseQuickAdapter {
    private final BiddingIconAdManager F;
    private final int G;

    public a(BiddingIconAdManager biddingIconAdManager) {
        int n8;
        int n9 = R$layout.item_app_download_ad_ps_layout;
        super(n9, null, 2, null);
        this.F = biddingIconAdManager;
        this.G = n8 = a0.a(160.0f);
    }

    protected void B1(BaseViewHolder object, BiddingWrapperIconBean biddingWrapperIconBean) {
        int n8;
        Intrinsics.h(object, "holder");
        Intrinsics.h(biddingWrapperIconBean, "item");
        int n9 = R$id.wrapperIconView;
        object = (BiddingWrapperIconView)((BaseViewHolder)object).getView(n9);
        Object object2 = ((View)object).getLayoutParams();
        ((ViewGroup.LayoutParams)object2).width = n8 = this.G;
        Object object3 = this.getContext();
        object2 = new fy.a((Context)object3);
        object3 = this.F;
        ((BiddingWrapperIconView)object).showData((BiddingIconAdManager)object3, biddingWrapperIconBean, (r)object2);
    }

    public final BiddingIconAdManager C1() {
        return this.F;
    }
}

