/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvVideoCtrBean
implements Serializable {
    private final float content;
    private boolean isSelect;
    private final String name;

    public ShortTvVideoCtrBean(float f9, String string2) {
        Intrinsics.h(string2, "name");
        this.content = f9;
        this.name = string2;
    }

    public static /* synthetic */ ShortTvVideoCtrBean copy$default(ShortTvVideoCtrBean shortTvVideoCtrBean, float f9, String string2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            f9 = shortTvVideoCtrBean.content;
        }
        if ((n8 &= 2) != 0) {
            string2 = shortTvVideoCtrBean.name;
        }
        return shortTvVideoCtrBean.copy(f9, string2);
    }

    public final float component1() {
        return this.content;
    }

    public final String component2() {
        return this.name;
    }

    public final ShortTvVideoCtrBean copy(float f9, String string2) {
        Intrinsics.h(string2, "name");
        ShortTvVideoCtrBean shortTvVideoCtrBean = new ShortTvVideoCtrBean(f9, string2);
        return shortTvVideoCtrBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShortTvVideoCtrBean;
        if (n8 == 0) {
            return false;
        }
        object = (ShortTvVideoCtrBean)object;
        float f9 = this.content;
        float f10 = ((ShortTvVideoCtrBean)object).content;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        String string2 = this.name;
        object = ((ShortTvVideoCtrBean)object).name;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final float getContent() {
        return this.content;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int n8 = Float.floatToIntBits(this.content) * 31;
        int n9 = this.name.hashCode();
        return n8 + n9;
    }

    public final boolean isSelect() {
        return this.isSelect;
    }

    public final void setSelect(boolean bl) {
        this.isSelect = bl;
    }

    public String toString() {
        float f9 = this.content;
        String string2 = this.name;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvVideoCtrBean(content=");
        stringBuilder.append(f9);
        stringBuilder.append(", name=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

