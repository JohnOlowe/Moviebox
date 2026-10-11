/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CalendarBean
implements Serializable {
    private String des;
    private Long endTime;
    private String endTimeZone;
    private String location;
    private Integer remindTime;
    private Long startTime;
    private String timeZone;
    private String title;

    public CalendarBean() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public CalendarBean(Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8) {
        this.startTime = l8;
        this.endTime = l9;
        this.title = string2;
        this.des = string3;
        this.location = string4;
        this.timeZone = string5;
        this.endTimeZone = string6;
        this.remindTime = n8;
    }

    public /* synthetic */ CalendarBean(Long serializable, Long l8, String object, String string2, String string3, String string4, String string5, Integer object2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        Long l9;
        Long l10;
        int n9 = n8;
        int n10 = n8 & 1;
        Integer n11 = null;
        if (n10 != 0) {
            n10 = 0;
            l10 = null;
        } else {
            l10 = serializable;
        }
        int n12 = n9 & 2;
        if (n12 != 0) {
            n12 = 0;
            l9 = null;
        } else {
            l9 = l8;
        }
        int n13 = n9 & 4;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = object;
        }
        int n14 = n9 & 8;
        if (n14 != 0) {
            n14 = 0;
            string9 = null;
        } else {
            string9 = string2;
        }
        int n15 = n9 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string8 = null;
        } else {
            string8 = string3;
        }
        int n16 = n9 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string7 = null;
        } else {
            string7 = string4;
        }
        int n17 = n9 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        if ((n9 &= 0x80) == 0) {
            n11 = object2;
        }
        serializable = this;
        l8 = l10;
        object = l9;
        string2 = string10;
        string3 = string9;
        string4 = string8;
        string5 = string7;
        object2 = string6;
        this(l10, l9, string10, string9, string8, string7, string6, n11);
    }

    public static /* synthetic */ CalendarBean copy$default(CalendarBean calendarBean, Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8, int n9, Object object) {
        CalendarBean calendarBean2 = calendarBean;
        int n10 = n9;
        int n11 = n9 & 1;
        Long l10 = n11 != 0 ? calendarBean.startTime : l8;
        int n12 = n10 & 2;
        Long l11 = n12 != 0 ? calendarBean2.endTime : l9;
        int n13 = n10 & 4;
        String string7 = n13 != 0 ? calendarBean2.title : string2;
        int n14 = n10 & 8;
        String string8 = n14 != 0 ? calendarBean2.des : string3;
        int n15 = n10 & 0x10;
        String string9 = n15 != 0 ? calendarBean2.location : string4;
        int n16 = n10 & 0x20;
        String string10 = n16 != 0 ? calendarBean2.timeZone : string5;
        int n17 = n10 & 0x40;
        String string11 = n17 != 0 ? calendarBean2.endTimeZone : string6;
        Integer n18 = (n10 &= 0x80) != 0 ? calendarBean2.remindTime : n8;
        l8 = l10;
        l9 = l11;
        string2 = string7;
        string3 = string8;
        string4 = string9;
        string5 = string10;
        string6 = string11;
        n8 = n18;
        return calendarBean.copy(l10, l11, string7, string8, string9, string10, string11, n18);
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

    public final CalendarBean copy(Long l8, Long l9, String string2, String string3, String string4, String string5, String string6, Integer n8) {
        CalendarBean calendarBean = new CalendarBean(l8, l9, string2, string3, string4, string5, string6, n8);
        return calendarBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CalendarBean;
        if (!bl2) {
            return false;
        }
        object = (CalendarBean)object;
        Object object2 = this.startTime;
        Object object3 = ((CalendarBean)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((CalendarBean)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((CalendarBean)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.des;
        object3 = ((CalendarBean)object).des;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.location;
        object3 = ((CalendarBean)object).location;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.timeZone;
        object3 = ((CalendarBean)object).timeZone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTimeZone;
        object3 = ((CalendarBean)object).endTimeZone;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.remindTime;
        object = ((CalendarBean)object).remindTime;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CalendarBean(startTime=");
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
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

