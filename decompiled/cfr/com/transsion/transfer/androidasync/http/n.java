/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import android.net.Uri;
import bv.b;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper;
import com.transsion.transfer.androidasync.AsyncSSLSocketWrapper$g;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.m;
import com.transsion.transfer.androidasync.http.n$a;
import com.transsion.transfer.androidasync.http.n$b;
import com.transsion.transfer.androidasync.http.t;
import com.transsion.transfer.androidasync.j;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.TrustManager;

public class n
extends t {
    protected SSLContext j;
    protected TrustManager[] k;
    protected HostnameVerifier l;
    protected List m;

    public n(AsyncHttpClient arrayList) {
        super((AsyncHttpClient)((Object)arrayList), "https", 443);
        this.m = arrayList = new ArrayList();
    }

    public void A(m m8) {
        this.m.add(m8);
    }

    protected SSLEngine B(g$a g$a, String string2, int n8) {
        boolean bl;
        boolean bl2;
        Object object = this.D();
        Object object2 = this.m.iterator();
        SSLEngine sSLEngine = null;
        while ((bl2 = object2.hasNext()) && (sSLEngine = ((m)object2.next()).a((SSLContext)object, string2, n8)) == null) {
        }
        object = this.m.iterator();
        while (bl = object.hasNext()) {
            object2 = (m)object.next();
            object2.b(sSLEngine, g$a, string2, n8);
        }
        return sSLEngine;
    }

    protected AsyncSSLSocketWrapper$g C(g$a object, b b9) {
        object = new n$a(this, b9);
        return object;
    }

    public SSLContext D() {
        SSLContext sSLContext = this.j;
        if (sSLContext == null) {
            sSLContext = AsyncSSLSocketWrapper.q();
        }
        return sSLContext;
    }

    protected void E(j j8, g$a g$a, Uri object, int n8, b b9) {
        String string2 = ((Uri)object).getHost();
        object = ((Uri)object).getHost();
        SSLEngine sSLEngine = this.B(g$a, (String)object, n8);
        TrustManager[] trustManagerArray = this.k;
        HostnameVerifier hostnameVerifier = this.l;
        AsyncSSLSocketWrapper$g asyncSSLSocketWrapper$g = this.C(g$a, b9);
        AsyncSSLSocketWrapper.w(j8, string2, n8, sSLEngine, trustManagerArray, hostnameVerifier, true, asyncSSLSocketWrapper$g);
    }

    protected b z(g$a g$a, Uri uri, int n8, boolean bl, b b9) {
        n$b n$b = new n$b(this, b9, bl, g$a, uri, n8);
        return n$b;
    }
}

