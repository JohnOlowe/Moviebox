/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.subscription.CoverTrending;
import com.transsion.room.sub.bean.subscription.VerticalRankItemTrending$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalRankItemTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private int count;
    private CoverTrending cover;
    private String deeplink;
    private String description;
    private String id;
    private boolean isForceInsert;
    private String title;
    private List videos;

    static {
        VerticalRankItemTrending$a verticalRankItemTrending$a = new VerticalRankItemTrending$a();
        CREATOR = verticalRankItemTrending$a;
    }

    public VerticalRankItemTrending(String string2, String string3, String string4, CoverTrending coverTrending, String string5, int n8, boolean bl, List list2) {
        this.id = string2;
        this.title = string3;
        this.description = string4;
        this.cover = coverTrending;
        this.deeplink = string5;
        this.count = n8;
        this.isForceInsert = bl;
        this.videos = list2;
    }

    public /* synthetic */ VerticalRankItemTrending(String string2, String string3, String string4, CoverTrending coverTrending, String string5, int n8, boolean bl, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        String string6 = n10 != 0 ? null : string2;
        n10 = n9 & 2;
        String string7 = n10 != 0 ? null : string3;
        n10 = n9 & 4;
        String string8 = n10 != 0 ? null : string4;
        n10 = n9 & 8;
        CoverTrending coverTrending2 = n10 != 0 ? null : coverTrending;
        n10 = n9 & 0x10;
        String string9 = n10 != 0 ? null : string5;
        n10 = n9 & 0x20;
        int n11 = n10 != 0 ? 0 : n8;
        n10 = n9 & 0x40;
        boolean bl2 = n10 != 0 ? false : bl;
        this(string6, string7, string8, coverTrending2, string9, n11, bl2, list2);
    }

    /*
     * WARNING - void declaration
     */
    public static /* synthetic */ VerticalRankItemTrending copy$default(VerticalRankItemTrending verticalRankItemTrending, String string2, String string3, String string4, CoverTrending coverTrending, String string5, int n8, boolean bl, List list2, int n9, Object object) {
        void var24_27;
        VerticalRankItemTrending verticalRankItemTrending2 = verticalRankItemTrending;
        int n10 = n9;
        int n11 = n9 & 1;
        String string6 = n11 != 0 ? verticalRankItemTrending.id : string2;
        int n12 = n10 & 2;
        String string7 = n12 != 0 ? verticalRankItemTrending2.title : string3;
        int n13 = n10 & 4;
        String string8 = n13 != 0 ? verticalRankItemTrending2.description : string4;
        int n14 = n10 & 8;
        CoverTrending coverTrending2 = n14 != 0 ? verticalRankItemTrending2.cover : coverTrending;
        int n15 = n10 & 0x10;
        String string9 = n15 != 0 ? verticalRankItemTrending2.deeplink : string5;
        int n16 = n10 & 0x20;
        n16 = n16 != 0 ? verticalRankItemTrending2.count : n8;
        int bl2 = n10 & 0x40;
        if (bl2 != 0) {
            boolean bl3 = verticalRankItemTrending2.isForceInsert;
        } else {
            boolean bl4 = bl;
        }
        List list3 = (n10 &= 0x80) != 0 ? verticalRankItemTrending2.videos : list2;
        string2 = string6;
        string3 = string7;
        string4 = string8;
        coverTrending = coverTrending2;
        string5 = string9;
        n8 = n16;
        bl = var24_27;
        list2 = list3;
        return verticalRankItemTrending.copy(string6, string7, string8, coverTrending2, string9, n16, (boolean)var24_27, list3);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final CoverTrending component4() {
        return this.cover;
    }

    public final String component5() {
        return this.deeplink;
    }

    public final int component6() {
        return this.count;
    }

    public final boolean component7() {
        return this.isForceInsert;
    }

    public final List component8() {
        return this.videos;
    }

    public final VerticalRankItemTrending copy(String string2, String string3, String string4, CoverTrending coverTrending, String string5, int n8, boolean bl, List list2) {
        VerticalRankItemTrending verticalRankItemTrending = new VerticalRankItemTrending(string2, string3, string4, coverTrending, string5, n8, bl, list2);
        return verticalRankItemTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof VerticalRankItemTrending;
        if (n8 == 0) {
            return false;
        }
        object = (VerticalRankItemTrending)object;
        Object object2 = this.id;
        Object object3 = ((VerticalRankItemTrending)object).id;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((VerticalRankItemTrending)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((VerticalRankItemTrending)object).description;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((VerticalRankItemTrending)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((VerticalRankItemTrending)object).deeplink;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.count;
        int n9 = ((VerticalRankItemTrending)object).count;
        if (n8 != n9) {
            return false;
        }
        n8 = this.isForceInsert ? 1 : 0;
        n9 = ((VerticalRankItemTrending)object).isForceInsert ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        object2 = this.videos;
        object = ((VerticalRankItemTrending)object).videos;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getCount() {
        return this.count;
    }

    public final CoverTrending getCover() {
        return this.cover;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.description;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CoverTrending)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.deeplink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.count;
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.isForceInsert);
        n9 = (n9 + n8) * 31;
        object = this.videos;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isForceInsert() {
        return this.isForceInsert;
    }

    public final void setCount(int n8) {
        this.count = n8;
    }

    public final void setCover(CoverTrending coverTrending) {
        this.cover = coverTrending;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setForceInsert(boolean bl) {
        this.isForceInsert = bl;
    }

    public final void setId(String string2) {
        this.id = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setVideos(List list2) {
        this.videos = list2;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.title;
        String string4 = this.description;
        CoverTrending coverTrending = this.cover;
        String string5 = this.deeplink;
        int n8 = this.count;
        boolean bl = this.isForceInsert;
        List list2 = this.videos;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VerticalRankItemTrending(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", description=");
        stringBuilder.append(string4);
        stringBuilder.append(", cover=");
        stringBuilder.append(coverTrending);
        stringBuilder.append(", deeplink=");
        stringBuilder.append(string5);
        stringBuilder.append(", count=");
        stringBuilder.append(n8);
        stringBuilder.append(", isForceInsert=");
        stringBuilder.append(bl);
        stringBuilder.append(", videos=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.description;
        parcel.writeString((String)object);
        object = this.cover;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CoverTrending)object).writeToParcel(parcel, n8);
        }
        Iterator iterator = this.deeplink;
        parcel.writeString((String)((Object)iterator));
        n8 = this.count;
        parcel.writeInt(n8);
        n8 = this.isForceInsert ? 1 : 0;
        parcel.writeInt(n8);
        iterator = this.videos;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)iterator.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
    }
}

