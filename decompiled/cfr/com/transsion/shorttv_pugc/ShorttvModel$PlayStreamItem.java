/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.ShorttvModel$FirstImage;
import com.transsion.shorttv_pugc.ShorttvModel$PlayStreamItem$a;
import com.transsion.shorttv_pugc.ShorttvModel$StreamInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class ShorttvModel$PlayStreamItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final ShorttvModel$FirstImage firstImage;
    private final List resources;
    private final String ugcVideoId;

    static {
        ShorttvModel$PlayStreamItem$a shorttvModel$PlayStreamItem$a = new ShorttvModel$PlayStreamItem$a();
        CREATOR = shorttvModel$PlayStreamItem$a;
    }

    public ShorttvModel$PlayStreamItem(String string2, List list2, ShorttvModel$FirstImage shorttvModel$FirstImage) {
        Intrinsics.h(string2, "ugcVideoId");
        Intrinsics.h(list2, "resources");
        Intrinsics.h(shorttvModel$FirstImage, "firstImage");
        this.ugcVideoId = string2;
        this.resources = list2;
        this.firstImage = shorttvModel$FirstImage;
    }

    public static /* synthetic */ ShorttvModel$PlayStreamItem copy$default(ShorttvModel$PlayStreamItem shorttvModel$PlayStreamItem, String string2, List list2, ShorttvModel$FirstImage shorttvModel$FirstImage, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = shorttvModel$PlayStreamItem.ugcVideoId;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = shorttvModel$PlayStreamItem.resources;
        }
        if ((n8 &= 4) != 0) {
            shorttvModel$FirstImage = shorttvModel$PlayStreamItem.firstImage;
        }
        return shorttvModel$PlayStreamItem.copy(string2, list2, shorttvModel$FirstImage);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final List component2() {
        return this.resources;
    }

    public final ShorttvModel$FirstImage component3() {
        return this.firstImage;
    }

    public final ShorttvModel$PlayStreamItem copy(String string2, List list2, ShorttvModel$FirstImage shorttvModel$FirstImage) {
        Intrinsics.h(string2, "ugcVideoId");
        Intrinsics.h(list2, "resources");
        Intrinsics.h(shorttvModel$FirstImage, "firstImage");
        ShorttvModel$PlayStreamItem shorttvModel$PlayStreamItem = new ShorttvModel$PlayStreamItem(string2, list2, shorttvModel$FirstImage);
        return shorttvModel$PlayStreamItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ShorttvModel$PlayStreamItem;
        if (!bl2) {
            return false;
        }
        object = (ShorttvModel$PlayStreamItem)object;
        Object object2 = this.ugcVideoId;
        Object object3 = ((ShorttvModel$PlayStreamItem)object).ugcVideoId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.resources;
        object3 = ((ShorttvModel$PlayStreamItem)object).resources;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.firstImage;
        object = ((ShorttvModel$PlayStreamItem)object).firstImage;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final ShorttvModel$FirstImage getFirstImage() {
        return this.firstImage;
    }

    public final List getResources() {
        return this.resources;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
    }

    public int hashCode() {
        int n8 = this.ugcVideoId.hashCode() * 31;
        int n9 = ((Object)this.resources).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.firstImage.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.ugcVideoId;
        List list2 = this.resources;
        ShorttvModel$FirstImage shorttvModel$FirstImage = this.firstImage;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayStreamItem(ugcVideoId=");
        stringBuilder.append(string2);
        stringBuilder.append(", resources=");
        stringBuilder.append(list2);
        stringBuilder.append(", firstImage=");
        stringBuilder.append(shorttvModel$FirstImage);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.ugcVideoId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.resources;
        int n9 = iterator.size();
        parcel.writeInt(n9);
        iterator = iterator.iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            ShorttvModel$StreamInfo shorttvModel$StreamInfo = (ShorttvModel$StreamInfo)iterator.next();
            shorttvModel$StreamInfo.writeToParcel(parcel, n8);
        }
        this.firstImage.writeToParcel(parcel, n8);
    }
}

