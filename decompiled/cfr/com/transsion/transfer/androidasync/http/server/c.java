/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.a$a;
import bv.d;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.server.b;
import com.transsion.transfer.androidasync.http.server.c$a;
import com.transsion.transfer.androidasync.http.server.c$b;
import com.transsion.transfer.androidasync.j;
import com.transsion.transfer.androidasync.t;
import com.transsion.transfer.androidasync.v;
import com.transsion.transfer.androidasync.v$a;
import java.util.HashMap;

public abstract class c
extends t
implements b,
a {
    private String g;
    private Headers h;
    j i;
    private HashMap j;
    private a k;
    v$a l;
    String m;
    cv.a n;

    public c() {
        Object object = new Headers();
        this.h = object;
        object = new HashMap();
        this.j = object;
        this.k = object = new c$a(this);
        this.l = object = new c$b(this);
    }

    static /* bridge */ /* synthetic */ Headers O(c c9) {
        return c9.h;
    }

    static /* bridge */ /* synthetic */ a P(c c9) {
        return c9.k;
    }

    static /* bridge */ /* synthetic */ String Q(c c9) {
        return c9.g;
    }

    static /* bridge */ /* synthetic */ void R(c c9, String string2) {
        c9.g = string2;
    }

    static /* synthetic */ void S(c c9, Exception exception) {
        c9.M(exception);
    }

    public String B() {
        return this.m;
    }

    public cv.a D() {
        return this.n;
    }

    public d I() {
        return this.i.I();
    }

    public String T() {
        return this.g;
    }

    protected cv.a U(Headers headers) {
        return null;
    }

    protected abstract void V();

    protected void W() {
        System.out.println("not http!");
    }

    protected cv.a X(Headers headers) {
        return null;
    }

    void Y(j object) {
        this.i = object;
        object = new v();
        this.i.t((d)object);
        Object object2 = this.l;
        ((v)object).a((v$a)object2);
        object = this.i;
        object2 = new a$a();
        object.s((a)object2);
    }

    public void g(Exception exception) {
        this.M(exception);
    }

    public Headers getHeaders() {
        return this.h;
    }

    public j getSocket() {
        return this.i;
    }

    public boolean isPaused() {
        return this.i.isPaused();
    }

    public void pause() {
        this.i.pause();
    }

    public void resume() {
        this.i.resume();
    }

    public void t(d d9) {
        this.i.t(d9);
    }

    public String toString() {
        Headers headers = this.h;
        if (headers == null) {
            return super.toString();
        }
        String string2 = this.g;
        return headers.g(string2);
    }
}

