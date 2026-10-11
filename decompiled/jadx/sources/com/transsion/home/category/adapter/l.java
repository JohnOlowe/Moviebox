package com.transsion.home.category.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv._channel.model.ShortTvCategoryItemBean;
import com.transsion.shorttv.bean.Subject;
import com.transsion.web.api.WebConstants;
import kotlin.jvm.internal.Intrinsics;
import or.a;

/* compiled from: source */
public final class l extends BaseItemProvider {
    public int l() {
        return 3;
    }

    public int m() {
        return R$layout.short_tv_item_ad;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, ShortTvCategoryItemBean shortTvCategoryItemBean) {
        String str;
        BiddingNativeManager biddingNativeManager;
        BiddingNativeManager nonAdDelegate;
        BiddingNativeManager nonAdDelegate2;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(shortTvCategoryItemBean, WebConstants.FIELD_ITEM);
        a aVar = a.f76105a;
        Context k11 = k();
        Subject subject = shortTvCategoryItemBean.getSubject();
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
        if (subject == null || (nonAdDelegate2 = subject.getNonAdDelegate()) == null) {
            str = null;
        } else {
            str = nonAdDelegate2.getSceneId();
        }
        r a11 = aVar.a(k11, str);
        NativeWrapperAdView nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.ad_container);
        if (nativeWrapperAdView != null) {
            Subject subject2 = shortTvCategoryItemBean.getSubject();
            if (subject2 != null) {
                biddingNativeManager = subject2.getNonAdDelegate();
            } else {
                biddingNativeManager = null;
            }
            Subject subject3 = shortTvCategoryItemBean.getSubject();
            if (!(subject3 == null || (nonAdDelegate = subject3.getNonAdDelegate()) == null)) {
                biddingIntermediateMaterialBean = nonAdDelegate.n0();
            }
            nativeWrapperAdView.bindNativeView(biddingNativeManager, a11, biddingIntermediateMaterialBean);
        }
    }
}
