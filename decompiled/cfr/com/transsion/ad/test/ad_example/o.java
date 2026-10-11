/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Handler;
import android.os.Message;
import com.transsion.ad.test.ad_example.TestAdH5Activity;

public final class o
implements Handler.Callback {
    public final /* synthetic */ TestAdH5Activity a;

    public /* synthetic */ o(TestAdH5Activity testAdH5Activity) {
        this.a = testAdH5Activity;
    }

    public final boolean handleMessage(Message message) {
        return TestAdH5Activity.R(this.a, message);
    }
}

