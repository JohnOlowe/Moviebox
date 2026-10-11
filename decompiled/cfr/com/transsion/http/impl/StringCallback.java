/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import com.transsion.http.impl.l;
import com.transsion.http.impl.o;
import com.transsion.http.impl.q;

public abstract class StringCallback
extends q {
    public static String w(byte[] object, String string2) {
        int n8;
        if (object == null) {
            object = null;
        } else {
            String string3 = new String((byte[])object, string2);
            object = string3;
        }
        if (object != null && (n8 = ((String)object).startsWith(string2 = "\ufeff")) != 0) {
            n8 = 1;
            object = ((String)object).substring(n8);
        }
        return object;
    }

    public void m(int n8, byte[] byArray, Throwable throwable) {
        o o8 = new o(this, byArray, n8, throwable);
        n8 = this.k() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(this.j() ? 1 : 0)) == 0) {
            Thread thread = new Thread(o8);
            thread.start();
        } else {
            o8.run();
        }
    }

    public void s(int n8, byte[] byArray) {
        l l8 = new l(this, byArray, n8);
        n8 = this.k() ? 1 : 0;
        if (n8 == 0 && (n8 = (int)(this.j() ? 1 : 0)) == 0) {
            Thread thread = new Thread(l8);
            thread.start();
        } else {
            l8.run();
        }
    }

    public abstract void x(int var1, String var2, Throwable var3);

    public abstract void y(int var1, String var2);
}

