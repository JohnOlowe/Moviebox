/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenterapi;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DrawChance
implements Serializable {
    private final String imgUrl;
    private final int remain;
    private final String title;
    private final int todayRemain;

    public DrawChance() {
        this(0, 0, null, null, 15, null);
    }

    public DrawChance(int n8, int n9, String string2, String string3) {
        this.remain = n8;
        this.todayRemain = n9;
        this.imgUrl = string2;
        this.title = string3;
    }

    public /* synthetic */ DrawChance(int n8, int n9, String string2, String string3, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = 0;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = 0;
        }
        if ((n11 = n10 & 4) != 0) {
            string2 = null;
        }
        if ((n10 &= 8) != 0) {
            string3 = null;
        }
        this(n8, n9, string2, string3);
    }

    public static /* synthetic */ DrawChance copy$default(DrawChance drawChance, int n8, int n9, String string2, String string3, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = drawChance.remain;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = drawChance.todayRemain;
        }
        if ((n11 = n10 & 4) != 0) {
            string2 = drawChance.imgUrl;
        }
        if ((n10 &= 8) != 0) {
            string3 = drawChance.title;
        }
        return drawChance.copy(n8, n9, string2, string3);
    }

    public final int component1() {
        return this.remain;
    }

    public final int component2() {
        return this.todayRemain;
    }

    public final String component3() {
        return this.imgUrl;
    }

    public final String component4() {
        return this.title;
    }

    public final DrawChance copy(int n8, int n9, String string2, String string3) {
        DrawChance drawChance = new DrawChance(n8, n9, string2, string3);
        return drawChance;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DrawChance;
        if (n8 == 0) {
            return false;
        }
        object = (DrawChance)object;
        n8 = this.remain;
        int n9 = ((DrawChance)object).remain;
        if (n8 != n9) {
            return false;
        }
        n8 = this.todayRemain;
        n9 = ((DrawChance)object).todayRemain;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.imgUrl;
        String string3 = ((DrawChance)object).imgUrl;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.title;
        object = ((DrawChance)object).title;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getImgUrl() {
        return this.imgUrl;
    }

    public final int getRemain() {
        return this.remain;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTodayRemain() {
        return this.todayRemain;
    }

    public int hashCode() {
        int n8 = this.remain * 31;
        int n9 = this.todayRemain;
        n8 = (n8 + n9) * 31;
        String string2 = this.imgUrl;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.title;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        return n8 + n10;
    }

    public String toString() {
        int n8 = this.remain;
        int n9 = this.todayRemain;
        String string2 = this.imgUrl;
        String string3 = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DrawChance(remain=");
        stringBuilder.append(n8);
        stringBuilder.append(", todayRemain=");
        stringBuilder.append(n9);
        stringBuilder.append(", imgUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

