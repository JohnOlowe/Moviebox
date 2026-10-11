package com.transsion.startup;

import ak.o;
import ak.t;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import bh.b;
import ck.u;
import com.bumptech.glide.Glide;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.tencent.mmkv.MMKV;
import com.tencent.mmkv.MMKVLogLevel;
import com.tencent.mmkv.MMKVRecoverStrategic;
import com.therouter.TheRouter;
import com.therouter.router.NavigatorKt;
import com.therouter.router.RouteItem;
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
import com.transsion.moviedetailapi.IMovieDetailService;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.postdetailapi.IPostDetailApi;
import com.transsion.spwaitkiller.DefaultHiddenApiExempter;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.upload.log.UploadLoggerManager;
import com.transsion.version.update.UpdateManager;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import com.wecloud.load.lib.DySoLoadManager;
import com.wecloud.load.lib.j;
import dz.a;
import hh.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import mg.c;
import nh.m;
import nh.n;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import org.json.JSONArray;
import pg.a;
import uh.b;
import yg.b;

/* compiled from: source */
public final class StartupManager implements dz.a, n {

    /* renamed from: g  reason: collision with root package name */
    public static final a f2057g = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final Lazy f2058h = LazyKt.a(LazyThreadSafetyMode.SYNCHRONIZED, new b());
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f2059a;

    /* renamed from: b  reason: collision with root package name */
    private final List f2060b = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Application f2061c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f2062d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f2063e = LazyKt.b(new d());

    /* renamed from: f  reason: collision with root package name */
    private final n0 f2064f = o0.a(y0.b().plus(l2.b((t1) null, 1, (Object) null)));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StartupManager a() {
            return (StartupManager) StartupManager.f2058h.getValue();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements com.tencent.mmkv.a {
        b() {
        }

        public void a(MMKVLogLevel mMKVLogLevel, String str, int i11, String str2, String str3) {
            String str4 = str3;
            if (mMKVLogLevel == MMKVLogLevel.LevelError) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.l(aVar, "MMKV_HANDLER", "Error: " + str4, false, 4, (Object) null);
                return;
            }
            a.C0299a aVar2 = lg.a.f27369a;
            a.C0299a.f(aVar2, "MMKV_HANDLER", "Debug: " + str4, false, 4, (Object) null);
        }

        public MMKVRecoverStrategic b(String str) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "MMKV_HANDLER", "CRC Check Fail for ID: " + str + ". Discarding...", false, 4, (Object) null);
            return MMKVRecoverStrategic.OnErrorDiscard;
        }

        public boolean c() {
            return false;
        }

        public MMKVRecoverStrategic d(String str) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "MMKV_HANDLER", "File Length Error for ID: " + str + ". Discarding...", false, 4, (Object) null);
            return MMKVRecoverStrategic.OnErrorDiscard;
        }
    }

    /* compiled from: source */
    public static final class c implements l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StartupManager f66710a;

        c(StartupManager startupManager) {
            this.f66710a = startupManager;
        }

        public void onBackgroundStatusChange(boolean z10) {
            if (z10) {
                yt.a h11 = this.f66710a.H();
                Application f11 = this.f66710a.f2061c;
                if (f11 == null) {
                    Intrinsics.z("app");
                    f11 = null;
                }
                h11.b(f11);
            }
        }
    }

    /* compiled from: source */
    public static final class d implements rm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StartupManager f66711a;

        d(StartupManager startupManager) {
            this.f66711a = startupManager;
        }

        public void a() {
            this.f66711a.f2059a = true;
            this.f66711a.i0();
        }

        public void b() {
            IFissionProvider iFissionProvider = (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
            if (iFissionProvider != null) {
                IFissionProvider.a.a(iFissionProvider, false, 1, (Object) null);
            }
            UploadLoggerManager.f68772a.g();
            this.f66711a.m0();
            this.f66711a.f2059a = true;
            this.f66711a.i0();
        }
    }

    /* compiled from: source */
    public static final class e implements oo.f {
        e() {
        }

        public void a(String str, String str2, boolean z10) {
            Intrinsics.h(str, "tag");
            Intrinsics.h(str2, NotificationCompat.CATEGORY_MESSAGE);
            lg.a.f27369a.p(str, new String[]{str2}, z10);
        }

        public void b(String str, String str2, boolean z10) {
            Intrinsics.h(str, "tag");
            Intrinsics.h(str2, NotificationCompat.CATEGORY_MESSAGE);
            lg.a.f27369a.c(str, str2, z10);
        }

        public void c(String str, String str2, boolean z10) {
            Intrinsics.h(str, "tag");
            Intrinsics.h(str2, NotificationCompat.CATEGORY_MESSAGE);
            lg.a.f27369a.u(str, str2, z10);
        }

        public void d(String str, String str2, boolean z10) {
            Intrinsics.h(str, "tag");
            Intrinsics.h(str2, NotificationCompat.CATEGORY_MESSAGE);
            lg.a.f27369a.i(str, str2, z10);
        }
    }

    /* compiled from: source */
    public static final class f implements bg.f {
        f() {
        }

        public void a(RouteItem routeItem, bg.b bVar) {
            Object obj;
            Unit unit;
            Intrinsics.h(routeItem, "routeItem");
            Intrinsics.h(bVar, "callback");
            a.C0299a.f(lg.a.f27369a, "TheRouter-Interceptor", "process path :" + routeItem.getPath() + ", extras:" + routeItem.getExtras(), false, 4, (Object) null);
            xj.a aVar = new xj.a(bVar, routeItem);
            Unit unit2 = null;
            try {
                Result.Companion companion = Result.Companion;
                IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
                if (iPostDetailApi != null) {
                    iPostDetailApi.a(routeItem, aVar);
                    unit = Unit.f74408a;
                } else {
                    unit = null;
                }
                Result.m1constructorimpl(unit);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
            try {
                IMovieDetailService iMovieDetailService = (IMovieDetailService) TheRouter.d(IMovieDetailService.class, new Object[0]);
                if (iMovieDetailService != null) {
                    iMovieDetailService.a(routeItem, aVar);
                    unit2 = Unit.f74408a;
                }
                Result.m1constructorimpl(unit2);
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th3));
            }
            try {
                obj = Result.m1constructorimpl(Boolean.valueOf(aVar.b()));
            } catch (Throwable th4) {
                Result.Companion companion4 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th4));
            }
            Throwable r82 = Result.m4exceptionOrNullimpl(obj);
            if (r82 != null) {
                a.C0299a.f(lg.a.f27369a, "TheRouter-replace", "intercepted  " + r82.getMessage(), false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class g extends bg.e {
        g() {
        }

        public String b(String str) {
            Uri uri;
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "TheRouter-replace", "replace path :" + str, false, 4, (Object) null);
            if (str != null) {
                uri = Uri.parse(str);
            } else {
                uri = null;
            }
            if (uri == null || !Intrinsics.c(uri.getScheme(), GifImagePreviewActivity.PICTURE_SAVE)) {
                return str;
            }
            String queryParameter = uri.getQueryParameter(NativeComponentConstants.KEY_COMPONENT_TYPE);
            if (queryParameter == null) {
                queryParameter = "";
            }
            if (queryParameter.length() > 0) {
                return uri.buildUpon().path(queryParameter).build().toString();
            }
            return str;
        }
    }

    /* compiled from: source */
    public static final class h implements j.a {
        h() {
        }

        public void a(String str, Map map) {
            String str2;
            Intrinsics.h(str, EventConstants.KEY_EVENT_NAME);
            Intrinsics.h(map, "data");
            try {
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.e(map.size()));
                for (Object next : map.entrySet()) {
                    Object key = ((Map.Entry) next).getKey();
                    Object value = ((Map.Entry) next).getValue();
                    if (value != null) {
                        str2 = value.toString();
                        if (str2 != null) {
                            linkedHashMap.put(key, str2);
                        }
                    }
                    str2 = "";
                    linkedHashMap.put(key, str2);
                }
                hj.i.f61672a.t(str, linkedHashMap);
            } catch (Throwable th2) {
                a.C0299a aVar = lg.a.f27369a;
                a.C0299a.l(aVar, "StartupManager", "network probe report error: " + th2, false, 4, (Object) null);
            }
        }
    }

    /* compiled from: source */
    public static final class i extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Function1 f66712d;

        i(Function1 function1) {
            this.f66712d = function1;
        }

        public void a(String str, String str2) {
            this.f66712d.invoke(Boolean.FALSE);
        }

        /* renamed from: e */
        public void c(String str) {
            super.c(str);
            this.f66712d.invoke(Boolean.TRUE);
        }
    }

    private final void B() {
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        String string = bVar.b().getString("current_env", "release");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("env=");
        sb2.append(string);
        sb2.append("  ");
        sb2.append(!Intrinsics.c(string, "release"));
        if (!Intrinsics.c(string, "release")) {
            Application application = this.f2061c;
            if (application == null) {
                Intrinsics.z("app");
                application = null;
            }
            C(application);
        }
        bVar.b().putString("current_env", "release");
    }

    private final void C(Context context) {
        File file;
        com.blankj.utilcode.util.f.a();
        com.blankj.utilcode.util.f.b();
        com.blankj.utilcode.util.f.c();
        com.blankj.utilcode.util.f.d();
        if (context != null) {
            file = context.getFilesDir();
        } else {
            file = null;
        }
        com.blankj.utilcode.util.n.c(file);
        Log.e("StartupManager", "clear");
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final void D() {
        Application application;
        Y();
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.l("route_init");
        R();
        b0();
        S();
        appStartReport.l("mini_init");
        N();
        AppPeriodReport appPeriodReport = AppPeriodReport.f1659a;
        appPeriodReport.b();
        u.f50681a.a();
        com.transsion.baselib.locale.d.f1643f.e();
        LocaleChangedHelper localeChangedHelper = LocaleChangedHelper.f1642a;
        Application application2 = this.f2061c;
        if (application2 == null) {
            Intrinsics.z("app");
            application2 = null;
        }
        localeChangedHelper.b(application2);
        Application application3 = this.f2061c;
        if (application3 == null) {
            Intrinsics.z("app");
            application3 = null;
        }
        qk.a.b(application3);
        appStartReport.l("core_init");
        Application application4 = this.f2061c;
        if (application4 == null) {
            Intrinsics.z("app");
            application4 = null;
        }
        com.google.firebase.f.q(application4);
        t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new StartupManager$coldBootStage$1(this, (Continuation<? super StartupManager$coldBootStage$1>) null), 3, (Object) null);
        t1 unused2 = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new StartupManager$coldBootStage$2(this, (Continuation<? super StartupManager$coldBootStage$2>) null), 3, (Object) null);
        B();
        appPeriodReport.b();
        J();
        m.f34545a.l(this);
        FileDownloadTaskManager fileDownloadTaskManager = FileDownloadTaskManager.f55104a;
        Application application5 = this.f2061c;
        if (application5 == null) {
            Intrinsics.z("app");
            application = null;
        } else {
            application = application5;
        }
        fileDownloadTaskManager.j(application, false, false, false, new com.transsion.baselib.report.j(), "wefeed-mobile-bff");
        appStartReport.l("core_init");
    }

    /* access modifiers changed from: private */
    public static final a E() {
        return (a) zg.c.f2522e.a().h(a.class);
    }

    private final String F(List list) {
        String str;
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            sb2.append((String) next);
            if (i11 == list.size() - 1) {
                str = "";
            } else {
                str = ",";
            }
            sb2.append(str);
            i11 = i12;
        }
        return sb2.toString();
    }

    private final a G() {
        return (a) this.f2063e.getValue();
    }

    /* access modifiers changed from: private */
    public final yt.a H() {
        return (yt.a) this.f2062d.getValue();
    }

    /* access modifiers changed from: private */
    public final void I() {
        Application application;
        Application application2;
        String string;
        MMKV c11 = bh.a.f21717a.c();
        String str = "";
        if (!(c11 == null || (string = c11.getString("sp_code", str)) == null)) {
            str = string;
        }
        if (TextUtils.isEmpty(str)) {
            str = ih.b.f2362a.o();
        }
        String str2 = str;
        try {
            Result.Companion companion = Result.Companion;
            Application application3 = this.f2061c;
            if (application3 == null) {
                Intrinsics.z("app");
                application2 = null;
            } else {
                application2 = application3;
            }
            Z(application2, false, new com.transsion.baselib.report.j(), str2, false);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        try {
            hj.i iVar = hj.i.f61672a;
            Application application4 = this.f2061c;
            if (application4 == null) {
                Intrinsics.z("app");
                application = null;
            } else {
                application = application4;
            }
            iVar.k(application, false, new com.transsion.baselib.report.j(), "Oneroom", 2337, false, str2, false);
            Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th3));
        }
    }

    private final void J() {
        l.f1671a.g(new c(this));
    }

    /* access modifiers changed from: private */
    public final void K() {
        com.transsion.baselib.report.e eVar = com.transsion.baselib.report.e.f1667a;
        eVar.q();
        eVar.p(true);
        L();
    }

    private final void L() {
        com.transsion.baselib.config.e.f1596c.a().e(new e(this));
        CrashHandler a11 = CrashHandler.f1592c.a();
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        a11.h(application);
    }

    /* access modifiers changed from: private */
    public static final Unit M(StartupManager startupManager, boolean z10, com.google.firebase.remoteconfig.a aVar) {
        Intrinsics.h(aVar, "remoteConfig");
        if (z10) {
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new StartupManager$initFirebaseConfig$1$1(startupManager, aVar, (Continuation<? super StartupManager$initFirebaseConfig$1$1>) null), 3, (Object) null);
        }
        return Unit.f74408a;
    }

    private final void N() {
        com.transsnet.flow.event.b bVar = com.transsnet.flow.event.b.f72202a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        bVar.c(application);
    }

    private final void O() {
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        GateWaySdk.init(application, "4U01pxRu278GqCZKY9", WorkMode.MODE_ONLINE);
    }

    /* access modifiers changed from: private */
    public final void P() {
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        Glide.with((Context) application);
    }

    /* access modifiers changed from: private */
    public final void Q(boolean z10) {
        yt.a H = H();
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        H.a(application, z10);
    }

    private final void R() {
        c.a aVar = mg.c.f27403a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        c.a.g(aVar, application, LogType.TYPE_XLOG, false, (String) null, 0, 24, (Object) null);
    }

    private final void S() {
        uj.a aVar = uj.a.f63753a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        aVar.a(application);
    }

    /* access modifiers changed from: private */
    public final void T() {
        try {
            a.C0299a.f(lg.a.f27369a, "ShortTv", "initShortTv", false, 4, (Object) null);
            IPostDetailApi iPostDetailApi = (IPostDetailApi) TheRouter.d(IPostDetailApi.class, new Object[0]);
            if (iPostDetailApi != null) {
                Application application = this.f2061c;
                if (application == null) {
                    Intrinsics.z("app");
                    application = null;
                }
                iPostDetailApi.j(application);
            }
        } catch (Throwable th2) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "ShortTv", "initShortTv fail-- " + th2, false, 4, (Object) null);
            th2.printStackTrace();
        }
    }

    /* access modifiers changed from: private */
    public final void U() {
        PlayMode playMode;
        String str;
        String str2;
        BuildInfo buildInfo = BuildInfo.f55038a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        String packageCodePath = application.getPackageCodePath();
        Intrinsics.g(packageCodePath, "getPackageCodePath(...)");
        buildInfo.b(packageCodePath);
        String a11 = buildInfo.a();
        String str3 = "";
        if (a11.length() > 0) {
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            String string = bVar.b().getString("build_tag", str3);
            if (string == null || string.length() == 0) {
                str2 = a11;
            } else {
                str2 = a11 + "-" + string;
            }
            yg.b.f27678a.b("X-Client-Build", str2);
            bVar.b().putString("build_tag", a11);
            bVar.b().putInt("s_env", 1);
        }
        pg.b bVar2 = new pg.b();
        Application application2 = this.f2061c;
        if (application2 == null) {
            Intrinsics.z("app");
            application2 = null;
        }
        PackageManager packageManager = application2.getPackageManager();
        Application application3 = this.f2061c;
        if (application3 == null) {
            Intrinsics.z("app");
            application3 = null;
        }
        PackageInfo packageInfo = packageManager.getPackageInfo(application3.getPackageName(), 0);
        Intrinsics.g(packageInfo, "getPackageInfo(...)");
        bVar2.g(packageInfo.firstInstallTime);
        bVar2.e(false);
        bVar2.f(false);
        String str4 = packageInfo.versionName;
        if (str4 != null) {
            str3 = str4;
        }
        bVar2.h(str3);
        a.C0304a aVar = pg.a.f27450a;
        Application application4 = this.f2061c;
        if (application4 == null) {
            Intrinsics.z("app");
            application4 = null;
        }
        aVar.f(application4, bVar2);
        aVar.h(false);
        O();
        if (t.f50110a.b()) {
            playMode = PlayMode.STREAM;
        } else {
            playMode = PlayMode.DOWNLOAD;
        }
        String value = playMode.getValue();
        b.a aVar2 = yg.b.f27678a;
        aVar2.b("X-Play-Mode", value);
        com.transsion.baselib.report.launch.b bVar3 = com.transsion.baselib.report.launch.b.f1681a;
        String str5 = "0";
        if (bVar3.b().getBoolean("k_is_family_mode", false)) {
            str = "1";
        } else {
            str = str5;
        }
        aVar2.b("X-Family-Mode", str);
        o.f50104a.n();
        if (bVar3.b().getBoolean("k_setting_privacy_idle", true)) {
            str5 = "1";
        }
        aVar2.b("X-Idle-Data", str5);
        n0(zg.c.f2522e.a().g());
        rm.e eVar = rm.e.f2496a;
        eVar.r(new d(this));
        rm.e.p(eVar, (String) null, (String) null, 3, (Object) null);
        bVar3.b().putLong("app_config_fetch_time", System.currentTimeMillis());
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            iLoginApi.g(this);
        }
    }

    /* access modifiers changed from: private */
    public final void W() {
        oo.e.f62915a.g(new e());
    }

    /* access modifiers changed from: private */
    public final void X() {
        com.transsion.push.f fVar = com.transsion.push.f.f59682a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        fVar.g(application);
    }

    private final void Y() {
        TheRouter.p(false);
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        TheRouter.j(application, true);
        NavigatorKt.l(new f());
        NavigatorKt.h(new g());
    }

    private final void Z(Application application, boolean z10, hj.j jVar, String str, boolean z11) {
        hj.i.f61672a.k(application, z10, jVar, "Oneroom", 2570, true, str, z11);
    }

    /* access modifiers changed from: private */
    public final void a0() {
        UpdateManager.f69625f.a().e("5603aeef91bb9cca8a85955d1c7170e6");
    }

    private final void b0() {
        b.a aVar = uh.b.f35468a;
        Application application = this.f2061c;
        Application application2 = null;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        aVar.c(application);
        c.a aVar2 = hh.c.f34118a;
        Application application3 = this.f2061c;
        if (application3 == null) {
            Intrinsics.z("app");
        } else {
            application2 = application3;
        }
        aVar2.a(application2);
    }

    /* access modifiers changed from: private */
    public static final StartupManager e() {
        return new StartupManager();
    }

    /* access modifiers changed from: private */
    public static final yt.a e0() {
        return new yt.a();
    }

    /* access modifiers changed from: private */
    public final void f0() {
        com.transsion.baselib.report.launch.b.f1681a.b().getString("current_env", "release");
        MMKV m11 = ih.b.f2362a.m();
        if (m11 != null) {
            m11.getString("apkgaid", "");
        }
    }

    /* access modifiers changed from: private */
    public final void g0() {
        r6.j.b(new BaseLoadMoreView());
    }

    /* access modifiers changed from: private */
    public final void h0() {
        ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
        if (iLoginApi != null) {
            Application application = this.f2061c;
            if (application == null) {
                Intrinsics.z("app");
                application = null;
            }
            iLoginApi.k(application);
        }
    }

    /* access modifiers changed from: private */
    public final void i0() {
        List<Function0> R0;
        synchronized (this.f2060b) {
            R0 = CollectionsKt.R0(this.f2060b);
            this.f2060b.clear();
        }
        for (Function0 invoke : R0) {
            invoke.invoke();
        }
    }

    /* access modifiers changed from: private */
    public final void l0(com.google.firebase.remoteconfig.a aVar) {
        com.transsion.startup.pref.anr.c cVar = com.transsion.startup.pref.anr.c.f66715a;
        cVar.a("firebase --> the remote configuration is obtained");
        sm.f.f2508c.a().i(aVar);
        com.transsion.startup.pref.anr.a.f66714a.a(aVar.n("watch_dog_timeout"));
        String p11 = aVar.p("endpoints");
        Intrinsics.g(p11, "getString(...)");
        CacheIpPool.f1506a.n(p11);
        cVar.a("firebase --> endpoints " + p11);
        String p12 = aVar.p("k_dy_so_control_config");
        Intrinsics.g(p12, "getString(...)");
        long n11 = aVar.n("key_total_show_times");
        Log.w("StartupManager", "remoteConfig " + n11 + " k_dy_so_control_config=" + p12);
        a.C0299a aVar2 = lg.a.f27369a;
        a.C0299a.f(aVar2, "download_notify", "isOpenDownloadForegroundService = " + aVar + ".getBoolean(RoomAppMMKV.DOWNLOAD_FOREGROUND_SERVICE)", false, 4, (Object) null);
        DySoLoadManager dySoLoadManager = DySoLoadManager.f72745a;
        Application application = this.f2061c;
        if (application == null) {
            Intrinsics.z("app");
            application = null;
        }
        dySoLoadManager.i(application, p12);
        String p13 = aVar.p("prefetch_dns_hosts");
        Intrinsics.g(p13, "getString(...)");
        if (p13.length() > 0) {
            try {
                PrefetchDnsUrls prefetchDnsUrls = (PrefetchDnsUrls) com.blankj.utilcode.util.o.d(p13, PrefetchDnsUrls.class);
                a.C0299a.f(aVar2, "prefetchDns", "prefetch dns config = " + p13 + ", data = " + prefetchDnsUrls, false, 4, (Object) null);
                for (String str : prefetchDnsUrls.getHosts()) {
                    a.C0299a aVar3 = lg.a.f27369a;
                    a.C0299a.f(aVar3, "prefetchDns", "prefetch dns hots = " + str, false, 4, (Object) null);
                    Dns.SYSTEM.lookup(str);
                }
            } catch (Throwable th2) {
                a.C0299a aVar4 = lg.a.f27369a;
                a.C0299a.f(aVar4, "prefetchDns", "prefetch error = " + th2, false, 4, (Object) null);
            }
        } else {
            try {
                a.C0299a.f(aVar2, "prefetchDns", "has no config~ prefetch def dns", false, 4, (Object) null);
                Dns dns = Dns.SYSTEM;
                dns.lookup("vgorigin.hakunaymatata.com");
                dns.lookup("vacdn.hakunaymatata.com");
            } catch (Throwable th3) {
                a.C0299a aVar5 = lg.a.f27369a;
                a.C0299a.f(aVar5, "prefetchDns", "prefetch error = " + th3, false, 4, (Object) null);
                Unit unit = Unit.f74408a;
            }
        }
    }

    /* access modifiers changed from: private */
    public final void m0() {
        t1 unused = k.d(this.f2064f, (CoroutineContext) null, (CoroutineStart) null, new StartupManager$scheduleDelayTask$1(this, (Continuation<? super StartupManager$scheduleDelayTask$1>) null), 3, (Object) null);
    }

    private final void n0(OkHttpClient okHttpClient) {
        GateWaySdk.setOkHttpClient(okHttpClient);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object o0(kotlin.coroutines.Continuation r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.transsion.startup.StartupManager$startupNetworkProbe$1
            if (r0 == 0) goto L_0x0014
            r0 = r12
            com.transsion.startup.StartupManager$startupNetworkProbe$1 r0 = (com.transsion.startup.StartupManager$startupNetworkProbe$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r4 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.startup.StartupManager$startupNetworkProbe$1 r0 = new com.transsion.startup.StartupManager$startupNetworkProbe$1
            r0.<init>(r11, r12)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r12 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L_0x0035
            if (r1 != r2) goto L_0x002d
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x002b }
            goto L_0x006c
        L_0x002b:
            r12 = move-exception
            goto L_0x0079
        L_0x002d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0035:
            kotlin.ResultKt.b(r12)
            nh.m r12 = nh.m.f34545a
            boolean r12 = r12.e()
            if (r12 != 0) goto L_0x004f
            lg.a$a r5 = lg.a.f27369a
            r9 = 4
            r10 = 0
            java.lang.String r6 = "StartupManager"
            java.lang.String r7 = "network not connected, skip startupNetworkProbe!"
            r8 = 0
            lg.a.C0299a.l(r5, r6, r7, r8, r9, r10)
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        L_0x004f:
            com.wecloud.load.lib.StProbeIntegration r1 = com.wecloud.load.lib.StProbeIntegration.f72773a
            r12 = 0
            r1.l(r12)
            com.wecloud.load.lib.j r12 = com.wecloud.load.lib.j.f72785a
            com.transsion.startup.StartupManager$h r3 = new com.transsion.startup.StartupManager$h
            r3.<init>()
            r12.b(r3)
            r4.label = r2     // Catch:{ all -> 0x002b }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            java.lang.Object r12 = com.wecloud.load.lib.StProbeIntegration.k(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x002b }
            if (r12 != r0) goto L_0x006c
            return r0
        L_0x006c:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x002b }
            java.lang.String r2 = "StartupManager"
            java.lang.String r3 = "probeAllFromStProbeAndReport completed"
            r5 = 4
            r6 = 0
            r4 = 0
            lg.a.C0299a.f(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x002b }
            goto L_0x0094
        L_0x0079:
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "probeAllFromStProbeAndReport error: "
            r1.append(r2)
            r1.append(r12)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "StartupManager"
            r3 = 0
            lg.a.C0299a.l(r0, r1, r2, r3, r4, r5)
        L_0x0094:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.startup.StartupManager.o0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void A(Context context) {
        String str;
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.f(new AppStartDotState(AppStartDotState.APP_START, 0, 2, (DefaultConstructorMarker) null));
        if (context != null) {
            File filesDir = context.getFilesDir();
            if (filesDir != null) {
                str = filesDir.getAbsolutePath();
            } else {
                str = null;
            }
            MMKV.E(context, str + "/mmkv", (MMKV.b) null, MMKVLogLevel.LevelInfo, new b());
            appStartReport.l("mmkv_init");
        }
        f.c(context);
    }

    public final void V(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.f2061c = application;
        Q(false);
        S();
    }

    public final void c0(Application application) {
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
        this.f2061c = application;
        new DefaultHiddenApiExempter().exempt(application);
        D();
    }

    public final boolean d0() {
        return this.f2059a;
    }

    public final void j0(int i11, boolean z10) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "StartupManager", "onTrimMemory " + i11, false, 4, (Object) null);
        if (i11 == 5 || i11 == 40) {
            H().c();
        }
    }

    public final void k0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        synchronized (this.f2060b) {
            this.f2060b.remove(function0);
        }
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onDisconnected() {
        rm.e.f2496a.n();
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        a.C0800a.a(this, userInfo);
        rm.e.p(rm.e.f2496a, (String) null, (String) null, 3, (Object) null);
    }

    public void onLogout() {
        a.C0800a.b(this);
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a.C0800a.c(this, userInfo);
    }

    public final void p0(List list, Function1 function1) {
        Intrinsics.h(list, "ids");
        Intrinsics.h(function1, "callback");
        String F = F(list);
        if (F != null) {
            com.transsion.baselib.helper.m.f52535b.a().d(F);
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UserPrefer-tag", "userPrefer = " + F, false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder("{\"ids\":");
        sb2.append(new JSONArray(list));
        sb2.append("}");
        b.a aVar2 = bh.b.f21719a;
        Intrinsics.e(sb2);
        RequestBody a11 = aVar2.a(sb2);
        if (a11 != null) {
            G().a(vg.a.f27554a.a(), a11).f(sg.d.f27513a.c()).subscribe(new i(function1));
        }
    }

    public final void z(Function0 function0) {
        Intrinsics.h(function0, "callback");
        if (this.f2059a) {
            function0.invoke();
            return;
        }
        synchronized (this.f2060b) {
            this.f2060b.add(function0);
        }
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        IFissionProvider iFissionProvider = (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
        if (iFissionProvider != null) {
            iFissionProvider.c(false);
        }
        if (iFissionProvider != null) {
            iFissionProvider.i(false);
        }
        rm.e.f2496a.m();
    }
}
