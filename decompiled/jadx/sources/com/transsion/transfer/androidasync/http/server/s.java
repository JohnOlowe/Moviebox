package com.transsion.transfer.androidasync.http.server;

import bv.d;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.p;
import cv.a;

/* compiled from: source */
public class s implements a {

    /* renamed from: a  reason: collision with root package name */
    int f67627a = -1;

    /* renamed from: b  reason: collision with root package name */
    private String f67628b;

    /* renamed from: c  reason: collision with root package name */
    p f67629c;

    public s(String str) {
        this.f67628b = str;
    }

    public void C(j jVar, com.transsion.transfer.androidasync.s sVar, bv.a aVar) {
        a0.c(this.f67629c, sVar, aVar);
        if (this.f67629c.isPaused()) {
            this.f67629c.resume();
        }
    }

    public boolean K() {
        return false;
    }

    public String j() {
        return this.f67628b;
    }

    public int length() {
        return this.f67627a;
    }

    public void r(p pVar, bv.a aVar) {
        this.f67629c = pVar;
        pVar.s(aVar);
        pVar.t(new d.a());
    }
}
