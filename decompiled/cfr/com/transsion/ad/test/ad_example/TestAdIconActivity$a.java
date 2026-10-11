/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.ad.test.ad_example.f0;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdIconActivity$a
extends BaseQuickAdapter {
    private final BiddingIconAdManager F;
    private final int G;

    public TestAdIconActivity$a(BiddingIconAdManager biddingIconAdManager) {
        int n8;
        Intrinsics.h(biddingIconAdManager, "adManager");
        int n9 = R$layout.item_test_ad_icon_layout;
        super(n9, null, 2, null);
        this.F = biddingIconAdManager;
        this.G = n8 = a0.a(160.0f);
    }

    protected void B1(BaseViewHolder object, BiddingWrapperIconBean biddingWrapperIconBean) {
        Intrinsics.h(object, "holder");
        Object object2 = "item";
        Intrinsics.h(biddingWrapperIconBean, (String)object2);
        int n8 = R$id.wrapperIconView;
        object = (BiddingWrapperIconView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            int n9;
            object2 = ((View)object).getLayoutParams();
            ((ViewGroup.LayoutParams)object2).width = n9 = this.G;
        } else {
            object = null;
        }
        if (object != null) {
            object2 = this.F;
            Context context = this.getContext();
            f0 f02 = new f0(context);
            ((BiddingWrapperIconView)object).showData((BiddingIconAdManager)object2, biddingWrapperIconBean, f02);
        }
    }

    public final BiddingIconAdManager C1() {
        return this.F;
    }
}

