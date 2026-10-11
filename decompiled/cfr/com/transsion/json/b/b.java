/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.h;
import com.transsion.json.u;
import java.lang.reflect.Array;

public class b
extends a {
    public void a(Object object) {
        u u8 = this.b().G();
        int n8 = Array.getLength(object);
        for (int i8 = 0; i8 < n8; ++i8) {
            h h9;
            boolean bl = u8.e();
            if (bl) {
                h9 = this.b();
                h9.E();
            }
            u8.d();
            h9 = this.b();
            Object object2 = Array.get(object, i8);
            h9.j(object2);
        }
        this.b().C();
    }
}

