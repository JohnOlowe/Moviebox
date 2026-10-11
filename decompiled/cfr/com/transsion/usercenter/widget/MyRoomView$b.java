/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.widget;

import kotlin.jvm.internal.Intrinsics;

public final class MyRoomView$b {
    private String a;
    private int b;

    public MyRoomView$b(String string2, int n8) {
        this.a = string2;
        this.b = n8;
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final void c(String string2) {
        this.a = string2;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MyRoomView$b;
        if (n8 == 0) {
            return false;
        }
        object = (MyRoomView$b)object;
        String string2 = this.a;
        String string3 = ((MyRoomView$b)object).a;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.b;
        int n9 = ((MyRoomView$b)object).b;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        String string2 = this.a;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        int n9 = this.b;
        return (n8 *= 31) + n9;
    }

    public String toString() {
        String string2 = this.a;
        int n8 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MyViewDownloads(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", type=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

