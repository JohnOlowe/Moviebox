package com.transsion.postdetail.ui.fragment;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class c6 implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoFragment f58554a;

    public /* synthetic */ c6(VideoFragment videoFragment) {
        this.f58554a = videoFragment;
    }

    public final Object invoke(Object obj, Object obj2) {
        return VideoFragment.initAd$lambda$34(this.f58554a, ((Integer) obj).intValue(), (BiddingNativeManager) obj2);
    }
}
