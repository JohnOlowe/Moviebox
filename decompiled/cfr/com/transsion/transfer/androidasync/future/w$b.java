/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.w$a;

class w$b {
    Exception a;
    Object b;
    w$a c;

    w$b() {
    }

    void a() {
        w$a w$a;
        while ((w$a = this.c) != null) {
            Exception exception = this.a;
            Object object = this.b;
            this.c = null;
            this.a = null;
            this.b = null;
            w$a.a(exception, object, this);
        }
    }
}

