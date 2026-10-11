/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdNativeMultipleActivity$a;
import com.transsion.ad.test.ad_example.TestAdNativeMultipleActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.a0;
import ji.r;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdNativeMultipleActivity
extends TestBaseActivity {
    private r a;
    private BiddingNativeManager b;
    private final TestAdNativeMultipleActivity$a c;

    public TestAdNativeMultipleActivity() {
        TestAdNativeMultipleActivity$a testAdNativeMultipleActivity$a;
        this.c = testAdNativeMultipleActivity$a = new TestAdNativeMultipleActivity$a(this);
    }

    public static /* synthetic */ void R(TestAdNativeMultipleActivity testAdNativeMultipleActivity, View view) {
        TestAdNativeMultipleActivity.W(testAdNativeMultipleActivity, view);
    }

    public static final /* synthetic */ r T(TestAdNativeMultipleActivity testAdNativeMultipleActivity) {
        return testAdNativeMultipleActivity.a;
    }

    public static final /* synthetic */ TestAdNativeMultipleActivity$a U(TestAdNativeMultipleActivity testAdNativeMultipleActivity) {
        return testAdNativeMultipleActivity.c;
    }

    public static final /* synthetic */ BiddingNativeManager V(TestAdNativeMultipleActivity testAdNativeMultipleActivity) {
        return testAdNativeMultipleActivity.b;
    }

    private static final void W(TestAdNativeMultipleActivity testAdNativeMultipleActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdNativeMultipleActivity);
        TestAdNativeMultipleActivity$onCreate$1$1 testAdNativeMultipleActivity$onCreate$1$1 = new TestAdNativeMultipleActivity$onCreate$1$1(testAdNativeMultipleActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdNativeMultipleActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = r.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((r)object).b();
        this.setContentView((View)object);
        this.b = object = new BiddingNativeManager();
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((r)object2).b;
        object2 = new a0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.b;
        if (biddingNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingNativeManager = null;
        }
        biddingNativeManager.V();
    }
}

