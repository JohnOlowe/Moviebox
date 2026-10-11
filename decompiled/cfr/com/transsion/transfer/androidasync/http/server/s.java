/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http.server;

import bv.a;
import bv.d;
import bv.d$a;
import com.transsion.transfer.androidasync.a0;
import com.transsion.transfer.androidasync.http.j;
import com.transsion.transfer.androidasync.p;

public class s
implements cv.a {
    int a = -1;
    private String b;
    p c;

    public s(String string2) {
        this.b = string2;
    }

    public void C(j object, com.transsion.transfer.androidasync.s s8, a a9) {
        a0.c(this.c, s8, a9);
        object = this.c;
        boolean bl = object.isPaused();
        if (bl) {
            object = this.c;
            object.resume();
        }
    }

    public boolean K() {
        return false;
    }

    public String j() {
        return this.b;
    }

    public int length() {
        return this.a;
    }

    public void r(p p8, a object) {
        this.c = p8;
        p8.s((a)object);
        object = new d$a();
        p8.t((d)object);
    }
}

