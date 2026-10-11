/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import ak.t;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.util.Log;
import bh.b$a;
import ck.u;
import com.bumptech.glide.Glide;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVLogLevel;
import com.therouter.TheRouter;
import com.therouter.router.NavigatorKt;
import com.tn.lib.logger.xlog.LogType;
import com.tn.lib.net.cons.PrefetchDnsUrls;
import com.tn.lib.net.dns.or.CacheIpPool;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.config.WorkMode;
import com.transsion.baselib.config.CrashHandler;
import com.transsion.baselib.locale.LocaleChangedHelper;
import com.transsion.baselib.report.AppPeriodReport;
import com.transsion.baselib.report.l;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.widget.BaseLoadMoreView;
import com.transsion.fissionapi.IFissionProvider;
import com.transsion.img.BuildInfo;
import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.spwaitkiller.DefaultHiddenApiExempter;
import com.transsion.startup.StartupManager$a;
import com.transsion.startup.StartupManager$b;
import com.transsion.startup.StartupManager$c;
import com.transsion.startup.StartupManager$coldBootStage$1;
import com.transsion.startup.StartupManager$coldBootStage$2;
import com.transsion.startup.StartupManager$d;
import com.transsion.startup.StartupManager$e;
import com.transsion.startup.StartupManager$f;
import com.transsion.startup.StartupManager$g;
import com.transsion.startup.StartupManager$h;
import com.transsion.startup.StartupManager$i;
import com.transsion.startup.StartupManager$initFirebaseConfig$1$1;
import com.transsion.startup.StartupManager$scheduleDelayTask$1;
import com.transsion.startup.StartupManager$startupNetworkProbe$1;
import com.transsion.startup.b;
import com.transsion.startup.d;
import com.transsion.startup.e;
import com.transsion.startup.f;
import com.transsion.startup.pref.anr.a;
import com.transsion.startup.pref.anr.c;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.version.update.UpdateManager;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import com.wecloud.load.lib.DySoLoadManager;
import com.wecloud.load.lib.StProbeIntegration;
import com.wecloud.load.lib.j$a;
import hh.c$a;
import io.reactivex.rxjava3.core.n;
import io.reactivex.rxjava3.core.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z;
import lg.a$a;
import nh.m;
import nh.n$a;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import org.json.JSONArray;
import r6.j;

public final class StartupManager
implements dz.a,
nh.n {
    public static final StartupManager$a g;
    private static final Lazy h;
    private boolean a;
    private final List b;
    private Application c;
    private final Lazy d;
    private final Lazy e;
    private final n0 f;

    static {
        Object object;
        g = object = new StartupManager$a(null);
        object = LazyThreadSafetyMode.SYNCHRONIZED;
        b b9 = new b();
        h = LazyKt.a((LazyThreadSafetyMode)((Object)object), b9);
    }

    public StartupManager() {
        Object object = new ArrayList();
        this.b = object;
        object = new com.transsion.startup.c();
        this.d = object = LazyKt.b((Function0)object);
        object = new d();
        this.e = object = LazyKt.b((Function0)object);
        object = y0.b();
        z z8 = l2.b(null, 1, null);
        this.f = object = o0.a(((AbstractCoroutineContextElement)object).plus(z8));
    }

    private final void B() {
        com.transsion.baselib.report.launch.b b9 = com.transsion.baselib.report.launch.b.a;
        Object object = b9.b();
        String string2 = "current_env";
        String string3 = "release";
        object = ((MMKV)object).getString(string2, string3);
        boolean bl = Intrinsics.c(object, string3) ^ true;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("env=");
        stringBuilder.append((String)object);
        String string4 = "  ";
        stringBuilder.append(string4);
        stringBuilder.append(bl);
        boolean bl2 = Intrinsics.c(object, string3);
        if (!bl2) {
            object = this.c;
            if (object == null) {
                Intrinsics.z("app");
                bl2 = false;
                object = null;
            }
            this.C((Context)object);
        }
        b9.b().putString(string2, string3);
    }

    private final void C(Context object) {
        com.blankj.utilcode.util.f.a();
        com.blankj.utilcode.util.f.b();
        com.blankj.utilcode.util.f.c();
        com.blankj.utilcode.util.f.d();
        object = object != null ? ((Context)object).getFilesDir() : null;
        com.blankj.utilcode.util.n.c((File)object);
        Log.e("StartupManager", "clear");
        System.exit(0);
        object = new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
        throw object;
    }

    private final void D() {
        this.Y();
        AppStartReport appStartReport = AppStartReport.a;
        appStartReport.l("route_init");
        this.R();
        this.b0();
        this.S();
        appStartReport.l("mini_init");
        this.N();
        Object object = AppPeriodReport.a;
        ((AppPeriodReport)object).b();
        u.a.a();
        com.transsion.baselib.locale.d.f.e();
        Object object2 = LocaleChangedHelper.a;
        Object object3 = this.c;
        String string2 = "app";
        if (object3 == null) {
            Intrinsics.z(string2);
            object3 = null;
        }
        ((LocaleChangedHelper)object2).b((Context)object3);
        object2 = this.c;
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        qk.a.b((Context)object2);
        object2 = "core_init";
        appStartReport.l((String)object2);
        object3 = this.c;
        if (object3 == null) {
            Intrinsics.z(string2);
            object3 = null;
        }
        com.google.firebase.f.q((Context)object3);
        Object object4 = o0.a(y0.a());
        SuspendLambda suspendLambda = new StartupManager$coldBootStage$1(this, null);
        int n8 = 3;
        com.transsion.baselib.report.j j8 = null;
        Object object5 = null;
        i.d((n0)object4, null, null, suspendLambda, n8, null);
        object3 = y0.b();
        object4 = o0.a((CoroutineContext)object3);
        suspendLambda = new StartupManager$coldBootStage$2(this, null);
        i.d((n0)object4, null, null, suspendLambda, n8, null);
        this.B();
        ((AppPeriodReport)object).b();
        this.J();
        m.a.l(this);
        object4 = FileDownloadTaskManager.a;
        object = this.c;
        if (object == null) {
            Intrinsics.z(string2);
            object5 = null;
        } else {
            object5 = object;
        }
        j8 = new com.transsion.baselib.report.j();
        ((FileDownloadTaskManager)object4).j((Application)object5, false, false, false, j8, "wefeed-mobile-bff");
        appStartReport.l((String)object2);
    }

    private static final com.transsion.startup.a E() {
        return (com.transsion.startup.a)zg.c.e.a().h(com.transsion.startup.a.class);
    }

    private final String F(List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            int n8;
            object = new StringBuilder();
            Object object2 = list2;
            object2 = ((Iterable)list2).iterator();
            int n9 = 0;
            String string2 = null;
            while ((n8 = object2.hasNext()) != 0) {
                Object object3 = object2.next();
                int n10 = n9 + 1;
                if (n9 < 0) {
                    CollectionsKt.u();
                }
                object3 = (String)object3;
                ((StringBuilder)object).append((String)object3);
                n8 = list2.size() + -1;
                string2 = n9 == n8 ? "" : ",";
                ((StringBuilder)object).append(string2);
                n9 = n10;
            }
            return ((StringBuilder)object).toString();
        }
        return null;
    }

    private final com.transsion.startup.a G() {
        return (com.transsion.startup.a)this.e.getValue();
    }

    private final yt.a H() {
        return (yt.a)this.d.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void I() {
        Throwable throwable3;
        Object object;
        block11: {
            String string2;
            int n8;
            com.transsion.baselib.report.j j8;
            Object object2;
            String string3;
            Object object3;
            Object object4;
            block10: {
                Object object5;
                block9: {
                    block12: {
                        Throwable throwable22;
                        block8: {
                            block7: {
                                block6: {
                                    boolean bl;
                                    object4 = "app";
                                    object = bh.a.a.c();
                                    object5 = "";
                                    if (object != null && (object = ((MMKV)object).getString((String)(object3 = "sp_code"), (String)object5)) != null) {
                                        object5 = object;
                                    }
                                    if (bl = TextUtils.isEmpty((CharSequence)object5)) {
                                        object = ih.b.a;
                                        object5 = ((ih.b)object).o();
                                    }
                                    string3 = object5;
                                    bl = false;
                                    object = null;
                                    try {
                                        object5 = Result.Companion;
                                        object5 = this.c;
                                        if (object5 != null) break block6;
                                        Intrinsics.z((String)object4);
                                        object2 = null;
                                        break block7;
                                    }
                                    catch (Throwable throwable22) {
                                        break block8;
                                    }
                                }
                                object2 = object5;
                            }
                            j8 = new com.transsion.baselib.report.j();
                            n8 = 0;
                            object3 = this;
                            string2 = string3;
                            this.Z((Application)object2, false, j8, string3, false);
                            object5 = Unit.a;
                            Result.constructor-impl(object5);
                            break block12;
                        }
                        object3 = Result.Companion;
                        object5 = ResultKt.a(throwable22);
                        Result.constructor-impl(object5);
                    }
                    try {
                        object3 = hj.i.a;
                        object5 = this.c;
                        if (object5 != null) break block9;
                        Intrinsics.z((String)object4);
                        object2 = null;
                        break block10;
                    }
                    catch (Throwable throwable3) {
                        break block11;
                    }
                }
                object2 = object5;
            }
            j8 = new com.transsion.baselib.report.j();
            string2 = "Oneroom";
            n8 = 2337;
            ((hj.i)object3).k((Application)object2, false, j8, string2, n8, false, string3, false);
            object4 = Unit.a;
            Result.constructor-impl(object4);
            return;
        }
        object = Result.Companion;
        Object object6 = ResultKt.a(throwable3);
        Result.constructor-impl(object6);
    }

    private final void J() {
        l l8 = l.a;
        StartupManager$c startupManager$c = new StartupManager$c(this);
        l8.g(startupManager$c);
    }

    private final void K() {
        com.transsion.baselib.report.e e9 = com.transsion.baselib.report.e.a;
        e9.q();
        e9.p(true);
        this.L();
    }

    private final void L() {
        Object object = com.transsion.baselib.config.e.c.a();
        Object object2 = new e(this);
        ((com.transsion.baselib.config.e)object).e((Function2)object2);
        object = CrashHandler.c.a();
        object2 = this.c;
        if (object2 == null) {
            Intrinsics.z("app");
            object2 = null;
        }
        ((CrashHandler)object).h((Application)object2);
    }

    private static final Unit M(StartupManager startupManager, boolean bl, com.google.firebase.remoteconfig.a a9) {
        Object object = "remoteConfig";
        Intrinsics.h(a9, (String)object);
        if (bl) {
            object = o0.a(y0.b());
            bl = false;
            StartupManager$initFirebaseConfig$1$1 startupManager$initFirebaseConfig$1$1 = new StartupManager$initFirebaseConfig$1$1(startupManager, a9, null);
            int n8 = 3;
            i.d((n0)object, null, null, startupManager$initFirebaseConfig$1$1, n8, null);
        }
        return Unit.a;
    }

    private final void N() {
        com.transsnet.flow.event.b b9 = com.transsnet.flow.event.b.a;
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        b9.c(application);
    }

    private final void O() {
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        WorkMode workMode = WorkMode.MODE_ONLINE;
        GateWaySdk.init(application, "4U01pxRu278GqCZKY9", workMode);
    }

    private final void P() {
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        Glide.with(application);
    }

    private final void Q(boolean bl) {
        yt.a a9 = this.H();
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        a9.a(application, bl);
    }

    private final void R() {
        mg.c$a c$a = mg.c.a;
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        LogType logType = LogType.TYPE_XLOG;
        mg.c$a.g(c$a, application, logType, false, null, 0L, 24, null);
    }

    private final void S() {
        uj.a a9 = uj.a.a;
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        a9.a(application);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void T() {
        Throwable throwable2;
        block3: {
            Object object;
            Object object2;
            block2: {
                try {
                    object2 = lg.a.a;
                    object = "ShortTv";
                    String string2 = "initShortTv";
                    int n8 = 4;
                    boolean bl = false;
                    Object var6_11 = null;
                    a$a.f((a$a)object2, (String)object, string2, false, n8, null);
                    object2 = IPostDetailApi.class;
                    object = null;
                    object = new Object[]{};
                    object2 = TheRouter.d((Class)object2, object);
                    object2 = (IPostDetailApi)object2;
                    if (object2 == null) return;
                    object = this.c;
                    if (object != null) break block2;
                    object = "app";
                    Intrinsics.z((String)object);
                    object = null;
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object2.j((Application)object);
            return;
        }
        a$a a$a = lg.a.a;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("initShortTv fail-- ");
        charSequence.append(throwable2);
        String string3 = charSequence.toString();
        int n9 = 4;
        charSequence = "ShortTv";
        boolean bl = false;
        a$a.l(a$a, (String)charSequence, string3, false, n9, null);
        throwable2.printStackTrace();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void U() {
        void var2_11;
        Object object;
        String string2;
        Object object2;
        void var2_4;
        int n8;
        Object object3 = BuildInfo.a;
        Application application = this.c;
        Object object4 = "app";
        if (application == null) {
            Intrinsics.z((String)object4);
            n8 = 0;
            Object var2_3 = null;
        }
        String string3 = var2_4.getPackageCodePath();
        String string4 = "getPackageCodePath(...)";
        Intrinsics.g(string3, string4);
        ((BuildInfo)object3).b(string3);
        object3 = ((BuildInfo)object3).a();
        n8 = object3.length();
        boolean bl = true;
        Object object5 = "";
        if (n8 > 0) {
            String string5;
            int n9;
            com.transsion.baselib.report.launch.b b9 = com.transsion.baselib.report.launch.b.a;
            object2 = b9.b();
            string2 = "build_tag";
            if ((object2 = ((MMKV)object2).getString(string2, (String)object5)) != null && (n9 = object2.length()) != 0) {
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object3);
                string5 = "-";
                ((StringBuilder)object).append(string5);
                ((StringBuilder)object).append((String)object2);
                object2 = ((StringBuilder)object).toString();
            } else {
                object2 = object3;
            }
            object = yg.b.a;
            string5 = "X-Client-Build";
            ((yg.b$a)object).b(string5, (String)object2);
            object2 = b9.b();
            ((MMKV)object2).putString(string2, (String)object3);
            object3 = b9.b();
            String string6 = "s_env";
            ((MMKV)object3).putInt(string6, bl ? 1 : 0);
        }
        object3 = new pg.b();
        Application application2 = this.c;
        if (application2 == null) {
            Intrinsics.z((String)object4);
            n8 = 0;
            Object var2_10 = null;
        }
        PackageManager packageManager = var2_11.getPackageManager();
        object2 = this.c;
        if (object2 == null) {
            Intrinsics.z((String)object4);
            object2 = null;
        }
        object2 = ((Context)object2).getPackageName();
        string2 = null;
        PackageInfo packageInfo = packageManager.getPackageInfo((String)object2, 0);
        object2 = "getPackageInfo(...)";
        Intrinsics.g(packageInfo, (String)object2);
        long l8 = packageInfo.firstInstallTime;
        ((pg.b)object3).g(l8);
        ((pg.b)object3).e(false);
        ((pg.b)object3).f(false);
        String string7 = packageInfo.versionName;
        if (string7 != null) {
            object5 = string7;
        }
        ((pg.b)object3).h((String)object5);
        pg.a$a a$a = pg.a.a;
        object5 = this.c;
        if (object5 == null) {
            Intrinsics.z((String)object4);
            object5 = null;
        }
        a$a.f((Application)object5, (pg.b)object3);
        a$a.h(false);
        this.O();
        object3 = t.a;
        boolean bl2 = ((t)object3).b();
        object3 = bl2 ? PlayMode.STREAM : PlayMode.DOWNLOAD;
        object3 = ((PlayMode)((Object)object3)).getValue();
        yg.b$a b$a = yg.b.a;
        b$a.b("X-Play-Mode", (String)object3);
        object3 = com.transsion.baselib.report.launch.b.a;
        object4 = ((com.transsion.baselib.report.launch.b)object3).b();
        int n10 = ((MMKV)object4).getBoolean("k_is_family_mode", false);
        object5 = "0";
        object2 = "1";
        object4 = n10 != 0 ? object2 : object5;
        b$a.b("X-Family-Mode", (String)object4);
        ak.o.a.n();
        object4 = ((com.transsion.baselib.report.launch.b)object3).b();
        object = "k_setting_privacy_idle";
        n10 = ((MMKV)object4).getBoolean((String)object, bl);
        if (n10 != 0) {
            object5 = object2;
        }
        b$a.b("X-Idle-Data", (String)object5);
        OkHttpClient okHttpClient = zg.c.e.a().g();
        this.n0(okHttpClient);
        rm.e e9 = rm.e.a;
        object4 = new StartupManager$d(this);
        e9.r((rm.b)object4);
        n10 = 3;
        rm.e.p(e9, null, null, n10, null);
        object3 = ((com.transsion.baselib.report.launch.b)object3).b();
        long l9 = System.currentTimeMillis();
        ((MMKV)object3).putLong("app_config_fetch_time", l9);
        Object[] objectArray = new Object[]{};
        object3 = (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
        if (object3 != null) {
            object3.g(this);
        }
    }

    private final void W() {
        oo.e e9 = oo.e.a;
        StartupManager$e startupManager$e = new StartupManager$e();
        e9.g(startupManager$e);
    }

    private final void X() {
        com.transsion.push.f f9 = com.transsion.push.f.a;
        Application application = this.c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        f9.g(application);
    }

    private final void Y() {
        TheRouter.p(false);
        Object object = this.c;
        if (object == null) {
            Intrinsics.z("app");
            object = null;
        }
        TheRouter.j((Context)object, true);
        object = new StartupManager$f();
        NavigatorKt.l((bg.f)object);
        object = new StartupManager$g();
        NavigatorKt.h((bg.e)object);
    }

    private final void Z(Application application, boolean bl, hj.j j8, String string2, boolean bl2) {
        hj.i.a.k(application, bl, j8, "Oneroom", 2570, true, string2, bl2);
    }

    public static /* synthetic */ yt.a a() {
        return StartupManager.e0();
    }

    private final void a0() {
        UpdateManager.f.a().e("5603aeef91bb9cca8a85955d1c7170e6");
    }

    public static /* synthetic */ com.transsion.startup.a b() {
        return StartupManager.E();
    }

    private final void b0() {
        Object object = uh.b.a;
        Application application = this.c;
        Application application2 = null;
        String string2 = "app";
        if (application == null) {
            Intrinsics.z(string2);
            application = null;
        }
        ((uh.b$a)object).c(application);
        object = hh.c.a;
        application = this.c;
        if (application == null) {
            Intrinsics.z(string2);
        } else {
            application2 = application;
        }
        ((c$a)object).a(application2);
    }

    public static /* synthetic */ Unit c(StartupManager startupManager, boolean bl, com.google.firebase.remoteconfig.a a9) {
        return StartupManager.M(startupManager, bl, a9);
    }

    public static /* synthetic */ StartupManager d() {
        return StartupManager.e();
    }

    private static final StartupManager e() {
        StartupManager startupManager = new StartupManager();
        return startupManager;
    }

    private static final yt.a e0() {
        yt.a a9 = new yt.a();
        return a9;
    }

    public static final /* synthetic */ Application f(StartupManager startupManager) {
        return startupManager.c;
    }

    private final void f0() {
        MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
        String string2 = "current_env";
        String string3 = "release";
        mMKV.getString(string2, string3);
        mMKV = ih.b.a.m();
        if (mMKV != null) {
            string2 = "apkgaid";
            string3 = "";
            mMKV.getString(string2, string3);
        }
    }

    public static final /* synthetic */ Lazy g() {
        return h;
    }

    private final void g0() {
        BaseLoadMoreView baseLoadMoreView = new BaseLoadMoreView();
        j.b(baseLoadMoreView);
    }

    public static final /* synthetic */ yt.a h(StartupManager startupManager) {
        return startupManager.H();
    }

    private final void h0() {
        Object object = new Object[]{};
        Object object2 = ILoginApi.class;
        if ((object = (ILoginApi)TheRouter.d(object2, (Object[])object)) != null) {
            object2 = this.c;
            if (object2 == null) {
                Intrinsics.z("app");
                object2 = null;
            }
            object.k((Context)object2);
        }
    }

    public static final /* synthetic */ void i(StartupManager startupManager) {
        startupManager.I();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void i0() {
        Object object;
        Object object2 = this.b;
        synchronized (object2) {
            object = this.b;
            object = (Iterable)object;
            object = CollectionsKt.R0((Iterable)object);
            List list2 = this.b;
            list2.clear();
        }
        object = (Iterable)object;
        object2 = object.iterator();
        boolean bl;
        while (bl = object2.hasNext()) {
            object = (Function0)object2.next();
            object.invoke();
        }
        return;
    }

    public static final /* synthetic */ void j(StartupManager startupManager) {
        startupManager.K();
    }

    public static final /* synthetic */ void k(StartupManager startupManager) {
        startupManager.P();
    }

    public static final /* synthetic */ void l(StartupManager startupManager, boolean bl) {
        startupManager.Q(bl);
    }

    private final void l0(com.google.firebase.remoteconfig.a iterator) {
        Object object = com.transsion.startup.pref.anr.c.a;
        ((c)object).a("firebase --> the remote configuration is obtained");
        sm.f.c.a().i((com.google.firebase.remoteconfig.a)((Object)iterator));
        Object object2 = com.transsion.startup.pref.anr.a.a;
        long l8 = ((com.google.firebase.remoteconfig.a)((Object)iterator)).n("watch_dog_timeout");
        ((a)object2).a(l8);
        object2 = ((com.google.firebase.remoteconfig.a)((Object)iterator)).p("endpoints");
        String string2 = "getString(...)";
        Intrinsics.g(object2, string2);
        CacheIpPool.a.n((String)object2);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("firebase --> endpoints ");
        ((StringBuilder)object3).append((String)object2);
        object2 = ((StringBuilder)object3).toString();
        ((c)object).a((String)object2);
        object = ((com.google.firebase.remoteconfig.a)((Object)iterator)).p("k_dy_so_control_config");
        Intrinsics.g(object, string2);
        long l9 = ((com.google.firebase.remoteconfig.a)((Object)iterator)).n("key_total_show_times");
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("remoteConfig ");
        ((StringBuilder)object2).append(l9);
        ((StringBuilder)object2).append(" k_dy_so_control_config=");
        ((StringBuilder)object2).append((String)object);
        object2 = ((StringBuilder)object2).toString();
        Log.w("StartupManager", (String)object2);
        object2 = lg.a.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("isOpenDownloadForegroundService = ");
        ((StringBuilder)object3).append(iterator);
        ((StringBuilder)object3).append(".getBoolean(RoomAppMMKV.DOWNLOAD_FOREGROUND_SERVICE)");
        String string3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        String string4 = "download_notify";
        int n9 = 0;
        Object object4 = object2;
        a$a.f((a$a)object2, string4, string3, false, n8, null);
        object3 = DySoLoadManager.a;
        object4 = this.c;
        if (object4 == null) {
            Intrinsics.z("app");
            object4 = null;
        }
        ((DySoLoadManager)object3).i((Context)object4, (String)object);
        object = "prefetch_dns_hosts";
        iterator = ((com.google.firebase.remoteconfig.a)((Object)iterator)).p((String)object);
        Intrinsics.g(iterator, string2);
        int n10 = iterator.length();
        string2 = "prefetch error = ";
        if (n10 > 0) {
            object = PrefetchDnsUrls.class;
            object = com.blankj.utilcode.util.o.d((String)((Object)iterator), object);
            object = (PrefetchDnsUrls)object;
            string4 = "prefetchDns";
            object3 = new StringBuilder();
            object4 = "prefetch dns config = ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)((Object)iterator));
            iterator = ", data = ";
            ((StringBuilder)object3).append((String)((Object)iterator));
            ((StringBuilder)object3).append(object);
            string3 = ((StringBuilder)object3).toString();
            n8 = 4;
            n9 = 0;
            object4 = object2;
            a$a.f((a$a)object2, string4, string3, false, n8, null);
            iterator = ((PrefetchDnsUrls)object).getHosts();
            iterator = (Iterable)((Object)iterator);
            iterator = iterator.iterator();
            while (true) {
                n10 = iterator.hasNext() ? 1 : 0;
                if (n10 == 0) break;
                object = iterator.next();
                object = (String)object;
                try {
                    object3 = lg.a.a;
                    object4 = "prefetchDns";
                }
                catch (Throwable throwable) {
                    try {
                        object3 = lg.a.a;
                        object4 = "prefetchDns";
                    }
                    catch (Throwable throwable2) {
                        object3 = lg.a.a;
                        object = new StringBuilder();
                        ((StringBuilder)object).append(string2);
                        ((StringBuilder)object).append(throwable2);
                        string4 = ((StringBuilder)object).toString();
                        n9 = 4;
                        n8 = 0;
                        object4 = "prefetchDns";
                        string3 = null;
                        a$a.f((a$a)object3, (String)object4, string4, false, n9, null);
                    }
                    object2 = new StringBuilder();
                    string4 = "1 prefetch error = ";
                    ((StringBuilder)object2).append(string4);
                    ((StringBuilder)object2).append(throwable);
                    string4 = ((StringBuilder)object2).toString();
                    n9 = 4;
                    n8 = 0;
                    string3 = null;
                    a$a.f((a$a)object3, (String)object4, string4, false, n9, null);
                    continue;
                }
                object2 = new StringBuilder();
                string4 = "prefetch dns hots = ";
                ((StringBuilder)object2).append(string4);
                ((StringBuilder)object2).append((String)object);
                string4 = ((StringBuilder)object2).toString();
                n9 = 4;
                n8 = 0;
                string3 = null;
                a$a.f((a$a)object3, (String)object4, string4, false, n9, null);
                object2 = Dns.SYSTEM;
                object2.lookup((String)object);
                continue;
                break;
            }
        } else {
            string4 = "prefetchDns";
            string3 = "has no config~ prefetch def dns";
            n8 = 4;
            n9 = 0;
            object4 = object2;
            a$a.f((a$a)object2, string4, string3, false, n8, null);
            iterator = Dns.SYSTEM;
            object = "vgorigin.hakunaymatata.com";
            iterator.lookup((String)object);
            object = "vacdn.hakunaymatata.com";
            try {
                iterator.lookup((String)object);
            }
            catch (Throwable throwable) {
                object3 = lg.a.a;
                object = new StringBuilder();
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append(throwable);
                string4 = ((StringBuilder)object).toString();
                n9 = 4;
                n8 = 0;
                object4 = "prefetchDns";
                string3 = null;
                a$a.f((a$a)object3, (String)object4, string4, false, n9, null);
                Unit unit = Unit.a;
            }
        }
    }

    public static final /* synthetic */ void m(StartupManager startupManager) {
        startupManager.T();
    }

    private final void m0() {
        n0 n02 = this.f;
        StartupManager$scheduleDelayTask$1 startupManager$scheduleDelayTask$1 = new StartupManager$scheduleDelayTask$1(this, null);
        i.d(n02, null, null, startupManager$scheduleDelayTask$1, 3, null);
    }

    public static final /* synthetic */ void n(StartupManager startupManager) {
        startupManager.U();
    }

    private final void n0(OkHttpClient okHttpClient) {
        GateWaySdk.setOkHttpClient(okHttpClient);
    }

    public static final /* synthetic */ void o(StartupManager startupManager) {
        startupManager.W();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object o0(Continuation var1_1) {
        block8: {
            block9: {
                var2_3 = var1_1 instanceof StartupManager$startupNetworkProbe$1;
                if (!var2_3) ** GOTO lbl-1000
                var3_4 = var1_1;
                var3_4 = (StartupManager$startupNetworkProbe$1)var1_1;
                var4_5 = var3_4.label;
                var5_6 = -1 << -1;
                var6_7 = var4_5 & var5_6;
                if (var6_7 != 0) {
                    var3_4.label = var4_5 -= var5_6;
                } else lbl-1000:
                // 2 sources

                {
                    var3_4 = new StartupManager$startupNetworkProbe$1(this, (Continuation)var1_1);
                }
                var7_8 = var3_4;
                var1_1 = var3_4.result;
                var3_4 = IntrinsicsKt.f();
                var4_5 = var7_8.label;
                var5_6 = 1;
                if (var4_5 == 0) break block9;
                if (var4_5 != var5_6) {
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                try {
                    ResultKt.b(var1_1);
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {
                    break block8;
                }
            }
            ResultKt.b(var1_1);
            var1_1 = m.a;
            var8_13 = var1_1.e();
            if (!var8_13) {
                a$a.l(lg.a.a, "StartupManager", "network not connected, skip startupNetworkProbe!", false, 4, null);
                return Unit.a;
            }
            var9_9 = StProbeIntegration.a;
            var8_13 = false;
            var9_9.l(false);
            var1_1 = com.wecloud.load.lib.j.a;
            var10_10 = new StartupManager$h();
            var1_1.b((j$a)var10_10);
            {
                var7_8.label = var5_6;
                var5_6 = 0;
                var11_11 = null;
                var6_7 = 0;
                var10_10 = null;
                var12_12 = 3;
                var1_1 = StProbeIntegration.k((StProbeIntegration)var9_9, false, 0, var7_8, var12_12, null);
                if (var1_1 != var3_4) ** GOTO lbl-1000
                return var3_4;
            }
lbl-1000:
            // 2 sources

            {
                var9_9 = lg.a.a;
                var11_11 = "StartupManager";
                var10_10 = "probeAllFromStProbeAndReport completed";
                var12_12 = 4;
                var13_14 = false;
                var7_8 = null;
                a$a.f((a$a)var9_9, var11_11, (String)var10_10, false, var12_12, null);
                return Unit.a;
            }
        }
        var3_4 = lg.a.a;
        var9_9 = new StringBuilder();
        var9_9.append("probeAllFromStProbeAndReport error: ");
        var9_9.append(var1_2);
        var11_11 = var9_9.toString();
        var13_15 = 4;
        var12_12 = 0;
        var9_9 = "StartupManager";
        var6_7 = 0;
        var10_10 = null;
        a$a.l((a$a)var3_4, (String)var9_9, var11_11, false, var13_15, null);
        return Unit.a;
    }

    public static final /* synthetic */ void p(StartupManager startupManager) {
        startupManager.X();
    }

    public static final /* synthetic */ void q(StartupManager startupManager) {
        startupManager.a0();
    }

    public static final /* synthetic */ void r(StartupManager startupManager) {
        startupManager.f0();
    }

    public static final /* synthetic */ void s(StartupManager startupManager) {
        startupManager.g0();
    }

    public static final /* synthetic */ void t(StartupManager startupManager) {
        startupManager.h0();
    }

    public static final /* synthetic */ void u(StartupManager startupManager) {
        startupManager.i0();
    }

    public static final /* synthetic */ void v(StartupManager startupManager, com.google.firebase.remoteconfig.a a9) {
        startupManager.l0(a9);
    }

    public static final /* synthetic */ void w(StartupManager startupManager) {
        startupManager.m0();
    }

    public static final /* synthetic */ void x(StartupManager startupManager, boolean bl) {
        startupManager.a = bl;
    }

    public static final /* synthetic */ Object y(StartupManager startupManager, Continuation continuation) {
        return startupManager.o0(continuation);
    }

    public final void A(Context context) {
        AppStartDotState appStartDotState;
        AppStartReport appStartReport = AppStartReport.a;
        int n8 = 2;
        String string2 = "app_start";
        long l8 = 0L;
        Object object = appStartDotState;
        appStartDotState = new AppStartDotState(string2, l8, n8, null);
        appStartReport.f(appStartDotState);
        if (context != null) {
            object = context.getFilesDir();
            string2 = null;
            object = object != null ? ((File)object).getAbsolutePath() : null;
            Object object2 = new StringBuilder();
            object2.append((String)object);
            object2.append("/mmkv");
            object = object2.toString();
            object2 = MMKVLogLevel.LevelInfo;
            StartupManager$b startupManager$b = new StartupManager$b();
            MMKV.E(context, (String)object, null, (MMKVLogLevel)((Object)object2), startupManager$b);
            object = "mmkv_init";
            appStartReport.l((String)object);
        }
        com.transsion.startup.f.c(context);
    }

    public final void V(Application application) {
        Intrinsics.h(application, "application");
        this.c = application;
        this.Q(false);
        this.S();
    }

    public final void c0(Application application) {
        Intrinsics.h(application, "application");
        this.c = application;
        DefaultHiddenApiExempter defaultHiddenApiExempter = new DefaultHiddenApiExempter();
        defaultHiddenApiExempter.exempt(application);
        this.D();
    }

    public final boolean d0() {
        return this.a;
    }

    public final void j0(int n8, boolean n9) {
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onTrimMemory ");
        stringBuilder.append(n8);
        String string2 = stringBuilder.toString();
        int n10 = 4;
        String string3 = "StartupManager";
        a$a.f(a$a, string3, string2, false, n10, null);
        n9 = 5;
        if (n8 == n9 || n8 == (n9 = 40)) {
            yt.a a9 = this.H();
            a9.c();
        }
    }

    public final void k0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        List list2 = this.b;
        synchronized (list2) {
            List list3 = this.b;
            list3.remove(function0);
            return;
        }
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities object) {
        Intrinsics.h(network, "network");
        Intrinsics.h(object, "networkCapabilities");
        network = null;
        object = new Object[]{};
        Class<IFissionProvider> clazz = IFissionProvider.class;
        object = (IFissionProvider)TheRouter.d(clazz, (Object[])object);
        if (object != null) {
            object.c(false);
        }
        if (object != null) {
            object.i(false);
        }
        rm.e.a.m();
    }

    public void onDisconnected() {
        rm.e.a.n();
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        dz.a$a.a(this, userInfo);
        rm.e.p(rm.e.a, null, null, 3, null);
    }

    public void onLogout() {
        dz.a$a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        dz.a$a.c(this, userInfo);
    }

    public final void p0(List object, Function1 function1) {
        Object object2;
        Intrinsics.h(object, "ids");
        Intrinsics.h(function1, "callback");
        Object object3 = this.F((List)object);
        if (object3 != null) {
            object2 = com.transsion.baselib.helper.m.b.a();
            ((com.transsion.baselib.helper.m)object2).d((String)object3);
        }
        a$a a$a = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("userPrefer = ");
        ((StringBuilder)object2).append((String)object3);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        String string3 = "UserPrefer-tag";
        a$a.f(a$a, string3, string2, false, n8, null);
        object3 = new StringBuilder("{\"ids\":");
        object = (Collection)object;
        object2 = new JSONArray((Collection)object);
        ((StringBuilder)object3).append(object2);
        ((StringBuilder)object3).append("}");
        object = bh.b.a;
        Intrinsics.e(object3);
        object = ((b$a)object).a(object3);
        if (object != null) {
            object3 = this.G();
            object2 = vg.a.a.a();
            object = object3.a((String)object2, (RequestBody)object);
            object3 = sg.d.a.c();
            object = ((io.reactivex.rxjava3.core.j)object).f((n)object3);
            object3 = new StartupManager$i(function1);
            ((io.reactivex.rxjava3.core.j)object).subscribe((o)object3);
        }
    }

    public final void z(Function0 function0) {
        Object object = "callback";
        Intrinsics.h(function0, (String)object);
        boolean bl = this.a;
        if (bl) {
            function0.invoke();
            return;
        }
        object = this.b;
        synchronized (object) {
            List list2 = this.b;
            list2.add(function0);
            return;
        }
    }
}

