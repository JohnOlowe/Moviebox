/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import js.c;
import js.k;
import kotlin.jvm.internal.Intrinsics;
import ur.b;

public final class f
extends BaseItemProvider {
    private final int e;

    public f() {
        int n8;
        this.e = n8 = R$layout.short_tv_item_immersion_ad;
    }

    public int l() {
        return 2;
    }

    public int m() {
        return this.e;
    }

    public void y(BaseViewHolder object, k object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        int n8 = object2 instanceof c;
        if (n8 != 0 && (object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8 = R$id.flRoot)) != null) {
            object3 = b.a;
            Object object4 = this.k();
            object2 = (c)object2;
            Object object5 = ((c)object2).a();
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = null;
            object5 = object5 != null ? ((AbsAdBidding)object5).getSceneId() : null;
            object3 = ((b)object3).a((Context)object4, (String)object5);
            object4 = ((c)object2).a();
            if ((object2 = ((c)object2).a()) != null) {
                biddingIntermediateMaterialBean = ((AbsAdBidding)object2).n0();
            }
            ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object4, (r)object3, biddingIntermediateMaterialBean);
        }
    }
}

