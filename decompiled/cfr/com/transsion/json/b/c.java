/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.h;

public class c
extends a {
    public void a(Object object) {
        h h9 = this.b();
        boolean bl = (Boolean)(object = (Boolean)object);
        object = bl ? "true" : "false";
        h9.r((String)object);
    }
}

