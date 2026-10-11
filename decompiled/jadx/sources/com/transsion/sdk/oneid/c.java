package com.transsion.sdk.oneid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: source */
class c extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private boolean f60762a = true;

    c() {
    }

    public void onReceive(Context context, Intent intent) {
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        }
        if (this.f60762a) {
            this.f60762a = false;
            return;
        }
        try {
            if (b.p(context)) {
                e.a(context).l();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
