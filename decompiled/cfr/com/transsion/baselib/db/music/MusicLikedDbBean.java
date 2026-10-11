/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.music;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import com.transsion.baselib.db.music.MusicLikedDbBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MusicLikedDbBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String countryName;
    private String coverUrl;
    private int durationSeconds;
    private String genre;
    private String path;
    private String releaseDate;
    private String singerAvatar;
    private String singerName;
    private String subjectId;
    private long timeStamp;
    private String title;

    static {
        MusicLikedDbBean$a musicLikedDbBean$a = new MusicLikedDbBean$a();
        CREATOR = musicLikedDbBean$a;
    }

    public MusicLikedDbBean(String string2, String string3, String string4, String string5, String string6, String string7, int n8, String string8, String string9, String string10, long l8) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.title = string3;
        this.coverUrl = string4;
        this.countryName = string5;
        this.genre = string6;
        this.releaseDate = string7;
        this.durationSeconds = n8;
        this.singerName = string8;
        this.singerAvatar = string9;
        this.path = string10;
        this.timeStamp = l8;
    }

    public /* synthetic */ MusicLikedDbBean(String string2, String object, String string3, String string4, String string5, String string6, int n8, String string7, String string8, String string9, long l8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15;
        String string16;
        int n10 = n9;
        int n11 = n9 & 2;
        String string17 = null;
        if (n11 != 0) {
            n11 = 0;
            string16 = null;
        } else {
            string16 = object;
        }
        int n12 = n10 & 4;
        if (n12 != 0) {
            n12 = 0;
            string15 = null;
        } else {
            string15 = string3;
        }
        int n13 = n10 & 8;
        if (n13 != 0) {
            n13 = 0;
            string14 = null;
        } else {
            string14 = string4;
        }
        int n14 = n10 & 0x10;
        if (n14 != 0) {
            n14 = 0;
            string13 = null;
        } else {
            string13 = string5;
        }
        int n15 = n10 & 0x20;
        if (n15 != 0) {
            n15 = 0;
            string12 = null;
        } else {
            string12 = string6;
        }
        int n16 = n10 & 0x40;
        n16 = n16 != 0 ? 0 : n8;
        int n17 = n10 & 0x80;
        if (n17 != 0) {
            n17 = 0;
            string11 = null;
        } else {
            string11 = string7;
        }
        int n18 = n10 & 0x100;
        if (n18 != 0) {
            n18 = 0;
            string10 = null;
        } else {
            string10 = string8;
        }
        int n19 = n10 & 0x200;
        if (n19 == 0) {
            string17 = string9;
        }
        long l9 = (n10 &= 0x400) != 0 ? 0L : l8;
        object = this;
        string3 = string2;
        string4 = string16;
        string5 = string15;
        string6 = string14;
        string7 = string12;
        string9 = string11;
        this(string2, string16, string15, string14, string13, string12, n16, string11, string10, string17, l9);
    }

    public static /* synthetic */ MusicLikedDbBean copy$default(MusicLikedDbBean musicLikedDbBean, String string2, String string3, String string4, String string5, String string6, String string7, int n8, String string8, String string9, String string10, long l8, int n9, Object object) {
        MusicLikedDbBean musicLikedDbBean2 = musicLikedDbBean;
        int n10 = n9;
        int n11 = n9 & 1;
        String string11 = n11 != 0 ? musicLikedDbBean.subjectId : string2;
        int n12 = n10 & 2;
        String string12 = n12 != 0 ? musicLikedDbBean2.title : string3;
        int n13 = n10 & 4;
        String string13 = n13 != 0 ? musicLikedDbBean2.coverUrl : string4;
        int n14 = n10 & 8;
        String string14 = n14 != 0 ? musicLikedDbBean2.countryName : string5;
        int n15 = n10 & 0x10;
        String string15 = n15 != 0 ? musicLikedDbBean2.genre : string6;
        int n16 = n10 & 0x20;
        String string16 = n16 != 0 ? musicLikedDbBean2.releaseDate : string7;
        int n17 = n10 & 0x40;
        n17 = n17 != 0 ? musicLikedDbBean2.durationSeconds : n8;
        int n18 = n10 & 0x80;
        String string17 = n18 != 0 ? musicLikedDbBean2.singerName : string8;
        int n19 = n10 & 0x100;
        String string18 = n19 != 0 ? musicLikedDbBean2.singerAvatar : string9;
        int n20 = n10 & 0x200;
        String string19 = n20 != 0 ? musicLikedDbBean2.path : string10;
        long l9 = (n10 &= 0x400) != 0 ? musicLikedDbBean2.timeStamp : l8;
        string2 = string11;
        string3 = string12;
        string4 = string13;
        string5 = string14;
        string6 = string15;
        string7 = string16;
        n8 = n17;
        string8 = string17;
        string9 = string18;
        string10 = string19;
        l8 = l9;
        return musicLikedDbBean.copy(string11, string12, string13, string14, string15, string16, n17, string17, string18, string19, l9);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component10() {
        return this.path;
    }

    public final long component11() {
        return this.timeStamp;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.coverUrl;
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

    public final int component7() {
        return this.durationSeconds;
    }

    public final String component8() {
        return this.singerName;
    }

    public final String component9() {
        return this.singerAvatar;
    }

    public final MusicLikedDbBean copy(String string2, String string3, String string4, String string5, String string6, String string7, int n8, String string8, String string9, String string10, long l8) {
        Intrinsics.h(string2, "subjectId");
        MusicLikedDbBean musicLikedDbBean = new MusicLikedDbBean(string2, string3, string4, string5, string6, string7, n8, string8, string9, string10, l8);
        return musicLikedDbBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MusicLikedDbBean;
        if (n8 == 0) {
            return false;
        }
        object = (MusicLikedDbBean)object;
        String string2 = this.subjectId;
        String string3 = ((MusicLikedDbBean)object).subjectId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.title;
        string3 = ((MusicLikedDbBean)object).title;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.coverUrl;
        string3 = ((MusicLikedDbBean)object).coverUrl;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.countryName;
        string3 = ((MusicLikedDbBean)object).countryName;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.genre;
        string3 = ((MusicLikedDbBean)object).genre;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.releaseDate;
        string3 = ((MusicLikedDbBean)object).releaseDate;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.durationSeconds;
        int n9 = ((MusicLikedDbBean)object).durationSeconds;
        if (n8 != n9) {
            return false;
        }
        string2 = this.singerName;
        string3 = ((MusicLikedDbBean)object).singerName;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.singerAvatar;
        string3 = ((MusicLikedDbBean)object).singerAvatar;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        string2 = this.path;
        string3 = ((MusicLikedDbBean)object).path;
        n8 = Intrinsics.c(string2, string3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        long l8 = this.timeStamp;
        long l9 = ((MusicLikedDbBean)object).timeStamp;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
            return false;
        }
        return bl;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getDurationSeconds() {
        return this.durationSeconds;
    }

    public final String getGenre() {
        return this.genre;
    }

    public final String getPath() {
        return this.path;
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

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        String string2 = this.subjectId;
        int n9 = string2.hashCode() * 31;
        String string3 = this.title;
        int n10 = 0;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.coverUrl;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.countryName;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.genre;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.releaseDate;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.durationSeconds;
        n9 = (n9 + n8) * 31;
        string3 = this.singerName;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.singerAvatar;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.path;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = s.a(this.timeStamp);
        return n9 + n8;
    }

    public final void setCountryName(String string2) {
        this.countryName = string2;
    }

    public final void setCoverUrl(String string2) {
        this.coverUrl = string2;
    }

    public final void setDurationSeconds(int n8) {
        this.durationSeconds = n8;
    }

    public final void setGenre(String string2) {
        this.genre = string2;
    }

    public final void setPath(String string2) {
        this.path = string2;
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
        Intrinsics.h(string2, "<set-?>");
        this.subjectId = string2;
    }

    public final void setTimeStamp(long l8) {
        this.timeStamp = l8;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.subjectId;
        String string3 = this.title;
        String string4 = this.coverUrl;
        String string5 = this.countryName;
        String string6 = this.genre;
        String string7 = this.releaseDate;
        int n8 = this.durationSeconds;
        String string8 = this.singerName;
        String string9 = this.singerAvatar;
        String string10 = this.path;
        long l8 = this.timeStamp;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MusicLikedDbBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", coverUrl=");
        stringBuilder.append(string4);
        stringBuilder.append(", countryName=");
        stringBuilder.append(string5);
        stringBuilder.append(", genre=");
        stringBuilder.append(string6);
        stringBuilder.append(", releaseDate=");
        stringBuilder.append(string7);
        stringBuilder.append(", durationSeconds=");
        stringBuilder.append(n8);
        stringBuilder.append(", singerName=");
        stringBuilder.append(string8);
        stringBuilder.append(", singerAvatar=");
        stringBuilder.append(string9);
        stringBuilder.append(", path=");
        stringBuilder.append(string10);
        stringBuilder.append(", timeStamp=");
        stringBuilder.append(l8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.subjectId;
        parcel.writeString(string2);
        string2 = this.title;
        parcel.writeString(string2);
        string2 = this.coverUrl;
        parcel.writeString(string2);
        string2 = this.countryName;
        parcel.writeString(string2);
        string2 = this.genre;
        parcel.writeString(string2);
        string2 = this.releaseDate;
        parcel.writeString(string2);
        n8 = this.durationSeconds;
        parcel.writeInt(n8);
        string2 = this.singerName;
        parcel.writeString(string2);
        string2 = this.singerAvatar;
        parcel.writeString(string2);
        string2 = this.path;
        parcel.writeString(string2);
        long l8 = this.timeStamp;
        parcel.writeLong(l8);
    }
}

