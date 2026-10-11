/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import com.transsion.transfer.wifi.ui.WifiConnectActivity;
import lv.a;

public final class o
implements Runnable {
    public final /* synthetic */ WifiConnectActivity a;
    public final /* synthetic */ a b;

    public /* synthetic */ o(WifiConnectActivity wifiConnectActivity, a a9) {
        this.a = wifiConnectActivity;
        this.b = a9;
    }

    public final void run() {
        WifiConnectActivity wifiConnectActivity = this.a;
        a a9 = this.b;
        WifiConnectActivity.L0(wifiConnectActivity, a9);
    }
}

