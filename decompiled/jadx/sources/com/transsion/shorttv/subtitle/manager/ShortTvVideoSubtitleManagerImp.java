package com.transsion.shorttv.subtitle.manager;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.shorttv.utils.h;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lr.c;
import nh.m;
import qs.d;
import ts.b;

/* compiled from: source */
public final class ShortTvVideoSubtitleManagerImp implements b {

    /* renamed from: g  reason: collision with root package name */
    public static final a f65290g = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Set f65291b = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f65292c = ShortTvVideoSubtitleManagerImp.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    private final n0 f65293d = o0.a(y0.c());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f65294e = LazyKt.b(new c());

    /* renamed from: f  reason: collision with root package name */
    private final ShortTvVideoSubtitleManagerImp$resDownloadListener$1 f65295f = new ShortTvVideoSubtitleManagerImp$resDownloadListener$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void m(ts.a aVar, Function1 function1) {
        Function1 function12 = function1;
        String d11 = aVar.d();
        if (d11 == null || d11.length() == 0) {
            a.C0299a aVar2 = lg.a.f27369a;
            String str = this.f65292c;
            a.C0299a.f(aVar2, "short_tv_subtitle", str + " checkDownloadSubtitle fail， has no shorTvId", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        } else if (StringsKt.x(aVar.d()) == null) {
            a.C0299a aVar3 = lg.a.f27369a;
            String str2 = this.f65292c;
            a.C0299a.z(aVar3, "short_tv_subtitle", str2 + " checkDownloadSubtitle ,shorTvId is abnormal", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        } else if (!m.f34545a.e()) {
            a.C0299a aVar4 = lg.a.f27369a;
            String str3 = this.f65292c;
            aVar4.x("short_tv_subtitle", str3 + " checkDownloadSubtitle ,无网络不做检测", true);
        } else {
            a.C0299a aVar5 = lg.a.f27369a;
            String str4 = this.f65292c;
            String h11 = aVar.h();
            String e11 = aVar.e();
            String g11 = aVar.g();
            aVar5.c("short_tv_subtitle", str4 + " checkDownloadSubtitle, name = " + h11 + " subjectId:" + e11 + " subtitleResId:" + g11, true);
            SubtitleDownloadManager.f2118a.e(aVar.e(), aVar.g(), (String) null, aVar.d(), aVar.f(), 3, 0, aVar.a(), aVar.c(), aVar.b(), new e(this, function12));
        }
    }

    static /* synthetic */ void n(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, ts.a aVar, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        shortTvVideoSubtitleManagerImp.m(aVar, function1);
    }

    /* access modifiers changed from: private */
    public static final Unit o(ShortTvVideoSubtitleManagerImp shortTvVideoSubtitleManagerImp, Function1 function1, boolean z10) {
        t1 unused = k.d(shortTvVideoSubtitleManagerImp.f65293d, (CoroutineContext) null, (CoroutineStart) null, new ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(function1, z10, shortTvVideoSubtitleManagerImp, (Continuation<? super ShortTvVideoSubtitleManagerImp$checkDownloadSubtitle$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final d p() {
        return (d) this.f65294e.getValue();
    }

    /* access modifiers changed from: private */
    public static final String q() {
        return h.f65860a.e().getString("k_language_short_name", (String) null);
    }

    /* access modifiers changed from: private */
    public static final d r() {
        rs.a c11 = c.f75639a.c();
        if (c11 != null) {
            return c11.b();
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1 r0 = (com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1 r0 = new com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp$getSubtitleList$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.b(r7)
            goto L_0x004d
        L_0x002d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0035:
            kotlin.ResultKt.b(r7)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.transsion.subtitle_download.SubtitleDownloadManager r2 = com.transsion.subtitle_download.SubtitleDownloadManager.f2118a
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r6 = r2.j(r6, r0)
            if (r6 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r4 = r7
            r7 = r6
            r6 = r4
        L_0x004d:
            java.util.List r7 = (java.util.List) r7
            if (r7 == 0) goto L_0x006c
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0057:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x006c
            java.lang.Object r0 = r7.next()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = (com.transsion.subtitle_download.db.SubtitleDownloadTable) r0
            ts.b r1 = new ts.b
            r1.<init>(r0)
            r6.add(r1)
            goto L_0x0057
        L_0x006c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.subtitle.manager.ShortTvVideoSubtitleManagerImp.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b(com.transsion.subtitle_download.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        SubtitleDownloadManager.f2118a.b(aVar);
    }

    public void c(com.transsion.subtitle_download.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        SubtitleDownloadManager.f2118a.s(aVar);
    }

    public void d(b bVar) {
        Intrinsics.h(bVar, "bean");
        SubtitleDownloadManager.f2118a.d(bVar.a());
    }

    public void e(vs.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f65291b.add(aVar);
    }

    public void f(vs.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f65291b.remove(aVar);
    }

    public void g(ts.a aVar, Function1 function1) {
        Intrinsics.h(aVar, "bean");
        m(aVar, function1);
    }

    public void init() {
        SubtitleAppType subtitleAppType = SubtitleAppType.NOVEL;
        if (!Intrinsics.c("mb", subtitleAppType.getValue())) {
            subtitleAppType = SubtitleAppType.MB;
        }
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.f2118a;
        subtitleDownloadManager.k(subtitleAppType);
        subtitleDownloadManager.l(new d());
        d p11 = p();
        if (p11 != null) {
            p11.j(this.f65295f);
        }
    }
}
