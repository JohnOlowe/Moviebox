package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.web.api.WebConstants;
import js.c;
import js.k;
import kotlin.jvm.internal.Intrinsics;
import ur.b;

/* compiled from: source */
public final class f extends BaseItemProvider {

    /* renamed from: e  reason: collision with root package name */
    private final int f65331e = R$layout.short_tv_item_immersion_ad;

    public int l() {
        return 2;
    }

    public int m() {
        return this.f65331e;
    }

    /* renamed from: y */
    public void b(BaseViewHolder baseViewHolder, k kVar) {
        NativeWrapperAdView nativeWrapperAdView;
        String str;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(kVar, WebConstants.FIELD_ITEM);
        if ((kVar instanceof c) && (nativeWrapperAdView = (NativeWrapperAdView) baseViewHolder.getViewOrNull(R$id.flRoot)) != null) {
            b bVar = b.f77325a;
            Context k11 = k();
            c cVar = (c) kVar;
            BiddingNativeManager a11 = cVar.a();
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
            if (a11 != null) {
                str = a11.getSceneId();
            } else {
                str = null;
            }
            r a12 = bVar.a(k11, str);
            BiddingNativeManager a13 = cVar.a();
            BiddingNativeManager a14 = cVar.a();
            if (a14 != null) {
                biddingIntermediateMaterialBean = a14.n0();
            }
            nativeWrapperAdView.bindNativeView(a13, a12, biddingIntermediateMaterialBean);
        }
    }
}
