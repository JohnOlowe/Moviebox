package com.transsion.ad.test.ad_example;

import android.os.Handler;
import android.os.Message;

/* compiled from: source */
public final /* synthetic */ class o implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TestAdH5Activity f51706a;

    public /* synthetic */ o(TestAdH5Activity testAdH5Activity) {
        this.f51706a = testAdH5Activity;
    }

    public final boolean handleMessage(Message message) {
        return TestAdH5Activity.d0(this.f51706a, message);
    }
}
