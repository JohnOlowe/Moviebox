/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import com.transsion.ad.scene.a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BiddingHiSspNativeProvider$a {
    private BiddingHiSspNativeProvider$a() {
    }

    public /* synthetic */ BiddingHiSspNativeProvider$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final Map a() {
        return (Map)BiddingHiSspNativeProvider.e().getValue();
    }

    public final BiddingHiSspNativeProvider b(String string2) {
        string2 = a.a.i(string2);
        BiddingHiSspNativeProvider biddingHiSspNativeProvider = null;
        if (string2 == null) {
            return null;
        }
        int n8 = string2.length();
        if (n8 == 0) {
            return null;
        }
        biddingHiSspNativeProvider = (BiddingHiSspNativeProvider)this.a().get(string2);
        if (biddingHiSspNativeProvider == null) {
            biddingHiSspNativeProvider = new BiddingHiSspNativeProvider();
            biddingHiSspNativeProvider.s(string2);
            Map map2 = this.a();
            map2.put(string2, biddingHiSspNativeProvider);
        }
        return biddingHiSspNativeProvider;
    }
}

