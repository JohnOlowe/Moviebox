/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.hatnea;

import android.os.Handler;
import android.os.Message;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.anehat;
import com.transsion.athena.hatnea.ehanat;

public class atnhae
extends anateh {
    private static final String[] c = new String[]{"https://time1.google.com", "https://time.cloudflare.com", "https://www.pool.ntp.org"};
    private int d = 0;

    public atnhae(Handler handler) {
        super(handler);
    }

    protected void a() {
        int n8;
        Object object;
        Object object2 = this.a;
        int n9 = 503;
        object2 = ((Handler)object2).obtainMessage(n9);
        long l8 = 0L;
        ((Message)object2).obj = object = Long.valueOf(l8);
        while ((n9 = this.d) < (n8 = 3)) {
            String[] stringArray = c;
            object = anehat.a(stringArray[n9]);
            n8 = ((ehanat)object).a;
            if (n8 == 0) {
                ((Message)object2).obj = object = ((ehanat)object).b;
                break;
            }
            this.d = n9 = this.d + 1;
        }
        this.a.sendMessageAtFrontOfQueue((Message)object2);
    }

    protected String c() {
        return "Retrieve-Time";
    }
}

