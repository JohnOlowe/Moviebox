/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import cy.b;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends com.transsion.home.adapter.trending.provider.b {
    public void D(BaseViewHolder object, OperateItem object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = b.a;
        Object object4 = this.k();
        Object object5 = ((OperateItem)object2).getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        object5 = object5 != null ? ((AbsAdBidding)object5).getSceneId() : null;
        object3 = ((b)object3).a((Context)object4, (String)object5);
        int n8 = R$id.nativeView;
        object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object4 = ((OperateItem)object2).getNonAdDelegate();
            if ((object2 = ((OperateItem)object2).getNonAdDelegate()) != null) {
                biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
            }
            ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object4, (r)object3, biddingIntermediateMaterialBean);
        }
    }

    public int l() {
        return PostItemType.TRENDING_NATIVE_AD.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_native_ad_layout;
    }
}

