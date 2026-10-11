/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import com.transsion.transfer.wifi.ui.WifiConnectActivity;
import gv.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xe.a;

public final class WifiConnectActivity$a
implements a {
    final /* synthetic */ WifiConnectActivity a;

    WifiConnectActivity$a(WifiConnectActivity wifiConnectActivity) {
        this.a = wifiConnectActivity;
    }

    public void a(List list2) {
        Intrinsics.h(list2, "resultPoints");
    }

    public void b(xe.c object) {
        Intrinsics.h(object, "result");
        Object object2 = ((xe.c)object).e();
        if (object2 != null) {
            ((c)this.a.getMViewBinding()).d.pause();
            object = ((xe.c)object).e();
            object2 = this.a;
            Intrinsics.e(object);
            WifiConnectActivity.T0((WifiConnectActivity)object2, (String)object);
        }
    }
}

