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
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import cy.b;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.item_ad;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, Subject subject) {
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        b bVar = b.f72870a;
        Context k11 = k();
        BiddingNativeManager nonAdDelegate = subject.getNonAdDelegate();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (nonAdDelegate != null) {
            str = nonAdDelegate.getSceneId();
        } else {
            str = null;
        }
        r a11 = bVar.a(k11, str);
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.ad_container);
        if (nativeWrapperAdView != null) {
            BiddingNativeManager nonAdDelegate2 = subject.getNonAdDelegate();
            BiddingNativeManager nonAdDelegate3 = subject.getNonAdDelegate();
            if (nonAdDelegate3 != null) {
                biddingIntermediateMaterialBean = nonAdDelegate3.n0();
            }
            nativeWrapperAdView.bindNativeView(nonAdDelegate2, a11, biddingIntermediateMaterialBean);
        }
    }
}
