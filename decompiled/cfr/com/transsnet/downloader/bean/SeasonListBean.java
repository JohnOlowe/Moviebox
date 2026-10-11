/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import androidx.compose.foundation.e;
import java.io.Serializable;

public final class SeasonListBean
implements Serializable {
    private boolean isSelected;
    private int season;

    public SeasonListBean(int n8, boolean bl) {
        this.season = n8;
        this.isSelected = bl;
    }

    public static /* synthetic */ SeasonListBean copy$default(SeasonListBean seasonListBean, int n8, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = seasonListBean.season;
        }
        if ((n9 &= 2) != 0) {
            bl = seasonListBean.isSelected;
        }
        return seasonListBean.copy(n8, bl);
    }

    public final int component1() {
        return this.season;
    }

    public final boolean component2() {
        return this.isSelected;
    }

    public final SeasonListBean copy(int n8, boolean bl) {
        SeasonListBean seasonListBean = new SeasonListBean(n8, bl);
        return seasonListBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof SeasonListBean;
        if (n8 == 0) {
            return false;
        }
        object = (SeasonListBean)object;
        n8 = this.season;
        int n9 = ((SeasonListBean)object).season;
        if (n8 != n9) {
            return false;
        }
        n8 = this.isSelected ? 1 : 0;
        int n10 = ((SeasonListBean)object).isSelected;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final int getSeason() {
        return this.season;
    }

    public int hashCode() {
        int n8 = this.season * 31;
        int n9 = e.a(this.isSelected);
        return n8 + n9;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setSeason(int n8) {
        this.season = n8;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public String toString() {
        int n8 = this.season;
        boolean bl = this.isSelected;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SeasonListBean(season=");
        stringBuilder.append(n8);
        stringBuilder.append(", isSelected=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

