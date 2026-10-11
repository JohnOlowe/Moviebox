/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvLayoutStyle
implements Serializable {
    private final int colNum;
    private final String shape;

    public ShortTvLayoutStyle(int n8, String string2) {
        Intrinsics.h(string2, "shape");
        this.colNum = n8;
        this.shape = string2;
    }

    public static /* synthetic */ ShortTvLayoutStyle copy$default(ShortTvLayoutStyle shortTvLayoutStyle, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = shortTvLayoutStyle.colNum;
        }
        if ((n9 &= 2) != 0) {
            string2 = shortTvLayoutStyle.shape;
        }
        return shortTvLayoutStyle.copy(n8, string2);
    }

    public final int component1() {
        return this.colNum;
    }

    public final String component2() {
        return this.shape;
    }

    public final ShortTvLayoutStyle copy(int n8, String string2) {
        Intrinsics.h(string2, "shape");
        ShortTvLayoutStyle shortTvLayoutStyle = new ShortTvLayoutStyle(n8, string2);
        return shortTvLayoutStyle;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvLayoutStyle;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvLayoutStyle)object;
        n8 = this.colNum;
        int n9 = ((ShortTvLayoutStyle)object).colNum;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.shape;
        object = ((ShortTvLayoutStyle)object).shape;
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
        stringBuilder.append("ShortTvLayoutStyle(colNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", shape=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

