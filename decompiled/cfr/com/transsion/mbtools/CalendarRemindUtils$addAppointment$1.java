/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.CalendarContract;
import com.blankj.utilcode.util.Utils;
import com.transsion.mbtools.CalendarBean;
import com.transsion.mbtools.CalendarRemindUtils;
import com.transsion.mbtools.MD5HashProvider;
import java.util.HashSet;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class CalendarRemindUtils$addAppointment$1
extends Lambda
implements Function0 {
    final /* synthetic */ CalendarBean $bean;
    final /* synthetic */ Function0 $success;

    CalendarRemindUtils$addAppointment$1(CalendarBean calendarBean, Function0 function0) {
        this.$bean = calendarBean;
        this.$success = function0;
        super(0);
    }

    public final void invoke() {
        CalendarRemindUtils calendarRemindUtils = CalendarRemindUtils.a;
        Object object = CalendarRemindUtils.a(calendarRemindUtils);
        Object object2 = new ContentValues();
        Object object3 = this.$bean;
        Object object4 = TimeZone.getDefault().getID();
        Object object5 = ((CalendarBean)object3).getStartTime();
        ((ContentValues)object2).put("dtstart", (Long)object5);
        Object object6 = ((CalendarBean)object3).getEndTime();
        ((ContentValues)object2).put("dtend", (Long)object6);
        object6 = ((CalendarBean)object3).getTitle();
        ((ContentValues)object2).put("title", (String)object6);
        object6 = ((CalendarBean)object3).getDes();
        ((ContentValues)object2).put("description", (String)object6);
        object6 = ((CalendarBean)object3).getLocation();
        ((ContentValues)object2).put("eventLocation", (String)object6);
        object5 = "calendar_id";
        ((ContentValues)object2).put((String)object5, (Long)object);
        object = ((CalendarBean)object3).getTimeZone();
        if (object == null) {
            object = object4;
        }
        object5 = "eventTimezone";
        ((ContentValues)object2).put((String)object5, (String)object);
        object = ((CalendarBean)object3).getEndTimeZone();
        if (object != null) {
            object4 = object;
        }
        object = "eventEndTimezone";
        ((ContentValues)object2).put((String)object, (String)object4);
        int n8 = 1;
        object3 = n8;
        ((ContentValues)object2).put("hasAlarm", (Integer)object3);
        object3 = Utils.a();
        object4 = ((Context)object3).getContentResolver();
        object5 = CalendarContract.Events.CONTENT_URI;
        object2 = ((ContentResolver)object4).insert((Uri)object5, (ContentValues)object2);
        if (object2 != null && (object2 = ((Uri)object2).getLastPathSegment()) != null) {
            int n9;
            object4 = this.$bean;
            object5 = new ContentValues();
            if ((object4 = ((CalendarBean)object4).getRemindTime()) != null) {
                n9 = (Integer)object4;
            } else {
                n9 = 0;
                object4 = null;
            }
            object4 = n9;
            object6 = "minutes";
            ((ContentValues)object5).put((String)object6, (Integer)object4);
            object4 = "event_id";
            ((ContentValues)object5).put((String)object4, (String)object2);
            object = n8;
            ((ContentValues)object5).put("method", (Integer)object);
            object = ((Context)object3).getContentResolver();
            object2 = CalendarContract.Reminders.CONTENT_URI;
            ((ContentResolver)object).insert((Uri)object2, (ContentValues)object5);
        }
        object = MD5HashProvider.a;
        object2 = this.$bean.toString();
        object = ((MD5HashProvider)object).a((String)object2);
        this.$success.invoke();
        object2 = CalendarRemindUtils.b();
        if (object2 != null) {
            ((HashSet)object2).add(object);
        }
        CalendarRemindUtils.c(calendarRemindUtils);
    }
}

