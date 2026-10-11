package com.transsion.transfer.androidasync;

import bv.a;
import bv.d;

/* compiled from: source */
public abstract class q implements p {

    /* renamed from: a  reason: collision with root package name */
    private boolean f67678a;

    /* renamed from: b  reason: collision with root package name */
    a f67679b;

    /* renamed from: c  reason: collision with root package name */
    d f67680c;

    public d I() {
        return this.f67680c;
    }

    public final a L() {
        return this.f67679b;
    }

    /* access modifiers changed from: protected */
    public void M(Exception exc) {
        if (!this.f67678a) {
            this.f67678a = true;
            if (L() != null) {
                L().g(exc);
            }
        }
    }

    public final void s(a aVar) {
        this.f67679b = aVar;
    }

    public void t(d dVar) {
        this.f67680c = dVar;
    }

    public String v() {
        return null;
    }
}
