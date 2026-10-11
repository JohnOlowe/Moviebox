/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.test.ad_example.TestAdIconActivity;
import com.transsion.ad.test.ad_example.TestAdIconActivity$a;
import di.a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class TestAdIconActivity$b
extends a {
    final /* synthetic */ TestAdIconActivity d;

    TestAdIconActivity$b(TestAdIconActivity testAdIconActivity) {
        this.d = testAdIconActivity;
    }

    public void e(TAdErrorCode object, BiddingIntermediateMaterialBean object2) {
        super.e((TAdErrorCode)object, (BiddingIntermediateMaterialBean)object2);
        oi.a a9 = oi.a.a;
        int n8 = 6;
        String string2 = "";
        oi.a.i(a9, string2, 0, false, n8, null);
        TestAdIconActivity testAdIconActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onBiddingBuyOutError() --> PS\u515c\u5e95\u52a0\u8f7d\u5931\u8d25 --> errorMessage = ");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        b$a.c(testAdIconActivity, 6, string3, null, false, 12, null);
    }

    public void onLoadFailure(TAdErrorCode object, AdditionalInfo object2) {
        String string2 = "p1";
        Intrinsics.h(object2, string2);
        super.onLoadFailure((TAdErrorCode)object, (AdditionalInfo)object2);
        TestAdIconActivity testAdIconActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onLoadFailure() --> Hi\u7a0b\u5e8f\u5316\u52a0\u8f7d\u5931\u8d25 --> errorMessage = ");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        b$a.c(testAdIconActivity, 6, string3, null, false, 12, null);
    }

    public void w(List collection) {
        super.w((List)collection);
        TestAdIconActivity$a testAdIconActivity$a = TestAdIconActivity.T(this.d);
        if (testAdIconActivity$a != null) {
            collection = collection;
            testAdIconActivity$a.n1(collection);
        }
    }
}

