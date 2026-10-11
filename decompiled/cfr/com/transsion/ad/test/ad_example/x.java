/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.view.View;
import com.transsion.ad.test.ad_example.TestAdNativeActivity;

public final class x
implements View.OnClickListener {
    public final /* synthetic */ TestAdNativeActivity a;

    public /* synthetic */ x(TestAdNativeActivity testAdNativeActivity) {
        this.a = testAdNativeActivity;
    }

    public final void onClick(View view) {
        TestAdNativeActivity.R(this.a, view);
    }
}

