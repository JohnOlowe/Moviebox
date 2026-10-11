/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.cloud.hisavana.sdk.common.bean.TaNativeInfo;
import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import java.util.Comparator;

public final class c
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = (TaNativeInfo)object;
        object2 = (TaNativeInfo)object2;
        return BiddingHiSspNativeProvider.a((TaNativeInfo)object, (TaNativeInfo)object2);
    }
}

