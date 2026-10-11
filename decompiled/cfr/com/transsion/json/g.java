/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

public class g {
    private final Class a;
    private Object b;

    public g(Class clazz) {
        this.a = clazz;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object a() {
        synchronized (this) {
            try {
                Object object = this.b;
                if (object != null) return this.b;
                object = this.a;
                this.b = object = ((Class)object).newInstance();
                return this.b;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }
}

