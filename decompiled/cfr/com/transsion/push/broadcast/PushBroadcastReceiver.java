/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.core.utils.d;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.ServiceUtils;
import qk.a;

public class PushBroadcastReceiver
extends BroadcastReceiver {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onReceive(Context object, Intent object2) {
        String string2 = "android.net.conn.CONNECTIVITY_CHANGE";
        boolean bl = string2.equals(object2 = ((Intent)object2).getAction());
        if (!bl) return;
        object2 = ((Context)object).getApplicationContext();
        a.b((Context)object2);
        bl = d.a();
        if (!bl) return;
        try {
            object2 = new Bundle();
            string2 = "service_type";
            String string3 = "sync_config";
            ((BaseBundle)object2).putString(string2, string3);
            object = ((Context)object).getApplicationContext();
            ServiceUtils.startJobThread((Context)object, (Bundle)object2);
            object = Tracker.getInstance();
            ((Tracker)object).trackActiveSyncInit();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

