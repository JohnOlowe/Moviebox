/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.monopoly.intercept.a;

public final class a$a {
    private a a;
    private a b;

    public final a$a a(a a9) {
        a a10 = this.a;
        if (a10 == null) {
            this.b = a9;
            this.a = a9;
            return this;
        }
        a10 = this.b;
        if (a10 != null) {
            com.transsion.ad.monopoly.intercept.a.a(a10, a9);
        }
        this.b = a9;
        return this;
    }

    public final a b() {
        return this.a;
    }
}

