package com.transsion.baselib.config;

import ak.a0;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import com.transsion.baselib.report.l;
import java.io.IOException;
import java.lang.Thread;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class CrashHandler implements Thread.UncaughtExceptionHandler {

    /* renamed from: c  reason: collision with root package name */
    public static final a f1592c = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Lazy f1593d = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new a());

    /* renamed from: a  reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f1594a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Application f1595b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CrashHandler a() {
            return (CrashHandler) CrashHandler.f1593d.getValue();
        }

        private a() {
        }
    }

    private CrashHandler() {
    }

    /* access modifiers changed from: private */
    public static final CrashHandler b() {
        return new CrashHandler();
    }

    private final boolean e(Context context) {
        int i11;
        SharedPreferences sharedPreferences = context.getSharedPreferences("gms_crash_restart", 0);
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - sharedPreferences.getLong("last_restart_at", 0) <= 900000) {
            i11 = sharedPreferences.getInt("restart_count", 0);
        } else {
            i11 = 0;
        }
        if (i11 >= 1) {
            return false;
        }
        return sharedPreferences.edit().putLong("last_restart_at", currentTimeMillis).putInt("restart_count", i11 + 1).commit();
    }

    private final void f(Throwable th2) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new CrashHandler$dumpExceptionsToSDCard$1(this, th2, (Continuation<? super CrashHandler$dumpExceptionsToSDCard$1>) null), 3, (Object) null);
    }

    private final void g() {
        Object obj;
        Application application = this.f1595b;
        if (application != null) {
            if (!e(application)) {
                lg.a.f27369a.x("CrashHandler", "Skip GMS crash restart because the restart limit was reached", true);
                return;
            }
            Intent launchIntentForPackage = application.getPackageManager().getLaunchIntentForPackage(application.getPackageName());
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268468224);
                try {
                    Result.Companion companion = Result.Companion;
                    l.f1671a.l();
                    application.startActivity(launchIntentForPackage);
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    obj = Result.m1constructorimpl(Unit.f74408a);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.m1constructorimpl(ResultKt.a(th2));
                }
                Throwable r02 = Result.m4exceptionOrNullimpl(obj);
                if (r02 != null) {
                    lg.a.f27369a.h("CrashHandler", "Failed to restart after GMS crash", r02, true);
                }
            }
        }
    }

    private final boolean i() {
        Object obj;
        boolean z10 = false;
        if (this.f1595b == null) {
            return false;
        }
        if (!l.f1671a.q()) {
            return true;
        }
        try {
            Result.Companion companion = Result.Companion;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance <= 100) {
                z10 = true;
            }
            obj = Result.m1constructorimpl(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        if (Result.m4exceptionOrNullimpl(obj) != null) {
            obj = Boolean.FALSE;
        }
        return ((Boolean) obj).booleanValue();
    }

    private final boolean j(Throwable th2) {
        String message;
        if (Intrinsics.c(th2.getClass().getName(), "android.app.RemoteServiceException") && (message = th2.getMessage()) != null && StringsKt.c0(message, "Bad notification", false, 2, (Object) null) && StringsKt.c0(message, "ConcurrentModificationException", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    private final boolean k(Throwable th2) {
        while (th2 != null) {
            if (Intrinsics.c(th2.getClass().getName(), "android.database.CursorWindowAllocationException")) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private final boolean l(Throwable th2) {
        while (th2 != null) {
            String name = th2.getClass().getName();
            if (Intrinsics.c(name, "android.os.DeadSystemException") || Intrinsics.c(name, "android.os.DeadSystemRuntimeException")) {
                return true;
            }
            String message = th2.getMessage();
            if (message != null && (StringsKt.c0(message, "DeadSystemException", false, 2, (Object) null) || StringsKt.c0(message, "DeadSystemRuntimeException", false, 2, (Object) null))) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private final boolean m(Throwable th2) {
        String message;
        if (!(th2 instanceof IllegalStateException) || (message = th2.getMessage()) == null || !StringsKt.c0(message, "Cannot recycle a resource while it is still acquired", false, 2, (Object) null)) {
            return false;
        }
        StackTraceElement[] stackTrace = ((IllegalStateException) th2).getStackTrace();
        Intrinsics.g(stackTrace, "getStackTrace(...)");
        for (StackTraceElement className : stackTrace) {
            String className2 = className.getClassName();
            Intrinsics.g(className2, "getClassName(...)");
            if (StringsKt.c0(className2, "com.bumptech.glide", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean n(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof NoClassDefFoundError) {
                StackTraceElement[] stackTrace = ((NoClassDefFoundError) th2).getStackTrace();
                Intrinsics.g(stackTrace, "getStackTrace(...)");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    String className = stackTraceElement.getClassName();
                    Intrinsics.g(className, "getClassName(...)");
                    if (StringsKt.W(className, "com.google.android.gms.chimera.container.DynamiteLoaderImpl", false, 2, (Object) null)) {
                        return true;
                    }
                    String className2 = stackTraceElement.getClassName();
                    Intrinsics.g(className2, "getClassName(...)");
                    if (StringsKt.W(className2, "com.google.android.gms.dynamite.", false, 2, (Object) null)) {
                        return true;
                    }
                }
                continue;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private final boolean o(Throwable th2) {
        while (th2 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            if ((th2 instanceof SecurityException) && StringsKt.c0(message, "Failed to find provider com.google.android.gsf.gservices", false, 2, (Object) null)) {
                return true;
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private final boolean p(Throwable th2) {
        String message;
        if ((th2 instanceof ActivityNotFoundException) && (message = th2.getMessage()) != null && StringsKt.c0(message, "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }

    private final boolean q(Throwable th2) {
        while (th2 != null) {
            if (th2 instanceof NoClassDefFoundError) {
                StackTraceElement[] stackTrace = ((NoClassDefFoundError) th2).getStackTrace();
                Intrinsics.g(stackTrace, "getStackTrace(...)");
                if (r(stackTrace)) {
                    return true;
                }
            }
            th2 = th2.getCause();
        }
        return false;
    }

    private final boolean r(StackTraceElement[] stackTraceElementArr) {
        boolean z10 = false;
        boolean z11 = false;
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Intrinsics.g(className, "getClassName(...)");
            if (!StringsKt.W(className, "com.google.android.gms.chimera.container.DynamiteLoaderImpl", false, 2, (Object) null)) {
                String className2 = stackTraceElement.getClassName();
                Intrinsics.g(className2, "getClassName(...)");
                if (!StringsKt.W(className2, "com.google.android.gms.dynamite.", false, 2, (Object) null)) {
                    String className3 = stackTraceElement.getClassName();
                    Intrinsics.g(className3, "getClassName(...)");
                    if (StringsKt.W(className3, "com.google.android.gms.internal.measurement.", false, 2, (Object) null)) {
                        z11 = true;
                    }
                }
            }
            z10 = true;
        }
        if (!z10 || !z11) {
            return false;
        }
        return true;
    }

    public final synchronized void h(Application application) {
        if (application == null) {
            try {
                application = this.f1595b;
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        this.f1595b = application;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != this) {
            this.f1594a = defaultUncaughtExceptionHandler;
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    public void uncaughtException(Thread thread, Throwable th2) {
        String message;
        String message2;
        String message3;
        Intrinsics.h(thread, "thread");
        Intrinsics.h(th2, "ex");
        a0 a0Var = a0.f50085a;
        if (!a0Var.h(th2)) {
            f(th2);
        }
        if (((th2 instanceof IOException) || (th2 instanceof ExecutionException)) && (message3 = th2.getMessage()) != null && StringsKt.c0(message3, "Exception in CronetUrlRequest", false, 2, (Object) null)) {
            String message4 = th2.getMessage();
            Log.e("CrashHandler", "error uncaughtException --- " + message4);
        } else if (l(th2)) {
            Log.e("CrashHandler", "Ignored system dead: DeadSystemException / DeadSystemRuntimeException in chain");
        } else if (StringsKt.c0(th2.toString(), "CannotDeliverBroadcastException", false, 2, (Object) null)) {
            Log.e("CrashHandler", "error uncaughtException --- " + th2);
        } else if (Build.VERSION.SDK_INT > 27 || !(th2 instanceof IllegalArgumentException) || (message2 = th2.getMessage()) == null || !StringsKt.W(message2, "reportSizeConfigurations", false, 2, (Object) null)) {
            boolean o11 = o(th2);
            boolean q11 = q(th2);
            boolean n11 = n(th2);
            if (o11 || q11 || n11) {
                if (thread != Looper.getMainLooper().getThread()) {
                    a.C0299a aVar = lg.a.f27369a;
                    String simpleName = th2.getClass().getSimpleName();
                    String message5 = th2.getMessage();
                    aVar.x("CrashHandler", "Ignored GMS Dynamite worker exception: " + simpleName + " - " + message5, true);
                    return;
                } else if ((o11 || q11) && i()) {
                    g();
                }
            }
            if (k(th2)) {
                f(th2);
                String name = thread.getName();
                Log.e("CrashHandler", "CursorWindowAllocationException swallowed, thread=" + name, th2);
            } else if (m(th2)) {
                String message6 = th2.getMessage();
                Log.w("CrashHandler", "Ignored Glide ResourceRecycler race condition on Android 15+: " + message6);
            } else if (j(th2)) {
                String message7 = th2.getMessage();
                Log.w("CrashHandler", "Ignored OEM SystemUI bad notification crash: " + message7);
            } else if ((th2 instanceof IllegalArgumentException) && (message = th2.getMessage()) != null && StringsKt.c0(message, "Activity client record must not be null", false, 2, (Object) null)) {
                Log.w("CrashHandler", "Ignored system race: Activity client record must not be null (TopResumedActivityChangeItem)");
            } else if (p(th2)) {
                Log.w("CrashHandler", "Ignored ActivityNotFoundException: MANAGE_ALL_FILES_ACCESS_PERMISSION not available on this device (TV?)");
            } else if (a0Var.i(thread, th2)) {
                a0Var.g(th2);
                a.C0299a aVar2 = lg.a.f27369a;
                String simpleName2 = th2.getClass().getSimpleName();
                String message8 = th2.getMessage();
                String name2 = thread.getName();
                aVar2.x("CrashHandler", "Ignored background storage exception: " + simpleName2 + " - " + message8 + ", thread=" + name2, false);
            } else {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f1594a;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th2);
                }
            }
        } else {
            Log.w("CrashHandler", "Ignored system bug: reportSizeConfigurations on Android 7/8");
        }
    }
}
