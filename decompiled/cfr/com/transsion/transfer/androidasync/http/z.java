/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.m;
import com.transsion.transfer.androidasync.http.z$a;
import java.util.Hashtable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;

public class z
implements m {
    Hashtable a;

    public z() {
        Hashtable hashtable;
        this.a = hashtable = new Hashtable();
    }

    public SSLEngine a(SSLContext sSLContext, String string2, int n8) {
        String string3 = sSLContext.getProvider().getName();
        "GmsCore_OpenSSL".equals(string3);
        return sSLContext.createSSLEngine(string2, n8);
    }

    public void b(SSLEngine sSLEngine, g$a g$a, String string2, int n8) {
        this.c(sSLEngine).b(sSLEngine, g$a, string2, n8);
    }

    z$a c(SSLEngine object) {
        String string2 = object.getClass().getCanonicalName();
        z$a z$a = (z$a)this.a.get(string2);
        if (z$a == null) {
            object = object.getClass();
            z$a = new z$a((Class)object);
            object = this.a;
            ((Hashtable)object).put(string2, z$a);
        }
        return z$a;
    }
}

