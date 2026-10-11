/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.AsyncServer;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.http.g$i;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.androidasync.http.l$a;
import com.transsion.transfer.androidasync.http.l$b;
import com.transsion.transfer.androidasync.http.l$c;
import com.transsion.transfer.androidasync.p;
import com.transsion.transfer.androidasync.s;
import com.transsion.transfer.androidasync.t;
import java.nio.charset.Charset;

abstract class l
extends t
implements p,
k,
g$i {
    private a g;
    private j h;
    private com.transsion.transfer.androidasync.j i;
    protected Headers j;
    boolean k;
    int l;
    String m;
    String n;
    private boolean o;
    s p;

    public l(j j8) {
        l$b l$b = new l$b(this);
        this.g = l$b;
        this.k = false;
        this.o = true;
        this.h = j8;
    }

    static /* bridge */ /* synthetic */ com.transsion.transfer.androidasync.j O(l l8) {
        return l8.i;
    }

    private void T() {
        com.transsion.transfer.androidasync.j j8 = this.i;
        l$c l$c = new l$c(this);
        j8.t(l$c);
    }

    public s H() {
        return this.p;
    }

    protected void M(Exception exception) {
        super.M(exception);
        this.T();
        this.i.o(null);
        this.i.p(null);
        this.i.s(null);
        this.k = true;
    }

    protected void P() {
    }

    protected void Q() {
        cv.a a9 = this.h.e();
        if (a9 != null) {
            j j8 = this.h;
            s s8 = this.p;
            l$a l$a = new l$a(this);
            a9.C(j8, s8, l$a);
        } else {
            a9 = null;
            this.R(null);
        }
    }

    protected abstract void R(Exception var1);

    void S(com.transsion.transfer.androidasync.j j8) {
        this.i = j8;
        if (j8 == null) {
            return;
        }
        a a9 = this.g;
        j8.s(a9);
    }

    public AsyncServer a() {
        return this.i.a();
    }

    public int b() {
        return this.l;
    }

    public g$i c(int n8) {
        this.l = n8;
        return this;
    }

    public void close() {
        super.close();
        this.T();
    }

    public Headers e() {
        return this.j;
    }

    public g$i f(s s8) {
        this.p = s8;
        return this;
    }

    public g$i k(String string2) {
        this.m = string2;
        return this;
    }

    public g$i m(p p8) {
        this.N(p8);
        return this;
    }

    public String protocol() {
        return this.m;
    }

    public com.transsion.transfer.androidasync.j socket() {
        return this.i;
    }

    public String toString() {
        Headers headers = this.j;
        if (headers == null) {
            return super.toString();
        }
        CharSequence charSequence = new StringBuilder();
        String string2 = this.m;
        charSequence.append(string2);
        string2 = " ";
        charSequence.append(string2);
        int n8 = this.l;
        charSequence.append(n8);
        charSequence.append(string2);
        string2 = this.n;
        charSequence.append(string2);
        charSequence = charSequence.toString();
        return headers.g((String)charSequence);
    }

    public g$i u(String string2) {
        this.n = string2;
        return this;
    }

    public String v() {
        boolean bl;
        Object object = this.e();
        String string2 = "Content-Type";
        if ((object = Multimap.parseSemicolonDelimited(((Headers)object).c(string2))) != null && (object = ((Multimap)object).getString(string2 = "charset")) != null && (bl = Charset.isSupported((String)object))) {
            return object;
        }
        return null;
    }

    public g$i y(Headers headers) {
        this.j = headers;
        return this;
    }
}

