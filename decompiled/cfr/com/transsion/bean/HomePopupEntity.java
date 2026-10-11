/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.bean.HomePopupEntity$a;
import com.transsion.bean.HomePopupInfo;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private HomePopupInfo popup;
    private int requestInterval;
    private long ts;
    private HomePopupInfo widget;

    static {
        HomePopupEntity$a homePopupEntity$a = new HomePopupEntity$a();
        CREATOR = homePopupEntity$a;
    }

    public HomePopupEntity(HomePopupInfo homePopupInfo, HomePopupInfo homePopupInfo2, int n8, long l8) {
        Intrinsics.h(homePopupInfo, "popup");
        Intrinsics.h(homePopupInfo2, "widget");
        this.popup = homePopupInfo;
        this.widget = homePopupInfo2;
        this.requestInterval = n8;
        this.ts = l8;
    }

    public static /* synthetic */ HomePopupEntity copy$default(HomePopupEntity homePopupEntity, HomePopupInfo homePopupInfo, HomePopupInfo parcelable, int n8, long l8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            homePopupInfo = homePopupEntity.popup;
        }
        if ((n10 = n9 & 2) != 0) {
            parcelable = homePopupEntity.widget;
        }
        object = parcelable;
        int n11 = n9 & 4;
        if (n11 != 0) {
            n8 = homePopupEntity.requestInterval;
        }
        int n12 = n8;
        n11 = n9 & 8;
        if (n11 != 0) {
            l8 = homePopupEntity.ts;
        }
        parcelable = homePopupEntity;
        return homePopupEntity.copy(homePopupInfo, (HomePopupInfo)object, n12, l8);
    }

    public final HomePopupInfo component1() {
        return this.popup;
    }

    public final HomePopupInfo component2() {
        return this.widget;
    }

    public final int component3() {
        return this.requestInterval;
    }

    public final long component4() {
        return this.ts;
    }

    public final HomePopupEntity copy(HomePopupInfo homePopupInfo, HomePopupInfo homePopupInfo2, int n8, long l8) {
        Intrinsics.h(homePopupInfo, "popup");
        Intrinsics.h(homePopupInfo2, "widget");
        HomePopupEntity homePopupEntity = new HomePopupEntity(homePopupInfo, homePopupInfo2, n8, l8);
        return homePopupEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePopupEntity;
        if (n8 == 0) {
            return false;
        }
        object = (HomePopupEntity)object;
        HomePopupInfo homePopupInfo = this.popup;
        HomePopupInfo homePopupInfo2 = ((HomePopupEntity)object).popup;
        n8 = Intrinsics.c(homePopupInfo, homePopupInfo2);
        if (n8 == 0) {
            return false;
        }
        homePopupInfo = this.widget;
        homePopupInfo2 = ((HomePopupEntity)object).widget;
        n8 = Intrinsics.c(homePopupInfo, homePopupInfo2);
        if (n8 == 0) {
            return false;
        }
        n8 = this.requestInterval;
        int n9 = ((HomePopupEntity)object).requestInterval;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.ts;
        long l9 = ((HomePopupEntity)object).ts;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final HomePopupInfo getPopup() {
        return this.popup;
    }

    public final int getRequestInterval() {
        return this.requestInterval;
    }

    public final long getTs() {
        return this.ts;
    }

    public final HomePopupInfo getWidget() {
        return this.widget;
    }

    public int hashCode() {
        int n8 = this.popup.hashCode() * 31;
        int n9 = this.widget.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.requestInterval;
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.ts);
        return n8 + n9;
    }

    public final void setPopup(HomePopupInfo homePopupInfo) {
        Intrinsics.h(homePopupInfo, "<set-?>");
        this.popup = homePopupInfo;
    }

    public final void setRequestInterval(int n8) {
        this.requestInterval = n8;
    }

    public final void setTs(long l8) {
        this.ts = l8;
    }

    public final void setWidget(HomePopupInfo homePopupInfo) {
        Intrinsics.h(homePopupInfo, "<set-?>");
        this.widget = homePopupInfo;
    }

    public String toString() {
        HomePopupInfo homePopupInfo = this.popup;
        HomePopupInfo homePopupInfo2 = this.widget;
        int n8 = this.requestInterval;
        long l8 = this.ts;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePopupEntity(popup=");
        stringBuilder.append(homePopupInfo);
        stringBuilder.append(", widget=");
        stringBuilder.append(homePopupInfo2);
        stringBuilder.append(", requestInterval=");
        stringBuilder.append(n8);
        stringBuilder.append(", ts=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        this.popup.writeToParcel(parcel, n8);
        this.widget.writeToParcel(parcel, n8);
        n8 = this.requestInterval;
        parcel.writeInt(n8);
        long l8 = this.ts;
        parcel.writeLong(l8);
    }
}

