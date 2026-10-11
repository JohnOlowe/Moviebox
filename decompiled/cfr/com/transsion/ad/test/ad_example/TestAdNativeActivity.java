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
import com.transsion.ad.test.ad_example.TestAdNativeActivity$nativeListener$1;
import com.transsion.ad.test.ad_example.TestAdNativeActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.x;
import ji.s;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdNativeActivity
extends TestBaseActivity {
    private BiddingNativeManager a;
    private s b;
    private final TestAdNativeActivity$nativeListener$1 c;

    public TestAdNativeActivity() {
        TestAdNativeActivity$nativeListener$1 testAdNativeActivity$nativeListener$1;
        this.c = testAdNativeActivity$nativeListener$1 = new TestAdNativeActivity$nativeListener$1(this);
    }

    public static /* synthetic */ void R(TestAdNativeActivity testAdNativeActivity, View view) {
        TestAdNativeActivity.W(testAdNativeActivity, view);
    }

    public static final /* synthetic */ s T(TestAdNativeActivity testAdNativeActivity) {
        return testAdNativeActivity.b;
    }

    public static final /* synthetic */ TestAdNativeActivity$nativeListener$1 U(TestAdNativeActivity testAdNativeActivity) {
        return testAdNativeActivity.c;
    }

    public static final /* synthetic */ BiddingNativeManager V(TestAdNativeActivity testAdNativeActivity) {
        return testAdNativeActivity.a;
    }

    private static final void W(TestAdNativeActivity testAdNativeActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdNativeActivity);
        TestAdNativeActivity$onCreate$1$1 testAdNativeActivity$onCreate$1$1 = new TestAdNativeActivity$onCreate$1$1(testAdNativeActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdNativeActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = s.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((s)object).b();
        this.setContentView((View)object);
        this.a = object = new BiddingNativeManager();
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((s)object2).b;
        object2 = new x(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.a;
        if (biddingNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingNativeManager = null;
        }
        biddingNativeManager.V();
    }
}

