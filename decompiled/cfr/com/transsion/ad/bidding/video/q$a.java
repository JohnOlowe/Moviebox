/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.video;

import android.text.TextUtils;
import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.video.q;
import com.transsion.ad.scene.a;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class q$a {
    private q$a() {
    }

    public /* synthetic */ q$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final HashMap a() {
        return (HashMap)q.v().getValue();
    }

    public final q b(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        HashMap hashMap = null;
        if (bl) {
            return null;
        }
        Object object = a.a;
        if ((string2 = ((a)object).h(string2)) == null) {
            return null;
        }
        object = (q)this.a().get(string2);
        if (object == null) {
            object = new q();
            ((AbsBiddingInterceptHiSavanaAdManager)object).q(string2);
            hashMap = this.a();
            hashMap.put(string2, object);
        }
        return object;
    }
}

