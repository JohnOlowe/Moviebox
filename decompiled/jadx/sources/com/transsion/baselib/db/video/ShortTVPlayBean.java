package com.transsion.baselib.db.video;

import androidx.annotation.Keep;
import androidx.collection.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J£\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010'¨\u0006<"}, d2 = {"Lcom/transsion/baselib/db/video/ShortTVPlayBean;", "", "subjectId", "", "id", "ep", "", "se", "totalEp", "progress", "", "title", "description", "coverUrl", "thumbnail", "videoId", "videoUrl", "timeStamp", "subtitleSelectId", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getSubjectId", "()Ljava/lang/String;", "getId", "getEp", "()I", "getSe", "getTotalEp", "getProgress", "()J", "getTitle", "getDescription", "getCoverUrl", "getThumbnail", "getVideoId", "getVideoUrl", "getTimeStamp", "getSubtitleSelectId", "setSubtitleSelectId", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTVPlayBean {
    private final String coverUrl;
    private final String description;

    /* renamed from: ep  reason: collision with root package name */
    private final int f52363ep;

    /* renamed from: id  reason: collision with root package name */
    private final String f52364id;
    private final long progress;

    /* renamed from: se  reason: collision with root package name */
    private final int f52365se;
    private final String subjectId;
    private String subtitleSelectId;
    private final String thumbnail;
    private final long timeStamp;
    private final String title;
    private final int totalEp;
    private final String videoId;
    private final String videoUrl;

    public ShortTVPlayBean(String str, String str2, int i11, int i12, int i13, long j11, String str3, String str4, String str5, String str6, String str7, String str8, long j12, String str9) {
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "id");
        this.subjectId = str;
        this.f52364id = str2;
        this.f52363ep = i11;
        this.f52365se = i12;
        this.totalEp = i13;
        this.progress = j11;
        this.title = str3;
        this.description = str4;
        this.coverUrl = str5;
        this.thumbnail = str6;
        this.videoId = str7;
        this.videoUrl = str8;
        this.timeStamp = j12;
        this.subtitleSelectId = str9;
    }

    public static /* synthetic */ ShortTVPlayBean copy$default(ShortTVPlayBean shortTVPlayBean, String str, String str2, int i11, int i12, int i13, long j11, String str3, String str4, String str5, String str6, String str7, String str8, long j12, String str9, int i14, Object obj) {
        String str10;
        String str11;
        int i15;
        int i16;
        int i17;
        long j13;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        long j14;
        String str18;
        ShortTVPlayBean shortTVPlayBean2 = shortTVPlayBean;
        int i18 = i14;
        if ((i18 & 1) != 0) {
            str10 = shortTVPlayBean2.subjectId;
        } else {
            str10 = str;
        }
        if ((i18 & 2) != 0) {
            str11 = shortTVPlayBean2.f52364id;
        } else {
            str11 = str2;
        }
        if ((i18 & 4) != 0) {
            i15 = shortTVPlayBean2.f52363ep;
        } else {
            i15 = i11;
        }
        if ((i18 & 8) != 0) {
            i16 = shortTVPlayBean2.f52365se;
        } else {
            i16 = i12;
        }
        if ((i18 & 16) != 0) {
            i17 = shortTVPlayBean2.totalEp;
        } else {
            i17 = i13;
        }
        if ((i18 & 32) != 0) {
            j13 = shortTVPlayBean2.progress;
        } else {
            j13 = j11;
        }
        if ((i18 & 64) != 0) {
            str12 = shortTVPlayBean2.title;
        } else {
            str12 = str3;
        }
        if ((i18 & 128) != 0) {
            str13 = shortTVPlayBean2.description;
        } else {
            str13 = str4;
        }
        if ((i18 & 256) != 0) {
            str14 = shortTVPlayBean2.coverUrl;
        } else {
            str14 = str5;
        }
        if ((i18 & 512) != 0) {
            str15 = shortTVPlayBean2.thumbnail;
        } else {
            str15 = str6;
        }
        if ((i18 & 1024) != 0) {
            str16 = shortTVPlayBean2.videoId;
        } else {
            str16 = str7;
        }
        if ((i18 & 2048) != 0) {
            str17 = shortTVPlayBean2.videoUrl;
        } else {
            str17 = str8;
        }
        String str19 = str17;
        if ((i18 & 4096) != 0) {
            j14 = shortTVPlayBean2.timeStamp;
        } else {
            j14 = j12;
        }
        if ((i18 & 8192) != 0) {
            str18 = shortTVPlayBean2.subtitleSelectId;
        } else {
            str18 = str9;
        }
        return shortTVPlayBean.copy(str10, str11, i15, i16, i17, j13, str12, str13, str14, str15, str16, str19, j14, str18);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final String component10() {
        return this.thumbnail;
    }

    public final String component11() {
        return this.videoId;
    }

    public final String component12() {
        return this.videoUrl;
    }

    public final long component13() {
        return this.timeStamp;
    }

    public final String component14() {
        return this.subtitleSelectId;
    }

    public final String component2() {
        return this.f52364id;
    }

    public final int component3() {
        return this.f52363ep;
    }

    public final int component4() {
        return this.f52365se;
    }

    public final int component5() {
        return this.totalEp;
    }

    public final long component6() {
        return this.progress;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.description;
    }

    public final String component9() {
        return this.coverUrl;
    }

    public final ShortTVPlayBean copy(String str, String str2, int i11, int i12, int i13, long j11, String str3, String str4, String str5, String str6, String str7, String str8, long j12, String str9) {
        String str10 = str;
        Intrinsics.h(str10, "subjectId");
        Intrinsics.h(str2, "id");
        return new ShortTVPlayBean(str10, str2, i11, i12, i13, j11, str3, str4, str5, str6, str7, str8, j12, str9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTVPlayBean)) {
            return false;
        }
        ShortTVPlayBean shortTVPlayBean = (ShortTVPlayBean) obj;
        if (Intrinsics.c(this.subjectId, shortTVPlayBean.subjectId) && Intrinsics.c(this.f52364id, shortTVPlayBean.f52364id) && this.f52363ep == shortTVPlayBean.f52363ep && this.f52365se == shortTVPlayBean.f52365se && this.totalEp == shortTVPlayBean.totalEp && this.progress == shortTVPlayBean.progress && Intrinsics.c(this.title, shortTVPlayBean.title) && Intrinsics.c(this.description, shortTVPlayBean.description) && Intrinsics.c(this.coverUrl, shortTVPlayBean.coverUrl) && Intrinsics.c(this.thumbnail, shortTVPlayBean.thumbnail) && Intrinsics.c(this.videoId, shortTVPlayBean.videoId) && Intrinsics.c(this.videoUrl, shortTVPlayBean.videoUrl) && this.timeStamp == shortTVPlayBean.timeStamp && Intrinsics.c(this.subtitleSelectId, shortTVPlayBean.subtitleSelectId)) {
            return true;
        }
        return false;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getEp() {
        return this.f52363ep;
    }

    public final String getId() {
        return this.f52364id;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final int getSe() {
        return this.f52365se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getSubtitleSelectId() {
        return this.subtitleSelectId;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTotalEp() {
        return this.totalEp;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int hashCode = ((((((((((this.subjectId.hashCode() * 31) + this.f52364id.hashCode()) * 31) + this.f52363ep) * 31) + this.f52365se) * 31) + this.totalEp) * 31) + s.a(this.progress)) * 31;
        String str = this.title;
        int i17 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i18 = (hashCode + i11) * 31;
        String str2 = this.description;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        String str3 = this.coverUrl;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str4 = this.thumbnail;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i21 = (i20 + i14) * 31;
        String str5 = this.videoId;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i22 = (i21 + i15) * 31;
        String str6 = this.videoUrl;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int a11 = (((i22 + i16) * 31) + s.a(this.timeStamp)) * 31;
        String str7 = this.subtitleSelectId;
        if (str7 != null) {
            i17 = str7.hashCode();
        }
        return a11 + i17;
    }

    public final void setSubtitleSelectId(String str) {
        this.subtitleSelectId = str;
    }

    public String toString() {
        String str = this.subjectId;
        String str2 = this.f52364id;
        int i11 = this.f52363ep;
        int i12 = this.f52365se;
        int i13 = this.totalEp;
        long j11 = this.progress;
        String str3 = this.title;
        String str4 = this.description;
        String str5 = this.coverUrl;
        String str6 = this.thumbnail;
        String str7 = this.videoId;
        String str8 = this.videoUrl;
        long j12 = this.timeStamp;
        String str9 = this.subtitleSelectId;
        return "ShortTVPlayBean(subjectId=" + str + ", id=" + str2 + ", ep=" + i11 + ", se=" + i12 + ", totalEp=" + i13 + ", progress=" + j11 + ", title=" + str3 + ", description=" + str4 + ", coverUrl=" + str5 + ", thumbnail=" + str6 + ", videoId=" + str7 + ", videoUrl=" + str8 + ", timeStamp=" + j12 + ", subtitleSelectId=" + str9 + ")";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ShortTVPlayBean(java.lang.String r21, java.lang.String r22, int r23, int r24, int r25, long r26, java.lang.String r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, java.lang.String r33, long r34, java.lang.String r36, int r37, kotlin.jvm.internal.DefaultConstructorMarker r38) {
        /*
            r20 = this;
            r0 = r37
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r6 = r2
            goto L_0x000b
        L_0x0009:
            r6 = r23
        L_0x000b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0011
            r7 = r2
            goto L_0x0013
        L_0x0011:
            r7 = r24
        L_0x0013:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0019
            r8 = r2
            goto L_0x001b
        L_0x0019:
            r8 = r25
        L_0x001b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L_0x0023
            r9 = r2
            goto L_0x0025
        L_0x0023:
            r9 = r26
        L_0x0025:
            r1 = r0 & 64
            r4 = 0
            if (r1 == 0) goto L_0x002c
            r11 = r4
            goto L_0x002e
        L_0x002c:
            r11 = r28
        L_0x002e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x0034
            r12 = r4
            goto L_0x0036
        L_0x0034:
            r12 = r29
        L_0x0036:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x003c
            r13 = r4
            goto L_0x003e
        L_0x003c:
            r13 = r30
        L_0x003e:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x0044
            r14 = r4
            goto L_0x0046
        L_0x0044:
            r14 = r31
        L_0x0046:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x004c
            r15 = r4
            goto L_0x004e
        L_0x004c:
            r15 = r32
        L_0x004e:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0055
            r16 = r4
            goto L_0x0057
        L_0x0055:
            r16 = r33
        L_0x0057:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x005e
            r17 = r2
            goto L_0x0060
        L_0x005e:
            r17 = r34
        L_0x0060:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L_0x0069
            java.lang.String r0 = ""
            r19 = r0
            goto L_0x006b
        L_0x0069:
            r19 = r36
        L_0x006b:
            r3 = r20
            r4 = r21
            r5 = r22
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.db.video.ShortTVPlayBean.<init>(java.lang.String, java.lang.String, int, int, int, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
