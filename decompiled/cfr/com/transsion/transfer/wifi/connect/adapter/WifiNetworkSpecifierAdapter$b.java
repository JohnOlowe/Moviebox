/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.util.g;
import kotlin.jvm.internal.Intrinsics;

public final class WifiNetworkSpecifierAdapter$b
implements f {
    final /* synthetic */ WifiNetworkSpecifierAdapter a;

    WifiNetworkSpecifierAdapter$b(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
        this.a = wifiNetworkSpecifierAdapter;
    }

    public /* synthetic */ void onCreate(u u8) {
        e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        e.b(this, u8);
    }

    public /* synthetic */ void onPause(u u8) {
        e.c(this, u8);
    }

    public void onResume(u object) {
        String string2 = "owner";
        Intrinsics.h(object, string2);
        e.d(this, (u)object);
        object = this.a;
        boolean bl = WifiNetworkSpecifierAdapter.o((WifiNetworkSpecifierAdapter)object);
        if (bl && (object = this.a.h()) != null) {
            int n8 = 2012;
            object.b(n8);
        }
    }

    public /* synthetic */ void onStart(u u8) {
        e.e(this, u8);
    }

    public void onStop(u object) {
        Intrinsics.h(object, "owner");
        e.f(this, (u)object);
        WifiNetworkSpecifierAdapter.p(this.a, true);
        object = g.a;
        String string2 = this.a.e();
        boolean bl = WifiNetworkSpecifierAdapter.o(this.a);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> observer --> onStop() -- isStop = ");
        stringBuilder.append(bl);
        string2 = stringBuilder.toString();
        g.h((g)object, string2, false, 2, null);
    }
}

