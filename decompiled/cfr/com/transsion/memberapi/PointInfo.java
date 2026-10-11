/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.io.Serializable;

public final class PointInfo
implements Serializable {
    private int point;

    public PointInfo(int n8) {
        this.point = n8;
    }

    public static /* synthetic */ PointInfo copy$default(PointInfo pointInfo, int n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = pointInfo.point;
        }
        return pointInfo.copy(n8);
    }

    public final int component1() {
        return this.point;
    }

    public final PointInfo copy(int n8) {
        PointInfo pointInfo = new PointInfo(n8);
        return pointInfo;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PointInfo;
        if (n8 == 0) {
            return false;
        }
        object = (PointInfo)object;
        n8 = this.point;
        int n9 = ((PointInfo)object).point;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getPoint() {
        return this.point;
    }

    public int hashCode() {
        return this.point;
    }

    public final void setPoint(int n8) {
        this.point = n8;
    }

    public String toString() {
        int n8 = this.point;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PointInfo(point=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

