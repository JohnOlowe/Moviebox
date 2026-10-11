/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.b.g;
import com.transsion.json.b.n;

public class o
extends a {
    protected final n a;

    public o(n n8) {
        this.a = n8;
    }

    public Boolean a() {
        boolean bl;
        Object object = this.a;
        boolean bl2 = object instanceof g;
        if (bl2 && (bl = ((Boolean)(object = ((g)object).a())).booleanValue())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public void a(Object object) {
        this.b().t().addFirst(object);
        this.a.a(object);
        this.b().t().removeFirst();
    }
}

