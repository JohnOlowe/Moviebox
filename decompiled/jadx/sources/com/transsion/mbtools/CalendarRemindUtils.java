package com.transsion.mbtools;

import android.database.Cursor;
import android.provider.CalendarContract;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.u;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import java.util.HashSet;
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
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class CalendarRemindUtils {

    /* renamed from: a  reason: collision with root package name */
    public static final CalendarRemindUtils f55173a = new CalendarRemindUtils();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static HashSet f55174b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f55175c = LazyKt.b(CalendarRemindUtils$mmkv$2.INSTANCE);

    /* renamed from: d  reason: collision with root package name */
    private static final Lazy f55176d = LazyKt.b(CalendarRemindUtils$md5Json$2.INSTANCE);

    /* compiled from: source */
    public static final class a implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f55177a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Function0 f55178b;

        a(Function0 function0, Function0 function02) {
            this.f55177a = function0;
            this.f55178b = function02;
        }

        public void onDenied() {
            this.f55178b.invoke();
        }

        public void onGranted() {
            this.f55177a.invoke();
        }
    }

    private CalendarRemindUtils() {
    }

    private final void e(Function0 function0, Function0 function02) {
        if (!PermissionUtils.s("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR")) {
            PermissionUtils.x("android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR").m(new a(function0, function02)).y();
        } else {
            function0.invoke();
        }
    }

    /* access modifiers changed from: private */
    public final Long f() {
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

    private final String g() {
        return (String) f55176d.getValue();
    }

    private final void j() {
        Object obj;
        if (f55174b == null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m1constructorimpl((HashSet) new Gson().fromJson(f55173a.g(), HashSet.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            if (Result.m7isFailureimpl(obj)) {
                obj = null;
            }
            HashSet hashSet = (HashSet) obj;
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            f55174b = hashSet;
            String g11 = g();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("md5Json：");
            sb2.append(g11);
        }
    }

    /* access modifiers changed from: private */
    public final void k() {
        t1 unused = k.d(n1.f75216a, y0.b(), (CoroutineStart) null, new CalendarRemindUtils$saveMd5$1((Continuation<? super CalendarRemindUtils$saveMd5$1>) null), 2, (Object) null);
    }

    public final void d(CalendarBean calendarBean, Function0 function0, Function1 function1) {
        String title;
        Intrinsics.h(calendarBean, "bean");
        Intrinsics.h(function0, NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS);
        Intrinsics.h(function1, "error");
        if (i(calendarBean)) {
            function1.invoke("Appointment has added");
        } else if (calendarBean.getStartTime() == null || calendarBean.getEndTime() == null || (title = calendarBean.getTitle()) == null || title.length() == 0) {
            Long startTime = calendarBean.getStartTime();
            Long endTime = calendarBean.getEndTime();
            String title2 = calendarBean.getTitle();
            function1.invoke("bean is null, startTime:" + startTime + ",endTime:" + endTime + ", title:" + title2);
        } else {
            e(new CalendarRemindUtils$addAppointment$1(calendarBean, function0), new CalendarRemindUtils$addAppointment$2(function1));
        }
    }

    public final MMKV h() {
        Object value = f55175c.getValue();
        Intrinsics.g(value, "<get-mmkv>(...)");
        return (MMKV) value;
    }

    public final boolean i(CalendarBean calendarBean) {
        Intrinsics.h(calendarBean, "bean");
        j();
        String a11 = MD5HashProvider.f55181a.a(calendarBean.toString());
        HashSet hashSet = f55174b;
        if (hashSet == null || !hashSet.contains(a11)) {
            return false;
        }
        return true;
    }
}
