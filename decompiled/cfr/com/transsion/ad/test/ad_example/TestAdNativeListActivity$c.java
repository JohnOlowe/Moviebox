/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ad.R$id;
import com.transsion.ad.R$layout;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeListActivity$b;
import com.transsion.ad.test.ad_example.c0;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdNativeListActivity$c
extends BaseItemProvider {
    public int l() {
        return 2;
    }

    public int m() {
        return R$layout.test_ad_native_list_ad_item_layout;
    }

    public void y(BaseViewHolder object, TestAdNativeListActivity$b object2) {
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = this.k();
        c0 c02 = new c0((Context)object3);
        int n8 = R$id.nativeView;
        object = (NativeWrapperAdView)((BaseViewHolder)object).getViewOrNull(n8);
        if (object != null) {
            object3 = ((TestAdNativeListActivity$b)object2).a();
            object2 = (object2 = ((TestAdNativeListActivity$b)object2).a()) != null ? ((AbsAdBidding)object2).n0() : null;
            ((NativeWrapperAdView)object).bindNativeView((BiddingNativeManager)object3, c02, (BiddingIntermediateMaterialBean)object2);
        }
    }
}

