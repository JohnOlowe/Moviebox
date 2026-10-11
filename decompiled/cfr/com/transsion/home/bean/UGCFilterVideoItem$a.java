/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.bean.UGCFilterVideoItem;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterVideoItem$a {
    private UGCFilterVideoItem$a() {
    }

    public /* synthetic */ UGCFilterVideoItem$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCFilterVideoItem a(BiddingNativeManager biddingNativeManager, String string2, Map map2) {
        Intrinsics.h(biddingNativeManager, "adManager");
        Serializable serializable = new UGCVideo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, null, null, 536806432, null);
        UGCContent uGCContent = new UGCContent("UGC_VIDEO", (UGCVideo)serializable, null, null, null);
        serializable = new UGCFilterVideoItem(uGCContent, string2, map2, biddingNativeManager);
        return serializable;
    }

    public final UGCFilterVideoItem b(UGCContent uGCContent, String string2, Map map2) {
        Intrinsics.h(uGCContent, "content");
        UGCFilterVideoItem uGCFilterVideoItem = new UGCFilterVideoItem(uGCContent, string2, map2, null);
        return uGCFilterVideoItem;
    }
}

