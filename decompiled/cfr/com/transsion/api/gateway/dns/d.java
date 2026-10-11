/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.dns;

import java.math.BigInteger;
import java.util.Arrays;

public class d {
    public final int a;
    public String b;
    public int c = 0;
    public int d = 0;
    public boolean e = false;
    public String f;
    public BigInteger g;

    public d(d object) {
        String string2;
        int n8 = 16;
        Object object2 = new char[n8];
        Arrays.fill(object2, 'f');
        this.f = string2 = new String((char[])object2);
        object2 = new BigInteger;
        string2 = this.f;
        super(string2, n8);
        this.g = object2;
        Object object3 = ((d)object).b;
        this.b = object3;
        this.a = n8 = ((d)object).a;
        this.c = n8 = ((d)object).c;
        this.d = n8 = ((d)object).d;
        n8 = ((d)object).e ? 1 : 0;
        this.e = n8;
        this.g = object3 = ((d)object).g;
        this.f = object = ((d)object).f;
    }

    public d(String string2, int n8) {
        String string3;
        int n9 = 16;
        Object object = new char[n9];
        Arrays.fill(object, 'f');
        this.f = string3 = new String((char[])object);
        object = new BigInteger;
        string3 = this.f;
        super(string3, n9);
        this.g = object;
        this.b = string2;
        this.a = n8;
    }
}

