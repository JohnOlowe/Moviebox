/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class InteractiveRespData {
    private final boolean isAffected;
    private final int likes;

    public InteractiveRespData() {
        this(false, 0, 3, null);
    }

    public InteractiveRespData(boolean bl, int n8) {
        this.isAffected = bl;
        this.likes = n8;
    }

    public /* synthetic */ InteractiveRespData(boolean bl, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = false;
        }
        if ((n9 &= 2) != 0) {
            n8 = 0;
        }
        this(bl, n8);
    }

    public static /* synthetic */ InteractiveRespData copy$default(InteractiveRespData interactiveRespData, boolean bl, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = interactiveRespData.isAffected;
        }
        if ((n9 &= 2) != 0) {
            n8 = interactiveRespData.likes;
        }
        return interactiveRespData.copy(bl, n8);
    }

    public final boolean component1() {
        return this.isAffected;
    }

    public final int component2() {
        return this.likes;
    }

    public final InteractiveRespData copy(boolean bl, int n8) {
        InteractiveRespData interactiveRespData = new InteractiveRespData(bl, n8);
        return interactiveRespData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof InteractiveRespData;
        if (n8 == 0) {
            return false;
        }
        object = (InteractiveRespData)object;
        n8 = this.isAffected;
        int n9 = ((InteractiveRespData)object).isAffected;
        if (n8 != n9) {
            return false;
        }
        n8 = this.likes;
        int n10 = ((InteractiveRespData)object).likes;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getLikes() {
        return this.likes;
    }

    public int hashCode() {
        int n8 = e.a(this.isAffected) * 31;
        int n9 = this.likes;
        return n8 + n9;
    }

    public final boolean isAffected() {
        return this.isAffected;
    }

    public String toString() {
        boolean bl = this.isAffected;
        int n8 = this.likes;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InteractiveRespData(isAffected=");
        stringBuilder.append(bl);
        stringBuilder.append(", likes=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

