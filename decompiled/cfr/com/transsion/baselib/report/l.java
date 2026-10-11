/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.f;
import com.transsion.baselib.report.h;
import com.transsion.baselib.report.k;
import com.transsion.baselib.report.l$a;
import com.transsion.baselib.report.launch.b;
import com.transsion.mb.config.manager.ConfigBean;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;
import yg.b$a;

public final class l
implements Application.ActivityLifecycleCallbacks {
    public static final l a;
    private static final CopyOnWriteArrayList b;
    private static final Lazy c;
    private static int d;
    private static long e;
    private static int f;
    private static Boolean g;

    static {
        Object object = new l();
        a = object;
        object = new CopyOnWriteArrayList();
        b = object;
        object = new k();
        c = LazyKt.b((Function0)object);
    }

    private l() {
    }

    public static /* synthetic */ CopyOnWriteArrayList a() {
        return l.i();
    }

    private final void c(Activity object) {
        int n8 = d;
        int n9 = 1;
        d = n8 += n9;
        if (n8 == n9) {
            n8 = 0;
            this.j(false, (Activity)object);
        }
        n8 = d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onActivityStarted  activity:");
        stringBuilder.append(object);
        stringBuilder.append("  resumedActivityCount ");
        stringBuilder.append(n8);
        object = stringBuilder.toString();
        Log.e("yy", (String)object);
    }

    static /* synthetic */ void d(l l8, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            activity = null;
        }
        l8.c(activity);
    }

    private final void e(Activity object) {
        int n8;
        d = n8 = d + -1;
        if (n8 == 0) {
            long l8;
            n8 = 1;
            this.j(n8 != 0, (Activity)object);
            e = l8 = System.currentTimeMillis();
        }
        n8 = d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onActivityStopped  activity:");
        stringBuilder.append(object);
        stringBuilder.append(" resumedActivityCount ");
        stringBuilder.append(n8);
        object = stringBuilder.toString();
        Log.e("yy", (String)object);
    }

    static /* synthetic */ void f(l l8, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            activity = null;
        }
        l8.e(activity);
    }

    private static final CopyOnWriteArrayList i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        return copyOnWriteArrayList;
    }

    private final void j(boolean bl, Activity iterator) {
        boolean bl2;
        h.a.f(bl);
        iterator = yg.b.a;
        Object object = bl;
        ((b$a)((Object)iterator)).j((Boolean)object);
        iterator = ((Iterable)this.n()).iterator();
        while (bl2 = iterator.hasNext()) {
            object = (l$a)iterator.next();
            object.onBackgroundStatusChange(bl);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void k() {
        block8: {
            block7: {
                block10: {
                    block9: {
                        block6: {
                            var1_1 = "RoomActivityLifecycleCallbacks";
                            var2_2 = true;
                            try {
                                var3_3 = l.b;
                                var3_3 = var3_3.iterator();
                                var4_6 = "iterator(...)";
                                Intrinsics.g(var3_3, (String)var4_6);
                                var5_7 = 0;
                                var4_6 = null;
lbl10:
                                // 3 sources

                                while (var6_8 = var3_3.hasNext()) {
                                    var7_9 = var3_3.next();
                                    var7_9 = (Activity)var7_9;
                                    break block6;
                                }
                                break block7;
                            }
                            catch (Exception var3_4) {
                                break block8;
                            }
                        }
                        try {
                            var8_12 = var7_9.isDestroyed();
                            if (!var8_12 && !(var8_12 = var7_9.isFinishing())) ** GOTO lbl10
                        }
                        catch (Exception var7_10) {
                            break block9;
                        }
                        var9_13 = lg.a.a;
                        var7_9 = var7_9.getClass();
                        var7_9 = var7_9.getSimpleName();
                        var10_14 = new StringBuilder();
                        var11_15 = "cleanup destroyed activity: ";
                        var10_14.append(var11_15);
                        var10_14.append((String)var7_9);
                        var7_9 = var10_14.toString();
                        var9_13.c(var1_1, (String)var7_9, var2_2);
                        var3_3.remove();
                        break block10;
                    }
                    var9_13 = lg.a.a;
                    var7_9 = var7_10.getMessage();
                    var10_14 = new StringBuilder();
                    var11_15 = "check activity state failed, remove it: ";
                    var10_14.append(var11_15);
                    var10_14.append((String)var7_9);
                    var7_9 = var10_14.toString();
                    var9_13.x(var1_1, (String)var7_9, var2_2);
                    var3_3.remove();
                }
                ++var5_7;
                ** GOTO lbl10
            }
            if (var5_7 <= 0) return;
            var3_3 = lg.a.a;
            var7_9 = new StringBuilder();
            var9_13 = "cleaned ";
            var7_9.append((String)var9_13);
            var7_9.append(var5_7);
            var4_6 = " destroyed activities";
            var7_9.append((String)var4_6);
            var4_6 = var7_9.toString();
            var3_3.c(var1_1, (String)var4_6, var2_2);
            return;
        }
        var4_6 = lg.a.a;
        var3_5 = var3_4.getMessage();
        var7_11 = new StringBuilder();
        var9_13 = "cleanupDestroyedActivities failed: ";
        var7_11.append((String)var9_13);
        var7_11.append(var3_5);
        var3_5 = var7_11.toString();
        var4_6.i(var1_1, var3_5, var2_2);
    }

    private final List n() {
        return (List)c.getValue();
    }

    public final int b() {
        return b.size();
    }

    public final boolean g(l$a l$a) {
        boolean bl;
        Intrinsics.h(l$a, "listener");
        List list2 = this.n();
        boolean bl2 = list2.contains(l$a);
        if (bl2) {
            bl = false;
            l$a = null;
        } else {
            list2 = this.n();
            bl = list2.add(l$a);
        }
        return bl;
    }

    public final void h() {
        l.d(this, null, 1, null);
    }

    public final void l() {
        Object object = b;
        boolean bl = ((CopyOnWriteArrayList)object).isEmpty();
        if (!bl) {
            object = ((CopyOnWriteArrayList)object).iterator();
            Object object2 = "iterator(...)";
            Intrinsics.g(object, (String)object2);
            while (bl = object.hasNext()) {
                object2 = (Activity)object.next();
                boolean bl2 = ((Activity)object2).isFinishing();
                if (bl2 || (bl2 = ((Activity)object2).isDestroyed())) continue;
                try {
                    ((Activity)object2).finish();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            object = b;
            ((CopyOnWriteArrayList)object).clear();
        }
    }

    public final List m() {
        return b;
    }

    public final Activity o() {
        return this.p(0);
    }

    public void onActivityCreated(Activity activity, Bundle object) {
        Intrinsics.h(activity, "activity");
        object = new StringBuilder();
        ((StringBuilder)object).append("onActivityCreated  activity:");
        ((StringBuilder)object).append(activity);
        object = ((StringBuilder)object).toString();
        String string2 = "yy";
        Log.e(string2, (String)object);
        boolean bl = activity instanceof f;
        if (bl) {
            return;
        }
        b.add(activity);
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "activity");
        Object object = new StringBuilder();
        ((StringBuilder)object).append("onActivityDestroyed  activity:");
        ((StringBuilder)object).append(activity);
        object = ((StringBuilder)object).toString();
        Object object2 = "yy";
        Log.e((String)object2, (String)object);
        boolean bl = activity instanceof f;
        if (bl) {
            return;
        }
        object = b;
        try {
            ((CopyOnWriteArrayList)object).remove(activity);
        }
        catch (Exception exception) {
            boolean bl2;
            object2 = lg.a.a;
            Object object3 = exception.getMessage();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("remove activity from stack failed: ");
            stringBuilder.append((String)object3);
            object3 = stringBuilder.toString();
            boolean bl3 = true;
            String string2 = "RoomActivityLifecycleCallbacks";
            ((a$a)object2).i(string2, (String)object3, bl3);
            object3 = b.iterator();
            object2 = "iterator(...)";
            Intrinsics.g(object3, (String)object2);
            while (bl2 = object3.hasNext()) {
                object2 = object3.next();
                if (object2 != activity) continue;
                object3.remove();
                break;
            }
        }
        this.k();
    }

    public void onActivityPaused(Activity object) {
        Intrinsics.h(object, "activity");
        CharSequence charSequence = new StringBuilder();
        String string2 = "onActivityPaused  activity:";
        charSequence.append(string2);
        charSequence.append(object);
        object = charSequence.toString();
        charSequence = "yy";
        Log.e((String)charSequence, (String)object);
        object = b;
        int n8 = ((CopyOnWriteArrayList)object).size();
        int n9 = 10;
        if (n8 > n9) {
            this.k();
        }
    }

    public void onActivityResumed(Activity object) {
        Intrinsics.h(object, "activity");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onActivityResumed  activity:");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        Log.e("yy", (String)object);
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(bundle, "outState");
    }

    public void onActivityStarted(Activity activity) {
        String string2 = "activity";
        Intrinsics.h(activity, string2);
        boolean bl = activity instanceof f;
        if (bl) {
            return;
        }
        this.c(activity);
    }

    public void onActivityStopped(Activity activity) {
        String string2 = "activity";
        Intrinsics.h(activity, string2);
        boolean bl = activity instanceof f;
        if (bl) {
            return;
        }
        this.e(activity);
    }

    public final Activity p(int n8) {
        CopyOnWriteArrayList copyOnWriteArrayList = b;
        int n9 = copyOnWriteArrayList.isEmpty();
        Activity activity = null;
        if (n9 != 0) {
            return null;
        }
        n9 = copyOnWriteArrayList.size();
        int n10 = n9 + -1 - n8;
        if (n10 >= 0 && n10 < n9) {
            Object e9 = copyOnWriteArrayList.get(n10);
            activity = (Activity)e9;
            activity = (Activity)e9;
        }
        return activity;
    }

    public final boolean q() {
        int n8 = d;
        n8 = n8 == 0 ? 1 : 0;
        return n8 != 0;
    }

    public final boolean r() {
        int n8 = f;
        int n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            n9 = n8 != n9 ? this.q() : 0;
        }
        return n9 != 0;
    }

    public final boolean s() {
        long l8;
        String string2;
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        long l9 = mMKV.getLong(string2 = "record_latest_foreground_time", l8 = 0L);
        long l10 = l9 - l8;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            l11 = 1;
        } else {
            l11 = 0;
            mMKV = null;
        }
        return (boolean)l11;
    }

    public final void t(String string2) {
        String string3 = "android.intent.action.SCREEN_OFF";
        boolean bl = Intrinsics.c(string2, string3);
        boolean bl2 = false;
        if (bl) {
            int n8 = f;
            if (n8 == 0) {
                long l8 = System.currentTimeMillis();
                long l9 = e;
                long l10 = (l8 -= l9) - (l9 = 1000L);
                n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                if (n8 >= 0) {
                    bl2 = this.q();
                }
                n8 = bl2 ? 1 : 2;
                f = n8;
            }
        } else {
            string3 = "android.intent.action.USER_PRESENT";
            boolean bl3 = Intrinsics.c(string2, string3);
            if (bl3) {
                f = 0;
            }
        }
    }

    public final boolean u(l$a l$a) {
        Intrinsics.h(l$a, "listener");
        return this.n().remove(l$a);
    }

    public final void v() {
        l.f(this, null, 1, null);
    }

    public final boolean w() {
        Object object = g;
        if (object != null) {
            Boolean bl = Boolean.TRUE;
            return Intrinsics.c(object, bl);
        }
        object = com.transsion.baselib.report.launch.b.a.b();
        Object object2 = "record_latest_foreground_time";
        long l8 = 0L;
        long l9 = ((MMKV)object).getLong((String)object2, l8);
        Object object3 = sm.f.c.a();
        String string2 = "pull_notification_deadline";
        boolean bl = true;
        long l10 = (object3 = ((sm.f)object3).c(string2, bl)) != null && (object3 = ((ConfigBean)object3).getValue()) != null && (object3 = StringsKt.x((String)object3)) != null ? (Long)object3 : l8;
        long l11 = System.currentTimeMillis() - l9;
        int n8 = 86400000;
        long l12 = n8;
        l11 /= l12;
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("latestForegroundTime=");
        charSequence.append(l9);
        charSequence.append(" sleepDays=");
        charSequence.append(l11);
        charSequence.append(" notificationDeadlineDays=");
        charSequence.append(l10);
        String string3 = charSequence.toString();
        int n9 = 4;
        charSequence = "Report";
        a$a.f(a$a, (String)charSequence, string3, false, n9, null);
        long l13 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l13 <= 0 || (l13 = l11 == l10 ? 0 : (l11 < l10 ? -1 : 1)) <= 0) {
            bl = false;
        }
        g = object = Boolean.valueOf(bl);
        object2 = Boolean.TRUE;
        return Intrinsics.c(object, object2);
    }

    /*
     * Exception decompiling
     */
    public final void x(int var1_1, Activity var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 10[TRYBLOCK] [11 : 106->113)] java.lang.Exception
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
}

