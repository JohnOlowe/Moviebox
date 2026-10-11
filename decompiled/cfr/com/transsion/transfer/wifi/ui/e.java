/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import com.transsion.transfer.wifi.ui.WifiConnectActivity;
import kotlin.jvm.functions.Function2;

public final class e
implements Function2 {
    public final /* synthetic */ WifiConnectActivity a;

    public /* synthetic */ e(WifiConnectActivity wifiConnectActivity) {
        this.a = wifiConnectActivity;
    }

    public final Object invoke(Object object, Object object2) {
        WifiConnectActivity wifiConnectActivity = this.a;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return WifiConnectActivity.M0(wifiConnectActivity, bl, (String)object2);
    }
}

