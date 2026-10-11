/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCCollection$a;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCreator;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCCollection
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String category;
    private String collectionId;
    private Cover cover;
    private Cover coverVerticel;
    private UGCVideoCreator creator;
    private String description;
    private List genres;
    private String ops;
    private String title;
    private Integer videoNum;
    private List videos;
    private String watchNum;

    static {
        UGCCollection$a uGCCollection$a = new UGCCollection$a();
        CREATOR = uGCCollection$a;
    }

    public UGCCollection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public UGCCollection(String string2, String string3, String string4, Cover cover, Cover cover2, UGCVideoCreator uGCVideoCreator, String string5, List list2, Integer n8, String string6, List list3, String string7) {
        this.collectionId = string2;
        this.title = string3;
        this.description = string4;
        this.cover = cover;
        this.coverVerticel = cover2;
        this.creator = uGCVideoCreator;
        this.category = string5;
        this.genres = list2;
        this.videoNum = n8;
        this.watchNum = string6;
        this.videos = list3;
        this.ops = string7;
    }

    public /* synthetic */ UGCCollection(String object, String string2, String string3, Cover object2, Cover cover, UGCVideoCreator serializable, String object3, List object4, Integer object5, String object6, List object7, String object8, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        String string4;
        Integer n9;
        List list3;
        String string5;
        UGCVideoCreator uGCVideoCreator;
        Cover cover2;
        Cover cover3;
        String string6;
        String string7;
        String string8;
        int n10 = n8;
        int n11 = n8 & 1;
        String string9 = null;
        if (n11 != 0) {
            n11 = 0;
            string8 = null;
        } else {
            string8 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string7 = null;
        } else {
            string7 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string6 = null;
        } else {
            string6 = string3;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            cover3 = null;
        } else {
            cover3 = object2;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            cover2 = null;
        } else {
            cover2 = cover;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            uGCVideoCreator = null;
        } else {
            uGCVideoCreator = serializable;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string5 = null;
        } else {
            string5 = object3;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            list3 = null;
        } else {
            list3 = object4;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            n9 = null;
        } else {
            n9 = object5;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            string4 = null;
        } else {
            string4 = object6;
        }
        int n21 = n10 & 0x400;
        if (n21 != 0) {
            n21 = 0;
            list2 = null;
        } else {
            list2 = object7;
        }
        if ((n10 &= 0x800) == 0) {
            string9 = object8;
        }
        object = this;
        string2 = string8;
        string3 = string7;
        object2 = string6;
        cover = cover3;
        serializable = cover2;
        object3 = uGCVideoCreator;
        object4 = string5;
        object5 = list3;
        object6 = n9;
        object7 = string4;
        object8 = list2;
        this(string8, string7, string6, cover3, cover2, uGCVideoCreator, string5, list3, n9, string4, list2, string9);
    }

    public static /* synthetic */ UGCCollection copy$default(UGCCollection uGCCollection, String string2, String string3, String string4, Cover cover, Cover cover2, UGCVideoCreator uGCVideoCreator, String string5, List list2, Integer n8, String string6, List list3, String string7, int n9, Object object) {
        UGCCollection uGCCollection2 = uGCCollection;
        int n10 = n9;
        int n11 = n9 & 1;
        String string8 = n11 != 0 ? uGCCollection.collectionId : string2;
        int n12 = n10 & 2;
        String string9 = n12 != 0 ? uGCCollection2.title : string3;
        int n13 = n10 & 4;
        String string10 = n13 != 0 ? uGCCollection2.description : string4;
        int n14 = n10 & 8;
        Cover cover3 = n14 != 0 ? uGCCollection2.cover : cover;
        int n15 = n10 & 0x10;
        Cover cover4 = n15 != 0 ? uGCCollection2.coverVerticel : cover2;
        int n16 = n10 & 0x20;
        UGCVideoCreator uGCVideoCreator2 = n16 != 0 ? uGCCollection2.creator : uGCVideoCreator;
        int n17 = n10 & 0x40;
        String string11 = n17 != 0 ? uGCCollection2.category : string5;
        int n18 = n10 & 0x80;
        List list4 = n18 != 0 ? uGCCollection2.genres : list2;
        int n19 = n10 & 0x100;
        Integer n20 = n19 != 0 ? uGCCollection2.videoNum : n8;
        int n21 = n10 & 0x200;
        String string12 = n21 != 0 ? uGCCollection2.watchNum : string6;
        int n22 = n10 & 0x400;
        List list5 = n22 != 0 ? uGCCollection2.videos : list3;
        String string13 = (n10 &= 0x800) != 0 ? uGCCollection2.ops : string7;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        cover = cover3;
        cover2 = cover4;
        uGCVideoCreator = uGCVideoCreator2;
        string5 = string11;
        list2 = list4;
        n8 = n20;
        string6 = string12;
        list3 = list5;
        string7 = string13;
        return uGCCollection.copy(string8, string9, string10, cover3, cover4, uGCVideoCreator2, string11, list4, n20, string12, list5, string13);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final String component10() {
        return this.watchNum;
    }

    public final List component11() {
        return this.videos;
    }

    public final String component12() {
        return this.ops;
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

    public final Cover component5() {
        return this.coverVerticel;
    }

    public final UGCVideoCreator component6() {
        return this.creator;
    }

    public final String component7() {
        return this.category;
    }

    public final List component8() {
        return this.genres;
    }

    public final Integer component9() {
        return this.videoNum;
    }

    public final UGCCollection copy(String string2, String string3, String string4, Cover cover, Cover cover2, UGCVideoCreator uGCVideoCreator, String string5, List list2, Integer n8, String string6, List list3, String string7) {
        UGCCollection uGCCollection = new UGCCollection(string2, string3, string4, cover, cover2, uGCVideoCreator, string5, list2, n8, string6, list3, string7);
        return uGCCollection;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCCollection;
        if (!bl2) {
            return false;
        }
        object = (UGCCollection)object;
        Object object2 = this.collectionId;
        Object object3 = ((UGCCollection)object).collectionId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((UGCCollection)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.description;
        object3 = ((UGCCollection)object).description;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((UGCCollection)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.coverVerticel;
        object3 = ((UGCCollection)object).coverVerticel;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.creator;
        object3 = ((UGCCollection)object).creator;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.category;
        object3 = ((UGCCollection)object).category;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genres;
        object3 = ((UGCCollection)object).genres;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videoNum;
        object3 = ((UGCCollection)object).videoNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.watchNum;
        object3 = ((UGCCollection)object).watchNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.videos;
        object3 = ((UGCCollection)object).videos;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((UGCCollection)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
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

    public final Cover getCover() {
        return this.cover;
    }

    public final Cover getCoverVerticel() {
        return this.coverVerticel;
    }

    public final UGCVideoCreator getCreator() {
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

    public final Integer getVideoNum() {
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
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.coverVerticel;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.creator;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((UGCVideoCreator)object).hashCode();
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
        object = this.videoNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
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

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setCoverVerticel(Cover cover) {
        this.coverVerticel = cover;
    }

    public final void setCreator(UGCVideoCreator uGCVideoCreator) {
        this.creator = uGCVideoCreator;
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

    public final void setVideoNum(Integer n8) {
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
        Cover cover = this.cover;
        Cover cover2 = this.coverVerticel;
        UGCVideoCreator uGCVideoCreator = this.creator;
        String string5 = this.category;
        List list2 = this.genres;
        Integer n8 = this.videoNum;
        String string6 = this.watchNum;
        List list3 = this.videos;
        String string7 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCCollection(collectionId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", description=");
        stringBuilder.append(string4);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", coverVerticel=");
        stringBuilder.append(cover2);
        stringBuilder.append(", creator=");
        stringBuilder.append(uGCVideoCreator);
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
        Iterator iterator = this.collectionId;
        parcel.writeString((String)((Object)iterator));
        iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.description;
        parcel.writeString((String)((Object)iterator));
        iterator = this.cover;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.coverVerticel;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.creator;
        parcel.writeSerializable((Serializable)((Object)iterator));
        iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.genres;
        parcel.writeStringList((List<String>)((Object)iterator));
        iterator = this.videoNum;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)((Object)iterator);
            parcel.writeInt(n8);
        }
        iterator = this.watchNum;
        parcel.writeString((String)((Object)iterator));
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
        iterator = this.ops;
        parcel.writeString((String)((Object)iterator));
    }
}

