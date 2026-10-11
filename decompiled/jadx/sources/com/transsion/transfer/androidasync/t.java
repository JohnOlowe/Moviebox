package com.transsion.transfer.androidasync;

import bv.d;

/* compiled from: source */
public class t extends q implements p, d {

    /* renamed from: d  reason: collision with root package name */
    private p f67685d;

    /* renamed from: e  reason: collision with root package name */
    private int f67686e;

    /* renamed from: f  reason: collision with root package name */
    boolean f67687f;

    /* compiled from: source */
    class a implements bv.a {
        a() {
        }

        public void g(Exception exc) {
            t.this.M(exc);
        }
    }

    public void F(p pVar, ByteBufferList byteBufferList) {
        if (this.f67687f) {
            byteBufferList.B();
            return;
        }
        if (byteBufferList != null) {
            this.f67686e += byteBufferList.C();
        }
        a0.a(this, byteBufferList);
        if (byteBufferList != null) {
            this.f67686e -= byteBufferList.C();
        }
    }

    public void N(p pVar) {
        p pVar2 = this.f67685d;
        if (pVar2 != null) {
            pVar2.t((d) null);
        }
        this.f67685d = pVar;
        pVar.t(this);
        this.f67685d.s(new a());
    }

    public AsyncServer a() {
        return this.f67685d.a();
    }

    public void close() {
        this.f67687f = true;
        p pVar = this.f67685d;
        if (pVar != null) {
            pVar.close();
        }
    }

    public boolean isPaused() {
        return this.f67685d.isPaused();
    }

    public void pause() {
        this.f67685d.pause();
    }

    public void resume() {
        this.f67685d.resume();
    }

    public String v() {
        p pVar = this.f67685d;
        if (pVar == null) {
            return null;
        }
        return pVar.v();
    }
}
