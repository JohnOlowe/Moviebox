/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.u;

public class h
extends a {
    public void a(Object iterator) {
        boolean bl;
        iterator = (Iterable)((Object)iterator);
        u u8 = this.b().G();
        iterator = iterator.iterator();
        while (bl = iterator.hasNext()) {
            com.transsion.json.h h9;
            Object t8 = iterator.next();
            boolean bl2 = u8.e();
            if (bl2) {
                h9 = this.b();
                h9.E();
            }
            u8.d();
            h9 = this.b();
            h9.j(t8);
        }
        this.b().C();
    }
}

