/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.json;

import com.transsion.json.p;

public class s
implements p {
    private final StringBuilder a;

    public s(StringBuilder stringBuilder) {
        this.a = stringBuilder;
    }

    public int a(String string2, int n8, int n9) {
        this.a.append(string2, n8, n9);
        return n9;
    }

    public p a(String string2) {
        this.a.append(string2);
        return this;
    }

    public int b(String string2, int n8, int n9, String string3) {
        this.a.append(string2, n8, n9);
        this.a.append(string3);
        return n9 + 1;
    }

    public String toString() {
        return this.a.toString();
    }
}

