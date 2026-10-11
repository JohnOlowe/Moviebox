/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl.server.service;

import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.i;
import com.transsion.transfer.impl.server.service.g$a;
import iv.c;
import iv.c$a;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

public final class g
implements q {
    public static final g$a c;
    private static final String d;
    private final com.transsion.transfer.impl.g a;
    private i b;

    static {
        Object object = new g$a(null);
        c = object;
        object = g.class.getName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Transfer-");
        stringBuilder.append((String)object);
        d = stringBuilder.toString();
    }

    public g(com.transsion.transfer.impl.g g9, i i8) {
        Intrinsics.h(g9, "fileHandler");
        Intrinsics.h(i8, "listener");
        this.a = g9;
        this.b = i8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(b object, d d9) {
        Exception exception2;
        String string2;
        block3: {
            Object object2;
            string2 = "";
            try {
                object2 = iv.c.d;
                object = object != null ? object.getHeaders() : null;
            }
            catch (Exception exception2) {
                break block3;
            }
            object = ((c$a)object2).c((Headers)object);
            Object object3 = ((Triple)object).getFirst();
            object3 = (String)object3;
            object3 = ((Triple)object).getSecond();
            object3 = (Number)object3;
            int n8 = ((Number)object3).intValue();
            object = ((Triple)object).getThird();
            object = (String)object;
            int n9 = 1;
            if (n8 < n9) {
                if (d9 == null) return;
                object = "protocol version compatible error";
                n8 = -1;
                object = ((c$a)object2).a(n8, (String)object, string2);
                d9.send((String)object);
                return;
            }
            object3 = this.b;
            object3.m((String)object);
            object = "noitfy server task finish success";
            n8 = 0;
            object3 = null;
            object = ((c$a)object2).a(0, (String)object, string2);
            object2 = new StringBuilder();
            object3 = "createResponseJsonObj: ";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
            if (d9 == null) return;
            d9.send((String)object);
            return;
        }
        if (d9 == null) return;
        c$a c$a = iv.c.d;
        String string3 = exception2.getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "server error:";
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        string3 = stringBuilder.toString();
        int n10 = 500;
        string3 = c$a.a(n10, string3, string2);
        d9.send(string3);
    }
}

