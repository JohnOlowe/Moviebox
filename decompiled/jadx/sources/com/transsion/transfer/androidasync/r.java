package com.transsion.transfer.androidasync;

import bv.d;

/* compiled from: source */
public class r implements d {

    /* renamed from: a  reason: collision with root package name */
    d f67681a;

    /* renamed from: b  reason: collision with root package name */
    int f67682b;

    /* renamed from: c  reason: collision with root package name */
    ByteBufferList f67683c = new ByteBufferList();

    private boolean a(p pVar) {
        if (this.f67682b > this.f67683c.C()) {
            return false;
        }
        d dVar = this.f67681a;
        this.f67681a = null;
        dVar.F(pVar, this.f67683c);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.transsion.transfer.androidasync.p r4, com.transsion.transfer.androidasync.ByteBufferList r5) {
        /*
            r3 = this;
        L_0x0000:
            int r0 = r5.C()
            int r1 = r3.f67682b
            com.transsion.transfer.androidasync.ByteBufferList r2 = r3.f67683c
            int r2 = r2.C()
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            com.transsion.transfer.androidasync.ByteBufferList r1 = r3.f67683c
            r5.g(r1, r0)
            r5.C()
            boolean r0 = r3.a(r4)
            if (r0 == 0) goto L_0x0023
            bv.d r0 = r3.f67681a
            if (r0 != 0) goto L_0x0000
        L_0x0023:
            r5.C()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.androidasync.r.F(com.transsion.transfer.androidasync.p, com.transsion.transfer.androidasync.ByteBufferList):void");
    }

    public void b(int i11, d dVar) {
        this.f67682b = i11;
        this.f67681a = dVar;
        this.f67683c.B();
    }
}
