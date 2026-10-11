/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.content.res.Resources;
import android.net.Network;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.connect.b$a;
import com.transsion.transfer.wifi.ui.WifiConnectActivity;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import gv.c;
import java.net.InetAddress;
import kotlin.jvm.internal.Intrinsics;
import lv.a;

public final class WifiConnectActivity$b
implements b {
    final /* synthetic */ WifiConnectActivity a;
    final /* synthetic */ a b;

    WifiConnectActivity$b(WifiConnectActivity wifiConnectActivity, a a9) {
        this.a = wifiConnectActivity;
        this.b = a9;
    }

    public void a(Network network) {
        b$a.b(this, network);
    }

    public void b(int n8) {
        Object object = g.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> connectWifi() --> onFail() --> code = ");
        stringBuilder.append(n8);
        Object object2 = stringBuilder.toString();
        g.h((g)object, (String)object2, false, 2, null);
        ((c)this.a.getMViewBinding()).d.resume();
        this.a.Y0();
        object2 = uh.b.a;
        object = this.a.getResources();
        int n9 = R$string.transfer_wifi_connect_dialog_failed;
        object = ((Resources)object).getString(n9);
        ((uh.b$a)object2).e((CharSequence)object);
    }

    public void c(InetAddress inetAddress) {
        b$a.e(this, inetAddress);
    }

    public void d(int n8) {
        b$a.a(this, n8);
    }

    public void e(String string2) {
        Intrinsics.h(string2, "ip");
        b$a.c(this, string2);
        Object object = WifiUtils.a.l();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onParsingSuccess: ip:");
        stringBuilder.append(string2);
        String string3 = ", WifiUtils.getLocalIP():";
        stringBuilder.append(string3);
        stringBuilder.append((String)object);
        object = this.a;
        boolean bl = WifiConnectActivity.S0((WifiConnectActivity)object);
        if (bl) {
            object = this.a;
            WifiConnectActivity.R0((WifiConnectActivity)object, string2);
        } else {
            object = this.a;
            WifiConnectActivity.U0((WifiConnectActivity)object, string2);
        }
    }

    public void onStart() {
        b$a.d(this);
        WifiConnectActivity wifiConnectActivity = this.a;
        a a9 = this.b;
        WifiConnectActivity.V0(wifiConnectActivity, a9);
    }
}

