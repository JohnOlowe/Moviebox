package com.transsion.ga;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.athena.config.data.model.anehat;
import com.transsion.athena.taaneh.aatnhe;

/* compiled from: source */
class h extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private boolean f53333a = true;

    h() {
    }

    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            if (this.f53333a) {
                this.f53333a = false;
                return;
            }
            try {
                if (aatnhe.c(context) && anehat.c(context)) {
                    AthenaAnalytics.f0();
                    AthenaAnalytics.E();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else if (!"android.location.PROVIDERS_CHANGED".equals(action)) {
        } else {
            if (com.transsion.athena.taaneh.anehat.a(context, "android.permission.ACCESS_FINE_LOCATION") || com.transsion.athena.taaneh.anehat.a(context, "android.permission.ACCESS_COARSE_LOCATION")) {
                try {
                    LocationManager locationManager = (LocationManager) context.getApplicationContext().getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
                    if (!locationManager.isProviderEnabled("gps")) {
                        if (!locationManager.isProviderEnabled("network")) {
                            return;
                        }
                    }
                    AthenaAnalytics.K(9999).k(502, 3000);
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        }
    }
}
