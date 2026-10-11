/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.home;

import android.os.Handler;
import android.os.Message;
import com.transsion.home.fragment.home.HomeSearchViewManager;

public final class w
implements Handler.Callback {
    public final /* synthetic */ HomeSearchViewManager a;

    public /* synthetic */ w(HomeSearchViewManager homeSearchViewManager) {
        this.a = homeSearchViewManager;
    }

    public final boolean handleMessage(Message message) {
        return HomeSearchViewManager.g(this.a, message);
    }
}

