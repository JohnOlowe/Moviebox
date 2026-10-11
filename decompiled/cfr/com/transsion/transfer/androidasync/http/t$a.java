/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import bv.a;
import com.transsion.transfer.androidasync.http.t;
import com.transsion.transfer.androidasync.http.t$e;
import com.transsion.transfer.androidasync.util.ArrayDeque;

class t$a
implements a {
    final /* synthetic */ ArrayDeque a;
    final /* synthetic */ t$e b;
    final /* synthetic */ String c;
    final /* synthetic */ t d;

    t$a(t t8, ArrayDeque arrayDeque, t$e t$e, String string2) {
        this.d = t8;
        this.a = arrayDeque;
        this.b = t$e;
        this.c = string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Exception object) {
        object = this.d;
        synchronized (object) {
            Object object2 = this.a;
            Object object3 = this.b;
            ((ArrayDeque)object2).remove(object3);
            object2 = this.d;
            object3 = this.c;
            t.m((t)object2, (String)object3);
            return;
        }
    }
}

