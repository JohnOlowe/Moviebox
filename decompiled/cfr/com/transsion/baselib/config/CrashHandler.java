/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.config;

import ak.a0;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.transsion.baselib.config.CrashHandler$a;
import com.transsion.baselib.config.CrashHandler$dumpExceptionsToSDCard$1;
import com.transsion.baselib.config.a;
import com.transsion.baselib.report.l;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;

public final class CrashHandler
implements Thread.UncaughtExceptionHandler {
    public static final CrashHandler$a c;
    private static final Lazy d;
    private Thread.UncaughtExceptionHandler a;
    private Application b;

    static {
        Object object;
        c = object = new CrashHandler$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        a a9 = new a();
        d = LazyKt.a((LazyThreadSafetyMode)((Object)object), a9);
    }

    private CrashHandler() {
    }

    public static /* synthetic */ CrashHandler a() {
        return CrashHandler.b();
    }

    private static final CrashHandler b() {
        CrashHandler crashHandler = new CrashHandler();
        return crashHandler;
    }

    public static final /* synthetic */ Lazy c() {
        return d;
    }

    public static final /* synthetic */ Application d(CrashHandler crashHandler) {
        return crashHandler.b;
    }

    private final boolean e(Context object) {
        boolean bl;
        object = ((Context)object).getSharedPreferences("gms_crash_restart", 0);
        long l8 = System.currentTimeMillis();
        String string2 = "last_restart_at";
        long l9 = object.getLong(string2, 0L);
        l9 = l8 - l9;
        long l10 = 900000L;
        long l11 = l9 == l10 ? (int)0 : (l9 < l10 ? (char)'\uffffffff' : 1);
        String string3 = "restart_count";
        if ((l11 = l11 <= 0 ? (long)object.getInt(string3, 0) : (long)0) >= (bl = true)) {
            return false;
        }
        object = object.edit().putLong(string2, l8);
        return object.putInt(string3, (int)(l11 += bl)).commit();
    }

    private final void f(Throwable throwable) {
        n0 n02 = o0.a(y0.b());
        CrashHandler$dumpExceptionsToSDCard$1 crashHandler$dumpExceptionsToSDCard$1 = new CrashHandler$dumpExceptionsToSDCard$1(this, throwable, null);
        i.d(n02, null, null, crashHandler$dumpExceptionsToSDCard$1, 3, null);
    }

    private final void g() {
        Object object = this.b;
        if (object == null) {
            return;
        }
        boolean bl = this.e((Context)object);
        boolean bl2 = true;
        String string2 = "CrashHandler";
        if (!bl) {
            lg.a.a.x(string2, "Skip GMS crash restart because the restart limit was reached", bl2);
            return;
        }
        Object object2 = ((Context)object).getPackageManager();
        Object object3 = ((Context)object).getPackageName();
        if ((object2 = ((PackageManager)object2).getLaunchIntentForPackage((String)object3)) == null) {
            return;
        }
        int n8 = 0x10008000;
        ((Intent)object2).addFlags(n8);
        object3 = Result.Companion;
        object3 = l.a;
        ((l)object3).l();
        ((Context)object).startActivity((Intent)object2);
        int n9 = Process.myPid();
        Process.killProcess(n9);
        n9 = 0;
        object = null;
        System.exit(0);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = lg.a.a;
            object3 = "Failed to restart after GMS crash";
            ((a$a)object2).h(string2, (String)object3, (Throwable)object, bl2);
        }
    }

    private final boolean i() {
        Object object;
        boolean bl;
        Object object2;
        block9: {
            object2 = this.b;
            bl = false;
            object = null;
            if (object2 == null) {
                return false;
            }
            object2 = l.a;
            boolean n8 = ((l)object2).q();
            boolean bl2 = true;
            if (!n8) {
                return bl2;
            }
            object2 = Result.Companion;
            object2 = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState((ActivityManager.RunningAppProcessInfo)object2);
            int n9 = ((ActivityManager.RunningAppProcessInfo)object2).importance;
            int n10 = 100;
            if (n9 > n10) break block9;
            bl = bl2;
        }
        object2 = bl;
        try {
            object2 = Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object2);
        if (object != null) {
            object2 = Boolean.FALSE;
        }
        return (Boolean)object2;
    }

    private final boolean j(Throwable object) {
        boolean bl;
        String string2 = object.getClass().getName();
        boolean bl2 = Intrinsics.c(string2, "android.app.RemoteServiceException");
        boolean bl3 = false;
        if (!bl2) {
            return false;
        }
        if ((object = ((Throwable)object).getMessage()) == null) {
            return false;
        }
        string2 = "Bad notification";
        int n8 = 2;
        bl2 = StringsKt.c0((CharSequence)object, string2, false, n8, null);
        if (bl2 && (bl = StringsKt.c0((CharSequence)object, string2 = "ConcurrentModificationException", false, n8, null))) {
            bl3 = true;
        }
        return bl3;
    }

    private final boolean k(Throwable throwable) {
        while (throwable != null) {
            String string2;
            String string3 = throwable.getClass().getName();
            boolean bl = Intrinsics.c(string3, string2 = "android.database.CursorWindowAllocationException");
            if (bl) {
                return true;
            }
            throwable = throwable.getCause();
        }
        return false;
    }

    private final boolean l(Throwable throwable) {
        block2: {
            boolean bl;
            while (true) {
                int n8;
                boolean bl2;
                boolean bl3 = false;
                if (throwable == null) break block2;
                String string2 = throwable.getClass().getName();
                String string3 = "android.os.DeadSystemException";
                boolean bl4 = Intrinsics.c(string2, string3);
                bl = true;
                if (bl4 || (bl2 = Intrinsics.c(string2, string3 = "android.os.DeadSystemRuntimeException"))) break;
                string2 = throwable.getMessage();
                if (string2 != null && ((bl4 = StringsKt.c0(string2, string3 = "DeadSystemException", false, n8 = 2, null)) || (bl3 = StringsKt.c0(string2, string3 = "DeadSystemRuntimeException", false, n8, null)))) {
                    return bl;
                }
                throwable = throwable.getCause();
            }
            return bl;
        }
        return false;
    }

    private final boolean m(Throwable stackTraceElementArray) {
        int n8;
        int n9;
        String string2;
        int n10 = stackTraceElementArray instanceof IllegalStateException;
        int n11 = 0;
        if (n10 == 0) {
            return false;
        }
        String string3 = stackTraceElementArray.getMessage();
        if (string3 != null && (n10 = StringsKt.c0(string3, string2 = "Cannot recycle a resource while it is still acquired", false, n9 = 2, null)) == (n8 = 1)) {
            stackTraceElementArray = ((IllegalStateException)stackTraceElementArray).getStackTrace();
            string3 = "getStackTrace(...)";
            Intrinsics.g(stackTraceElementArray, string3);
            n10 = stackTraceElementArray.length;
            for (int i8 = 0; i8 < n10; ++i8) {
                String string4 = stackTraceElementArray[i8].getClassName();
                Intrinsics.g(string4, "getClassName(...)");
                String string5 = "com.bumptech.glide";
                boolean bl = StringsKt.c0(string4, string5, false, n9, null);
                if (!bl) continue;
                n11 = n8;
                break;
            }
        }
        return n11 != 0;
    }

    private final boolean n(Throwable stackTraceElementArray) {
        while (stackTraceElementArray != null) {
            boolean bl = stackTraceElementArray instanceof NoClassDefFoundError;
            if (bl) {
                StackTraceElement[] stackTraceElementArray2 = stackTraceElementArray;
                stackTraceElementArray2 = ((NoClassDefFoundError)stackTraceElementArray).getStackTrace();
                String string2 = "getStackTrace(...)";
                Intrinsics.g(stackTraceElementArray2, string2);
                for (StackTraceElement stackTraceElement : stackTraceElementArray2) {
                    String string3 = stackTraceElement.getClassName();
                    String string4 = "getClassName(...)";
                    Intrinsics.g(string3, string4);
                    String string5 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl";
                    int n8 = 2;
                    boolean bl2 = StringsKt.W(string3, string5, false, n8, null);
                    if (!bl2) {
                        String object = stackTraceElement.getClassName();
                        Intrinsics.g(object, string4);
                        string3 = "com.google.android.gms.dynamite.";
                        boolean bl3 = StringsKt.W(object, string3, false, n8, null);
                        if (!bl3) {
                            continue;
                        }
                    }
                    return true;
                }
            }
            stackTraceElementArray = ((Throwable)stackTraceElementArray).getCause();
        }
        return false;
    }

    private final boolean o(Throwable throwable) {
        while (true) {
            String string2;
            int n8;
            boolean bl = false;
            if (throwable == null) break;
            String string3 = throwable.getMessage();
            if (string3 == null) {
                string3 = "";
            }
            if ((n8 = throwable instanceof SecurityException) != 0 && (bl = StringsKt.c0(string3, string2 = "Failed to find provider com.google.android.gsf.gservices", false, n8 = 2, null))) {
                return true;
            }
            throwable = throwable.getCause();
        }
        return false;
    }

    private final boolean p(Throwable object) {
        String string2;
        boolean bl;
        boolean bl2 = object instanceof ActivityNotFoundException;
        boolean bl3 = false;
        if (!bl2) {
            return false;
        }
        if ((object = ((Throwable)object).getMessage()) != null && (bl = StringsKt.c0((CharSequence)object, string2 = "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION", false, 2, null)) == (bl2 = true)) {
            bl3 = bl2;
        }
        return bl3;
    }

    private final boolean q(Throwable stackTraceElementArray) {
        while (stackTraceElementArray != null) {
            boolean bl = stackTraceElementArray instanceof NoClassDefFoundError;
            if (bl) {
                StackTraceElement[] stackTraceElementArray2 = stackTraceElementArray;
                stackTraceElementArray2 = ((NoClassDefFoundError)stackTraceElementArray).getStackTrace();
                String string2 = "getStackTrace(...)";
                Intrinsics.g(stackTraceElementArray2, string2);
                bl = this.r(stackTraceElementArray2);
                if (bl) {
                    return true;
                }
            }
            stackTraceElementArray = stackTraceElementArray.getCause();
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    private final boolean r(StackTraceElement[] var1_1) {
        var2_2 = var1_1.length;
        var3_3 = false;
        var4_4 = 0;
        var5_5 = false;
        var6_6 = false;
        while (true) {
            var7_7 = true;
            if (var4_4 >= var2_2) break;
            var8_8 = var1_1[var4_4];
            var9_9 = var8_8.getClassName();
            var10_10 = "getClassName(...)";
            Intrinsics.g(var9_9, var10_10);
            var11_11 = "com.google.android.gms.chimera.container.DynamiteLoaderImpl";
            var12_12 = 2;
            var13_13 = StringsKt.W(var9_9, var11_11, false, var12_12, null);
            if (var13_13) ** GOTO lbl-1000
            var9_9 = var8_8.getClassName();
            Intrinsics.g(var9_9, var10_10);
            var11_11 = "com.google.android.gms.dynamite.";
            var13_13 = StringsKt.W(var9_9, var11_11, false, var12_12, null);
            if (!var13_13) {
                var8_8 = var8_8.getClassName();
                Intrinsics.g(var8_8, var10_10);
                var9_9 = "com.google.android.gms.internal.measurement.";
                var14_14 = StringsKt.W((String)var8_8, var9_9, false, var12_12, null);
                if (var14_14) {
                    var6_6 = var7_7;
                }
            } else lbl-1000:
            // 2 sources

            {
                var5_5 = var7_7;
            }
            ++var4_4;
        }
        if (var5_5 && var6_6) {
            var3_3 = var7_7;
        }
        return var3_3;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h(Application var1_1) {
        synchronized (this) {
            block5: {
                block4: {
                    if (var1_1 != null) break block4;
                    try {
                        var1_1 = this.b;
                    }
                    catch (Throwable var1_2) {
                        break block5;
                    }
                }
                this.b = var1_1;
                var1_1 = Thread.getDefaultUncaughtExceptionHandler();
                if (var1_1 != this) ** GOTO lbl-1000
                return;
lbl-1000:
                // 1 sources

                {
                    this.a = var1_1;
                    Thread.setDefaultUncaughtExceptionHandler(this);
                    return;
                }
            }
            throw var1_2;
        }
    }

    public void uncaughtException(Thread object, Throwable object2) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        boolean bl4;
        Object object3;
        boolean bl5;
        CharSequence charSequence;
        boolean bl6;
        Intrinsics.h(object, "thread");
        Intrinsics.h(object2, "ex");
        Object object4 = a0.a;
        boolean n8 = ((a0)object4).h((Throwable)object2);
        if (!n8) {
            this.f((Throwable)object2);
        }
        boolean bl7 = object2 instanceof IOException;
        CharSequence charSequence2 = "error uncaughtException --- ";
        boolean bl8 = true;
        int n9 = 2;
        String string2 = "CrashHandler";
        if ((bl7 || (bl6 = object2 instanceof ExecutionException)) && (charSequence = ((Throwable)object2).getMessage()) != null && (bl5 = StringsKt.c0(charSequence, (CharSequence)(object3 = "Exception in CronetUrlRequest"), false, n9, null)) == bl8) {
            object = ((Throwable)object2).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)charSequence2);
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            Log.e(string2, (String)object);
            return;
        }
        boolean bl9 = this.l((Throwable)object2);
        if (bl9) {
            Log.e(string2, "Ignored system dead: DeadSystemException / DeadSystemRuntimeException in chain");
            return;
        }
        charSequence = ((Throwable)object2).toString();
        boolean bl10 = StringsKt.c0(charSequence, (CharSequence)(object3 = "CannotDeliverBroadcastException"), false, n9, null);
        if (bl10) {
            object = new StringBuilder();
            ((StringBuilder)object).append((String)charSequence2);
            ((StringBuilder)object).append(object2);
            object = ((StringBuilder)object).toString();
            Log.e(string2, (String)object);
            return;
        }
        int n10 = Build.VERSION.SDK_INT;
        int n11 = 27;
        if (n10 <= n11 && (bl4 = object2 instanceof IllegalArgumentException) && (charSequence = ((Throwable)object2).getMessage()) != null && (bl3 = StringsKt.W((String)charSequence, (String)(charSequence2 = "reportSizeConfigurations"), false, n9, null)) == bl8) {
            Log.w(string2, "Ignored system bug: reportSizeConfigurations on Android 7/8");
            return;
        }
        boolean bl11 = this.o((Throwable)object2);
        n11 = this.q((Throwable)object2) ? 1 : 0;
        boolean bl12 = this.n((Throwable)object2);
        String string3 = " - ";
        if (bl11 || n11 != 0 || bl12) {
            boolean bl13;
            object3 = Looper.getMainLooper().getThread();
            if (object != object3) {
                object = lg.a.a;
                object4 = object2.getClass().getSimpleName();
                object2 = ((Throwable)object2).getMessage();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("Ignored GMS Dynamite worker exception: ");
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object2);
                object2 = ((StringBuilder)charSequence).toString();
                ((a$a)object).x(string2, (String)object2, bl8);
                return;
            }
            if ((bl11 || n11 != 0) && (bl13 = this.i())) {
                this.g();
            }
        }
        if (bl2 = this.k((Throwable)object2)) {
            this.f((Throwable)object2);
            object = ((Thread)object).getName();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append("CursorWindowAllocationException swallowed, thread=");
            ((StringBuilder)object4).append((String)object);
            object = ((StringBuilder)object4).toString();
            Log.e(string2, (String)object, (Throwable)object2);
            return;
        }
        boolean bl14 = this.m((Throwable)object2);
        if (bl14) {
            object = ((Throwable)object2).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Ignored Glide ResourceRecycler race condition on Android 15+: ");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            Log.w(string2, (String)object);
            return;
        }
        boolean bl15 = this.j((Throwable)object2);
        if (bl15) {
            object = ((Throwable)object2).getMessage();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("Ignored OEM SystemUI bad notification crash: ");
            ((StringBuilder)object2).append((String)object);
            object = ((StringBuilder)object2).toString();
            Log.w(string2, (String)object);
            return;
        }
        boolean bl16 = object2 instanceof IllegalArgumentException;
        if (bl16 && (charSequence = ((Throwable)object2).getMessage()) != null && (bl = StringsKt.c0(charSequence, charSequence2 = "Activity client record must not be null", false, n9, null)) == bl8) {
            Log.w(string2, "Ignored system race: Activity client record must not be null (TopResumedActivityChangeItem)");
            return;
        }
        boolean bl17 = this.p((Throwable)object2);
        if (bl17) {
            Log.w(string2, "Ignored ActivityNotFoundException: MANAGE_ALL_FILES_ACCESS_PERMISSION not available on this device (TV?)");
            return;
        }
        boolean bl18 = ((a0)object4).i((Thread)object, (Throwable)object2);
        if (bl18) {
            ((a0)object4).g((Throwable)object2);
            object4 = lg.a.a;
            charSequence = object2.getClass().getSimpleName();
            object2 = ((Throwable)object2).getMessage();
            object = ((Thread)object).getName();
            charSequence2 = new StringBuilder();
            ((StringBuilder)charSequence2).append("Ignored background storage exception: ");
            ((StringBuilder)charSequence2).append((String)charSequence);
            ((StringBuilder)charSequence2).append(string3);
            ((StringBuilder)charSequence2).append((String)object2);
            ((StringBuilder)charSequence2).append(", thread=");
            ((StringBuilder)charSequence2).append((String)object);
            object = ((StringBuilder)charSequence2).toString();
            ((a$a)object4).x(string2, (String)object, false);
            return;
        }
        object4 = this.a;
        if (object4 != null) {
            object4.uncaughtException((Thread)object, (Throwable)object2);
        }
    }
}

