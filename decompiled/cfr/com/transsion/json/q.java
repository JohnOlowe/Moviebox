/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class q {
    final LinkedList a;

    public q() {
        LinkedList linkedList;
        this.a = linkedList = new LinkedList();
    }

    public q a(String string2) {
        this.a.add(string2);
        return this;
    }

    public List b() {
        return this.a;
    }

    public int c() {
        return this.a.size();
    }

    public String d() {
        return (String)this.a.removeLast();
    }

    public boolean equals(Object object) {
        Serializable serializable;
        Class<q> clazz;
        if (this == object) {
            return true;
        }
        if (object != null && (clazz = q.class) == (serializable = object.getClass())) {
            object = (q)object;
            serializable = this.a;
            object = ((q)object).a;
            return serializable.equals(object);
        }
        return false;
    }

    public int hashCode() {
        return ((Object)this.a).hashCode();
    }

    public String toString() {
        boolean bl;
        StringBuilder stringBuilder = new StringBuilder("[ ");
        Iterator iterator = ((AbstractCollection)this.a).iterator();
        boolean bl2 = false;
        String string2 = null;
        while (bl = iterator.hasNext()) {
            String string3 = (String)iterator.next();
            if (bl2) {
                string2 = ".";
                stringBuilder.append(string2);
            }
            stringBuilder.append(string3);
            bl2 = true;
        }
        stringBuilder.append(" ]");
        return stringBuilder.toString();
    }
}

