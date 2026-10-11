/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import com.transsion.member.i;

public final class i$c
extends i {
    private final int b;

    public i$c(int n8) {
        super(null);
        this.b = n8;
    }

    public final int a() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof i$c;
        if (n8 == 0) {
            return false;
        }
        object = (i$c)object;
        n8 = this.b;
        int n9 = ((i$c)object).b;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.b;
    }

    public String toString() {
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Number(value=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

