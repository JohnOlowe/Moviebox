package com.transsion.subroom.app;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;
import com.transsion.baselib.report.launch.b;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u0004H ¢\u0006\u0004\b\u0006\u0010\u0003J\u0010\u0010\b\u001a\u00020\u0007H ¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\fR*\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078\u0006@BX\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0012\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/transsion/subroom/app/CrashGuard;", "", "<init>", "()V", "", "d", "nativeInstall", "", "nCheckEnv", "()I", "b", "", "Z", "libraryLoaded", "c", "installed", "value", "I", "getEnvState", "getEnvState$annotations", "envState", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class CrashGuard {

    /* renamed from: a  reason: collision with root package name */
    public static final CrashGuard a = new CrashGuard();

    /* renamed from: b  reason: collision with root package name */
    private static boolean b;

    /* renamed from: c  reason: collision with root package name */
    private static boolean c;

    /* renamed from: d  reason: collision with root package name */
    private static int d = -1;

    private CrashGuard() {
    }

    /* access modifiers changed from: private */
    public static final void c() {
        a.d();
    }

    private final void d() {
        try {
            nativeInstall();
            c = true;
        } catch (Throwable th2) {
            Log.e("signalGuard", "install error: " + th2);
        }
    }

    private final native int nCheckEnv();

    @JvmStatic
    private static final native void nativeInstall();

    public final void b() {
        if (!b) {
            try {
                System.loadLibrary("or_signal");
                b = true;
                try {
                    d = nCheckEnv();
                    com.transsion.baselib.report.launch.b.a.b().putInt("s_env", d);
                } catch (Throwable th2) {
                    Log.e("signalGuard", "nCheckEnv error: " + th2);
                }
                d();
                Handler handler = new Handler(Looper.getMainLooper());
                for (Object item : CollectionsKt.o(new Long[]{300L, 1000L, 5000L, Long.valueOf(MBInterstitialActivity.WEB_LOAD_TIME)})) {
                    Number longValue = (Number) item;
                    handler.postDelayed(new zt.b(), longValue.longValue());
                }
            } catch (Throwable th3) {
                Log.e("signalGuard", "loadLibrary error: " + th3);
            }
        }
    }
}
