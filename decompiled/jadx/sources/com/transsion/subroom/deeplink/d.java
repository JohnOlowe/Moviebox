package com.transsion.subroom.deeplink;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.therouter.router.Navigator;
import com.transsion.baselib.report.h;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.SplashActivity;
import com.transsion.subroom.deeplink.ILaunchApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.mvel2.ast.ASTNode;

/* compiled from: source */
public final class d extends androidx.lifecycle.b implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d  reason: collision with root package name */
    public static final a f66833d = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f66834b = LazyKt.b(new c());

    /* renamed from: c  reason: collision with root package name */
    private Uri f66835c;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ d f66836d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Uri f66837e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Function0 f66838f;

        b(d dVar, Uri uri, Function0 function0) {
            this.f66836d = dVar;
            this.f66837e = uri;
            this.f66838f = function0;
        }

        public void a(String str, String str2) {
            d dVar = this.f66836d;
            Uri uri = this.f66837e;
            dVar.l(uri, uri, (Context) null, this.f66838f);
        }

        /* JADX WARNING: Removed duplicated region for block: B:11:0x0017 A[Catch:{ Exception -> 0x000c }] */
        /* JADX WARNING: Removed duplicated region for block: B:13:0x0021 A[Catch:{ Exception -> 0x000c }] */
        /* renamed from: e */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(com.transsion.subroom.deeplink.ILaunchApi.UrlBean r5) {
            /*
                r4 = this;
                super.c(r5)
                if (r5 == 0) goto L_0x000e
                java.lang.String r5 = r5.getUrl()     // Catch:{ Exception -> 0x000c }
                if (r5 != 0) goto L_0x0010
                goto L_0x000e
            L_0x000c:
                r5 = move-exception
                goto L_0x002f
            L_0x000e:
                java.lang.String r5 = ""
            L_0x0010:
                boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x000c }
                r1 = 0
                if (r0 == 0) goto L_0x0021
                com.transsion.subroom.deeplink.d r5 = r4.f66836d     // Catch:{ Exception -> 0x000c }
                android.net.Uri r0 = r4.f66837e     // Catch:{ Exception -> 0x000c }
                kotlin.jvm.functions.Function0 r2 = r4.f66838f     // Catch:{ Exception -> 0x000c }
                r5.l(r0, r0, r1, r2)     // Catch:{ Exception -> 0x000c }
                return
            L_0x0021:
                com.transsion.subroom.deeplink.d r0 = r4.f66836d     // Catch:{ Exception -> 0x000c }
                android.net.Uri r2 = r4.f66837e     // Catch:{ Exception -> 0x000c }
                android.net.Uri r5 = android.net.Uri.parse(r5)     // Catch:{ Exception -> 0x000c }
                kotlin.jvm.functions.Function0 r3 = r4.f66838f     // Catch:{ Exception -> 0x000c }
                r0.l(r2, r5, r1, r3)     // Catch:{ Exception -> 0x000c }
                goto L_0x0032
            L_0x002f:
                r5.printStackTrace()
            L_0x0032:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.deeplink.d.b.c(com.transsion.subroom.deeplink.ILaunchApi$UrlBean):void");
        }
    }

    /* compiled from: source */
    public static final class c extends bg.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f66839a;

        c(Function0 function0) {
            this.f66839a = function0;
        }

        public void b(Navigator navigator) {
            Intrinsics.h(navigator, "navigator");
            Function0 function0 = this.f66839a;
            if (function0 != null) {
                function0.invoke();
            }
        }

        public void c(Navigator navigator) {
            Intrinsics.h(navigator, "navigator");
        }

        public void d(Navigator navigator, int i11) {
            Intrinsics.h(navigator, "navigator");
            Function0 function0 = this.f66839a;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    private final void e(Uri uri, Function0 function0) {
        ILaunchApi f11 = f();
        String uri2 = uri.toString();
        Intrinsics.g(uri2, "toString(...)");
        ILaunchApi.a.a(f11, uri2, (String) null, 2, (Object) null).f(sg.d.f27513a.c()).subscribe(new b(this, uri, function0));
    }

    private final ILaunchApi f() {
        return (ILaunchApi) this.f66834b.getValue();
    }

    private final void g(Context context, Function0 function0) {
        String str;
        try {
            Uri uri = this.f66835c;
            if (uri != null) {
                str = uri.getQueryParameter(TmcConstants.EXTRA_BACK_TO_MINIAPP_DEEPLINK);
            } else {
                str = null;
            }
            if (str != null) {
                if (str.length() != 0) {
                    if (context != null) {
                        uj.a.f63753a.b(context, str);
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        if (com.transsion.baselib.helper.b.f52516a.e(this.f66835c)) {
            Uri uri2 = this.f66835c;
            if (uri2 != null) {
                e(uri2, function0);
                return;
            }
            return;
        }
        l((Uri) null, this.f66835c, context, function0);
    }

    static /* synthetic */ void h(d dVar, Context context, Function0 function0, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function0 = null;
        }
        dVar.g(context, function0);
    }

    /* access modifiers changed from: private */
    public static final ILaunchApi j() {
        return (ILaunchApi) zg.c.f2522e.a().h(ILaunchApi.class);
    }

    /* JADX WARNING: Removed duplicated region for block: B:3:0x0010  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean k() {
        /*
            r3 = this;
            com.transsion.baselib.report.l r0 = com.transsion.baselib.report.l.f1671a
            java.util.List r0 = r0.m()
            java.util.Iterator r0 = r0.iterator()
        L_0x000a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0020
            java.lang.Object r1 = r0.next()
            android.app.Activity r1 = (android.app.Activity) r1
            boolean r2 = r1 instanceof com.transsion.subroom.activity.SplashActivity
            if (r2 != 0) goto L_0x001e
            boolean r1 = r1 instanceof com.transsion.subroom.activity.MainActivity
            if (r1 == 0) goto L_0x000a
        L_0x001e:
            r0 = 0
            return r0
        L_0x0020:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.deeplink.d.k():boolean");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0013 A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0067 A[Catch:{ Exception -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x007c A[Catch:{ Exception -> 0x000d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(android.net.Uri r7, android.net.Uri r8, android.content.Context r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r6 = this;
            java.lang.String r0 = "show_enter_home"
            java.lang.String r1 = ""
            if (r7 == 0) goto L_0x0010
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x000d }
            if (r7 != 0) goto L_0x0011
            goto L_0x0010
        L_0x000d:
            r7 = move-exception
            goto L_0x0082
        L_0x0010:
            r7 = r1
        L_0x0011:
            if (r8 == 0) goto L_0x001b
            java.lang.String r2 = r8.toString()     // Catch:{ Exception -> 0x000d }
            if (r2 != 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = r2
        L_0x001b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x000d }
            r2.<init>()     // Catch:{ Exception -> 0x000d }
            java.lang.String r3 = "toLandingPage short url: "
            r2.append(r3)     // Catch:{ Exception -> 0x000d }
            r2.append(r7)     // Catch:{ Exception -> 0x000d }
            java.lang.String r3 = " whole url "
            r2.append(r3)     // Catch:{ Exception -> 0x000d }
            r2.append(r1)     // Catch:{ Exception -> 0x000d }
            r2 = 0
            if (r8 == 0) goto L_0x004f
            java.lang.String r3 = "inviteCode"
            java.lang.String r3 = r8.getQueryParameter(r3)     // Catch:{ Exception -> 0x004b }
            if (r3 == 0) goto L_0x004f
            java.lang.Class<com.transsion.fissionapi.IFissionProvider> r4 = com.transsion.fissionapi.IFissionProvider.class
            java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x004b }
            java.lang.Object r4 = com.therouter.TheRouter.d(r4, r5)     // Catch:{ Exception -> 0x004b }
            com.transsion.fissionapi.IFissionProvider r4 = (com.transsion.fissionapi.IFissionProvider) r4     // Catch:{ Exception -> 0x004b }
            if (r4 == 0) goto L_0x004f
            r4.a(r3)     // Catch:{ Exception -> 0x004b }
            goto L_0x004f
        L_0x004b:
            r3 = move-exception
            r3.printStackTrace()     // Catch:{ Exception -> 0x000d }
        L_0x004f:
            com.transsion.baselib.report.h r3 = com.transsion.baselib.report.h.f52571a     // Catch:{ Exception -> 0x000d }
            r3.i(r7, r1)     // Catch:{ Exception -> 0x000d }
            yg.b$a r7 = yg.b.f27678a     // Catch:{ Exception -> 0x000d }
            java.lang.String r1 = "X-UtmSource"
            java.lang.String r3 = r3.b()     // Catch:{ Exception -> 0x000d }
            r7.b(r1, r3)     // Catch:{ Exception -> 0x000d }
            com.transsion.baselib.helper.b r7 = com.transsion.baselib.helper.b.f52516a     // Catch:{ Exception -> 0x000d }
            android.net.Uri r7 = r7.g(r8)     // Catch:{ Exception -> 0x000d }
            if (r7 == 0) goto L_0x007c
            boolean r8 = r7.getBooleanQueryParameter(r0, r2)     // Catch:{ Exception -> 0x000d }
            com.therouter.router.Navigator r7 = ak.k.m(r7)     // Catch:{ Exception -> 0x000d }
            com.therouter.router.Navigator r7 = r7.z(r0, r8)     // Catch:{ Exception -> 0x000d }
            com.transsion.subroom.deeplink.d$c r8 = new com.transsion.subroom.deeplink.d$c     // Catch:{ Exception -> 0x000d }
            r8.<init>(r10)     // Catch:{ Exception -> 0x000d }
            r7.u(r9, r8)     // Catch:{ Exception -> 0x000d }
            goto L_0x0085
        L_0x007c:
            if (r10 == 0) goto L_0x0085
            r10.invoke()     // Catch:{ Exception -> 0x000d }
            goto L_0x0085
        L_0x0082:
            r7.printStackTrace()
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subroom.deeplink.d.l(android.net.Uri, android.net.Uri, android.content.Context, kotlin.jvm.functions.Function0):void");
    }

    private final void m(Context context, boolean z10) {
        Intent intent = new Intent(context, SplashActivity.class);
        intent.putExtra("from", "deeplink");
        intent.putExtra("without_ad", z10);
        if (!(context instanceof Activity)) {
            intent.addFlags(ASTNode.DEOP);
        }
        context.startActivity(intent);
    }

    public final void i(Context context, Uri uri, Function0 function0) {
        Intrinsics.h(context, "context");
        Intrinsics.h(uri, "uri");
        Intrinsics.h(function0, "onArrival");
        boolean booleanQueryParameter = uri.getBooleanQueryParameter("withoutMain", false);
        boolean booleanQueryParameter2 = uri.getBooleanQueryParameter("withoutAd", false);
        b.f66831a.b(uri.getBooleanQueryParameter("skipTwiceBack", false));
        h.f52571a.k(uri);
        this.f66835c = uri;
        if (booleanQueryParameter2) {
            hi.b.f61634a.b();
        }
        if (!k()) {
            g(context, function0);
        } else if (booleanQueryParameter) {
            g(context, function0);
        } else {
            b().registerActivityLifecycleCallbacks(this);
            m(context, booleanQueryParameter2);
            function0.invoke();
        }
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityDestroyed(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityPaused(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityResumed(Activity activity) {
        Intrinsics.h(activity, "p0");
        try {
            if (activity instanceof MainActivity) {
                b().unregisterActivityLifecycleCallbacks(this);
                h(this, activity, (Function0) null, 2, (Object) null);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Intrinsics.h(activity, "p0");
        Intrinsics.h(bundle, "p1");
    }

    public void onActivityStarted(Activity activity) {
        Intrinsics.h(activity, "p0");
    }

    public void onActivityStopped(Activity activity) {
        Intrinsics.h(activity, "p0");
    }
}
