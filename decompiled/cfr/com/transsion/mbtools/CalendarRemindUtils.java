/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.mbtools.CalendarBean;
import com.transsion.mbtools.CalendarRemindUtils$a;
import com.transsion.mbtools.CalendarRemindUtils$addAppointment$1;
import com.transsion.mbtools.CalendarRemindUtils$addAppointment$2;
import com.transsion.mbtools.CalendarRemindUtils$md5Json$2;
import com.transsion.mbtools.CalendarRemindUtils$mmkv$2;
import com.transsion.mbtools.CalendarRemindUtils$saveMd5$1;
import com.transsion.mbtools.MD5HashProvider;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.y0;

public final class CalendarRemindUtils {
    public static final CalendarRemindUtils a;
    private static HashSet b;
    private static final Lazy c;
    private static final Lazy d;

    static {
        CalendarRemindUtils calendarRemindUtils;
        a = calendarRemindUtils = new CalendarRemindUtils();
        c = LazyKt.b(CalendarRemindUtils$mmkv$2.INSTANCE);
        d = LazyKt.b(CalendarRemindUtils$md5Json$2.INSTANCE);
    }

    private CalendarRemindUtils() {
    }

    public static final /* synthetic */ Long a(CalendarRemindUtils calendarRemindUtils) {
        return calendarRemindUtils.f();
    }

    public static final /* synthetic */ HashSet b() {
        return b;
    }

    public static final /* synthetic */ void c(CalendarRemindUtils calendarRemindUtils) {
        calendarRemindUtils.k();
    }

    private final void e(Function0 function0, Function0 function02) {
        Object object = "android.permission.WRITE_CALENDAR";
        Object object2 = "android.permission.READ_CALENDAR";
        String[] stringArray = new String[]{object, object2};
        boolean bl = PermissionUtils.s(stringArray);
        if (!bl) {
            object = PermissionUtils.x(new String[]{object, object2});
            object2 = new CalendarRemindUtils$a(function0, function02);
            ((PermissionUtils)object).m((PermissionUtils$b)object2).y();
            return;
        }
        function0.invoke();
    }

    /*
     * Exception decompiling
     */
    private final Long f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [4 : 140->145)] java.lang.Throwable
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

    private final String g() {
        return (String)d.getValue();
    }

    private final void j() {
        Object object = b;
        if (object == null) {
            object = Result.Companion;
            object = new Gson();
            Object object2 = a;
            object2 = super.g();
            Object object3 = HashSet.class;
            object = ((Gson)object).fromJson((String)object2, (Class)object3);
            object = (HashSet)object;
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
            if ((object = (HashSet)object) == null) {
                object = new HashSet();
            }
            b = object;
            object = this.g();
            object2 = new StringBuilder();
            object3 = "md5Json\uff1a";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
        }
    }

    private final void k() {
        n1 n12 = n1.a;
        i0 i02 = y0.b();
        CalendarRemindUtils$saveMd5$1 calendarRemindUtils$saveMd5$1 = new CalendarRemindUtils$saveMd5$1(null);
        i.d(n12, i02, null, calendarRemindUtils$saveMd5$1, 2, null);
    }

    public final void d(CalendarBean object, Function0 object2, Function1 function1) {
        Intrinsics.h(object, "bean");
        Intrinsics.h(object2, "success");
        Object object3 = "error";
        Intrinsics.h(function1, (String)object3);
        int n8 = this.i((CalendarBean)object);
        if (n8 != 0) {
            function1.invoke("Appointment has added");
            return;
        }
        object3 = ((CalendarBean)object).getStartTime();
        if (object3 != null && (object3 = ((CalendarBean)object).getEndTime()) != null && (object3 = ((CalendarBean)object).getTitle()) != null && (n8 = object3.length()) != 0) {
            object3 = new CalendarRemindUtils$addAppointment$1((CalendarBean)object, (Function0)object2);
            object = new CalendarRemindUtils$addAppointment$2(function1);
            this.e((Function0)object3, (Function0)object);
            return;
        }
        object2 = ((CalendarBean)object).getStartTime();
        object3 = ((CalendarBean)object).getEndTime();
        object = ((CalendarBean)object).getTitle();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bean is null, startTime:");
        stringBuilder.append(object2);
        stringBuilder.append(",endTime:");
        stringBuilder.append(object3);
        stringBuilder.append(", title:");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        function1.invoke(object);
    }

    public final MMKV h() {
        Object object = c.getValue();
        Intrinsics.g(object, "<get-mmkv>(...)");
        return (MMKV)object;
    }

    public final boolean i(CalendarBean object) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(object, "bean");
        this.j();
        Object object2 = MD5HashProvider.a;
        object = ((CalendarBean)object).toString();
        object = ((MD5HashProvider)object2).a((String)object);
        object2 = b;
        if (object2 != null && (bl2 = ((HashSet)object2).contains(object)) == (bl = true)) {
            return bl;
        }
        return false;
    }
}

