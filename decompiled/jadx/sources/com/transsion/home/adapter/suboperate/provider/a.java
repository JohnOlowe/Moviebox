package com.transsion.home.adapter.suboperate.provider;

import android.content.Context;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.home.bean.OperateItem;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a extends b {
    /* renamed from: D */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        cy.b bVar = cy.b.f72870a;
        Context k11 = k();
        BiddingNativeManager nonAdDelegate = operateItem.getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (nonAdDelegate != null) {
            str = nonAdDelegate.getSceneId();
        } else {
            str = null;
        }
        r a11 = bVar.a(k11, str);
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.nativeView);
        if (nativeWrapperAdView != null) {
            BiddingNativeManager nonAdDelegate2 = operateItem.getNonAdDelegate();
            BiddingNativeManager nonAdDelegate3 = operateItem.getNonAdDelegate();
            if (nonAdDelegate3 != null) {
                biddingIntermediateMaterialBean = nonAdDelegate3.n0();
            }
            nativeWrapperAdView.bindNativeView(nonAdDelegate2, a11, biddingIntermediateMaterialBean);
        }
    }

    public int l() {
        return PostItemType.TRENDING_NATIVE_AD.ordinal();
    }

    public int m() {
        return R$layout.post_list_item_native_ad_layout;
    }
}
