package com.transsion.edcation.bean;

import androidx.collection.s;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0016J\t\u0010/\u001a\u00020\u000fHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u00020\u0005HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\"\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0014¨\u00069"}, d2 = {"Lcom/transsion/edcation/bean/CourseBean;", "Ljava/io/Serializable;", "subjectId", "", "subjectType", "", "seenStatus", "title", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "category", "contentRating", "genre", "durationSeconds", "viewers", "", "countryName", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/String;)V", "getSubjectId", "()Ljava/lang/String;", "getSubjectType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSeenStatus", "()I", "setSeenStatus", "(I)V", "getTitle", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "getCategory", "getContentRating", "getGenre", "getDurationSeconds", "getViewers", "()J", "getCountryName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;JLjava/lang/String;)Lcom/transsion/edcation/bean/CourseBean;", "equals", "", "other", "", "hashCode", "toString", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CourseBean implements Serializable {
    private final String category;
    private final String contentRating;
    private final String countryName;
    private final Cover cover;
    private final Integer durationSeconds;
    private final String genre;
    private int seenStatus;
    private final String subjectId;
    private final Integer subjectType;
    private final String title;
    private final long viewers;

    public CourseBean(String str, Integer num, int i11, String str2, Cover cover2, String str3, String str4, String str5, Integer num2, long j11, String str6) {
        this.subjectId = str;
        this.subjectType = num;
        this.seenStatus = i11;
        this.title = str2;
        this.cover = cover2;
        this.category = str3;
        this.contentRating = str4;
        this.genre = str5;
        this.durationSeconds = num2;
        this.viewers = j11;
        this.countryName = str6;
    }

    public static /* synthetic */ CourseBean copy$default(CourseBean courseBean, String str, Integer num, int i11, String str2, Cover cover2, String str3, String str4, String str5, Integer num2, long j11, String str6, int i12, Object obj) {
        String str7;
        Integer num3;
        int i13;
        String str8;
        Cover cover3;
        String str9;
        String str10;
        String str11;
        Integer num4;
        long j12;
        String str12;
        CourseBean courseBean2 = courseBean;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str7 = courseBean2.subjectId;
        } else {
            str7 = str;
        }
        if ((i14 & 2) != 0) {
            num3 = courseBean2.subjectType;
        } else {
            num3 = num;
        }
        if ((i14 & 4) != 0) {
            i13 = courseBean2.seenStatus;
        } else {
            i13 = i11;
        }
        if ((i14 & 8) != 0) {
            str8 = courseBean2.title;
        } else {
            str8 = str2;
        }
        if ((i14 & 16) != 0) {
            cover3 = courseBean2.cover;
        } else {
            cover3 = cover2;
        }
        if ((i14 & 32) != 0) {
            str9 = courseBean2.category;
        } else {
            str9 = str3;
        }
        if ((i14 & 64) != 0) {
            str10 = courseBean2.contentRating;
        } else {
            str10 = str4;
        }
        if ((i14 & 128) != 0) {
            str11 = courseBean2.genre;
        } else {
            str11 = str5;
        }
        if ((i14 & 256) != 0) {
            num4 = courseBean2.durationSeconds;
        } else {
            num4 = num2;
        }
        if ((i14 & 512) != 0) {
            j12 = courseBean2.viewers;
        } else {
            j12 = j11;
        }
        if ((i14 & 1024) != 0) {
            str12 = courseBean2.countryName;
        } else {
            str12 = str6;
        }
        return courseBean.copy(str7, num3, i13, str8, cover3, str9, str10, str11, num4, j12, str12);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final long component10() {
        return this.viewers;
    }

    public final String component11() {
        return this.countryName;
    }

    public final Integer component2() {
        return this.subjectType;
    }

    public final int component3() {
        return this.seenStatus;
    }

    public final String component4() {
        return this.title;
    }

    public final Cover component5() {
        return this.cover;
    }

    public final String component6() {
        return this.category;
    }

    public final String component7() {
        return this.contentRating;
    }

    public final String component8() {
        return this.genre;
    }

    public final Integer component9() {
        return this.durationSeconds;
    }

    public final CourseBean copy(String str, Integer num, int i11, String str2, Cover cover2, String str3, String str4, String str5, Integer num2, long j11, String str6) {
        return new CourseBean(str, num, i11, str2, cover2, str3, str4, str5, num2, j11, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CourseBean)) {
            return false;
        }
        CourseBean courseBean = (CourseBean) obj;
        if (Intrinsics.c(this.subjectId, courseBean.subjectId) && Intrinsics.c(this.subjectType, courseBean.subjectType) && this.seenStatus == courseBean.seenStatus && Intrinsics.c(this.title, courseBean.title) && Intrinsics.c(this.cover, courseBean.cover) && Intrinsics.c(this.category, courseBean.category) && Intrinsics.c(this.contentRating, courseBean.contentRating) && Intrinsics.c(this.genre, courseBean.genre) && Intrinsics.c(this.durationSeconds, courseBean.durationSeconds) && this.viewers == courseBean.viewers && Intrinsics.c(this.countryName, courseBean.countryName)) {
            return true;
        }
        return false;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getContentRating() {
        return this.contentRating;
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

    public final int getSeenStatus() {
        return this.seenStatus;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Integer getSubjectType() {
        return this.subjectType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getViewers() {
        return this.viewers;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        String str = this.subjectId;
        int i19 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i20 = i11 * 31;
        Integer num = this.subjectType;
        if (num == null) {
            i12 = 0;
        } else {
            i12 = num.hashCode();
        }
        int i21 = (((i20 + i12) * 31) + this.seenStatus) * 31;
        String str2 = this.title;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i14 = 0;
        } else {
            i14 = cover2.hashCode();
        }
        int i23 = (i22 + i14) * 31;
        String str3 = this.category;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i24 = (i23 + i15) * 31;
        String str4 = this.contentRating;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i25 = (i24 + i16) * 31;
        String str5 = this.genre;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i26 = (i25 + i17) * 31;
        Integer num2 = this.durationSeconds;
        if (num2 == null) {
            i18 = 0;
        } else {
            i18 = num2.hashCode();
        }
        int a11 = (((i26 + i18) * 31) + s.a(this.viewers)) * 31;
        String str6 = this.countryName;
        if (str6 != null) {
            i19 = str6.hashCode();
        }
        return a11 + i19;
    }

    public final void setSeenStatus(int i11) {
        this.seenStatus = i11;
    }

    public String toString() {
        String str = this.subjectId;
        Integer num = this.subjectType;
        int i11 = this.seenStatus;
        String str2 = this.title;
        Cover cover2 = this.cover;
        String str3 = this.category;
        String str4 = this.contentRating;
        String str5 = this.genre;
        Integer num2 = this.durationSeconds;
        long j11 = this.viewers;
        String str6 = this.countryName;
        return "CourseBean(subjectId=" + str + ", subjectType=" + num + ", seenStatus=" + i11 + ", title=" + str2 + ", cover=" + cover2 + ", category=" + str3 + ", contentRating=" + str4 + ", genre=" + str5 + ", durationSeconds=" + num2 + ", viewers=" + j11 + ", countryName=" + str6 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CourseBean(java.lang.String r13, java.lang.Integer r14, int r15, java.lang.String r16, com.transsion.moviedetailapi.bean.Cover r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.Integer r21, long r22, java.lang.String r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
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
            r4 = 0
            if (r3 == 0) goto L_0x0011
            r3 = r4
            goto L_0x0012
        L_0x0011:
            r3 = r15
        L_0x0012:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0018
            r5 = r2
            goto L_0x001a
        L_0x0018:
            r5 = r16
        L_0x001a:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0020
            r6 = r2
            goto L_0x0022
        L_0x0020:
            r6 = r17
        L_0x0022:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0028
            r7 = r2
            goto L_0x002a
        L_0x0028:
            r7 = r18
        L_0x002a:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0030
            r8 = r2
            goto L_0x0032
        L_0x0030:
            r8 = r19
        L_0x0032:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x0038
            r9 = r2
            goto L_0x003a
        L_0x0038:
            r9 = r20
        L_0x003a:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0043
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0045
        L_0x0043:
            r4 = r21
        L_0x0045:
            r10 = r0 & 512(0x200, float:7.17E-43)
            if (r10 == 0) goto L_0x004c
            r10 = 0
            goto L_0x004e
        L_0x004c:
            r10 = r22
        L_0x004e:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x0053
            goto L_0x0055
        L_0x0053:
            r2 = r24
        L_0x0055:
            r14 = r12
            r15 = r13
            r16 = r1
            r17 = r3
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r4
            r24 = r10
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.bean.CourseBean.<init>(java.lang.String, java.lang.Integer, int, java.lang.String, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, long, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
