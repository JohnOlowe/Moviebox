/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.HotRank$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotRank
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String category;
    private final String name;
    private final List videos;

    static {
        HotRank$a hotRank$a = new HotRank$a();
        CREATOR = hotRank$a;
    }

    public HotRank() {
        this(null, null, null, 7, null);
    }

    public HotRank(String string2, String string3, List list2) {
        Intrinsics.h(string2, "category");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "videos");
        this.category = string2;
        this.name = string3;
        this.videos = list2;
    }

    public /* synthetic */ HotRank(String string2, String string3, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = string4;
        }
        if ((n8 &= 4) != 0) {
            list2 = CollectionsKt.l();
        }
        this(string2, string3, list2);
    }

    public static /* synthetic */ HotRank copy$default(HotRank hotRank, String string2, String string3, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = hotRank.category;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = hotRank.name;
        }
        if ((n8 &= 4) != 0) {
            list2 = hotRank.videos;
        }
        return hotRank.copy(string2, string3, list2);
    }

    public final String component1() {
        return this.category;
    }

    public final String component2() {
        return this.name;
    }

    public final List component3() {
        return this.videos;
    }

    public final HotRank copy(String string2, String string3, List list2) {
        Intrinsics.h(string2, "category");
        Intrinsics.h(string3, "name");
        Intrinsics.h(list2, "videos");
        HotRank hotRank = new HotRank(string2, string3, list2);
        return hotRank;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof HotRank;
        if (!bl2) {
            return false;
        }
        object = (HotRank)object;
        Object object2 = this.category;
        String string2 = ((HotRank)object).category;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        string2 = ((HotRank)object).name;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.videos;
        object = ((HotRank)object).videos;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getName() {
        return this.name;
    }

    public final List getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int n8 = this.category.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = ((Object)this.videos).hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.category;
        String string3 = this.name;
        List list2 = this.videos;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotRank(category=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", videos=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.name;
        parcel.writeString((String)((Object)iterator));
        iterator = this.videos;
        int n9 = iterator.size();
        parcel.writeInt(n9);
        iterator = iterator.iterator();
        while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
            Serializable serializable = (Serializable)iterator.next();
            parcel.writeSerializable(serializable);
        }
    }
}

