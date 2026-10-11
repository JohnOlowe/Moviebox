/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.view.View;
import com.transsion.ad.test.ad_example.TestAdH5Activity;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ TestAdH5Activity a;

    public /* synthetic */ n(TestAdH5Activity testAdH5Activity) {
        this.a = testAdH5Activity;
    }

    public final void onClick(View view) {
        TestAdH5Activity.V(this.a, view);
    }
}

