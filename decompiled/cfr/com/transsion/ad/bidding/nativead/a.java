/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import java.util.Comparator;

public final class a
implements Comparator {
    public final int compare(Object object, Object object2) {
        object = (TAdNativeInfo)object;
        object2 = (TAdNativeInfo)object2;
        return BiddingHiSavanaNativeProvider.a((TAdNativeInfo)object, (TAdNativeInfo)object2);
    }
}

