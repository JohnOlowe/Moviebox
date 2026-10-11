/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.a;
import com.transsion.json.h;

public class k
extends a {
    public void a(Object object) {
        boolean bl;
        Object object2;
        boolean bl2 = object instanceof Double;
        String string2 = "null";
        if (bl2) {
            object2 = object;
            object2 = (Double)object;
            double d9 = (Double)object2;
            bl = Double.isInfinite(d9);
            if (bl || (bl2 = Double.isNaN(d9 = ((Double)object2).doubleValue()))) {
                this.b().r(string2);
                return;
            }
        }
        if (bl2 = object instanceof Float) {
            float f9;
            object2 = object;
            object2 = (Float)object;
            float f10 = ((Float)object2).floatValue();
            bl = Float.isInfinite(f10);
            if (bl || (bl2 = Float.isNaN(f9 = ((Float)object2).floatValue()))) {
                this.b().r(string2);
                return;
            }
        }
        object2 = this.b();
        object = object.toString();
        ((h)object2).r((String)object);
    }
}

