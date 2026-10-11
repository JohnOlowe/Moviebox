/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVerticalRank
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer count;
    private Cover cover;
    private String deeplink;
    private String description;
    private String id;
    private Boolean isForceInsert;
    private String title;
    private List videos;

    static {
        UGCVerticalRank$a uGCVerticalRank$a = new UGCVerticalRank$a();
        CREATOR = uGCVerticalRank$a;
    }

    public UGCVerticalRank() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public UGCVerticalRank(String string2, String string3, String string4, Cover cover, String string5, Integer n8, Boolean bl, List list2) {
        this.id = string2;
        this.title = string3;
        this.description = string4;
        this.cover = cover;
        this.deeplink = string5;
        this.count = n8;
        this.isForceInsert = bl;
        this.videos = list2;
    }

    public /* synthetic */ UGCVerticalRank(String object, String string2, String string3, Cover object2, String object3, Integer object4, Boolean comparable, List object5, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bl;
        Integer n9;
        String string4;
        Cover cover;
        String string5;
        String string6;
        String string7;
        int n10 = n8;
        int n11 = n8 & 1;
        List list2 = null;
        if (n11 != 0) {
            n11 = 0;
            string7 = null;
        } else {
            string7 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string6 = null;
        } else {
            string6 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string5 = null;
        } else {
            string5 = string3;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            cover = null;
        } else {
            cover = object2;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string4 = null;
        } else {
            string4 = object3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            n9 = null;
        } else {
            n9 = object4;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            bl = null;
        } else {
            bl = comparable;
        }
        if ((n10 &= 0x80) == 0) {
            list2 = object5;
        }
        object = this;
        string2 = string7;
        string3 = string6;
        object2 = string5;
        object3 = cover;
        object4 = string4;
        comparable = n9;
        object5 = bl;
        this(string7, string6, string5, cover, string4, n9, bl, list2);
    }

    public static /* synthetic */ UGCVerticalRank copy$default(UGCVerticalRank uGCVerticalRank, String string2, String string3, String string4, Cover cover, String string5, Integer n8, Boolean bl, List list2, int n9, Object object) {
        UGCVerticalRank uGCVerticalRank2 = uGCVerticalRank;
        int n10 = n9;
        int n11 = n9 & 1;
        String string6 = n11 != 0 ? uGCVerticalRank.id : string2;
        int n12 = n10 & 2;
        String string7 = n12 != 0 ? uGCVerticalRank2.title : string3;
        int n13 = n10 & 4;
        String string8 = n13 != 0 ? uGCVerticalRank2.description : string4;
        int n14 = n10 & 8;
        Cover cover2 = n14 != 0 ? uGCVerticalRank2.cover : cover;
        int n15 = n10 & 0x10;
        String string9 = n15 != 0 ? uGCVerticalRank2.deeplink : string5;
        int n16 = n10 & 0x20;
        Integer n17 = n16 != 0 ? uGCVerticalRank2.count : n8;
        int n18 = n10 & 0x40;
        Boolean bl2 = n18 != 0 ? uGCVerticalRank2.isForceInsert : bl;
        List list3 = (n10 &= 0x80) != 0 ? uGCVerticalRank2.videos : list2;
        string2 = string6;
        string3 = string7;
        string4 = string8;
        cover = cover2;
        string5 = string9;
        n8 = n17;
        bl = bl2;
        list2 = list3;
        return uGCVerticalRank.copy(string6, string7, string8, cover2, string9, n17, bl2, list3);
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

    public final Cover component4() {
        return this.cover;
    }

    public final String component5() {
        return this.deeplink;
    }

    public final Integer component6() {
        return this.count;
    }

    public final Boolean component7() {
        return this.isForceInsert;
    }

    public final List component8() {
        return this.videos;
    }

    public final UGCVerticalRank copy(String string2, String string3, String string4, Cover cover, String string5, Integer n8, Boolean bl, List list2) {
        UGCVerticalRank uGCVerticalRank = new UGCVerticalRank(string2, string3, string4, cover, string5, n8, bl, list2);
        return uGCVerticalRank;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCVerticalRank;
        if (!bl2) {
            return false;
        }
        object = (UGCVerticalRank)object;
        Object object2 = this.id;
        Object object3 = ((UGCVerticalRank)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((UGCVerticalRank)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((UGCVerticalRank)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((UGCVerticalRank)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.deeplink;
        object3 = ((UGCVerticalRank)object).deeplink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.count;
        object3 = ((UGCVerticalRank)object).count;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.isForceInsert;
        object3 = ((UGCVerticalRank)object).isForceInsert;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videos;
        object = ((UGCVerticalRank)object).videos;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Cover getCover() {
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
            n8 = ((Cover)object).hashCode();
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
        object = this.count;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.isForceInsert;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.videos;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isForceInsert() {
        return this.isForceInsert;
    }

    public final void setCount(Integer n8) {
        this.count = n8;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setDeeplink(String string2) {
        this.deeplink = string2;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setForceInsert(Boolean bl) {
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
        Cover cover = this.cover;
        String string5 = this.deeplink;
        Integer n8 = this.count;
        Boolean bl = this.isForceInsert;
        List list2 = this.videos;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCVerticalRank(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", description=");
        stringBuilder.append(string4);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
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
        Iterator iterator = this.id;
        parcel.writeString((String)((Object)iterator));
        iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.description;
        parcel.writeString((String)((Object)iterator));
        iterator = this.cover;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.deeplink;
        parcel.writeString((String)((Object)iterator));
        iterator = this.count;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)((Object)iterator);
            parcel.writeInt(n8);
        }
        iterator = this.isForceInsert;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)((Object)iterator)).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        iterator = this.videos;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
    }
}

