package com.transsion.baselib.db.music;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\u000fHÆ\u0003J\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0006\u0010:\u001a\u00020\nJ\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>HÖ\u0003J\t\u0010?\u001a\u00020\nHÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001J\u0016\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0013\"\u0004\b%\u0010\u0015R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0013\"\u0004\b)\u0010\u0015R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006F"}, d2 = {"Lcom/transsion/baselib/db/music/MusicLikedDbBean;", "Landroid/os/Parcelable;", "subjectId", "", "title", "coverUrl", "countryName", "genre", "releaseDate", "durationSeconds", "", "singerName", "singerAvatar", "path", "timeStamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getCoverUrl", "setCoverUrl", "getCountryName", "setCountryName", "getGenre", "setGenre", "getReleaseDate", "setReleaseDate", "getDurationSeconds", "()I", "setDurationSeconds", "(I)V", "getSingerName", "setSingerName", "getSingerAvatar", "setSingerAvatar", "getPath", "setPath", "getTimeStamp", "()J", "setTimeStamp", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MusicLikedDbBean implements Parcelable {
    public static final Parcelable.Creator<MusicLikedDbBean> CREATOR = new a();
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

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MusicLikedDbBean createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new MusicLikedDbBean(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong());
        }

        /* renamed from: b */
        public final MusicLikedDbBean[] newArray(int i11) {
            return new MusicLikedDbBean[i11];
        }
    }

    public MusicLikedDbBean(String str, String str2, String str3, String str4, String str5, String str6, int i11, String str7, String str8, String str9, long j11) {
        Intrinsics.h(str, "subjectId");
        this.subjectId = str;
        this.title = str2;
        this.coverUrl = str3;
        this.countryName = str4;
        this.genre = str5;
        this.releaseDate = str6;
        this.durationSeconds = i11;
        this.singerName = str7;
        this.singerAvatar = str8;
        this.path = str9;
        this.timeStamp = j11;
    }

    public static /* synthetic */ MusicLikedDbBean copy$default(MusicLikedDbBean musicLikedDbBean, String str, String str2, String str3, String str4, String str5, String str6, int i11, String str7, String str8, String str9, long j11, int i12, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        int i13;
        String str16;
        String str17;
        String str18;
        long j12;
        MusicLikedDbBean musicLikedDbBean2 = musicLikedDbBean;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str10 = musicLikedDbBean2.subjectId;
        } else {
            str10 = str;
        }
        if ((i14 & 2) != 0) {
            str11 = musicLikedDbBean2.title;
        } else {
            str11 = str2;
        }
        if ((i14 & 4) != 0) {
            str12 = musicLikedDbBean2.coverUrl;
        } else {
            str12 = str3;
        }
        if ((i14 & 8) != 0) {
            str13 = musicLikedDbBean2.countryName;
        } else {
            str13 = str4;
        }
        if ((i14 & 16) != 0) {
            str14 = musicLikedDbBean2.genre;
        } else {
            str14 = str5;
        }
        if ((i14 & 32) != 0) {
            str15 = musicLikedDbBean2.releaseDate;
        } else {
            str15 = str6;
        }
        if ((i14 & 64) != 0) {
            i13 = musicLikedDbBean2.durationSeconds;
        } else {
            i13 = i11;
        }
        if ((i14 & 128) != 0) {
            str16 = musicLikedDbBean2.singerName;
        } else {
            str16 = str7;
        }
        if ((i14 & 256) != 0) {
            str17 = musicLikedDbBean2.singerAvatar;
        } else {
            str17 = str8;
        }
        if ((i14 & 512) != 0) {
            str18 = musicLikedDbBean2.path;
        } else {
            str18 = str9;
        }
        if ((i14 & 1024) != 0) {
            j12 = musicLikedDbBean2.timeStamp;
        } else {
            j12 = j11;
        }
        return musicLikedDbBean.copy(str10, str11, str12, str13, str14, str15, i13, str16, str17, str18, j12);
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

    public final MusicLikedDbBean copy(String str, String str2, String str3, String str4, String str5, String str6, int i11, String str7, String str8, String str9, long j11) {
        Intrinsics.h(str, "subjectId");
        return new MusicLikedDbBean(str, str2, str3, str4, str5, str6, i11, str7, str8, str9, j11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicLikedDbBean)) {
            return false;
        }
        MusicLikedDbBean musicLikedDbBean = (MusicLikedDbBean) obj;
        if (Intrinsics.c(this.subjectId, musicLikedDbBean.subjectId) && Intrinsics.c(this.title, musicLikedDbBean.title) && Intrinsics.c(this.coverUrl, musicLikedDbBean.coverUrl) && Intrinsics.c(this.countryName, musicLikedDbBean.countryName) && Intrinsics.c(this.genre, musicLikedDbBean.genre) && Intrinsics.c(this.releaseDate, musicLikedDbBean.releaseDate) && this.durationSeconds == musicLikedDbBean.durationSeconds && Intrinsics.c(this.singerName, musicLikedDbBean.singerName) && Intrinsics.c(this.singerAvatar, musicLikedDbBean.singerAvatar) && Intrinsics.c(this.path, musicLikedDbBean.path) && this.timeStamp == musicLikedDbBean.timeStamp) {
            return true;
        }
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int hashCode = this.subjectId.hashCode() * 31;
        String str = this.title;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = (hashCode + i11) * 31;
        String str2 = this.coverUrl;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.countryName;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.genre;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.releaseDate;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (((i22 + i15) * 31) + this.durationSeconds) * 31;
        String str6 = this.singerName;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str7 = this.singerAvatar;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str8 = this.path;
        if (str8 != null) {
            i18 = str8.hashCode();
        }
        return ((i25 + i18) * 31) + s.a(this.timeStamp);
    }

    public final void setCountryName(String str) {
        this.countryName = str;
    }

    public final void setCoverUrl(String str) {
        this.coverUrl = str;
    }

    public final void setDurationSeconds(int i11) {
        this.durationSeconds = i11;
    }

    public final void setGenre(String str) {
        this.genre = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSingerAvatar(String str) {
        this.singerAvatar = str;
    }

    public final void setSingerName(String str) {
        this.singerName = str;
    }

    public final void setSubjectId(String str) {
        Intrinsics.h(str, "<set-?>");
        this.subjectId = str;
    }

    public final void setTimeStamp(long j11) {
        this.timeStamp = j11;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.title;
        String str3 = this.coverUrl;
        String str4 = this.countryName;
        String str5 = this.genre;
        String str6 = this.releaseDate;
        int i11 = this.durationSeconds;
        String str7 = this.singerName;
        String str8 = this.singerAvatar;
        String str9 = this.path;
        long j11 = this.timeStamp;
        return "MusicLikedDbBean(subjectId=" + str + ", title=" + str2 + ", coverUrl=" + str3 + ", countryName=" + str4 + ", genre=" + str5 + ", releaseDate=" + str6 + ", durationSeconds=" + i11 + ", singerName=" + str7 + ", singerAvatar=" + str8 + ", path=" + str9 + ", timeStamp=" + j11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.subjectId);
        parcel.writeString(this.title);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.countryName);
        parcel.writeString(this.genre);
        parcel.writeString(this.releaseDate);
        parcel.writeInt(this.durationSeconds);
        parcel.writeString(this.singerName);
        parcel.writeString(this.singerAvatar);
        parcel.writeString(this.path);
        parcel.writeLong(this.timeStamp);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ MusicLikedDbBean(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, long r23, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r12 = this;
            r0 = r25
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 8
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 16
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 32
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 64
            if (r7 == 0) goto L_0x002f
            r7 = 0
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 128(0x80, float:1.8E-43)
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 256(0x100, float:3.59E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            r2 = r22
        L_0x0048:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x004f
            r10 = 0
            goto L_0x0051
        L_0x004f:
            r10 = r23
        L_0x0051:
            r14 = r12
            r15 = r13
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r2
            r25 = r10
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.music.MusicLikedDbBean.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
