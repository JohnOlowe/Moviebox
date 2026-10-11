/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json.b;

import com.transsion.json.b.n;
import com.transsion.json.b.p$a;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

public class p
extends ConcurrentHashMap {
    private p a;
    protected boolean b;

    public p() {
    }

    public p(p p8) {
        this.a = p8;
    }

    private n a(Class clazz, Class clazz2, p$a p$a) {
        if (clazz == null) {
            return null;
        }
        boolean bl = this.containsKey(clazz);
        if (bl) {
            if (clazz != clazz2) {
                p$a.a(false);
            }
            return (n)this.get(clazz);
        }
        bl = clazz.isArray();
        if (bl) {
            p$a.a(false);
            return (n)this.get(Arrays.class);
        }
        for (Class<?> clazz3 : clazz.getInterfaces()) {
            n object = this.a(clazz3, clazz2, p$a);
            if (object == null) continue;
            return object;
        }
        clazz = clazz.getSuperclass();
        return this.a(clazz, clazz2, p$a);
    }

    public n a(Class clazz, n n8) {
        boolean bl = this.b;
        if (!bl) {
            this.put(clazz, n8);
        }
        return n8;
    }

    public n a(Object clazz) {
        boolean bl;
        p p8;
        p$a p$a = new p$a(this);
        Class<Void> clazz2 = clazz == null ? Void.TYPE : clazz.getClass();
        n n8 = this.a(clazz2, clazz2, p$a);
        if (n8 == null && (p8 = this.a) != null && (n8 = p8.a(clazz)) != null) {
            clazz = clazz == null ? Void.TYPE : clazz.getClass();
            this.a(clazz, n8);
        }
        if (!(bl = p$a.b())) {
            this.a(clazz2, n8);
        }
        return n8;
    }
}

