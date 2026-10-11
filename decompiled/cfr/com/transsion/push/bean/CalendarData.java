/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CalendarData
implements Serializable {
    private String calendarId;
    private String des;
    private Long endTime;
    private String endTimeZone;
    private String location;
    private Integer remindTime;
    private Long startTime;
    private String timeZone;
    private String title;

    public CalendarData() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public CalendarData(Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8, String string7) {
        this.startTime = l8;
        this.endTime = l9;
        this.title = string2;
        this.des = string3;
        this.location = string4;
        this.timeZone = string5;
        this.endTimeZone = string6;
        this.remindTime = n8;
        this.calendarId = string7;
    }

    public /* synthetic */ CalendarData(Long serializable, Long l8, String object, String string2, String string3, String string4, String string5, Integer object2, String object3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n9;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        Long l9;
        Long l10;
        int n10 = n8;
        int n11 = n8 & 1;
        String string11 = null;
        if (n11 != 0) {
            n11 = 0;
            l10 = null;
        } else {
            l10 = serializable;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            l9 = null;
        } else {
            l9 = l8;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = object;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string9 = null;
        } else {
            string9 = string2;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string8 = null;
        } else {
            string8 = string3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string7 = null;
        } else {
            string7 = string4;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            n9 = null;
        } else {
            n9 = object2;
        }
        if ((n10 &= 0x100) == 0) {
            string11 = object3;
        }
        serializable = this;
        l8 = l10;
        object = l9;
        string2 = string10;
        string3 = string9;
        string4 = string8;
        string5 = string7;
        object2 = string6;
        object3 = n9;
        this(l10, l9, string10, string9, string8, string7, string6, n9, string11);
    }

    public static /* synthetic */ CalendarData copy$default(CalendarData calendarData, Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8, String string7, int n9, Object object) {
        CalendarData calendarData2 = calendarData;
        int n10 = n9;
        int n11 = n9 & 1;
        Long l10 = n11 != 0 ? calendarData.startTime : l8;
        int n12 = n10 & 2;
        Long l11 = n12 != 0 ? calendarData2.endTime : l9;
        int n13 = n10 & 4;
        String string8 = n13 != 0 ? calendarData2.title : string2;
        int n14 = n10 & 8;
        String string9 = n14 != 0 ? calendarData2.des : string3;
        int n15 = n10 & 0x10;
        String string10 = n15 != 0 ? calendarData2.location : string4;
        int n16 = n10 & 0x20;
        String string11 = n16 != 0 ? calendarData2.timeZone : string5;
        int n17 = n10 & 0x40;
        String string12 = n17 != 0 ? calendarData2.endTimeZone : string6;
        int n18 = n10 & 0x80;
        Integer n19 = n18 != 0 ? calendarData2.remindTime : n8;
        String string13 = (n10 &= 0x100) != 0 ? calendarData2.calendarId : string7;
        l8 = l10;
        l9 = l11;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        string5 = string11;
        string6 = string12;
        n8 = n19;
        string7 = string13;
        return calendarData.copy(l10, l11, string8, string9, string10, string11, string12, n19, string13);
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

    public final String component9() {
        return this.calendarId;
    }

    public final CalendarData copy(Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8, String string7) {
        CalendarData calendarData = new CalendarData(l8, l9, string2, string3, string4, string5, string6, n8, string7);
        return calendarData;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CalendarData;
        if (!bl2) {
            return false;
        }
        object = (CalendarData)object;
        Object object2 = this.startTime;
        Object object3 = ((CalendarData)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((CalendarData)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((CalendarData)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.des;
        object3 = ((CalendarData)object).des;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.location;
        object3 = ((CalendarData)object).location;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.timeZone;
        object3 = ((CalendarData)object).timeZone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTimeZone;
        object3 = ((CalendarData)object).endTimeZone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remindTime;
        object3 = ((CalendarData)object).remindTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.calendarId;
        object = ((CalendarData)object).calendarId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCalendarId() {
        return this.calendarId;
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
        int n8;
        int n9;
        Long l8 = this.startTime;
        int n10 = 0;
        if (l8 == null) {
            n9 = 0;
            l8 = null;
        } else {
            n9 = ((Object)l8).hashCode();
        }
        n9 *= 31;
        Object object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.des;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.location;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.timeZone;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTimeZone;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.remindTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.calendarId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCalendarId(String string2) {
        this.calendarId = string2;
    }

    public final void setDes(String string2) {
        this.des = string2;
    }

    public final void setEndTime(Long l8) {
        this.endTime = l8;
    }

    public final void setEndTimeZone(String string2) {
        this.endTimeZone = string2;
    }

    public final void setLocation(String string2) {
        this.location = string2;
    }

    public final void setRemindTime(Integer n8) {
        this.remindTime = n8;
    }

    public final void setStartTime(Long l8) {
        this.startTime = l8;
    }

    public final void setTimeZone(String string2) {
        this.timeZone = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        Long l8 = this.startTime;
        Long l9 = this.endTime;
        String string2 = this.title;
        String string3 = this.des;
        String string4 = this.location;
        String string5 = this.timeZone;
        String string6 = this.endTimeZone;
        Integer n8 = this.remindTime;
        String string7 = this.calendarId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CalendarData(startTime=");
        stringBuilder.append(l8);
        stringBuilder.append(", endTime=");
        stringBuilder.append(l9);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", des=");
        stringBuilder.append(string3);
        stringBuilder.append(", location=");
        stringBuilder.append(string4);
        stringBuilder.append(", timeZone=");
        stringBuilder.append(string5);
        stringBuilder.append(", endTimeZone=");
        stringBuilder.append(string6);
        stringBuilder.append(", remindTime=");
        stringBuilder.append(n8);
        stringBuilder.append(", calendarId=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

