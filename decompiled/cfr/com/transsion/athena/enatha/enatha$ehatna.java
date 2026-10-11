/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.enatha.enatha;

class enatha$ehatna
implements Runnable {
    final /* synthetic */ enatha a;

    enatha$ehatna(enatha enatha2) {
        this.a = enatha2;
    }

    public void run() {
        block10: {
            Object object = this.a;
            Object object2 = null;
            enatha.a((enatha)object, null);
            object = this.a;
            object = ((athena)object).a;
            object = ((Context)object).getApplicationContext();
            object2 = "location";
            object = ((Context)object).getSystemService((String)object2);
            object = (LocationManager)object;
            if (object == null) break block10;
            object2 = this.a;
            object2 = enatha.b((enatha)object2);
            try {
                ((LocationManager)object).removeUpdates((LocationListener)object2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
    }
}

