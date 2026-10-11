/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.e;

class c
extends BroadcastReceiver {
    private boolean a = true;

    c() {
    }

    public void onReceive(Context object, Intent object2) {
        block6: {
            String string2 = "android.net.conn.CONNECTIVITY_CHANGE";
            boolean bl = string2.equals(object2 = ((Intent)object2).getAction());
            if (bl) {
                bl = this.a;
                if (bl) {
                    this.a = false;
                    return;
                }
                bl = b.p((Context)object);
                if (!bl) break block6;
                object = e.a((Context)object);
                try {
                    ((e)object).l();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }
}

