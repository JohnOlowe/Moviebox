package com.transsion.home.fragment.home;

import android.os.Handler;
import android.os.Message;

/* compiled from: source */
public final /* synthetic */ class w implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeSearchViewManager f54310a;

    public /* synthetic */ w(HomeSearchViewManager homeSearchViewManager) {
        this.f54310a = homeSearchViewManager;
    }

    public final boolean handleMessage(Message message) {
        return HomeSearchViewManager.H(this.f54310a, message);
    }
}
