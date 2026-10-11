package com.transsion.push.helper;

import android.app.Application;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import android.util.Log;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.u;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.gms.common.util.GmsVersion;
import com.google.gson.Gson;
import com.hisavana.common.tracking.TrackingKey;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tencent.mmkv.MMKV;
import com.transsion.mbtools.MD5HashProvider;
import com.transsion.push.bean.CalendarData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class CalendarRemindHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final CalendarRemindHelper f59724a = new CalendarRemindHelper();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static HashMap f59725b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f59726c = LazyKt.b(new a());

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f59727d = LazyKt.b(new b());

    /* compiled from: source */
    public static final class a implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f59728a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f59729b;

        a(Function0 function0, Function0 function02) {
            this.f59728a = function0;
            this.f59729b = function02;
        }

        public void onDenied() {
            this.f59729b.invoke();
        }

        public void onGranted() {
            this.f59728a.invoke();
        }
    }

    private CalendarRemindHelper() {
    }

    /* access modifiers changed from: private */
    public static final Unit i(CalendarData calendarData, Function1 function1, Function0 function0) {
        String lastPathSegment;
        int i11;
        CalendarRemindHelper calendarRemindHelper = f59724a;
        if (calendarRemindHelper.r(calendarData)) {
            function1.invoke("Appointment has added");
            return Unit.f74408a;
        }
        Long o11 = calendarRemindHelper.o();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("calendarId ");
        sb2.append(o11);
        ContentValues contentValues = new ContentValues();
        String id2 = TimeZone.getDefault().getID();
        contentValues.put("dtstart", calendarData.getStartTime());
        Long startTime = calendarData.getStartTime();
        Intrinsics.e(startTime);
        contentValues.put("dtend", Long.valueOf(startTime.longValue() + ((long) GmsVersion.VERSION_PARMESAN)));
        contentValues.put(CampaignEx.JSON_KEY_TITLE, calendarData.getTitle());
        contentValues.put(TrackingKey.DESCRIPTION, calendarData.getDes());
        contentValues.put("eventLocation", calendarData.getLocation());
        contentValues.put("calendar_id", o11);
        String timeZone = calendarData.getTimeZone();
        if (timeZone == null) {
            timeZone = id2;
        }
        contentValues.put("eventTimezone", timeZone);
        String endTimeZone = calendarData.getEndTimeZone();
        if (endTimeZone != null) {
            id2 = endTimeZone;
        }
        contentValues.put("eventEndTimezone", id2);
        contentValues.put("hasAlarm", 1);
        Application a11 = Utils.a();
        Uri insert = a11.getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
        if (!(insert == null || (lastPathSegment = insert.getLastPathSegment()) == null)) {
            ContentValues contentValues2 = new ContentValues();
            Integer remindTime = calendarData.getRemindTime();
            if (remindTime != null) {
                i11 = remindTime.intValue();
            } else {
                i11 = 0;
            }
            contentValues2.put("minutes", Integer.valueOf(i11));
            contentValues2.put("event_id", lastPathSegment);
            contentValues2.put("method", 1);
            a11.getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, contentValues2);
        }
        String a12 = MD5HashProvider.f55181a.a(String.valueOf(calendarData.getCalendarId()));
        StringBuilder sb3 = new StringBuilder();
        sb3.append("md5 :");
        sb3.append(a12);
        function0.invoke();
        HashMap hashMap = f59725b;
        if (hashMap != null) {
            String str = (String) hashMap.put(a12, String.valueOf(calendarData.getDes()));
        }
        calendarRemindHelper.w();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit j(Function1 function1) {
        function1.invoke("checkPermission-onDenied");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l(CalendarData calendarData, String str, Function1 function1, Function0 function0) {
        Application a11 = Utils.a();
        CalendarRemindHelper calendarRemindHelper = f59724a;
        Long o11 = calendarRemindHelper.o();
        if (o11 != null) {
            long longValue = o11.longValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("calendarId ");
            sb2.append(longValue);
            Intrinsics.e(a11);
            List<Number> v11 = calendarRemindHelper.v(a11, calendarData, longValue, str);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("eventIds  ");
            sb3.append(v11);
            if (v11.isEmpty()) {
                function1.invoke("No matched event found");
                return Unit.f74408a;
            }
            boolean z10 = true;
            for (Number longValue2 : v11) {
                long longValue3 = longValue2.longValue();
                try {
                    a11.getContentResolver().delete(CalendarContract.Reminders.CONTENT_URI, "event_id = ?", new String[]{String.valueOf(longValue3)});
                    Uri withAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, longValue3);
                    Intrinsics.g(withAppendedId, "withAppendedId(...)");
                    if (a11.getContentResolver().delete(withAppendedId, (String) null, (String[]) null) > 0) {
                    }
                } catch (Exception e11) {
                    Log.e("CalendarRemindHelper", "delete event error:" + e11.getMessage(), e11);
                }
                z10 = false;
            }
            if (z10) {
                HashMap hashMap = f59725b;
                if (hashMap != null) {
                    String str2 = (String) hashMap.remove(str);
                }
                f59724a.w();
                function0.invoke();
            } else {
                function1.invoke("Delete event failed");
            }
            return Unit.f74408a;
        }
        function1.invoke("getDefaultCalendarId failed");
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m(Function1 function1) {
        function1.invoke("checkPermission-onDenied");
        return Unit.f74408a;
    }

    private final void n(Function0 function0, Function0 function02) {
        if (!PermissionUtils.s("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR", "android.permission.POST_NOTIFICATIONS")) {
            PermissionUtils.x("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR").m(new a(function0, function02)).y();
        } else {
            function0.invoke();
        }
    }

    private final Long o() {
        Cursor query = Utils.a().getContentResolver().query(CalendarContract.Calendars.CONTENT_URI, new String[]{"_id", "calendar_displayName"}, "visible = 1 AND sync_events = 1", (String[]) null, (String) null);
        if (query != null) {
            long j11 = -1;
            while (query.moveToNext()) {
                try {
                    long j12 = query.getLong(0);
                    if (u.b(query.getString(1))) {
                        j11 = j12;
                    }
                } catch (Throwable th2) {
                    CloseableKt.a(query, th);
                    throw th2;
                }
            }
            if (j11 > 0) {
                Long valueOf = Long.valueOf(j11);
                CloseableKt.a(query, (Throwable) null);
                return valueOf;
            } else if (query.moveToFirst()) {
                Long valueOf2 = Long.valueOf(query.getLong(0));
                CloseableKt.a(query, (Throwable) null);
                return valueOf2;
            } else {
                Unit unit = Unit.f74408a;
                CloseableKt.a(query, (Throwable) null);
            }
        }
        return null;
    }

    private final String p() {
        return (String) f59727d.getValue();
    }

    private final void s() {
        Object obj;
        if (f59725b == null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m1constructorimpl((HashMap) new Gson().fromJson(p(), HashMap.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            if (Result.m7isFailureimpl(obj)) {
                obj = null;
            }
            HashMap hashMap = (HashMap) obj;
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            f59725b = hashMap;
            String p11 = p();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("md5Json：");
            sb2.append(p11);
        }
    }

    /* access modifiers changed from: private */
    public static final String t() {
        return f59724a.q().getString("calendar_md5_list", "");
    }

    /* access modifiers changed from: private */
    public static final MMKV u() {
        MMKV I = MMKV.I("kv_calendar");
        Intrinsics.g(I, "mmkvWithID(...)");
        return I;
    }

    private final List v(Context context, CalendarData calendarData, long j11, String str) {
        String str2;
        Throwable th2;
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_id"};
        String Q = StringsKt.Q("description = ? \nAND  dtstart BETWEEN ? AND ? \nAND calendar_id = ?", "\n", "", false, 4, (Object) null);
        HashMap hashMap = f59725b;
        if (hashMap != null) {
            str2 = (String) hashMap.get(str);
        } else {
            str2 = null;
        }
        Long startTime = calendarData.getStartTime();
        Intrinsics.e(startTime);
        long j12 = (long) 60000;
        String valueOf = String.valueOf(startTime.longValue() - j12);
        Long startTime2 = calendarData.getStartTime();
        Intrinsics.e(startTime2);
        Cursor query = context.getContentResolver().query(CalendarContract.Events.CONTENT_URI, strArr, Q, new String[]{str2, valueOf, String.valueOf(startTime2.longValue() + j12), String.valueOf(j11)}, (String) null);
        if (query != null) {
            while (query.moveToNext()) {
                try {
                    arrayList.add(Long.valueOf(query.getLong(query.getColumnIndexOrThrow("_id"))));
                } catch (Throwable th3) {
                    Throwable th4 = th3;
                    CloseableKt.a(query, th2);
                    throw th4;
                }
            }
            Unit unit = Unit.f74408a;
            CloseableKt.a(query, (Throwable) null);
        }
        return arrayList;
    }

    private final void w() {
        t1 unused = k.d(n1.f75216a, y0.b(), (CoroutineStart) null, new CalendarRemindHelper$saveMd5$1((Continuation<? super CalendarRemindHelper$saveMd5$1>) null), 2, (Object) null);
    }

    public final void h(CalendarData calendarData, Function0 function0, Function1 function1) {
        String title;
        Intrinsics.h(calendarData, "bean");
        Intrinsics.h(function0, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
        Intrinsics.h(function1, "error");
        if (calendarData.getStartTime() == null || (title = calendarData.getTitle()) == null || title.length() == 0) {
            Long startTime = calendarData.getStartTime();
            String title2 = calendarData.getTitle();
            function1.invoke("bean is null, startTime:" + startTime + ", title:" + title2);
            return;
        }
        n(new e(calendarData, function1, function0), new f(function1));
    }

    public final void k(CalendarData calendarData, Function0 function0, Function1 function1) {
        String title;
        Boolean bool;
        Intrinsics.h(calendarData, "bean");
        Intrinsics.h(function0, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
        Intrinsics.h(function1, "error");
        if (calendarData.getStartTime() == null || (title = calendarData.getTitle()) == null || title.length() == 0) {
            Long startTime = calendarData.getStartTime();
            String title2 = calendarData.getTitle();
            function1.invoke("bean is null, startTime:" + startTime + ", title:" + title2);
            return;
        }
        s();
        String a11 = MD5HashProvider.f55181a.a(String.valueOf(calendarData.getCalendarId()));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("md5 : ");
        sb2.append(a11);
        sb2.append(" ");
        HashMap hashMap = f59725b;
        if (hashMap != null) {
            bool = Boolean.valueOf(hashMap.containsKey(a11));
        } else {
            bool = null;
        }
        Intrinsics.e(bool);
        if (!bool.booleanValue()) {
            function1.invoke("Appointment not exists");
        } else {
            n(new c(calendarData, a11, function1, function0), new d(function1));
        }
    }

    public final MMKV q() {
        return (MMKV) f59726c.getValue();
    }

    public final boolean r(CalendarData calendarData) {
        Intrinsics.h(calendarData, "bean");
        s();
        String a11 = MD5HashProvider.f55181a.a(String.valueOf(calendarData.getCalendarId()));
        HashMap hashMap = f59725b;
        if (hashMap == null || !hashMap.containsKey(a11)) {
            return false;
        }
        return true;
    }
}
