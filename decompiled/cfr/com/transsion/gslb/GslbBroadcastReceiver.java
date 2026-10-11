/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.Utils;
import com.transsion.gslb.Worker;

public class GslbBroadcastReceiver
extends BroadcastReceiver {
    public void onReceive(Context object, Intent object2) {
        block4: {
            object2 = "android.net.conn.CONNECTIVITY_CHANGE";
            object = ((Intent)object2).getAction();
            boolean bl = ((String)object2).equals(object);
            if (bl) {
                object = GslbSdk.getWorker();
                if (object == null) break block4;
                try {
                    ((Worker)object).retry();
                }
                catch (Exception exception) {
                    object2 = Utils.LOG;
                    String string2 = Log.getStackTraceString(exception);
                    ((ObjectLogUtils)object2).i(string2);
                }
            }
        }
    }
}

