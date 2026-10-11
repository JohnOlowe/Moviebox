/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class LayoutStyle
implements Serializable {
    public static final int $stable;
    private final int colNum;
    private final String shape;

    public LayoutStyle(int n8, String string2) {
        Intrinsics.h(string2, "shape");
        this.colNum = n8;
        this.shape = string2;
    }

    public static /* synthetic */ LayoutStyle copy$default(LayoutStyle layoutStyle, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = layoutStyle.colNum;
        }
        if ((n9 &= 2) != 0) {
            string2 = layoutStyle.shape;
        }
        return layoutStyle.copy(n8, string2);
    }

    public final int component1() {
        return this.colNum;
    }

    public final String component2() {
        return this.shape;
    }

    public final LayoutStyle copy(int n8, String string2) {
        Intrinsics.h(string2, "shape");
        LayoutStyle layoutStyle = new LayoutStyle(n8, string2);
        return layoutStyle;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof LayoutStyle;
        if (n8 == 0) {
            return false;
        }
        object = (LayoutStyle)object;
        n8 = this.colNum;
        int n9 = ((LayoutStyle)object).colNum;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.shape;
        object = ((LayoutStyle)object).shape;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getColNum() {
        return this.colNum;
    }

    public final String getShape() {
        return this.shape;
    }

    public int hashCode() {
        int n8 = this.colNum * 31;
        int n9 = this.shape.hashCode();
        return n8 + n9;
    }

    public String toString() {
        int n8 = this.colNum;
        String string2 = this.shape;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LayoutStyle(colNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", shape=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

