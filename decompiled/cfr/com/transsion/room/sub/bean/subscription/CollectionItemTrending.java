/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionItemTrending$a;
import com.transsion.room.sub.bean.subscription.CoverTrending;
import com.transsion.room.sub.bean.subscription.CreatorTrending;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CollectionItemTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String category;
    private String collectionId;
    private CoverTrending cover;
    private CreatorTrending creator;
    private String description;
    private List genres;
    private String ops;
    private String title;
    private int videoNum;
    private List videos;
    private String watchNum;

    static {
        CollectionItemTrending$a collectionItemTrending$a = new CollectionItemTrending$a();
        CREATOR = collectionItemTrending$a;
    }

    public CollectionItemTrending(String string2, String string3, String string4, CoverTrending coverTrending, CreatorTrending creatorTrending, String string5, List list2, int n8, String string6, List list3, String string7) {
        this.collectionId = string2;
        this.title = string3;
        this.description = string4;
        this.cover = coverTrending;
        this.creator = creatorTrending;
        this.category = string5;
        this.genres = list2;
        this.videoNum = n8;
        this.watchNum = string6;
        this.videos = list3;
        this.ops = string7;
    }

    public /* synthetic */ CollectionItemTrending(String string2, String string3, String string4, CoverTrending coverTrending, CreatorTrending creatorTrending, String string5, List list2, int n8, String string6, List list3, String string7, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10;
        int n11 = n9;
        int n12 = n9 & 1;
        String string8 = n12 != 0 ? null : string2;
        n12 = n11 & 2;
        String string9 = n12 != 0 ? null : string3;
        n12 = n11 & 4;
        String string10 = n12 != 0 ? null : string4;
        n12 = n11 & 8;
        CoverTrending coverTrending2 = n12 != 0 ? null : coverTrending;
        n12 = n11 & 0x10;
        CreatorTrending creatorTrending2 = n12 != 0 ? null : creatorTrending;
        n12 = n11 & 0x20;
        String string11 = n12 != 0 ? null : string5;
        n12 = n11 & 0x80;
        if (n12 != 0) {
            n12 = 0;
            n10 = 0;
        } else {
            n10 = n8;
        }
        n12 = n11 & 0x100;
        String string12 = n12 != 0 ? null : string6;
        String string13 = (n11 &= 0x400) != 0 ? null : string7;
        this(string8, string9, string10, coverTrending2, creatorTrending2, string11, list2, n10, string12, list3, string13);
    }

    public static /* synthetic */ CollectionItemTrending copy$default(CollectionItemTrending collectionItemTrending, String string2, String string3, String string4, CoverTrending coverTrending, CreatorTrending creatorTrending, String string5, List list2, int n8, String string6, List list3, String string7, int n9, Object object) {
        CollectionItemTrending collectionItemTrending2 = collectionItemTrending;
        int n10 = n9;
        int n11 = n9 & 1;
        String string8 = n11 != 0 ? collectionItemTrending.collectionId : string2;
        int n12 = n10 & 2;
        String string9 = n12 != 0 ? collectionItemTrending2.title : string3;
        int n13 = n10 & 4;
        String string10 = n13 != 0 ? collectionItemTrending2.description : string4;
        int n14 = n10 & 8;
        CoverTrending coverTrending2 = n14 != 0 ? collectionItemTrending2.cover : coverTrending;
        int n15 = n10 & 0x10;
        CreatorTrending creatorTrending2 = n15 != 0 ? collectionItemTrending2.creator : creatorTrending;
        int n16 = n10 & 0x20;
        String string11 = n16 != 0 ? collectionItemTrending2.category : string5;
        int n17 = n10 & 0x40;
        List list4 = n17 != 0 ? collectionItemTrending2.genres : list2;
        int n18 = n10 & 0x80;
        n18 = n18 != 0 ? collectionItemTrending2.videoNum : n8;
        int n19 = n10 & 0x100;
        String string12 = n19 != 0 ? collectionItemTrending2.watchNum : string6;
        int n20 = n10 & 0x200;
        List list5 = n20 != 0 ? collectionItemTrending2.videos : list3;
        String string13 = (n10 &= 0x400) != 0 ? collectionItemTrending2.ops : string7;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        coverTrending = coverTrending2;
        creatorTrending = creatorTrending2;
        string5 = string11;
        list2 = list4;
        n8 = n18;
        string6 = string12;
        list3 = list5;
        string7 = string13;
        return collectionItemTrending.copy(string8, string9, string10, coverTrending2, creatorTrending2, string11, list4, n18, string12, list5, string13);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final List component10() {
        return this.videos;
    }

    public final String component11() {
        return this.ops;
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

    public final CreatorTrending component5() {
        return this.creator;
    }

    public final String component6() {
        return this.category;
    }

    public final List component7() {
        return this.genres;
    }

    public final int component8() {
        return this.videoNum;
    }

    public final String component9() {
        return this.watchNum;
    }

    public final CollectionItemTrending copy(String string2, String string3, String string4, CoverTrending coverTrending, CreatorTrending creatorTrending, String string5, List list2, int n8, String string6, List list3, String string7) {
        CollectionItemTrending collectionItemTrending = new CollectionItemTrending(string2, string3, string4, coverTrending, creatorTrending, string5, list2, n8, string6, list3, string7);
        return collectionItemTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof CollectionItemTrending;
        if (n8 == 0) {
            return false;
        }
        object = (CollectionItemTrending)object;
        Object object2 = this.collectionId;
        Object object3 = ((CollectionItemTrending)object).collectionId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((CollectionItemTrending)object).title;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.description;
        object3 = ((CollectionItemTrending)object).description;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.cover;
        object3 = ((CollectionItemTrending)object).cover;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.creator;
        object3 = ((CollectionItemTrending)object).creator;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.category;
        object3 = ((CollectionItemTrending)object).category;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.genres;
        object3 = ((CollectionItemTrending)object).genres;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.videoNum;
        int n9 = ((CollectionItemTrending)object).videoNum;
        if (n8 != n9) {
            return false;
        }
        object2 = this.watchNum;
        object3 = ((CollectionItemTrending)object).watchNum;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.videos;
        object3 = ((CollectionItemTrending)object).videos;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.ops;
        object = ((CollectionItemTrending)object).ops;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final CoverTrending getCover() {
        return this.cover;
    }

    public final CreatorTrending getCreator() {
        return this.creator;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List getGenres() {
        return this.genres;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public final List getVideos() {
        return this.videos;
    }

    public final String getWatchNum() {
        return this.watchNum;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.collectionId;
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
        object = this.creator;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((CreatorTrending)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.category;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genres;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.videoNum;
        n9 = (n9 + n8) * 31;
        object = this.watchNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.videos;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCategory(String string2) {
        this.category = string2;
    }

    public final void setCollectionId(String string2) {
        this.collectionId = string2;
    }

    public final void setCover(CoverTrending coverTrending) {
        this.cover = coverTrending;
    }

    public final void setCreator(CreatorTrending creatorTrending) {
        this.creator = creatorTrending;
    }

    public final void setDescription(String string2) {
        this.description = string2;
    }

    public final void setGenres(List list2) {
        this.genres = list2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setVideoNum(int n8) {
        this.videoNum = n8;
    }

    public final void setVideos(List list2) {
        this.videos = list2;
    }

    public final void setWatchNum(String string2) {
        this.watchNum = string2;
    }

    public String toString() {
        String string2 = this.collectionId;
        String string3 = this.title;
        String string4 = this.description;
        CoverTrending coverTrending = this.cover;
        CreatorTrending creatorTrending = this.creator;
        String string5 = this.category;
        List list2 = this.genres;
        int n8 = this.videoNum;
        String string6 = this.watchNum;
        List list3 = this.videos;
        String string7 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CollectionItemTrending(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", description=");
        stringBuilder.append(string4);
        stringBuilder.append(", cover=");
        stringBuilder.append(coverTrending);
        stringBuilder.append(", creator=");
        stringBuilder.append(creatorTrending);
        stringBuilder.append(", category=");
        stringBuilder.append(string5);
        stringBuilder.append(", genres=");
        stringBuilder.append(list2);
        stringBuilder.append(", videoNum=");
        stringBuilder.append(n8);
        stringBuilder.append(", watchNum=");
        stringBuilder.append(string6);
        stringBuilder.append(", videos=");
        stringBuilder.append(list3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.collectionId;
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
        object = this.creator;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CreatorTrending)object).writeToParcel(parcel, n8);
        }
        Iterator iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.genres;
        parcel.writeStringList((List<String>)((Object)iterator));
        n8 = this.videoNum;
        parcel.writeInt(n8);
        iterator = this.watchNum;
        parcel.writeString((String)((Object)iterator));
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
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
    }
}

