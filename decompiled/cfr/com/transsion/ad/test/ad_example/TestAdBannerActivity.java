/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.banner.a;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdBannerActivity$bannerListener$1;
import com.transsion.ad.test.ad_example.TestAdBannerActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.m;
import ji.k;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdBannerActivity
extends TestBaseActivity {
    private k a;
    private a b;
    private final TestAdBannerActivity$bannerListener$1 c;

    public TestAdBannerActivity() {
        TestAdBannerActivity$bannerListener$1 testAdBannerActivity$bannerListener$1;
        this.c = testAdBannerActivity$bannerListener$1 = new TestAdBannerActivity$bannerListener$1(this);
    }

    public static /* synthetic */ void R(TestAdBannerActivity testAdBannerActivity, View view) {
        TestAdBannerActivity.X(testAdBannerActivity, view);
    }

    public static final /* synthetic */ TestAdBannerActivity$bannerListener$1 T(TestAdBannerActivity testAdBannerActivity) {
        return testAdBannerActivity.c;
    }

    public static final /* synthetic */ a U(TestAdBannerActivity testAdBannerActivity) {
        return testAdBannerActivity.b;
    }

    public static final /* synthetic */ k V(TestAdBannerActivity testAdBannerActivity) {
        return testAdBannerActivity.a;
    }

    public static final /* synthetic */ void W(TestAdBannerActivity testAdBannerActivity, a a9) {
        testAdBannerActivity.b = a9;
    }

    private static final void X(TestAdBannerActivity testAdBannerActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdBannerActivity);
        TestAdBannerActivity$onCreate$1$1 testAdBannerActivity$onCreate$1$1 = new TestAdBannerActivity$onCreate$1$1(testAdBannerActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdBannerActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_b";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = k.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((k)object).b();
        this.setContentView((View)object);
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((k)object2).b;
        object2 = new m(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        a a9 = this.b;
        if (a9 != null) {
            a9.V();
        }
    }
}

