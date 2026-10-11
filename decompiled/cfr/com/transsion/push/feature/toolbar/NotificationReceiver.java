/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.baselib.report.l;
import com.transsion.push.feature.toolbar.NotificationReceiver$a;
import com.transsion.push.utils.k;
import lg.a;
import lg.a$a;

public final class NotificationReceiver
extends BroadcastReceiver {
    public static final NotificationReceiver$a a;

    static {
        NotificationReceiver$a notificationReceiver$a;
        a = notificationReceiver$a = new NotificationReceiver$a(null);
    }

    public void onReceive(Context object, Intent intent) {
        Object object2 = lg.a.a;
        String string2 = null;
        String string3 = intent != null ? intent.getAction() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onReceiver\uff0c context:");
        stringBuilder.append(object);
        stringBuilder.append(" action ");
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        boolean bl = true;
        String string4 = "NotificationReceiver";
        ((a$a)object2).c(string4, string3, bl);
        if (object != null) {
            object = l.a;
            object2 = intent != null ? intent.getAction() : null;
            ((l)object).t((String)object2);
            object = k.a;
            if (intent != null) {
                string2 = intent.getAction();
            }
            ((k)object).p(string2);
        }
    }
}

