/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid;

import android.os.Handler;
import android.os.Message;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.d;

class d$a
extends Handler {
    final /* synthetic */ d a;

    d$a(d d9) {
        this.a = d9;
    }

    public void handleMessage(Message message) {
        Object object = new StringBuilder();
        String string2 = "ReplyMessenger msg.what = ";
        ((StringBuilder)object).append(string2);
        int n8 = message.what;
        ((StringBuilder)object).append(n8);
        b.i(((StringBuilder)object).toString());
        object = d.a(this.a);
        if (object != null) {
            object = d.a(this.a);
            object.handleMessage(message);
        }
        d.c(this.a);
    }
}

