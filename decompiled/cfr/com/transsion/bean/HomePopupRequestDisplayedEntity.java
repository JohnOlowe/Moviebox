/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupRequestDisplayedEntity$a;
import com.transsion.bean.HomePopupRequestEntity;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupRequestDisplayedEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List popup;
    private final List widget;

    static {
        HomePopupRequestDisplayedEntity$a homePopupRequestDisplayedEntity$a = new HomePopupRequestDisplayedEntity$a();
        CREATOR = homePopupRequestDisplayedEntity$a;
    }

    public HomePopupRequestDisplayedEntity(List list2, List list3) {
        Intrinsics.h(list2, "popup");
        Intrinsics.h(list3, "widget");
        this.popup = list2;
        this.widget = list3;
    }

    public static /* synthetic */ HomePopupRequestDisplayedEntity copy$default(HomePopupRequestDisplayedEntity homePopupRequestDisplayedEntity, List list2, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = homePopupRequestDisplayedEntity.popup;
        }
        if ((n8 &= 2) != 0) {
            list3 = homePopupRequestDisplayedEntity.widget;
        }
        return homePopupRequestDisplayedEntity.copy(list2, list3);
    }

    public final List component1() {
        return this.popup;
    }

    public final List component2() {
        return this.widget;
    }

    public final HomePopupRequestDisplayedEntity copy(List list2, List list3) {
        Intrinsics.h(list2, "popup");
        Intrinsics.h(list3, "widget");
        HomePopupRequestDisplayedEntity homePopupRequestDisplayedEntity = new HomePopupRequestDisplayedEntity(list2, list3);
        return homePopupRequestDisplayedEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HomePopupRequestDisplayedEntity;
        if (!bl2) {
            return false;
        }
        object = (HomePopupRequestDisplayedEntity)object;
        List list2 = this.popup;
        List list3 = ((HomePopupRequestDisplayedEntity)object).popup;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.widget;
        object = ((HomePopupRequestDisplayedEntity)object).widget;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getPopup() {
        return this.popup;
    }

    public final List getWidget() {
        return this.widget;
    }

    public int hashCode() {
        int n8 = ((Object)this.popup).hashCode() * 31;
        int n9 = ((Object)this.widget).hashCode();
        return n8 + n9;
    }

    public String toString() {
        List list2 = this.popup;
        List list3 = this.widget;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePopupRequestDisplayedEntity(popup=");
        stringBuilder.append(list2);
        stringBuilder.append(", widget=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        HomePopupRequestEntity homePopupRequestEntity;
        int n9;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.popup;
        int n10 = iterator.size();
        parcel.writeInt(n10);
        iterator = iterator.iterator();
        while (true) {
            n10 = iterator.hasNext() ? 1 : 0;
            n9 = 1;
            if (n10 == 0) break;
            homePopupRequestEntity = (HomePopupRequestEntity)iterator.next();
            if (homePopupRequestEntity == null) {
                parcel.writeInt(0);
                continue;
            }
            parcel.writeInt(n9);
            homePopupRequestEntity.writeToParcel(parcel, n8);
        }
        iterator = this.widget;
        n10 = iterator.size();
        parcel.writeInt(n10);
        iterator = iterator.iterator();
        while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            homePopupRequestEntity = (HomePopupRequestEntity)iterator.next();
            if (homePopupRequestEntity == null) {
                parcel.writeInt(0);
                continue;
            }
            parcel.writeInt(n9);
            homePopupRequestEntity.writeToParcel(parcel, n8);
        }
    }
}

