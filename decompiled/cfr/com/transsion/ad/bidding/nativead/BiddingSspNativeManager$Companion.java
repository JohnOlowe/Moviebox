/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingSspNativeManager$Companion$preload$1;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BiddingSspNativeManager$Companion {
    private BiddingSspNativeManager$Companion() {
    }

    public /* synthetic */ BiddingSspNativeManager$Companion(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void b(BiddingSspNativeManager$Companion biddingSspNativeManager$Companion, String string2, Map map2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            map2 = null;
        }
        biddingSspNativeManager$Companion.a(string2, map2);
    }

    public final void a(String string2, Map map2) {
        Intrinsics.h(string2, "sceneId");
        n0 n02 = o0.a(y0.b());
        BiddingSspNativeManager$Companion$preload$1 biddingSspNativeManager$Companion$preload$1 = new BiddingSspNativeManager$Companion$preload$1(string2, map2, null);
        i.d(n02, null, null, biddingSspNativeManager$Companion$preload$1, 3, null);
    }
}

