/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import android.text.TextUtils;
import com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider;
import com.transsion.ad.scene.a;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BiddingHisavanaIconProvider$a {
    private BiddingHisavanaIconProvider$a() {
    }

    public /* synthetic */ BiddingHisavanaIconProvider$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final HashMap a() {
        return (HashMap)BiddingHisavanaIconProvider.c().getValue();
    }

    public final BiddingHisavanaIconProvider b(String string2) {
        boolean bl = TextUtils.isEmpty(string2);
        HashMap hashMap = null;
        if (bl) {
            return null;
        }
        Object object = a.a;
        if ((string2 = ((a)object).h(string2)) == null) {
            return null;
        }
        object = (BiddingHisavanaIconProvider)this.a().get(string2);
        if (object == null) {
            object = new BiddingHisavanaIconProvider();
            ((BiddingHisavanaIconProvider)object).i(string2);
            hashMap = this.a();
            hashMap.put(string2, object);
        }
        return object;
    }
}

