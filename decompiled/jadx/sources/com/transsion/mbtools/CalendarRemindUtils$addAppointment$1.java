package com.transsion.mbtools;

import android.app.Application;
import android.content.ContentValues;
import android.net.Uri;
import android.provider.CalendarContract;
import com.blankj.utilcode.util.Utils;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashSet;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* compiled from: source */
final class CalendarRemindUtils$addAppointment$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ CalendarBean $bean;
    final /* synthetic */ Function0<Unit> $success;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CalendarRemindUtils$addAppointment$1(CalendarBean calendarBean, Function0<Unit> function0) {
        super(0);
        this.$bean = calendarBean;
        this.$success = function0;
    }

    public final void invoke() {
        String lastPathSegment;
        CalendarRemindUtils calendarRemindUtils = CalendarRemindUtils.f55173a;
        Long a11 = calendarRemindUtils.f();
        ContentValues contentValues = new ContentValues();
        CalendarBean calendarBean = this.$bean;
        String id2 = TimeZone.getDefault().getID();
        contentValues.put("dtstart", calendarBean.getStartTime());
        contentValues.put("dtend", calendarBean.getEndTime());
        contentValues.put(CampaignEx.JSON_KEY_TITLE, calendarBean.getTitle());
        contentValues.put(TrackingKey.DESCRIPTION, calendarBean.getDes());
        contentValues.put("eventLocation", calendarBean.getLocation());
        contentValues.put("calendar_id", a11);
        String timeZone = calendarBean.getTimeZone();
        if (timeZone == null) {
            timeZone = id2;
        }
        contentValues.put("eventTimezone", timeZone);
        String endTimeZone = calendarBean.getEndTimeZone();
        if (endTimeZone != null) {
            id2 = endTimeZone;
        }
        contentValues.put("eventEndTimezone", id2);
        contentValues.put("hasAlarm", 1);
        Application a12 = Utils.a();
        Uri insert = a12.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
        if (!(insert == null || (lastPathSegment = insert.getLastPathSegment()) == null)) {
            CalendarBean calendarBean2 = this.$bean;
            ContentValues contentValues2 = new ContentValues();
            Integer remindTime = calendarBean2.getRemindTime();
            contentValues2.put("minutes", Integer.valueOf(remindTime != null ? remindTime.intValue() : 0));
            contentValues2.put("event_id", lastPathSegment);
            contentValues2.put("method", 1);
            a12.getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, contentValues2);
        }
        String a13 = MD5HashProvider.f55181a.a(this.$bean.toString());
        this.$success.invoke();
        HashSet b11 = CalendarRemindUtils.f55174b;
        if (b11 != null) {
            b11.add(a13);
        }
        calendarRemindUtils.k();
    }
}
