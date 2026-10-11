/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.commercialization.R$id;
import com.transsion.commercialization.R$layout;
import com.transsion.commercialization.task.m;
import kotlin.jvm.internal.Intrinsics;

public final class n
extends BaseQuickAdapter {
    private final BiddingIconAdManager F;

    public n(BiddingIconAdManager biddingIconAdManager) {
        int n8 = R$layout.item_app_download_ps_layout;
        super(n8, null, 2, null);
        this.F = biddingIconAdManager;
    }

    protected void B1(BaseViewHolder object, BiddingWrapperIconBean biddingWrapperIconBean) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(biddingWrapperIconBean, "item");
        Object object2 = this.getContext();
        m m8 = new m((Context)object2);
        int n8 = R$id.wrapperIconView;
        object = (BiddingWrapperIconView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object2 = this.F;
            ((BiddingWrapperIconView)object).showData((BiddingIconAdManager)object2, biddingWrapperIconBean, m8);
        }
    }
}

