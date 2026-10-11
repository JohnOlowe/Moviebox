package com.transsion.home.category.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.moviedetailapi.bean.CategoryItemBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import cy.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d extends BaseItemProvider {
    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.item_ad;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, CategoryItemBean categoryItemBean) {
        String str;
        BiddingNativeManager biddingNativeManager;
        BiddingNativeManager nonAdDelegate;
        BiddingNativeManager nonAdDelegate2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(categoryItemBean, WebConstants.FIELD_ITEM);
        b bVar = b.f72870a;
        Context k11 = k();
        Subject subject = categoryItemBean.getSubject();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (subject == null || (nonAdDelegate2 = subject.getNonAdDelegate()) == null) {
            str = null;
        } else {
            str = nonAdDelegate2.getSceneId();
        }
        r a11 = bVar.a(k11, str);
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.ad_container);
        if (nativeWrapperAdView != null) {
            Subject subject2 = categoryItemBean.getSubject();
            if (subject2 != null) {
                biddingNativeManager = subject2.getNonAdDelegate();
            } else {
                biddingNativeManager = null;
            }
            Subject subject3 = categoryItemBean.getSubject();
            if (!(subject3 == null || (nonAdDelegate = subject3.getNonAdDelegate()) == null)) {
                biddingIntermediateMaterialBean = nonAdDelegate.n0();
            }
            nativeWrapperAdView.bindNativeView(biddingNativeManager, a11, biddingIntermediateMaterialBean);
        }
    }
}
