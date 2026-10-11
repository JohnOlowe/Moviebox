/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.bean.HomePopupRequestEntity$a;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupRequestEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int count;
    private final long id;
    private Long ts;

    static {
        HomePopupRequestEntity$a homePopupRequestEntity$a = new HomePopupRequestEntity$a();
        CREATOR = homePopupRequestEntity$a;
    }

    public HomePopupRequestEntity(long l8, Long l9, int n8) {
        this.id = l8;
        this.ts = l9;
        this.count = n8;
    }

    public static /* synthetic */ HomePopupRequestEntity copy$default(HomePopupRequestEntity homePopupRequestEntity, long l8, Long l9, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            l8 = homePopupRequestEntity.id;
        }
        if ((n10 = n9 & 2) != 0) {
            l9 = homePopupRequestEntity.ts;
        }
        if ((n9 &= 4) != 0) {
            n8 = homePopupRequestEntity.count;
        }
        return homePopupRequestEntity.copy(l8, l9, n8);
    }

    public final long component1() {
        return this.id;
    }

    public final Long component2() {
        return this.ts;
    }

    public final int component3() {
        return this.count;
    }

    public final HomePopupRequestEntity copy(long l8, Long l9, int n8) {
        HomePopupRequestEntity homePopupRequestEntity = new HomePopupRequestEntity(l8, l9, n8);
        return homePopupRequestEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HomePopupRequestEntity;
        if (n8 == 0) {
            return false;
        }
        object = (HomePopupRequestEntity)object;
        long l8 = this.id;
        long l9 = ((HomePopupRequestEntity)object).id;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        Long l11 = this.ts;
        Long l12 = ((HomePopupRequestEntity)object).ts;
        n8 = Intrinsics.c(l11, l12);
        if (n8 == 0) {
            return false;
        }
        n8 = this.count;
        int n9 = ((HomePopupRequestEntity)object).count;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getId() {
        return this.id;
    }

    public final Long getTs() {
        return this.ts;
    }

    public int hashCode() {
        int n8;
        long l8 = this.id;
        int n9 = s.a(l8) * 31;
        Long l9 = this.ts;
        if (l9 == null) {
            n8 = 0;
            l9 = null;
        } else {
            n8 = ((Object)l9).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.count;
        return n9 + n8;
    }

    public final void setCount(int n8) {
        this.count = n8;
    }

    public final void setTs(Long l8) {
        this.ts = l8;
    }

    public String toString() {
        long l8 = this.id;
        Long l9 = this.ts;
        int n8 = this.count;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HomePopupRequestEntity(id=");
        stringBuilder.append(l8);
        stringBuilder.append(", ts=");
        stringBuilder.append(l9);
        stringBuilder.append(", count=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        long l8 = this.id;
        parcel.writeLong(l8);
        Long l9 = this.ts;
        if (l9 == null) {
            n8 = 0;
            l9 = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            l8 = l9;
            parcel.writeLong(l8);
        }
        n8 = this.count;
        parcel.writeInt(n8);
    }
}

