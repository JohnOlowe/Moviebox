/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import com.transsion.athena.enatha.athena;
import com.transsion.athena.enatha.enatha;

class enatha$hatnea
implements LocationListener {
    final /* synthetic */ enatha a;

    enatha$hatnea(enatha enatha2) {
        this.a = enatha2;
    }

    public void onLocationChanged(Location object) {
        block11: {
            Object object2 = this.a;
            Handler handler = ((athena)object2).b;
            if (handler != null) {
                object2 = enatha.c((enatha)object2);
                handler.removeCallbacks((Runnable)object2);
            }
            object2 = this.a;
            enatha.a((enatha)object2, (Location)object);
            object = this.a;
            object = ((athena)object).a;
            object = ((Context)object).getApplicationContext();
            object2 = "location";
            object = ((Context)object).getSystemService((String)object2);
            object = (LocationManager)object;
            if (object == null) break block11;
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

    public void onProviderDisabled(String string2) {
    }

    public void onProviderEnabled(String string2) {
    }

    public void onStatusChanged(String string2, int n8, Bundle bundle) {
    }
}

