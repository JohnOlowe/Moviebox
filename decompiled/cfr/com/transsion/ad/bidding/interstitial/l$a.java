/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import android.text.TextUtils;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.interstitial.l;
import com.transsion.ad.scene.a;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class l$a {
    private l$a() {
    }

    public /* synthetic */ l$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final HashMap a() {
        return (HashMap)l.v().getValue();
    }

    public final l b(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        HashMap hashMap = null;
        if (bl) {
            return null;
        }
        Object object = a.a;
        if ((string2 = ((a)object).h(string2)) == null) {
            return null;
        }
        object = (l)this.a().get(string2);
        if (object == null) {
            object = new l();
            ((AbsBiddingInterceptHiSavanaAdManager)object).q(string2);
            hashMap = this.a();
            hashMap.put(string2, object);
        }
        return object;
    }
}

