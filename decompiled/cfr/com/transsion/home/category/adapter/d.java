/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.category.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import cy.b;
import kotlin.jvm.internal.Intrinsics;

public final class d
extends BaseItemProvider {
    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.item_ad;
    }

    public void y(BaseViewHolder object, CategoryItemBean object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = b.a;
        Object object4 = this.k();
        Object object5 = ((CategoryItemBean)object2).getSubject();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        object5 = object5 != null && (object5 = ((Subject)object5).getNonAdDelegate()) != null ? ((AbsAdBidding)object5).getSceneId() : null;
        object3 = ((b)object3).a((Context)object4, (String)object5);
        int n8 = R$id.ad_container;
        object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object4 = ((CategoryItemBean)object2).getSubject();
            if (object4 != null) {
                object4 = ((Subject)object4).getNonAdDelegate();
            } else {
                n8 = 0;
                object4 = null;
            }
            object2 = ((CategoryItemBean)object2).getSubject();
            if (object2 != null && (object2 = ((Subject)object2).getNonAdDelegate()) != null) {
                biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
            }
            ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object4, (r)object3, biddingIntermediateMaterialBean);
        }
    }
}

