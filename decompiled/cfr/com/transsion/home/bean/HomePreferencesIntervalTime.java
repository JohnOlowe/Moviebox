/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import androidx.collection.s;

public final class HomePreferencesIntervalTime {
    public static final int $stable;
    private final long chooseInterval;
    private final long closeInterval;
    private final long showInterval;

    public HomePreferencesIntervalTime(long l8, long l9, long l10) {
        this.showInterval = l8;
        this.closeInterval = l9;
        this.chooseInterval = l10;
    }

    public static /* synthetic */ HomePreferencesIntervalTime copy$default(HomePreferencesIntervalTime homePreferencesIntervalTime, long l8, long l9, long l10, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            l8 = homePreferencesIntervalTime.showInterval;
        }
        long l11 = l8;
        int n10 = n8 & 2;
        if (n10 != 0) {
            l9 = homePreferencesIntervalTime.closeInterval;
        }
        long l12 = l9;
        n10 = n8 & 4;
        if (n10 != 0) {
            l10 = homePreferencesIntervalTime.chooseInterval;
        }
        return homePreferencesIntervalTime.copy(l11, l12, l10);
    }

    public final long component1() {
        return this.showInterval;
    }

    public final long component2() {
        return this.closeInterval;
    }

    public final long component3() {
        return this.chooseInterval;
    }

    public final HomePreferencesIntervalTime copy(long l8, long l9, long l10) {
        HomePreferencesIntervalTime homePreferencesIntervalTime = new HomePreferencesIntervalTime(l8, l9, l10);
        return homePreferencesIntervalTime;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePreferencesIntervalTime;
        if (!n8) {
            return false;
        }
        object = (HomePreferencesIntervalTime)object;
        long l8 = this.showInterval;
        long l9 = ((HomePreferencesIntervalTime)object).showInterval;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.closeInterval;
        l9 = ((HomePreferencesIntervalTime)object).closeInterval;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.chooseInterval;
        l9 = ((HomePreferencesIntervalTime)object).chooseInterval;
        long l12 = l8 - l9;
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 != false) {
            return false;
        }
        return bl;
    }

    public final long getChooseInterval() {
        return this.chooseInterval;
    }

    public final long getCloseInterval() {
        return this.closeInterval;
    }

    public final long getShowInterval() {
        return this.showInterval;
    }

    public int hashCode() {
        int n8 = s.a(this.showInterval) * 31;
        int n9 = s.a(this.closeInterval);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.chooseInterval);
        return n8 + n9;
    }

    public String toString() {
        long l8 = this.showInterval;
        long l9 = this.closeInterval;
        long l10 = this.chooseInterval;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesIntervalTime(showInterval=");
        stringBuilder.append(l8);
        stringBuilder.append(", closeInterval=");
        stringBuilder.append(l9);
        stringBuilder.append(", chooseInterval=");
        stringBuilder.append(l10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

