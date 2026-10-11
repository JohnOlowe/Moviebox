/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.transsion.athena.taaneh.aatnhe;
import com.transsion.athena.taaneh.anehat;
import com.transsion.ga.AthenaAnalytics;

class h
extends BroadcastReceiver {
    private boolean a = true;

    h() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onReceive(Context object, Intent object2) {
        Exception exception3;
        block8: {
            int n8;
            int n9;
            block7: {
                String string2 = "android.net.conn.CONNECTIVITY_CHANGE";
                boolean bl = string2.equals(object2 = ((Intent)object2).getAction());
                if (bl) {
                    boolean bl2 = this.a;
                    if (bl2) {
                        this.a = false;
                        return;
                    }
                    try {
                        bl2 = aatnhe.c((Context)object);
                        if (!bl2) return;
                        boolean bl3 = com.transsion.athena.config.data.model.anehat.c((Context)object);
                        if (!bl3) return;
                        AthenaAnalytics.f0();
                        AthenaAnalytics.E();
                        return;
                    }
                    catch (Exception exception2) {
                        exception2.printStackTrace();
                        return;
                    }
                }
                string2 = "android.location.PROVIDERS_CHANGED";
                n9 = string2.equals(object2);
                if (n9 == 0) return;
                object2 = "android.permission.ACCESS_FINE_LOCATION";
                n9 = anehat.a((Context)object, (String)object2);
                if (n9 == 0) {
                    object2 = "android.permission.ACCESS_COARSE_LOCATION";
                    n9 = anehat.a((Context)object, (String)object2);
                    if (n9 == 0) return;
                }
                try {
                    object = ((Context)object).getApplicationContext();
                    object2 = "location";
                    object = ((Context)object).getSystemService((String)object2);
                    object = (LocationManager)object;
                    object2 = "gps";
                    n9 = ((LocationManager)object).isProviderEnabled((String)object2);
                    if (n9 != 0) break block7;
                    object2 = "network";
                    n8 = ((LocationManager)object).isProviderEnabled((String)object2) ? 1 : 0;
                    if (n8 == 0) return;
                }
                catch (Exception exception3) {
                    break block8;
                }
            }
            n8 = 9999;
            object = AthenaAnalytics.K(n8);
            n9 = 502;
            long l8 = 3000L;
            ((AthenaAnalytics)object).k(n9, l8);
            return;
        }
        exception3.printStackTrace();
    }
}

