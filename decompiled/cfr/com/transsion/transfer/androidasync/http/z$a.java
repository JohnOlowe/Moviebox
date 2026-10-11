/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.http;

import com.transsion.transfer.androidasync.http.g$a;
import com.transsion.transfer.androidasync.http.m;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;

class z$a
implements m {
    Field a;
    Field b;
    Field c;
    Field d;
    boolean e;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public z$a(Class annotatedElement) {
        String string2;
        Object object;
        try {
            object = ((Class)annotatedElement).getSuperclass();
            string2 = "peerHost";
        }
        catch (NoSuchFieldException noSuchFieldException) {
            return;
        }
        object = ((Class)object).getDeclaredField(string2);
        this.a = object;
        boolean bl = true;
        ((AccessibleObject)object).setAccessible(bl);
        object = ((Class)annotatedElement).getSuperclass();
        String string3 = "peerPort";
        object = ((Class)object).getDeclaredField(string3);
        this.b = object;
        ((AccessibleObject)object).setAccessible(bl);
        object = "sslParameters";
        annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object);
        this.c = annotatedElement;
        ((AccessibleObject)annotatedElement).setAccessible(bl);
        annotatedElement = this.c;
        annotatedElement = ((Field)annotatedElement).getType();
        object = "useSni";
        annotatedElement = ((Class)annotatedElement).getDeclaredField((String)object);
        this.d = annotatedElement;
        ((AccessibleObject)annotatedElement).setAccessible(bl);
    }

    public SSLEngine a(SSLContext sSLContext, String string2, int n8) {
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(SSLEngine object, g$a object2, String object3, int n8) {
        object2 = this.d;
        if (object2 == null) return;
        boolean bl = this.e;
        if (bl) {
            return;
        }
        try {
            object2 = this.a;
            ((Field)object2).set(object, object3);
            object2 = this.b;
            object3 = n8;
            ((Field)object2).set(object, object3);
            object2 = this.c;
            object = ((Field)object2).get(object);
            object2 = this.d;
            object3 = Boolean.TRUE;
            ((Field)object2).set(object, object3);
            return;
        }
        catch (IllegalAccessException illegalAccessException) {
            return;
        }
    }
}

