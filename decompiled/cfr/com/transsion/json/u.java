/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.a;

public class u {
    private a a;
    private int b;
    private String c;

    public u(a a9) {
        this.a = a9;
        this.b = 0;
    }

    public void a() {
        int n8;
        this.b = n8 = Math.max(this.b + -1, 0);
    }

    public void b(String string2) {
        this.c = string2;
    }

    public a c() {
        return this.a;
    }

    public void d() {
        int n8;
        this.b = n8 = this.b + 1;
    }

    public boolean e() {
        int n8 = this.b;
        n8 = n8 != 0 ? 1 : 0;
        return n8 != 0;
    }
}

