/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.provider.CalendarContract;
import android.util.Log;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.blankj.utilcode.util.Utils;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.mbtools.MD5HashProvider;
import com.transsion.push.bean.CalendarData;
import com.transsion.push.helper.CalendarRemindHelper$a;
import com.transsion.push.helper.CalendarRemindHelper$saveMd5$1;
import com.transsion.push.helper.a;
import com.transsion.push.helper.b;
import com.transsion.push.helper.c;
import com.transsion.push.helper.d;
import com.transsion.push.helper.e;
import com.transsion.push.helper.f;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.y0;

public final class CalendarRemindHelper {
    public static final CalendarRemindHelper a;
    private static HashMap b;
    private static final Lazy c;
    private static final Lazy d;

    static {
        Object object = new CalendarRemindHelper();
        a = object;
        object = new a();
        c = LazyKt.b((Function0)object);
        object = new b();
        d = LazyKt.b((Function0)object);
    }

    private CalendarRemindHelper() {
    }

    public static /* synthetic */ MMKV a() {
        return CalendarRemindHelper.u();
    }

    public static /* synthetic */ Unit b(CalendarData calendarData, Function1 function1, Function0 function0) {
        return CalendarRemindHelper.i(calendarData, function1, function0);
    }

    public static /* synthetic */ Unit c(CalendarData calendarData, String string2, Function1 function1, Function0 function0) {
        return CalendarRemindHelper.l(calendarData, string2, function1, function0);
    }

    public static /* synthetic */ Unit d(Function1 function1) {
        return CalendarRemindHelper.m(function1);
    }

    public static /* synthetic */ Unit e(Function1 function1) {
        return CalendarRemindHelper.j(function1);
    }

    public static /* synthetic */ String f() {
        return CalendarRemindHelper.t();
    }

    public static final /* synthetic */ HashMap g() {
        return b;
    }

    private static final Unit i(CalendarData object, Function1 object2, Function0 object3) {
        CalendarRemindHelper calendarRemindHelper = a;
        boolean bl = calendarRemindHelper.r((CalendarData)object);
        if (bl) {
            object2.invoke("Appointment has added");
            return Unit.a;
        }
        object2 = calendarRemindHelper.o();
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append("calendarId ");
        ((StringBuilder)object4).append(object2);
        object4 = new ContentValues();
        Object object5 = TimeZone.getDefault().getID();
        Object object6 = ((CalendarData)object).getStartTime();
        ((ContentValues)object4).put("dtstart", (Long)object6);
        object6 = ((CalendarData)object).getStartTime();
        Intrinsics.e(object6);
        long l8 = (Long)object6;
        int n8 = 0x6DDD00;
        long l9 = n8;
        object6 = l8 += l9;
        ((ContentValues)object4).put("dtend", (Long)object6);
        Object object7 = ((CalendarData)object).getTitle();
        ((ContentValues)object4).put("title", (String)object7);
        object7 = ((CalendarData)object).getDes();
        ((ContentValues)object4).put("description", (String)object7);
        object7 = ((CalendarData)object).getLocation();
        ((ContentValues)object4).put("eventLocation", (String)object7);
        object6 = "calendar_id";
        ((ContentValues)object4).put((String)object6, (Long)object2);
        object2 = ((CalendarData)object).getTimeZone();
        if (object2 == null) {
            object2 = object5;
        }
        object6 = "eventTimezone";
        ((ContentValues)object4).put((String)object6, (String)object2);
        object2 = ((CalendarData)object).getEndTimeZone();
        if (object2 != null) {
            object5 = object2;
        }
        object2 = "eventEndTimezone";
        ((ContentValues)object4).put((String)object2, (String)object5);
        int n9 = 1;
        object5 = n9;
        ((ContentValues)object4).put("hasAlarm", (Integer)object5);
        object5 = Utils.a();
        object6 = ((Context)object5).getContentResolver();
        object7 = CalendarContract.Events.CONTENT_URI;
        object4 = ((ContentResolver)object6).insert((Uri)object7, (ContentValues)object4);
        if (object4 != null && (object4 = ((Uri)object4).getLastPathSegment()) != null) {
            int n10;
            object6 = new ContentValues();
            object7 = ((CalendarData)object).getRemindTime();
            if (object7 != null) {
                n10 = (Integer)object7;
            } else {
                n10 = 0;
                object7 = null;
            }
            object7 = n10;
            String string2 = "minutes";
            ((ContentValues)object6).put(string2, (Integer)object7);
            object7 = "event_id";
            ((ContentValues)object6).put((String)object7, (String)object4);
            object2 = n9;
            ((ContentValues)object6).put("method", (Integer)object2);
            object2 = ((Context)object5).getContentResolver();
            object4 = CalendarContract.Reminders.CONTENT_URI;
            ((ContentResolver)object2).insert((Uri)object4, (ContentValues)object6);
        }
        object2 = ((CalendarData)object).getCalendarId();
        object4 = MD5HashProvider.a;
        object2 = String.valueOf(object2);
        object2 = ((MD5HashProvider)object4).a((String)object2);
        object4 = new StringBuilder();
        object5 = "md5 :";
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append((String)object2);
        object3.invoke();
        object3 = b;
        if (object3 != null) {
            object = String.valueOf(((CalendarData)object).getDes());
            object = (String)((HashMap)object3).put(object2, object);
        }
        calendarRemindHelper.w();
        return Unit.a;
    }

    private static final Unit j(Function1 function1) {
        function1.invoke("checkPermission-onDenied");
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit l(CalendarData object, String stringArray, Function1 function1, Function0 function0) {
        int n8;
        Application application = Utils.a();
        Object object2 = a;
        Object object3 = ((CalendarRemindHelper)object2).o();
        if (object3 == null) {
            function1.invoke("getDefaultCalendarId failed");
            return Unit.a;
        }
        long l8 = (Long)object3;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("calendarId ");
        ((StringBuilder)object3).append(l8);
        Intrinsics.e(application);
        object3 = application;
        Object object4 = object;
        String[] stringArray2 = stringArray;
        object = ((CalendarRemindHelper)object2).v(application, (CalendarData)object, l8, (String)stringArray);
        object2 = new StringBuilder();
        object3 = "eventIds  ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(object);
        boolean bl = object.isEmpty();
        if (bl) {
            function1.invoke("No matched event found");
            return Unit.a;
        }
        object = ((Iterable)object).iterator();
        bl = true;
        while ((n8 = object.hasNext()) != 0) {
            object3 = (Number)object.next();
            long l9 = ((Number)object3).longValue();
            Object object5 = "event_id = ?";
            try {
                stringArray2 = String.valueOf(l9);
                stringArray2 = new String[]{stringArray2};
                ContentResolver contentResolver = ((Context)application).getContentResolver();
                Uri uri = CalendarContract.Reminders.CONTENT_URI;
                contentResolver.delete(uri, (String)object5, stringArray2);
                object5 = CalendarContract.Events.CONTENT_URI;
                object3 = ContentUris.withAppendedId((Uri)object5, l9);
                object4 = "withAppendedId(...)";
                Intrinsics.g(object3, (String)object4);
                object4 = ((Context)application).getContentResolver();
                object5 = null;
                n8 = ((ContentResolver)object4).delete((Uri)object3, null, null);
                if (n8 > 0) continue;
            }
            catch (Exception exception) {
                object3 = exception.getMessage();
                object4 = new StringBuilder();
                object5 = "delete event error:";
                ((StringBuilder)object4).append((String)object5);
                ((StringBuilder)object4).append((String)object3);
                object3 = ((StringBuilder)object4).toString();
                object4 = "CalendarRemindHelper";
                Log.e((String)object4, (String)object3, exception);
            }
            bl = false;
            object2 = null;
        }
        if (!bl) {
            object = "Delete event failed";
            function1.invoke(object);
            return Unit.a;
        }
        object = b;
        if (object != null) {
            object = (String)((HashMap)object).remove(stringArray);
        }
        object = a;
        super.w();
        function0.invoke();
        return Unit.a;
    }

    private static final Unit m(Function1 function1) {
        function1.invoke("checkPermission-onDenied");
        return Unit.a;
    }

    private final void n(Function0 function0, Function0 function02) {
        Object object = "android.permission.WRITE_CALENDAR";
        String string2 = "android.permission.READ_CALENDAR";
        Object object2 = new String[]{object, string2, "android.permission.POST_NOTIFICATIONS"};
        boolean bl = PermissionUtils.s((String[])object2);
        if (!bl) {
            object2 = PermissionUtils.x(new String[]{object, string2});
            object = new CalendarRemindHelper$a(function0, function02);
            ((PermissionUtils)object2).m((PermissionUtils$b)object).y();
            return;
        }
        function0.invoke();
    }

    /*
     * Exception decompiling
     */
    private final Long o() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [4 : 143->148)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final String p() {
        return (String)d.getValue();
    }

    private final void s() {
        Object object = b;
        if (object == null) {
            object = Result.Companion;
            object = new Gson();
            Object object2 = this.p();
            Object object3 = HashMap.class;
            object = ((Gson)object).fromJson((String)object2, (Class)object3);
            object = (HashMap)object;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            boolean bl = Result.isFailure-impl(object);
            if (bl) {
                object = null;
            }
            if ((object = (HashMap)object) == null) {
                object = new HashMap();
            }
            b = object;
            object = this.p();
            object2 = new StringBuilder();
            object3 = "md5Json\uff1a";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
        }
    }

    private static final String t() {
        return a.q().getString("calendar_md5_list", "");
    }

    private static final MMKV u() {
        MMKV mMKV = MMKV.I("kv_calendar");
        Intrinsics.g(mMKV, "mmkvWithID(...)");
        return mMKV;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final List v(Context context, CalendarData calendarData, long l8, String string2) {
        Throwable throwable2;
        Object object;
        Object object2;
        Object object3;
        block7: {
            ArrayList<Object> arrayList = new ArrayList<Object>();
            object3 = "_id";
            String[] stringArray = new String[]{object3};
            int n8 = 4;
            String[] stringArray2 = "\n";
            String string3 = "";
            String string4 = StringsKt.Q("description = ? \nAND  dtstart BETWEEN ? AND ? \nAND calendar_id = ?", (String)stringArray2, string3, false, n8, null);
            object2 = b;
            if (object2 != null) {
                object = string2;
                object2 = (String)((HashMap)object2).get(string2);
            } else {
                object2 = null;
            }
            object = calendarData.getStartTime();
            Intrinsics.e(object);
            long l9 = (Long)object;
            int n9 = 60000;
            long l10 = n9;
            object = String.valueOf(l9 - l10);
            stringArray2 = calendarData.getStartTime();
            Intrinsics.e(stringArray2);
            l9 = stringArray2.longValue() + l10;
            stringArray2 = String.valueOf(l9);
            string3 = String.valueOf(l8);
            stringArray2 = new String[]{object2, object, stringArray2, string3};
            object2 = context.getContentResolver();
            object = CalendarContract.Events.CONTENT_URI;
            string3 = null;
            object2 = ((ContentResolver)object2).query((Uri)object, stringArray, string4, stringArray2, null);
            if (object2 == null) return arrayList;
            try {
                while ((n9 = (int)(object2.moveToNext() ? 1 : 0)) != 0) {
                    n9 = object2.getColumnIndexOrThrow((String)object3);
                    long l11 = object2.getLong(n9);
                    object = l11;
                    arrayList.add(object);
                }
            }
            catch (Throwable throwable2) {
                object3 = throwable2;
                break block7;
            }
            object3 = Unit.a;
            CloseableKt.a((Closeable)object2, null);
            return arrayList;
        }
        try {
            throw throwable2;
        }
        catch (Throwable throwable3) {
            object = throwable3;
            CloseableKt.a((Closeable)object2, (Throwable)object3);
            throw throwable3;
        }
    }

    private final void w() {
        n1 n12 = n1.a;
        i0 i02 = y0.b();
        CalendarRemindHelper$saveMd5$1 calendarRemindHelper$saveMd5$1 = new CalendarRemindHelper$saveMd5$1(null);
        i.d(n12, i02, null, calendarRemindHelper$saveMd5$1, 2, null);
    }

    public final void h(CalendarData object, Function0 object2, Function1 function1) {
        int n8;
        Intrinsics.h(object, "bean");
        Intrinsics.h(object2, "success");
        Intrinsics.h(function1, "error");
        Object object3 = ((CalendarData)object).getStartTime();
        if (object3 != null && (object3 = ((CalendarData)object).getTitle()) != null && (n8 = object3.length()) != 0) {
            object3 = new e((CalendarData)object, function1, (Function0)object2);
            object = new f(function1);
            this.n((Function0)object3, (Function0)object);
            return;
        }
        object2 = ((CalendarData)object).getStartTime();
        object = ((CalendarData)object).getTitle();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("bean is null, startTime:");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(", title:");
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        function1.invoke(object);
    }

    public final void k(CalendarData object, Function0 object2, Function1 function1) {
        int n8;
        Intrinsics.h(object, "bean");
        Intrinsics.h(object2, "success");
        Intrinsics.h(function1, "error");
        Object object3 = ((CalendarData)object).getStartTime();
        if (object3 != null && (object3 = ((CalendarData)object).getTitle()) != null && (n8 = object3.length()) != 0) {
            boolean bl;
            this.s();
            object3 = ((CalendarData)object).getCalendarId();
            Object object4 = MD5HashProvider.a;
            object3 = String.valueOf(object3);
            object3 = ((MD5HashProvider)object4).a((String)object3);
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("md5 : ");
            ((StringBuilder)object4).append((String)object3);
            String string2 = " ";
            ((StringBuilder)object4).append(string2);
            object4 = b;
            if (object4 != null) {
                bl = object4.containsKey(object3);
                object4 = bl;
            } else {
                bl = false;
                object4 = null;
            }
            Intrinsics.e(object4);
            bl = (Boolean)object4;
            if (!bl) {
                function1.invoke("Appointment not exists");
                return;
            }
            object4 = new c((CalendarData)object, (String)object3, function1, (Function0)object2);
            object = new d(function1);
            this.n((Function0)object4, (Function0)object);
            return;
        }
        object2 = ((CalendarData)object).getStartTime();
        object = ((CalendarData)object).getTitle();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("bean is null, startTime:");
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append(", title:");
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        function1.invoke(object);
    }

    public final MMKV q() {
        return (MMKV)c.getValue();
    }

    public final boolean r(CalendarData object) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "bean");
        this.s();
        object = ((CalendarData)object).getCalendarId();
        Object object2 = MD5HashProvider.a;
        object = String.valueOf(object);
        object = ((MD5HashProvider)object2).a((String)object);
        object2 = b;
        if (object2 != null && (bl2 = object2.containsKey(object)) == (bl = true)) {
            return bl;
        }
        return false;
    }
}

