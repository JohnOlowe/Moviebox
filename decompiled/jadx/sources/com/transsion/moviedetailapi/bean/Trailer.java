package com.transsion.moviedetailapi.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003JC\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\tHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006+"}, d2 = {"Lcom/transsion/moviedetailapi/bean/Trailer;", "Ljava/io/Serializable;", "subjectType", "", "videoAddress", "Lcom/transsion/moviedetailapi/bean/PreVideoAddress;", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "subjectId", "", "musicName", "<init>", "(ILcom/transsion/moviedetailapi/bean/PreVideoAddress;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;)V", "getSubjectType", "()I", "setSubjectType", "(I)V", "getVideoAddress", "()Lcom/transsion/moviedetailapi/bean/PreVideoAddress;", "setVideoAddress", "(Lcom/transsion/moviedetailapi/bean/PreVideoAddress;)V", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getSubjectId", "()Ljava/lang/String;", "setSubjectId", "(Ljava/lang/String;)V", "getMusicName", "setMusicName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class Trailer implements Serializable {
    @SerializedName("cover")
    private Cover cover;
    private String musicName;
    private String subjectId;
    private int subjectType;
    @SerializedName(alternate = {"VideoAddress"}, value = "videoAddress")
    private PreVideoAddress videoAddress;

    public Trailer() {
        this(0, (PreVideoAddress) null, (Cover) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Trailer copy$default(Trailer trailer, int i11, PreVideoAddress preVideoAddress, Cover cover2, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = trailer.subjectType;
        }
        if ((i12 & 2) != 0) {
            preVideoAddress = trailer.videoAddress;
        }
        PreVideoAddress preVideoAddress2 = preVideoAddress;
        if ((i12 & 4) != 0) {
            cover2 = trailer.cover;
        }
        Cover cover3 = cover2;
        if ((i12 & 8) != 0) {
            str = trailer.subjectId;
        }
        String str3 = str;
        if ((i12 & 16) != 0) {
            str2 = trailer.musicName;
        }
        return trailer.copy(i11, preVideoAddress2, cover3, str3, str2);
    }

    public final int component1() {
        return this.subjectType;
    }

    public final PreVideoAddress component2() {
        return this.videoAddress;
    }

    public final Cover component3() {
        return this.cover;
    }

    public final String component4() {
        return this.subjectId;
    }

    public final String component5() {
        return this.musicName;
    }

    public final Trailer copy(int i11, PreVideoAddress preVideoAddress, Cover cover2, String str, String str2) {
        return new Trailer(i11, preVideoAddress, cover2, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Trailer)) {
            return false;
        }
        Trailer trailer = (Trailer) obj;
        if (this.subjectType == trailer.subjectType && Intrinsics.c(this.videoAddress, trailer.videoAddress) && Intrinsics.c(this.cover, trailer.cover) && Intrinsics.c(this.subjectId, trailer.subjectId) && Intrinsics.c(this.musicName, trailer.musicName)) {
            return true;
        }
        return false;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final int getSubjectType() {
        return this.subjectType;
    }

    public final PreVideoAddress getVideoAddress() {
        return this.videoAddress;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14 = this.subjectType * 31;
        PreVideoAddress preVideoAddress = this.videoAddress;
        int i15 = 0;
        if (preVideoAddress == null) {
            i11 = 0;
        } else {
            i11 = preVideoAddress.hashCode();
        }
        int i16 = (i14 + i11) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i12 = 0;
        } else {
            i12 = cover2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str = this.subjectId;
        if (str == null) {
            i13 = 0;
        } else {
            i13 = str.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        String str2 = this.musicName;
        if (str2 != null) {
            i15 = str2.hashCode();
        }
        return i18 + i15;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setMusicName(String str) {
        this.musicName = str;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setSubjectType(int i11) {
        this.subjectType = i11;
    }

    public final void setVideoAddress(PreVideoAddress preVideoAddress) {
        this.videoAddress = preVideoAddress;
    }

    public String toString() {
        int i11 = this.subjectType;
        PreVideoAddress preVideoAddress = this.videoAddress;
        Cover cover2 = this.cover;
        String str = this.subjectId;
        String str2 = this.musicName;
        return "Trailer(subjectType=" + i11 + ", videoAddress=" + preVideoAddress + ", cover=" + cover2 + ", subjectId=" + str + ", musicName=" + str2 + ")";
    }

    public Trailer(int i11, PreVideoAddress preVideoAddress, Cover cover2, String str, String str2) {
        this.subjectType = i11;
        this.videoAddress = preVideoAddress;
        this.cover = cover2;
        this.subjectId = str;
        this.musicName = str2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ Trailer(int r4, com.transsion.moviedetailapi.bean.PreVideoAddress r5, com.transsion.moviedetailapi.bean.Cover r6, java.lang.String r7, java.lang.String r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L_0x000c
            r10 = r0
            goto L_0x000d
        L_0x000c:
            r10 = r5
        L_0x000d:
            r5 = r9 & 4
            if (r5 == 0) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r0 = r6
        L_0x0013:
            r5 = r9 & 8
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x001b
            r1 = r6
            goto L_0x001c
        L_0x001b:
            r1 = r7
        L_0x001c:
            r5 = r9 & 16
            if (r5 == 0) goto L_0x0022
            r2 = r6
            goto L_0x0023
        L_0x0022:
            r2 = r8
        L_0x0023:
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.moviedetailapi.bean.Trailer.<init>(int, com.transsion.moviedetailapi.bean.PreVideoAddress, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
