/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.scene.a;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BiddingHiSavanaNativeProvider$a {
    private BiddingHiSavanaNativeProvider$a() {
    }

    public /* synthetic */ BiddingHiSavanaNativeProvider$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final Map a() {
        return (Map)BiddingHiSavanaNativeProvider.d().getValue();
    }

    public final BiddingHiSavanaNativeProvider b(String object) {
        String string2 = a.a.h((String)object);
        BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider = null;
        if (string2 == null) {
            return null;
        }
        int n8 = string2.length();
        if (n8 == 0) {
            return null;
        }
        biddingHiSavanaNativeProvider = (BiddingHiSavanaNativeProvider)this.a().get(string2);
        if (biddingHiSavanaNativeProvider == null) {
            biddingHiSavanaNativeProvider = new BiddingHiSavanaNativeProvider();
            biddingHiSavanaNativeProvider.y(string2);
            biddingHiSavanaNativeProvider.z((String)object);
            object = this.a();
            object.put(string2, biddingHiSavanaNativeProvider);
        }
        return biddingHiSavanaNativeProvider;
    }
}

