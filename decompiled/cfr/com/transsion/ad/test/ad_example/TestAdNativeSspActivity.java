/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdNativeSspActivity$a;
import com.transsion.ad.test.ad_example.TestAdNativeSspActivity$onCreate$1$1;
import com.transsion.ad.test.ad_example.b0;
import ji.u;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdNativeSspActivity
extends TestBaseActivity {
    private u a;
    private BiddingSspNativeManager b;
    private final TestAdNativeSspActivity$a c;

    public TestAdNativeSspActivity() {
        TestAdNativeSspActivity$a testAdNativeSspActivity$a;
        this.c = testAdNativeSspActivity$a = new TestAdNativeSspActivity$a(this);
    }

    public static /* synthetic */ void R(TestAdNativeSspActivity testAdNativeSspActivity, View view) {
        TestAdNativeSspActivity.W(testAdNativeSspActivity, view);
    }

    public static final /* synthetic */ u T(TestAdNativeSspActivity testAdNativeSspActivity) {
        return testAdNativeSspActivity.a;
    }

    public static final /* synthetic */ TestAdNativeSspActivity$a U(TestAdNativeSspActivity testAdNativeSspActivity) {
        return testAdNativeSspActivity.c;
    }

    public static final /* synthetic */ BiddingSspNativeManager V(TestAdNativeSspActivity testAdNativeSspActivity) {
        return testAdNativeSspActivity.b;
    }

    private static final void W(TestAdNativeSspActivity testAdNativeSspActivity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdNativeSspActivity);
        TestAdNativeSspActivity$onCreate$1$1 testAdNativeSspActivity$onCreate$1$1 = new TestAdNativeSspActivity$onCreate$1$1(testAdNativeSspActivity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdNativeSspActivity$onCreate$1$1, 3, null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.a = object = u.c(this.getLayoutInflater());
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((u)object).b();
        this.setContentView((View)object);
        this.b = object = new BiddingSspNativeManager();
        object = this.a;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((u)object2).b;
        object2 = new b0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        BiddingSspNativeManager biddingSspNativeManager = this.b;
        if (biddingSspNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingSspNativeManager = null;
        }
        biddingSspNativeManager.V();
    }
}

