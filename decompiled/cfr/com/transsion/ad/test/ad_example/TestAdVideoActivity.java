/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdVideoActivity$a;
import com.transsion.ad.test.ad_example.TestAdVideoActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.e0;
import ji.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdVideoActivity
extends TestBaseActivity {
    private BiddingVideoManager a;
    private b0 b;
    private final TestAdVideoActivity$a c;

    public TestAdVideoActivity() {
        TestAdVideoActivity$a testAdVideoActivity$a;
        this.c = testAdVideoActivity$a = new TestAdVideoActivity$a(this);
    }

    public static /* synthetic */ void R(TestAdVideoActivity testAdVideoActivity, View view) {
        TestAdVideoActivity.V(testAdVideoActivity, view);
    }

    public static final /* synthetic */ TestAdVideoActivity$a T(TestAdVideoActivity testAdVideoActivity) {
        return testAdVideoActivity.c;
    }

    public static final /* synthetic */ BiddingVideoManager U(TestAdVideoActivity testAdVideoActivity) {
        return testAdVideoActivity.a;
    }

    private static final void V(TestAdVideoActivity testAdVideoActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdVideoActivity);
        TestAdVideoActivity$onCreate$1$1 testAdVideoActivity$onCreate$1$1 = new TestAdVideoActivity$onCreate$1$1(testAdVideoActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdVideoActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_v";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = b0.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((b0)object).b();
        this.setContentView((View)object);
        this.a = object = new BiddingVideoManager();
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((b0)object2).b;
        object2 = new e0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.a;
        if (biddingVideoManager == null) {
            Intrinsics.z("videoManager");
            biddingVideoManager = null;
        }
        biddingVideoManager.V();
    }
}

