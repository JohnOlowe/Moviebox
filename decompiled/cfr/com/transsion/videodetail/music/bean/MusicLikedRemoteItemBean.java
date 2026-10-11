/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean$a;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedRemoteItemBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private LikeListActionEnum actionEnum;
    private String countryName;
    private Cover cover;
    private Integer durationSeconds;
    private String genre;
    private Long likeTime;
    private String releaseDate;
    private String singerAvatar;
    private String singerName;
    private String subjectId;
    private String title;

    static {
        MusicLikedRemoteItemBean$a musicLikedRemoteItemBean$a = new MusicLikedRemoteItemBean$a();
        CREATOR = musicLikedRemoteItemBean$a;
    }

    public MusicLikedRemoteItemBean() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public MusicLikedRemoteItemBean(String string2, String string3, Cover cover, String string4, String string5, String string6, Integer n8, String string7, String string8, Long l8, LikeListActionEnum likeListActionEnum) {
        this.subjectId = string2;
        this.title = string3;
        this.cover = cover;
        this.countryName = string4;
        this.genre = string5;
        this.releaseDate = string6;
        this.durationSeconds = n8;
        this.singerName = string7;
        this.singerAvatar = string8;
        this.likeTime = l8;
        this.actionEnum = likeListActionEnum;
    }

    public /* synthetic */ MusicLikedRemoteItemBean(String object, String string2, Cover object2, String object3, String string3, String string4, Integer object4, String object5, String string5, Long object6, LikeListActionEnum object7, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Long l8;
        String string6;
        String string7;
        Integer n9;
        String string8;
        String string9;
        String string10;
        Cover cover;
        String string11;
        String string12;
        int n10 = n8;
        int n11 = n8 & 1;
        LikeListActionEnum likeListActionEnum = null;
        if (n11 != 0) {
            n11 = 0;
            string12 = null;
        } else {
            string12 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string11 = null;
        } else {
            string11 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            cover = null;
        } else {
            cover = object2;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string10 = null;
        } else {
            string10 = object3;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string9 = null;
        } else {
            string9 = string3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string8 = null;
        } else {
            string8 = string4;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            n9 = null;
        } else {
            n9 = object4;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            string7 = null;
        } else {
            string7 = object5;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            l8 = null;
        } else {
            l8 = object6;
        }
        if ((n10 &= 0x400) == 0) {
            likeListActionEnum = object7;
        }
        object = this;
        string2 = string12;
        object2 = string11;
        object3 = cover;
        string3 = string10;
        string4 = string9;
        object4 = string8;
        object5 = n9;
        string5 = string7;
        object6 = string6;
        object7 = l8;
        this(string12, string11, cover, string10, string9, string8, n9, string7, string6, l8, likeListActionEnum);
    }

    public static /* synthetic */ MusicLikedRemoteItemBean copy$default(MusicLikedRemoteItemBean musicLikedRemoteItemBean, String string2, String string3, Cover cover, String string4, String string5, String string6, Integer n8, String string7, String string8, Long l8, LikeListActionEnum likeListActionEnum, int n9, Object object) {
        MusicLikedRemoteItemBean musicLikedRemoteItemBean2 = musicLikedRemoteItemBean;
        int n10 = n9;
        int n11 = n9 & 1;
        String string9 = n11 != 0 ? musicLikedRemoteItemBean.subjectId : string2;
        int n12 = n10 & 2;
        String string10 = n12 != 0 ? musicLikedRemoteItemBean2.title : string3;
        int n13 = n10 & 4;
        Cover cover2 = n13 != 0 ? musicLikedRemoteItemBean2.cover : cover;
        int n14 = n10 & 8;
        String string11 = n14 != 0 ? musicLikedRemoteItemBean2.countryName : string4;
        int n15 = n10 & 0x10;
        String string12 = n15 != 0 ? musicLikedRemoteItemBean2.genre : string5;
        int n16 = n10 & 0x20;
        String string13 = n16 != 0 ? musicLikedRemoteItemBean2.releaseDate : string6;
        int n17 = n10 & 0x40;
        Integer n18 = n17 != 0 ? musicLikedRemoteItemBean2.durationSeconds : n8;
        int n19 = n10 & 0x80;
        String string14 = n19 != 0 ? musicLikedRemoteItemBean2.singerName : string7;
        int n20 = n10 & 0x100;
        String string15 = n20 != 0 ? musicLikedRemoteItemBean2.singerAvatar : string8;
        int n21 = n10 & 0x200;
        Long l9 = n21 != 0 ? musicLikedRemoteItemBean2.likeTime : l8;
        LikeListActionEnum likeListActionEnum2 = (n10 &= 0x400) != 0 ? musicLikedRemoteItemBean2.actionEnum : likeListActionEnum;
        string2 = string9;
        string3 = string10;
        cover = cover2;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        n8 = n18;
        string7 = string14;
        string8 = string15;
        l8 = l9;
        likeListActionEnum = likeListActionEnum2;
        return musicLikedRemoteItemBean.copy(string9, string10, cover2, string11, string12, string13, n18, string14, string15, l9, likeListActionEnum2);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final Long component10() {
        return this.likeTime;
    }

    public final LikeListActionEnum component11() {
        return this.actionEnum;
    }

    public final String component2() {
        return this.title;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final String component4() {
        return this.countryName;
    }

    public final String component5() {
        return this.genre;
    }

    public final String component6() {
        return this.releaseDate;
    }

    public final Integer component7() {
        return this.durationSeconds;
    }

    public final String component8() {
        return this.singerName;
    }

    public final String component9() {
        return this.singerAvatar;
    }

    public final MusicLikedRemoteItemBean copy(String string2, String string3, Cover cover, String string4, String string5, String string6, Integer n8, String string7, String string8, Long l8, LikeListActionEnum likeListActionEnum) {
        MusicLikedRemoteItemBean musicLikedRemoteItemBean = new MusicLikedRemoteItemBean(string2, string3, cover, string4, string5, string6, n8, string7, string8, l8, likeListActionEnum);
        return musicLikedRemoteItemBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MusicLikedRemoteItemBean;
        if (!bl2) {
            return false;
        }
        object = (MusicLikedRemoteItemBean)object;
        Object object2 = this.subjectId;
        Object object3 = ((MusicLikedRemoteItemBean)object).subjectId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((MusicLikedRemoteItemBean)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.cover;
        object3 = ((MusicLikedRemoteItemBean)object).cover;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countryName;
        object3 = ((MusicLikedRemoteItemBean)object).countryName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.genre;
        object3 = ((MusicLikedRemoteItemBean)object).genre;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.releaseDate;
        object3 = ((MusicLikedRemoteItemBean)object).releaseDate;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.durationSeconds;
        object3 = ((MusicLikedRemoteItemBean)object).durationSeconds;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.singerName;
        object3 = ((MusicLikedRemoteItemBean)object).singerName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.singerAvatar;
        object3 = ((MusicLikedRemoteItemBean)object).singerAvatar;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.likeTime;
        object3 = ((MusicLikedRemoteItemBean)object).likeTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.actionEnum;
        object = ((MusicLikedRemoteItemBean)object).actionEnum;
        if (object2 != object) {
            return false;
        }
        return bl;
    }

    public final LikeListActionEnum getActionEnum() {
        return this.actionEnum;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final Integer getDurationSeconds() {
        return this.durationSeconds;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final Long getLikeTime() {
        return this.likeTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final String getSingerAvatar() {
        return this.singerAvatar;
    }

    public final String getSingerName() {
        return this.singerName;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.subjectId;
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
        object = this.cover;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Cover)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countryName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.genre;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.releaseDate;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.durationSeconds;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.singerName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.singerAvatar;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.likeTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.actionEnum;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setActionEnum(LikeListActionEnum likeListActionEnum) {
        this.actionEnum = likeListActionEnum;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCover(Cover cover) {
        this.cover = cover;
    }

    public final void setDurationSeconds(Integer n8) {
        this.durationSeconds = n8;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setLikeTime(Long l8) {
        this.likeTime = l8;
    }

    public final void setReleaseDate(String string2) {
        this.releaseDate = string2;
    }

    public final void setSingerAvatar(String string2) {
        this.singerAvatar = string2;
    }

    public final void setSingerName(String string2) {
        this.singerName = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.title;
        Cover cover = this.cover;
        String string4 = this.countryName;
        String string5 = this.genre;
        String string6 = this.releaseDate;
        Integer n8 = this.durationSeconds;
        String string7 = this.singerName;
        String string8 = this.singerAvatar;
        Long l8 = this.likeTime;
        LikeListActionEnum likeListActionEnum = this.actionEnum;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicLikedRemoteItemBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", cover=");
        stringBuilder.append(cover);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string4);
        stringBuilder.append(", genre=");
        stringBuilder.append(string5);
        stringBuilder.append(", releaseDate=");
        stringBuilder.append(string6);
        stringBuilder.append(", durationSeconds=");
        stringBuilder.append(n8);
        stringBuilder.append(", singerName=");
        stringBuilder.append(string7);
        stringBuilder.append(", singerAvatar=");
        stringBuilder.append(string8);
        stringBuilder.append(", likeTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", actionEnum=");
        stringBuilder.append((Object)likeListActionEnum);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.subjectId;
        parcel.writeString((String)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.cover;
        parcel.writeSerializable((Serializable)object);
        object = this.countryName;
        parcel.writeString((String)object);
        object = this.genre;
        parcel.writeString((String)object);
        object = this.releaseDate;
        parcel.writeString((String)object);
        object = this.durationSeconds;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.singerName;
        parcel.writeString((String)object);
        object = this.singerAvatar;
        parcel.writeString((String)object);
        object = this.likeTime;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.actionEnum;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            object = ((Enum)object).name();
            parcel.writeString((String)object);
        }
    }
}

