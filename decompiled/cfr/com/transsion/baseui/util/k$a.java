/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import com.transsion.baseui.util.k;

public final class k$a
extends k {
    private final int a;

    public k$a(int n8) {
        super(null);
        this.a = n8;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof k$a;
        if (n8 == 0) {
            return false;
        }
        object = (k$a)object;
        n8 = this.a;
        int n9 = ((k$a)object).a;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        int n8 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Icon(iconRes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

