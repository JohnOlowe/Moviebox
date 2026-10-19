package com.transsion.subroom.app;

import ak.a0;
import ak.h;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import androidx.work.WorkManager;
import androidx.work.b;
import com.blankj.utilcode.util.t;
import com.tencent.tinker.entry.DefaultApplicationLike;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.baselib.config.CrashHandler;
import com.transsion.baselib.net.AppLifeStatusInterceptor;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.startup.StartupManager;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.startup.pref.consume.c;
import java.util.concurrent.atomic.AtomicBoolean;
import ko.l0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import nh.n;
import sm.f;
import zt.e;
import zt.g;
import zt.i;
import zt.j;
import zt.k;
import zt.l;
import zt.m;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 52\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00016B9\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0019\u0010\u001f\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u0014J\u0017\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u0007H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020%8\u0002XD¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u0010/\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0014\u00104\u001a\u0002018VX\u0004¢\u0006\u0006\u001a\u0004\b2\u00103¨\u00067"}, d2 = {"Lcom/transsion/subroom/app/SubRoomAppLike;", "Lcom/tencent/tinker/entry/DefaultApplicationLike;", "Landroid/content/ComponentCallbacks2;", "Landroidx/work/b$c;", "Lnh/n;", "Landroid/app/Application;", "app", "", "tinkerFlags", "", "tinkerLoadVerifyFlag", "", "applicationStartElapsedTime", "applicationStartMillisTime", "Landroid/content/Intent;", "tinkerResultIntent", "<init>", "(Landroid/app/Application;IZJJLandroid/content/Intent;)V", "", "applyHotfixConfig", "()V", "applyHotfixConfigInternal", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onDisconnected", "Landroid/content/Context;", "base", "onBaseContextAttached", "(Landroid/content/Context;)V", "onCreate", "level", "onTrimMemory", "(I)V", "", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hotfixConfigApplying", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hotfixConfigApplied", "Z", "isMainProcess$delegate", "Lkotlin/Lazy;", "isMainProcess", "()Z", "Landroidx/work/b;", "getWorkManagerConfiguration", "()Landroidx/work/b;", "workManagerConfiguration", "Companion", "a", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class SubRoomAppLike extends DefaultApplicationLike implements ComponentCallbacks2, androidx.work.b$c, n {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private final String TAG = "SubRoomAppLike";
    private volatile boolean hotfixConfigApplied;
    private final AtomicBoolean hotfixConfigApplying = new AtomicBoolean(false);
    private final Lazy isMainProcess$delegate = LazyKt.b(new e());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Function0 k() {
            return new i();
        }

        /* access modifiers changed from: private */
        public static final boolean l() {
            String str;
            Boolean m12;
            ConfigBean c11 = f.c.a().c("brandwidth_redundancy_on", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getBrandWidthRedundancyOn API: ");
            sb2.append(str);
            if (str == null || str.length() == 0 || (m12 = StringsKt.m1(str)) == null) {
                return false;
            }
            return m12.booleanValue();
        }

        /* access modifiers changed from: private */
        public final Function0 m() {
            return new l();
        }

        /* access modifiers changed from: private */
        public static final int n() {
            String str;
            Integer v11;
            ConfigBean c11 = f.c.a().c("sa_player_max_buffer_time", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getPlayerBufferingTime API: ");
            sb2.append(str);
            if (str == null || str.length() == 0 || (v11 = StringsKt.v(str)) == null) {
                return 20000;
            }
            return v11.intValue();
        }

        /* access modifiers changed from: private */
        public final Function0 o() {
            return new j();
        }

        /* access modifiers changed from: private */
        public static final boolean p() {
            String str;
            ConfigBean c11 = f.c.a().c("player_async", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            return Intrinsics.c(str, "false");
        }

        /* access modifiers changed from: private */
        public final Function0 q() {
            return new k();
        }

        /* access modifiers changed from: private */
        public static final boolean r() {
            return !h.a.a();
        }

        /* access modifiers changed from: private */
        public final Function0 s() {
            return new m();
        }

        /* access modifiers changed from: private */
        public static final int t() {
            String str;
            ConfigBean c11 = f.c.a().c("sb_player_type", true);
            if (c11 != null) {
                str = c11.getValue();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                return 1;
            }
            Integer v11 = StringsKt.v(str);
            if (v11 != null) {
                return v11.intValue();
            }
            return 0;
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubRoomAppLike(Application application, int i11, boolean z10, long j11, long j12, Intent intent) {
        super(application, i11, z10, j11, j12, intent);
        Intrinsics.h(application, "app");
    }

    /* access modifiers changed from: private */
    public static final void _get_workManagerConfiguration_$lambda$3(Throwable th2) {
        Intrinsics.h(th2, "throwable");
        a0.a.f(th2);
    }

    private final void applyHotfixConfig() {
        if (!this.hotfixConfigApplying.compareAndSet(false, true)) {
            lg.a.a.f(lg.a.a, this.TAG, "applyHotfixConfig already running, skip", false, 4, (Object) null);
            return;
        }
        try {
            applyHotfixConfigInternal();
        } finally {
            this.hotfixConfigApplying.set(false);
        }
    }

    private final void applyHotfixConfigInternal() {
        lg.a.a.f(lg.a.a, this.TAG, "applyHotfixConfig start", false, 4, (Object) null);
        qu.b.a();
        if (ou.a.s().I()) {
            nu.h.t(getApplication(), zt.a.a.a());
            this.hotfixConfigApplied = true;
        }
    }

    private final boolean isMainProcess() {
        return ((Boolean) this.isMainProcess$delegate.getValue()).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final boolean isMainProcess_delegate$lambda$1() {
        return t.e();
    }

    /* access modifiers changed from: private */
    public static final void onConnected$lambda$0(SubRoomAppLike subRoomAppLike) {
        subRoomAppLike.applyHotfixConfig();
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$2(SubRoomAppLike subRoomAppLike) {
        subRoomAppLike.applyHotfixConfig();
    }

    public b getWorkManagerConfiguration() {
        androidx.work.b$a x10 = new androidx.work.b$a().x(4);
        String packageName = getApplication().getPackageName();
        Intrinsics.g(packageName, "getPackageName(...)");
        return x10.v(packageName).w(new zt.h()).a();
    }

    public void onBaseContextAttached(Context context) {
        ou.a.H(ou.a$b.z(ou.a.s()).H("v8").t("ps").s());
        nu.h.k(context, 10000);
        nu.h.u(this);
        super.onBaseContextAttached(context);
        StartupManager.g.a().A(context);
        c.a.j();
        com.transsion.baselib.net.f.a.c();
    }

    public void onConnected() {
        nh.n$a.a(this);
    }

    public void onCreate() {
        super.onCreate();
        CrashHandler.c.a().h(getApplication());
        CrashGuard.a.b();
        if (isMainProcess()) {
            // Asset + saved matches only. Network/bootstrap work is not a launch prerequisite.
            hx.DownloadHistoryManager.loadLocalHistoryAsync(getApplication(), null);
            zt.c cVar = zt.c.a;
            Application application = getApplication();
            Intrinsics.g(application, "getApplication(...)");
            cVar.a(application);
            androidx.work.WorkManager$a aVar = WorkManager.a;
            Application application2 = getApplication();
            Intrinsics.g(application2, "getApplication(...)");
            aVar.b(application2, getWorkManagerConfiguration());
            l0 l0Var = l0.a;
            a aVar2 = Companion;
            l0Var.F(aVar2.q());
            l0Var.C(aVar2.o());
            l0Var.G(aVar2.s());
            l0Var.E(aVar2.m());
            int j11 = l0Var.j();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("getPlayerBufferingTimeRequest: ");
            sb2.append(j11);
            l0Var.D(aVar2.k());
            boolean i11 = l0Var.i();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("getBrandWidthRedundancyOnRequest: ");
            sb3.append(i11);
            xg.e eVar = xg.e.a;
            eVar.a(new com.transsion.baselib.net.i());
            eVar.a(new AppLifeStatusInterceptor());
            CacheIpPool.a.o("api6.aoneroom.com");
            StartupManager a11 = StartupManager.g.a();
            Application application3 = getApplication();
            Intrinsics.g(application3, "getApplication(...)");
            a11.c0(application3);
            AppStartReport appStartReport = AppStartReport.a;
            appStartReport.l("startup_mgr_init");
            nh.m mVar = nh.m.a;
            mVar.l(this);
            Application application4 = getApplication();
            Intrinsics.g(application4, "getApplication(...)");
            if (mVar.j(application4)) {
                new Handler(Looper.getMainLooper()).postDelayed(new zt.f(this), 10000);
            }
            if (!com.transsion.baselib.report.launch.b.a.b().getBoolean("dark_mode_follow_sys", false)) {
                androidx.appcompat.app.f.O(2);
            }
            getApplication().registerActivityLifecycleCallbacks(com.transsion.baselib.report.l.a);
            appStartReport.l("app_create_init");
        } else {
            StartupManager a12 = StartupManager.g.a();
            Application application5 = getApplication();
            Intrinsics.g(application5, "getApplication(...)");
            a12.V(application5);
        }
        AppStartReport.a.f(new AppStartDotState(AppStartDotState.APP_END, 0, 2, (DefaultConstructorMarker) null));
        com.transsion.baseui.activity.k.b((String) null, 1, (Object) null);
    }

    public void onTrimMemory(int i11) {
        StartupManager.g.a().j0(i11, isMainProcess());
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        if (!this.hotfixConfigApplied) {
            new Handler(Looper.getMainLooper()).postDelayed(new g(this), 10000);
        }
    }

    public void onDisconnected() {
    }
}
