/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.Intent;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.json.b;
import com.transsion.push.bean.PushMessage;
import com.transsion.push.tracker.Tracker;
import com.transsion.push.utils.PushLogUtils;
import com.transsion.pushui.activity.TransparentActivity;
import qk.a;

class PushIml$1
implements Runnable {
    final /* synthetic */ PushMessage val$message;

    PushIml$1(PushMessage pushMessage) {
        this.val$message = pushMessage;
    }

    public void run() {
        Object object = new Intent();
        Object object2 = "message";
        Object object3 = this.val$message;
        object3 = b.b(object3);
        ((Intent)object).putExtra((String)object2, (String)object3);
        object2 = this.val$message;
        object2 = ((PushMessage)object2).packageName;
        object3 = TransparentActivity.class;
        object3 = ((Class)object3).getName();
        ((Intent)object).setClassName((String)object2, (String)object3);
        int n8 = 0x10000000;
        ((Intent)object).setFlags(n8);
        object2 = a.a();
        ((Context)object2).startActivity((Intent)object);
        object3 = Tracker.getInstance();
        object = this.val$message;
        long l8 = ((PushMessage)object).messageId;
        int n9 = ((PushMessage)object).type;
        String string2 = ((PushMessage)object).timeStamp;
        String string3 = "success";
        try {
            ((Tracker)object3).trackMessage(l8, n9, string2, string3, 0);
        }
        catch (Exception exception) {
            object2 = PushLogUtils.LOG;
            ((ObjectLogUtils)object2).i(exception);
        }
    }
}

