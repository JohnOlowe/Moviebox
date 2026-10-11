/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.bean;

import java.io.Serializable;

public final class CountInfo
implements Serializable {
    private int count;

    public CountInfo(int n8) {
        this.count = n8;
    }

    public static /* synthetic */ CountInfo copy$default(CountInfo countInfo, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = countInfo.count;
        }
        return countInfo.copy(n8);
    }

    public final int component1() {
        return this.count;
    }

    public final CountInfo copy(int n8) {
        CountInfo countInfo = new CountInfo(n8);
        return countInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CountInfo;
        if (n8 == 0) {
            return false;
        }
        object = (CountInfo)object;
        n8 = this.count;
        int n9 = ((CountInfo)object).count;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getCount() {
        return this.count;
    }

    public int hashCode() {
        return this.count;
    }

    public final void setCount(int n8) {
        this.count = n8;
    }

    public String toString() {
        int n8 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CountInfo(count=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

