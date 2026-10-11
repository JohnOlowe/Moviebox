/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeMultipleActivity;
import com.transsion.ad.test.ad_example.c0;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import di.a;
import java.util.List;
import ji.r;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oi.b$a;

public final class TestAdNativeMultipleActivity$a
extends a {
    final /* synthetic */ TestAdNativeMultipleActivity d;

    TestAdNativeMultipleActivity$a(TestAdNativeMultipleActivity testAdNativeMultipleActivity) {
        this.d = testAdNativeMultipleActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TestAdNativeMultipleActivity testAdNativeMultipleActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingError() --> p0 = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        b$a.c(testAdNativeMultipleActivity, 6, string2, null, false, 12, null);
    }

    public void k(List object) {
        super.k((List)object);
        if (object != null) {
            boolean bl;
            object = (Iterable)object;
            TestAdNativeMultipleActivity testAdNativeMultipleActivity = this.d;
            object = object.iterator();
            int n8 = 0;
            Object object2 = null;
            while (bl = object.hasNext()) {
                Object object3 = object.next();
                int n9 = n8 + 1;
                if (n8 < 0) {
                    CollectionsKt.u();
                }
                object3 = (BiddingIntermediateMaterialBean)object3;
                Object object4 = "nativeManager";
                Object object5 = "binding";
                Object object6 = null;
                if (n8 != 0) {
                    int n10 = 1;
                    if (n8 != n10) {
                        n10 = 2;
                        if (n8 == n10) {
                            object2 = TestAdNativeMultipleActivity.T(testAdNativeMultipleActivity);
                            if (object2 == null) {
                                Intrinsics.z((String)object5);
                                n8 = 0;
                                object2 = null;
                            }
                            object2 = ((r)object2).e;
                            object5 = TestAdNativeMultipleActivity.V(testAdNativeMultipleActivity);
                            if (object5 == null) {
                                Intrinsics.z((String)object4);
                            } else {
                                object6 = object5;
                            }
                            object4 = new c0(testAdNativeMultipleActivity);
                            ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object6, (com.transsion.ad.bidding.base.r)object4, (BiddingIntermediateMaterialBean)object3);
                        }
                    } else {
                        object2 = TestAdNativeMultipleActivity.T(testAdNativeMultipleActivity);
                        if (object2 == null) {
                            Intrinsics.z((String)object5);
                            n8 = 0;
                            object2 = null;
                        }
                        object2 = ((r)object2).d;
                        object5 = TestAdNativeMultipleActivity.V(testAdNativeMultipleActivity);
                        if (object5 == null) {
                            Intrinsics.z((String)object4);
                        } else {
                            object6 = object5;
                        }
                        object4 = new c0(testAdNativeMultipleActivity);
                        ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object6, (com.transsion.ad.bidding.base.r)object4, (BiddingIntermediateMaterialBean)object3);
                    }
                } else {
                    object2 = TestAdNativeMultipleActivity.T(testAdNativeMultipleActivity);
                    if (object2 == null) {
                        Intrinsics.z((String)object5);
                        n8 = 0;
                        object2 = null;
                    }
                    object2 = ((r)object2).c;
                    object5 = TestAdNativeMultipleActivity.V(testAdNativeMultipleActivity);
                    if (object5 == null) {
                        Intrinsics.z((String)object4);
                    } else {
                        object6 = object5;
                    }
                    object4 = new c0(testAdNativeMultipleActivity);
                    ((NativeWrapperAdView)object2).bindNativeView((BiddingNativeManager)object6, (com.transsion.ad.bidding.base.r)object4, (BiddingIntermediateMaterialBean)object3);
                }
                n8 = n9;
            }
        }
    }
}

