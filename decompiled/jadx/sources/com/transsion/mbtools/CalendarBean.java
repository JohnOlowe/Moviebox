package com.transsion.mbtools;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJn\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010/J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103HÖ\u0003J\t\u00104\u001a\u00020\fHÖ\u0001J\t\u00105\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u0011R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010\u0011¨\u00066"}, d2 = {"Lcom/transsion/mbtools/CalendarBean;", "Ljava/io/Serializable;", "startTime", "", "endTime", "title", "", "des", "location", "timeZone", "endTimeZone", "remindTime", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getDes", "()Ljava/lang/String;", "setDes", "(Ljava/lang/String;)V", "getEndTime", "()Ljava/lang/Long;", "setEndTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getEndTimeZone", "setEndTimeZone", "getLocation", "setLocation", "getRemindTime", "()Ljava/lang/Integer;", "setRemindTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartTime", "setStartTime", "getTimeZone", "setTimeZone", "getTitle", "setTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/transsion/mbtools/CalendarBean;", "equals", "", "other", "", "hashCode", "toString", "MBTools_psRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
public final class CalendarBean implements Serializable {
    private String des;
    private Long endTime;
    private String endTimeZone;
    private String location;
    private Integer remindTime;
    private Long startTime;
    private String timeZone;
    private String title;

    public CalendarBean() {
        this((Long) null, (Long) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ CalendarBean copy$default(CalendarBean calendarBean, Long l11, Long l12, String str, String str2, String str3, String str4, String str5, Integer num, int i11, Object obj) {
        Long l13;
        Long l14;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Integer num2;
        CalendarBean calendarBean2 = calendarBean;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            l13 = calendarBean2.startTime;
        } else {
            l13 = l11;
        }
        if ((i12 & 2) != 0) {
            l14 = calendarBean2.endTime;
        } else {
            l14 = l12;
        }
        if ((i12 & 4) != 0) {
            str6 = calendarBean2.title;
        } else {
            str6 = str;
        }
        if ((i12 & 8) != 0) {
            str7 = calendarBean2.des;
        } else {
            str7 = str2;
        }
        if ((i12 & 16) != 0) {
            str8 = calendarBean2.location;
        } else {
            str8 = str3;
        }
        if ((i12 & 32) != 0) {
            str9 = calendarBean2.timeZone;
        } else {
            str9 = str4;
        }
        if ((i12 & 64) != 0) {
            str10 = calendarBean2.endTimeZone;
        } else {
            str10 = str5;
        }
        if ((i12 & 128) != 0) {
            num2 = calendarBean2.remindTime;
        } else {
            num2 = num;
        }
        return calendarBean.copy(l13, l14, str6, str7, str8, str9, str10, num2);
    }

    public final Long component1() {
        return this.startTime;
    }

    public final Long component2() {
        return this.endTime;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.des;
    }

    public final String component5() {
        return this.location;
    }

    public final String component6() {
        return this.timeZone;
    }

    public final String component7() {
        return this.endTimeZone;
    }

    public final Integer component8() {
        return this.remindTime;
    }

    public final CalendarBean copy(Long l11, Long l12, String str, String str2, String str3, String str4, String str5, Integer num) {
        return new CalendarBean(l11, l12, str, str2, str3, str4, str5, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarBean)) {
            return false;
        }
        CalendarBean calendarBean = (CalendarBean) obj;
        if (Intrinsics.c(this.startTime, calendarBean.startTime) && Intrinsics.c(this.endTime, calendarBean.endTime) && Intrinsics.c(this.title, calendarBean.title) && Intrinsics.c(this.des, calendarBean.des) && Intrinsics.c(this.location, calendarBean.location) && Intrinsics.c(this.timeZone, calendarBean.timeZone) && Intrinsics.c(this.endTimeZone, calendarBean.endTimeZone) && Intrinsics.c(this.remindTime, calendarBean.remindTime)) {
            return true;
        }
        return false;
    }

    public final String getDes() {
        return this.des;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final String getEndTimeZone() {
        return this.endTimeZone;
    }

    public final String getLocation() {
        return this.location;
    }

    public final Integer getRemindTime() {
        return this.remindTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTimeZone() {
        return this.timeZone;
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
        Long l11 = this.startTime;
        int i18 = 0;
        if (l11 == null) {
            i11 = 0;
        } else {
            i11 = l11.hashCode();
        }
        int i19 = i11 * 31;
        Long l12 = this.endTime;
        if (l12 == null) {
            i12 = 0;
        } else {
            i12 = l12.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str = this.title;
        if (str == null) {
            i13 = 0;
        } else {
            i13 = str.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str2 = this.des;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = str2.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str3 = this.location;
        if (str3 == null) {
            i15 = 0;
        } else {
            i15 = str3.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str4 = this.timeZone;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str5 = this.endTimeZone;
        if (str5 == null) {
            i17 = 0;
        } else {
            i17 = str5.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        Integer num = this.remindTime;
        if (num != null) {
            i18 = num.hashCode();
        }
        return i25 + i18;
    }

    public final void setDes(String str) {
        this.des = str;
    }

    public final void setEndTime(Long l11) {
        this.endTime = l11;
    }

    public final void setEndTimeZone(String str) {
        this.endTimeZone = str;
    }

    public final void setLocation(String str) {
        this.location = str;
    }

    public final void setRemindTime(Integer num) {
        this.remindTime = num;
    }

    public final void setStartTime(Long l11) {
        this.startTime = l11;
    }

    public final void setTimeZone(String str) {
        this.timeZone = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        Long l11 = this.startTime;
        Long l12 = this.endTime;
        String str = this.title;
        String str2 = this.des;
        String str3 = this.location;
        String str4 = this.timeZone;
        String str5 = this.endTimeZone;
        Integer num = this.remindTime;
        return "CalendarBean(startTime=" + l11 + ", endTime=" + l12 + ", title=" + str + ", des=" + str2 + ", location=" + str3 + ", timeZone=" + str4 + ", endTimeZone=" + str5 + ", remindTime=" + num + ")";
    }

    public CalendarBean(Long l11, Long l12, String str, String str2, String str3, String str4, String str5, Integer num) {
        this.startTime = l11;
        this.endTime = l12;
        this.title = str;
        this.des = str2;
        this.location = str3;
        this.timeZone = str4;
        this.endTimeZone = str5;
        this.remindTime = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CalendarBean(java.lang.Long r10, java.lang.Long r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.Integer r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.mbtools.CalendarBean.<init>(java.lang.Long, java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
