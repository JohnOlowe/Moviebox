/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.PushManager;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.push.utils.ServiceUtils;
import com.transsion.push.utils.r;

public class HandlerBroadcastReceiver
extends BroadcastReceiver {
    private void a(Context context, Intent object) {
        CharSequence charSequence = "message";
        Object object2 = new Bundle();
        object = ((Intent)object).getStringExtra((String)charSequence);
        ((BaseBundle)object2).putString((String)charSequence, (String)object);
        object = "service_type";
        ((BaseBundle)object2).putString((String)object, (String)charSequence);
        context = context.getApplicationContext();
        try {
            ServiceUtils.startTargetIntentService(context, (Bundle)object2);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            charSequence = new StringBuilder();
            object2 = "e:";
            ((StringBuilder)charSequence).append((String)object2);
            String string2 = exception.getMessage();
            ((StringBuilder)charSequence).append(string2);
            string2 = ((StringBuilder)charSequence).toString();
            ((ObjectLogUtils)object).i(string2);
        }
    }

    public void onReceive(Context context, Intent intent) {
        Object object = PushManager.getInstance();
        Object object2 = context.getApplicationContext();
        ((PushManager)object).init((Context)object2);
        Tracker.getInstance().init();
        object = PushLogUtils.LOG;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("receive messages,action:");
        String string2 = intent.getAction();
        ((StringBuilder)object2).append(string2);
        object2 = ((StringBuilder)object2).toString();
        ((ObjectLogUtils)object).g(object2);
        object = new StringBuilder();
        object2 = context.getPackageName();
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(".push.action");
        object = ((StringBuilder)object).toString();
        object2 = intent.getAction();
        boolean bl = ((String)object).equals(object2);
        if (bl) {
            r.f(context, intent);
        } else {
            object = "tpush.intent.action.TPUSH_MSG_RECEIVER";
            object2 = intent.getAction();
            bl = ((String)object).equals(object2);
            if (bl) {
                this.a(context, intent);
            }
        }
    }
}

