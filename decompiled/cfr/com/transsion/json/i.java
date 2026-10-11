/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.l;
import com.transsion.json.m;
import com.transsion.json.o;
import com.transsion.json.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class i {
    private final Map a;
    private final Map b;

    public i() {
        HashMap hashMap;
        this.a = hashMap = new HashMap();
        this.b = hashMap = new HashMap();
    }

    private m a() {
        o o8;
        Object object;
        boolean bl;
        m m8 = new m();
        Iterator iterator = this.a.keySet().iterator();
        while (bl = iterator.hasNext()) {
            object = (Class)iterator.next();
            o8 = (o)this.a.get(object);
            m8.b((Class)object, o8);
        }
        iterator = this.b.keySet().iterator();
        while (bl = iterator.hasNext()) {
            object = (q)iterator.next();
            o8 = (o)this.b.get(object);
            m8.a((q)object, o8);
        }
        return m8;
    }

    public Object b(String object, Class clazz) {
        m m8 = this.a();
        l l8 = new l((String)object);
        object = l8.j();
        return m8.j(object, clazz);
    }
}

