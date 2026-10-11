/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

public final class DirectConnectAdapter$WifiP2PReceive
extends BroadcastReceiver {
    private Function2 a;

    public final void a(Function2 function2) {
        Intrinsics.h(function2, "callback");
        this.a = function2;
    }

    public void onReceive(Context object, Intent intent) {
        Function2 function2 = this.a;
        if (function2 != null) {
            object = (Unit)function2.invoke(object, intent);
        }
    }
}

