/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.splash.b;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdSplashActivity$a;
import com.transsion.ad.test.ad_example.TestAdSplashActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.d0;
import ji.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdSplashActivity
extends TestBaseActivity {
    private b a;
    private a0 b;
    private final TestAdSplashActivity$a c;

    public TestAdSplashActivity() {
        TestAdSplashActivity$a testAdSplashActivity$a;
        this.c = testAdSplashActivity$a = new TestAdSplashActivity$a(this);
    }

    public static /* synthetic */ void R(TestAdSplashActivity testAdSplashActivity, View view) {
        TestAdSplashActivity.V(testAdSplashActivity, view);
    }

    public static final /* synthetic */ TestAdSplashActivity$a T(TestAdSplashActivity testAdSplashActivity) {
        return testAdSplashActivity.c;
    }

    public static final /* synthetic */ b U(TestAdSplashActivity testAdSplashActivity) {
        return testAdSplashActivity.a;
    }

    private static final void V(TestAdSplashActivity testAdSplashActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdSplashActivity);
        TestAdSplashActivity$onCreate$1$1 testAdSplashActivity$onCreate$1$1 = new TestAdSplashActivity$onCreate$1$1(testAdSplashActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdSplashActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_s";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = a0.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((a0)object).b();
        this.setContentView((View)object);
        this.a = object = new b();
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((a0)object2).b;
        object2 = new d0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
    }
}

