/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingIconAdManager$Companion$preLoadAd$1;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BiddingIconAdManager$Companion {
    private BiddingIconAdManager$Companion() {
    }

    public /* synthetic */ BiddingIconAdManager$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void b(BiddingIconAdManager$Companion biddingIconAdManager$Companion, String string2, Map map2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            map2 = null;
        }
        biddingIconAdManager$Companion.a(string2, map2);
    }

    public final void a(String string2, Map map2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.b());
        BiddingIconAdManager$Companion$preLoadAd$1 biddingIconAdManager$Companion$preLoadAd$1 = new BiddingIconAdManager$Companion$preLoadAd$1(string2, map2, null);
        i.d(n02, null, null, biddingIconAdManager$Companion$preLoadAd$1, 3, null);
    }
}

