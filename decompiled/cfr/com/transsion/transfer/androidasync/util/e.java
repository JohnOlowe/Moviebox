/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.util;

import java.util.Hashtable;

public class e {
    private Hashtable a;

    public e() {
        Hashtable hashtable;
        this.a = hashtable = new Hashtable();
    }

    public Object a(String string2) {
        return this.a.get(string2);
    }

    public void b(String string2, Object object) {
        this.a.put(string2, object);
    }
}

