/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.content.Context;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.test.ad_example.TestAdNativeSspActivity;
import com.transsion.ad.test.ad_example.g0;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import di.a;
import java.util.Iterator;
import java.util.List;
import ji.u;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oi.b;
import oi.b$a;

public final class TestAdNativeSspActivity$a
extends a {
    final /* synthetic */ TestAdNativeSspActivity d;

    TestAdNativeSspActivity$a(TestAdNativeSspActivity testAdNativeSspActivity) {
        this.d = testAdNativeSspActivity;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        TestAdNativeSspActivity testAdNativeSspActivity = this.d;
        object = object != null ? ((TAdErrorCode)object).getErrorMessage() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onBiddingError() --> p0 = ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        b$a.c(testAdNativeSspActivity, 6, string2, null, false, 12, null);
    }

    public void k(List list2) {
        Object object;
        int n8;
        TestAdNativeSspActivity$a testAdNativeSspActivity$a = this;
        super.k(list2);
        Iterator iterator = this.d;
        if (list2 != null) {
            n8 = list2.size();
            object = n8;
        } else {
            n8 = 0;
            object = null;
        }
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u83b7\u53d6\u5230\u5e7f\u544a ");
        ((StringBuilder)object2).append(object);
        ((StringBuilder)object2).append(" \u6761\u5e7f\u544a\u6570\u636e\uff0c\u5f00\u59cb\u6e32\u67d3\u5e7f\u544a\u89c6\u56fe...");
        object2 = ((StringBuilder)object2).toString();
        int n9 = 13;
        int n10 = 0;
        n8 = 0;
        object = null;
        boolean bl = false;
        Object object3 = null;
        int n11 = 0;
        b$a.c((b)((Object)iterator), 0, (String)object2, null, false, n9, null);
        if (list2 != null) {
            iterator = list2;
            iterator = list2;
            object = testAdNativeSspActivity$a.d;
            iterator = iterator.iterator();
            int n12 = 0;
            object2 = null;
            while (bl = iterator.hasNext()) {
                int n13;
                g0 g02;
                Object object4;
                NativeWrapperAdView nativeWrapperAdView;
                object3 = iterator.next();
                n11 = n12 + 1;
                if (n12 < 0) {
                    CollectionsKt.u();
                }
                BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = object3;
                biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean)object3;
                object3 = "nativeManager";
                String string2 = "binding";
                if (n12 != 0) {
                    n10 = 1;
                    if (n12 != n10) {
                        n10 = 2;
                        if (n12 == n10) {
                            object2 = TestAdNativeSspActivity.T((TestAdNativeSspActivity)object);
                            if (object2 == null) {
                                Intrinsics.z(string2);
                                n12 = 0;
                                object2 = null;
                            }
                            nativeWrapperAdView = ((u)object2).e;
                            object2 = TestAdNativeSspActivity.V((TestAdNativeSspActivity)object);
                            if (object2 == null) {
                                Intrinsics.z((String)object3);
                                object4 = null;
                            } else {
                                object4 = object2;
                            }
                            g02 = new g0((Context)object);
                            n13 = 2;
                            NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView, (BiddingSspNativeManager)object4, null, g02, biddingIntermediateMaterialBean, n13, null);
                        }
                    } else {
                        object2 = TestAdNativeSspActivity.T((TestAdNativeSspActivity)object);
                        if (object2 == null) {
                            Intrinsics.z(string2);
                            n12 = 0;
                            object2 = null;
                        }
                        nativeWrapperAdView = ((u)object2).d;
                        object2 = TestAdNativeSspActivity.V((TestAdNativeSspActivity)object);
                        if (object2 == null) {
                            Intrinsics.z((String)object3);
                            object4 = null;
                        } else {
                            object4 = object2;
                        }
                        g02 = new g0((Context)object);
                        n13 = 2;
                        NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView, (BiddingSspNativeManager)object4, null, g02, biddingIntermediateMaterialBean, n13, null);
                    }
                } else {
                    object2 = TestAdNativeSspActivity.T((TestAdNativeSspActivity)object);
                    if (object2 == null) {
                        Intrinsics.z(string2);
                        n12 = 0;
                        object2 = null;
                    }
                    nativeWrapperAdView = ((u)object2).c;
                    object2 = TestAdNativeSspActivity.V((TestAdNativeSspActivity)object);
                    if (object2 == null) {
                        Intrinsics.z((String)object3);
                        object4 = null;
                    } else {
                        object4 = object2;
                    }
                    g02 = new g0((Context)object);
                    n13 = 2;
                    NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView, (BiddingSspNativeManager)object4, null, g02, biddingIntermediateMaterialBean, n13, null);
                }
                n12 = n11;
            }
        }
    }
}

