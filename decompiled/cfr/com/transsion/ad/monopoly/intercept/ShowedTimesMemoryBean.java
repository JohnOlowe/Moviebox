/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.intercept.ShowedTimesMemoryBean$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class ShowedTimesMemoryBean
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private String date;
    private int showedTimes;

    static {
        ShowedTimesMemoryBean$a showedTimesMemoryBean$a = new ShowedTimesMemoryBean$a();
        CREATOR = showedTimesMemoryBean$a;
    }

    public ShowedTimesMemoryBean(int n8, String string2) {
        Intrinsics.h(string2, "date");
        this.showedTimes = n8;
        this.date = string2;
    }

    public static /* synthetic */ ShowedTimesMemoryBean copy$default(ShowedTimesMemoryBean showedTimesMemoryBean, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = showedTimesMemoryBean.showedTimes;
        }
        if ((n9 &= 2) != 0) {
            string2 = showedTimesMemoryBean.date;
        }
        return showedTimesMemoryBean.copy(n8, string2);
    }

    public final int component1() {
        return this.showedTimes;
    }

    public final String component2() {
        return this.date;
    }

    public final ShowedTimesMemoryBean copy(int n8, String string2) {
        Intrinsics.h(string2, "date");
        ShowedTimesMemoryBean showedTimesMemoryBean = new ShowedTimesMemoryBean(n8, string2);
        return showedTimesMemoryBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof ShowedTimesMemoryBean;
        if (n8 == 0) {
            return false;
        }
        object = (ShowedTimesMemoryBean)object;
        n8 = this.showedTimes;
        int n9 = ((ShowedTimesMemoryBean)object).showedTimes;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.date;
        object = ((ShowedTimesMemoryBean)object).date;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getShowedTimes() {
        return this.showedTimes;
    }

    public int hashCode() {
        int n8 = this.showedTimes * 31;
        int n9 = this.date.hashCode();
        return n8 + n9;
    }

    public final void setDate(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.date = string2;
    }

    public final void setShowedTimes(int n8) {
        this.showedTimes = n8;
    }

    public String toString() {
        int n8 = this.showedTimes;
        String string2 = this.date;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShowedTimesMemoryBean(showedTimes=");
        stringBuilder.append(n8);
        stringBuilder.append(", date=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.showedTimes;
        parcel.writeInt(n8);
        String string2 = this.date;
        parcel.writeString(string2);
    }
}

