/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdInterstitialActivity$a;
import com.transsion.ad.test.ad_example.TestAdInterstitialActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.w;
import ji.n;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdInterstitialActivity
extends TestBaseActivity {
    private n a;
    private BiddingInterstitialManager b;
    private final TestAdInterstitialActivity$a c;

    public TestAdInterstitialActivity() {
        TestAdInterstitialActivity$a testAdInterstitialActivity$a;
        this.c = testAdInterstitialActivity$a = new TestAdInterstitialActivity$a(this);
    }

    public static /* synthetic */ void R(TestAdInterstitialActivity testAdInterstitialActivity, View view) {
        TestAdInterstitialActivity.V(testAdInterstitialActivity, view);
    }

    public static final /* synthetic */ TestAdInterstitialActivity$a T(TestAdInterstitialActivity testAdInterstitialActivity) {
        return testAdInterstitialActivity.c;
    }

    public static final /* synthetic */ BiddingInterstitialManager U(TestAdInterstitialActivity testAdInterstitialActivity) {
        return testAdInterstitialActivity.b;
    }

    private static final void V(TestAdInterstitialActivity testAdInterstitialActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdInterstitialActivity);
        TestAdInterstitialActivity$onCreate$1$1 testAdInterstitialActivity$onCreate$1$1 = new TestAdInterstitialActivity$onCreate$1$1(testAdInterstitialActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdInterstitialActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_int";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = n.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((n)object).b();
        this.setContentView((View)object);
        this.b = object = new BiddingInterstitialManager();
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((n)object2).b;
        object2 = new w(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingInterstitialManager biddingInterstitialManager = this.b;
        if (biddingInterstitialManager == null) {
            Intrinsics.z("interstitialManager");
            biddingInterstitialManager = null;
        }
        biddingInterstitialManager.V();
    }
}

