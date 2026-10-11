/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.dns;

import com.transsion.api.gateway.config.d;
import com.transsion.api.gateway.dns.b;
import java.util.concurrent.CopyOnWriteArrayList;

public class c {
    private static volatile c INSTANCE;
    public static CopyOnWriteArrayList a;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList;
        a = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static c a() {
        Object object = INSTANCE;
        if (object != null) return INSTANCE;
        object = c.class;
        synchronized (object) {
            try {
                c c9 = INSTANCE;
                if (c9 != null) return INSTANCE;
                c9 = INSTANCE = (c9 = new c());
                c9.b();
                return INSTANCE;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public final void b() {
        int n8;
        String[] stringArray = "apigateway.tmctool.com";
        b b9 = new b((String)stringArray);
        b b10 = new b((String)stringArray);
        stringArray = d.a;
        int n9 = stringArray.length;
        int n10 = 0;
        int n11 = 0;
        String string2 = null;
        while (true) {
            n8 = 443;
            if (n11 >= n9) break;
            String string3 = stringArray[n11];
            b9.a(string3, n8);
            ++n11;
        }
        stringArray = com.transsion.api.gateway.config.c.a;
        n9 = stringArray.length;
        while (n10 < n9) {
            string2 = stringArray[n10];
            b10.a(string2, n8);
            ++n10;
        }
        a.add(b9);
        a.add(b10);
    }
}

