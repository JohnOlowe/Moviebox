/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.home;

import androidx.collection.s;
import kotlin.jvm.internal.Intrinsics;

public final class HomePreferencesIntervalTimeDbBean {
    private final long chooseIntervalSeconds;
    private long chooseTime;
    private final long closeIntervalSeconds;
    private long closeTime;
    private final String id;
    private final long showIntervalSeconds;
    private long showTime;

    public HomePreferencesIntervalTimeDbBean(String string2, long l8, long l9, long l10, long l11, long l12, long l13) {
        Intrinsics.h(string2, "id");
        this.id = string2;
        this.showTime = l8;
        this.closeTime = l9;
        this.chooseTime = l10;
        this.showIntervalSeconds = l11;
        this.closeIntervalSeconds = l12;
        this.chooseIntervalSeconds = l13;
    }

    public static /* synthetic */ HomePreferencesIntervalTimeDbBean copy$default(HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean, String string2, long l8, long l9, long l10, long l11, long l12, long l13, int n8, Object object) {
        HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean2 = homePreferencesIntervalTimeDbBean;
        int n9 = n8 & 1;
        String string3 = n9 != 0 ? homePreferencesIntervalTimeDbBean.id : string2;
        int n10 = n8 & 2;
        long l14 = n10 != 0 ? homePreferencesIntervalTimeDbBean2.showTime : l8;
        int n11 = n8 & 4;
        long l15 = n11 != 0 ? homePreferencesIntervalTimeDbBean2.closeTime : l9;
        int n12 = n8 & 8;
        long l16 = n12 != 0 ? homePreferencesIntervalTimeDbBean2.chooseTime : l10;
        int n13 = n8 & 0x10;
        long l17 = n13 != 0 ? homePreferencesIntervalTimeDbBean2.showIntervalSeconds : l11;
        int n14 = n8 & 0x20;
        long l18 = n14 != 0 ? homePreferencesIntervalTimeDbBean2.closeIntervalSeconds : l12;
        int n15 = n8 & 0x40;
        long l19 = n15 != 0 ? homePreferencesIntervalTimeDbBean2.chooseIntervalSeconds : l13;
        string2 = string3;
        l8 = l14;
        l9 = l15;
        l10 = l16;
        l11 = l17;
        l12 = l18;
        l13 = l19;
        return homePreferencesIntervalTimeDbBean.copy(string3, l14, l15, l16, l17, l18, l19);
    }

    public final String component1() {
        return this.id;
    }

    public final long component2() {
        return this.showTime;
    }

    public final long component3() {
        return this.closeTime;
    }

    public final long component4() {
        return this.chooseTime;
    }

    public final long component5() {
        return this.showIntervalSeconds;
    }

    public final long component6() {
        return this.closeIntervalSeconds;
    }

    public final long component7() {
        return this.chooseIntervalSeconds;
    }

    public final HomePreferencesIntervalTimeDbBean copy(String string2, long l8, long l9, long l10, long l11, long l12, long l13) {
        Intrinsics.h(string2, "id");
        HomePreferencesIntervalTimeDbBean homePreferencesIntervalTimeDbBean = new HomePreferencesIntervalTimeDbBean(string2, l8, l9, l10, l11, l12, l13);
        return homePreferencesIntervalTimeDbBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePreferencesIntervalTimeDbBean;
        if (!n8) {
            return false;
        }
        object = (HomePreferencesIntervalTimeDbBean)object;
        String string2 = this.id;
        String string3 = ((HomePreferencesIntervalTimeDbBean)object).id;
        n8 = Intrinsics.c(string2, string3);
        if (!n8) {
            return false;
        }
        long l8 = this.showTime;
        long l9 = ((HomePreferencesIntervalTimeDbBean)object).showTime;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.closeTime;
        l9 = ((HomePreferencesIntervalTimeDbBean)object).closeTime;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.chooseTime;
        l9 = ((HomePreferencesIntervalTimeDbBean)object).chooseTime;
        long l12 = l8 - l9;
        n8 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.showIntervalSeconds;
        l9 = ((HomePreferencesIntervalTimeDbBean)object).showIntervalSeconds;
        long l13 = l8 - l9;
        n8 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.closeIntervalSeconds;
        l9 = ((HomePreferencesIntervalTimeDbBean)object).closeIntervalSeconds;
        long l14 = l8 - l9;
        n8 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (n8) {
            return false;
        }
        l8 = this.chooseIntervalSeconds;
        l9 = ((HomePreferencesIntervalTimeDbBean)object).chooseIntervalSeconds;
        long l15 = l8 - l9;
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 != false) {
            return false;
        }
        return bl;
    }

    public final long getChooseIntervalSeconds() {
        return this.chooseIntervalSeconds;
    }

    public final long getChooseTime() {
        return this.chooseTime;
    }

    public final long getCloseIntervalSeconds() {
        return this.closeIntervalSeconds;
    }

    public final long getCloseTime() {
        return this.closeTime;
    }

    public final String getId() {
        return this.id;
    }

    public final long getShowIntervalSeconds() {
        return this.showIntervalSeconds;
    }

    public final long getShowTime() {
        return this.showTime;
    }

    public int hashCode() {
        int n8 = this.id.hashCode() * 31;
        int n9 = s.a(this.showTime);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.closeTime);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.chooseTime);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.showIntervalSeconds);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.closeIntervalSeconds);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.chooseIntervalSeconds);
        return n8 + n9;
    }

    public final void setChooseTime(long l8) {
        this.chooseTime = l8;
    }

    public final void setCloseTime(long l8) {
        this.closeTime = l8;
    }

    public final void setShowTime(long l8) {
        this.showTime = l8;
    }

    public String toString() {
        String string2 = this.id;
        long l8 = this.showTime;
        long l9 = this.closeTime;
        long l10 = this.chooseTime;
        long l11 = this.showIntervalSeconds;
        long l12 = this.closeIntervalSeconds;
        long l13 = this.chooseIntervalSeconds;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePreferencesIntervalTimeDbBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", showTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", closeTime=");
        stringBuilder.append(l9);
        stringBuilder.append(", chooseTime=");
        stringBuilder.append(l10);
        stringBuilder.append(", showIntervalSeconds=");
        stringBuilder.append(l11);
        stringBuilder.append(", closeIntervalSeconds=");
        stringBuilder.append(l12);
        stringBuilder.append(", chooseIntervalSeconds=");
        stringBuilder.append(l13);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

