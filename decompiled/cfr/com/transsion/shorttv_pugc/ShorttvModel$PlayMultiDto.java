/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$PlayMultiDto$a;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$PlayMultiDto
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List items;

    static {
        ShorttvModel$PlayMultiDto$a shorttvModel$PlayMultiDto$a = new ShorttvModel$PlayMultiDto$a();
        CREATOR = shorttvModel$PlayMultiDto$a;
    }

    public ShorttvModel$PlayMultiDto(List list2) {
        Intrinsics.h(list2, "items");
        this.items = list2;
    }

    public static /* synthetic */ ShorttvModel$PlayMultiDto copy$default(ShorttvModel$PlayMultiDto shorttvModel$PlayMultiDto, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = shorttvModel$PlayMultiDto.items;
        }
        return shorttvModel$PlayMultiDto.copy(list2);
    }

    public final List component1() {
        return this.items;
    }

    public final ShorttvModel$PlayMultiDto copy(List list2) {
        Intrinsics.h(list2, "items");
        ShorttvModel$PlayMultiDto shorttvModel$PlayMultiDto = new ShorttvModel$PlayMultiDto(list2);
        return shorttvModel$PlayMultiDto;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$PlayMultiDto;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$PlayMultiDto)object;
        List list2 = this.items;
        object = ((ShorttvModel$PlayMultiDto)object).items;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        return ((Object)this.items).hashCode();
    }

    public String toString() {
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayMultiDto(items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.items;
        int n9 = object.size();
        parcel.writeInt(n9);
        object = object.iterator();
        while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            ShorttvModel$PlayStreamItem shorttvModel$PlayStreamItem = (ShorttvModel$PlayStreamItem)object.next();
            shorttvModel$PlayStreamItem.writeToParcel(parcel, n8);
        }
    }
}

