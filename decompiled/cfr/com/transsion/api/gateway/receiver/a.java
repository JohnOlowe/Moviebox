/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.utils.NetworkUtils;

public class a
extends BroadcastReceiver {
    public void onReceive(Context object, Intent object2) {
        object2 = "android.net.conn.CONNECTIVITY_CHANGE";
        object = ((Intent)object2).getAction();
        boolean bl = ((String)object2).equals(object);
        if (bl) {
            bl = GateWaySdk.isOkhttpIntegrated();
            if (!bl) {
                return;
            }
            NetworkUtils.checkNetworkState();
        }
    }
}

