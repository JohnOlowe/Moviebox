package com.transsion.subtitle;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.report.launch.b;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.bean.SubtitleAppType;
import com.transsnet.downloader.manager.p;
import hu.c;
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
import lj.v0;
import nh.m;

/* compiled from: source */
public final class VideoSubtitleManagerImp implements h {

    /* renamed from: g  reason: collision with root package name */
    public static final a f2103g = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f2104b = LazyKt.b(new j());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public Set f2105c = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final String f2106d = VideoSubtitleManagerImp.class.getSimpleName();

    /* renamed from: e  reason: collision with root package name */
    private final n0 f2107e = o0.a(y0.c());

    /* renamed from: f  reason: collision with root package name */
    private final VideoSubtitleManagerImp$resDownloadListener$1 f2108f = new VideoSubtitleManagerImp$resDownloadListener$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public final v0 A() {
        return (v0) this.f2104b.getValue();
    }

    /* access modifiers changed from: private */
    public static final String B() {
        return b.f1681a.b().getString("k_language_short_name", (String) null);
    }

    private final void C() {
        if (b.f1681a.b().getBoolean("subtitle_old_db_move", false)) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String str = this.f2106d;
            aVar.c(a11, str + " 转移数据库, 已转移过，不再处理", true);
            return;
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$initOldSubtitleMoveDB$1(this, (Continuation<? super VideoSubtitleManagerImp$initOldSubtitleMoveDB$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final v0 D() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).z1();
    }

    private final void s(DownloadBean downloadBean, Function1 function1) {
        if (downloadBean.isVideo() && !downloadBean.isMusic()) {
            if (!m.f34545a.e()) {
                a.C0299a aVar = lg.a.f27369a;
                String a11 = com.transsion.baselib.report.a.f52567a.a();
                String str = this.f2106d;
                aVar.x(a11, str + " checkDownloadSubtitle ,无网络不做检测", true);
            } else if (downloadBean.isUGCVideo()) {
                y(downloadBean, function1);
            } else if (downloadBean.isStream()) {
                w(downloadBean, function1);
            } else {
                u(downloadBean, function1);
            }
        }
    }

    static /* synthetic */ void t(VideoSubtitleManagerImp videoSubtitleManagerImp, DownloadBean downloadBean, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        videoSubtitleManagerImp.s(downloadBean, function1);
    }

    private final void u(DownloadBean downloadBean, Function1 function1) {
        Long l11;
        Function1 function12 = function1;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String str = this.f2106d;
            a.C0299a.f(aVar, a11, str + " checkDownloadSubtitleNormal fail， has no resourceId", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 != null) {
            l11 = StringsKt.x(resourceId2);
        } else {
            l11 = null;
        }
        if (l11 == null) {
            a.C0299a aVar2 = lg.a.f27369a;
            String a12 = com.transsion.baselib.report.a.f52567a.a();
            String str2 = this.f2106d;
            a.C0299a.z(aVar2, a12, str2 + " checkDownloadSubtitleNormal ,resourceId is abnormal", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String a13 = com.transsion.baselib.report.a.f52567a.a();
        String str3 = this.f2106d;
        String name = downloadBean.getName();
        String subjectId = downloadBean.getSubjectId();
        String subtitleResId = downloadBean.getSubtitleResId();
        String resourceId3 = downloadBean.getResourceId();
        aVar3.c(a13, str3 + " checkDownloadSubtitleNormal, name = " + name + " subjectId:" + subjectId + " subtitleResId:" + subtitleResId + " resourceId:" + resourceId3, true);
        if (downloadBean.isOutside()) {
            downloadBean.getPostIdNotNull();
        } else if (downloadBean.getPostId() == null) {
            downloadBean.getResourceId();
        }
        SubtitleDownloadManager.f2118a.e(downloadBean.getSubjectId(), downloadBean.getSubtitleResId(), downloadBean.getResourceId(), (String) null, downloadBean.getSubjectName(), 1, downloadBean.getEpse(), downloadBean.getEp(), downloadBean.getSe(), downloadBean.getOps(), new l(this, function12, downloadBean));
    }

    /* access modifiers changed from: private */
    public static final Unit v(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean z10) {
        t1 unused = k.d(videoSubtitleManagerImp.f2107e, (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1(function1, z10, videoSubtitleManagerImp, downloadBean, (Continuation<? super VideoSubtitleManagerImp$checkDownloadSubtitleNormal$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final void w(DownloadBean downloadBean, Function1 function1) {
        Long l11;
        Function1 function12 = function1;
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String str = this.f2106d;
            a.C0299a.f(aVar, a11, str + " checkStreamSubtitle fail， has no resourceId", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        String resourceId2 = downloadBean.getResourceId();
        if (resourceId2 != null) {
            l11 = StringsKt.x(resourceId2);
        } else {
            l11 = null;
        }
        if (l11 == null) {
            a.C0299a aVar2 = lg.a.f27369a;
            String a12 = com.transsion.baselib.report.a.f52567a.a();
            String str2 = this.f2106d;
            a.C0299a.z(aVar2, a12, str2 + " checkStreamSubtitle ,resourceId is abnormal", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        a.C0299a aVar3 = lg.a.f27369a;
        String a13 = com.transsion.baselib.report.a.f52567a.a();
        String str3 = this.f2106d;
        String name = downloadBean.getName();
        String subjectId = downloadBean.getSubjectId();
        String subtitleResId = downloadBean.getSubtitleResId();
        String resourceId3 = downloadBean.getResourceId();
        aVar3.c(a13, str3 + " checkStreamSubtitle, name = " + name + " subjectId:" + subjectId + " subtitleResId:" + subtitleResId + " resourceId:" + resourceId3, true);
        SubtitleDownloadManager.f2118a.e(downloadBean.getSubjectId(), downloadBean.getSubtitleResId(), downloadBean.getResourceId(), (String) null, downloadBean.getSubjectName(), 2, downloadBean.getEpse(), downloadBean.getEp(), downloadBean.getSe(), downloadBean.getOps(), new m(this, function12, downloadBean));
    }

    /* access modifiers changed from: private */
    public static final Unit x(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean z10) {
        t1 unused = k.d(videoSubtitleManagerImp.f2107e, (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$checkStreamSubtitle$1$1(function1, z10, videoSubtitleManagerImp, downloadBean, (Continuation<? super VideoSubtitleManagerImp$checkStreamSubtitle$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    private final void y(DownloadBean downloadBean, Function1 function1) {
        Function1 function12 = function1;
        String ugcVideoId = downloadBean.getUgcVideoId();
        if (ugcVideoId == null || ugcVideoId.length() == 0) {
            a.C0299a aVar = lg.a.f27369a;
            String a11 = com.transsion.baselib.report.a.f52567a.a();
            String str = this.f2106d;
            a.C0299a.f(aVar, a11, str + " checkUGCVideoSubtitle fail，UGC视频缺少ugcVideoId", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null || resourceId.length() == 0) {
            a.C0299a aVar2 = lg.a.f27369a;
            String a12 = com.transsion.baselib.report.a.f52567a.a();
            String str2 = this.f2106d;
            a.C0299a.f(aVar2, a12, str2 + " checkUGCVideoSubtitle fail，UGC视频缺少resourceId（videoResourceId）", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        String subtitleIdType = downloadBean.getSubtitleIdType();
        if (subtitleIdType == null) {
            if (downloadBean.isStream()) {
                subtitleIdType = "StreamId";
            } else {
                subtitleIdType = "ResourceId";
            }
        }
        String str3 = subtitleIdType;
        a.C0299a aVar3 = lg.a.f27369a;
        String a13 = com.transsion.baselib.report.a.f52567a.a();
        String str4 = this.f2106d;
        String name = downloadBean.getName();
        String ugcVideoId2 = downloadBean.getUgcVideoId();
        String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
        aVar3.c(a13, str4 + " checkUGCVideoSubtitle, name = " + name + " ugcVideoId:" + ugcVideoId2 + " collectionId:" + ugcVideoCollectionId + " videoResourceId:" + resourceId + " idType:" + str3, true);
        SubtitleDownloadManager.f2118a.f(downloadBean.getSubjectId(), downloadBean.getSubtitleResId(), resourceId, downloadBean.getUgcVideoId(), downloadBean.getUgcVideoCollectionId(), downloadBean.getOps(), str3, new k(this, function12, downloadBean));
    }

    /* access modifiers changed from: private */
    public static final Unit z(VideoSubtitleManagerImp videoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean z10) {
        t1 unused = k.d(videoSubtitleManagerImp.f2107e, (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleManagerImp$checkUGCVideoSubtitle$1$1(function1, z10, videoSubtitleManagerImp, downloadBean, (Continuation<? super VideoSubtitleManagerImp$checkUGCVideoSubtitle$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1 r0 = (com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1 r0 = new com.transsion.subtitle.VideoSubtitleManagerImp$getSubtitleList$1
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
            eu.a r1 = new eu.a
            r1.<init>(r0)
            r6.add(r1)
            goto L_0x0057
        L_0x006c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.VideoSubtitleManagerImp.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b(com.transsion.subtitle_download.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        SubtitleDownloadManager.f2118a.b(aVar);
    }

    public void c(com.transsion.subtitle_download.a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        SubtitleDownloadManager.f2118a.s(aVar);
    }

    public void d(c cVar) {
        Intrinsics.h(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2105c.add(cVar);
    }

    public void destroy() {
    }

    public void e(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "bean");
        s(downloadBean, function1);
    }

    public void f(c cVar) {
        Intrinsics.h(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f2105c.remove(cVar);
    }

    public void g(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        for (c g11 : this.f2105c) {
            g11.g(aVar);
        }
    }

    public void h(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        SubtitleDownloadManager.f2118a.d(aVar.b());
    }

    public void i(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        a.C0299a aVar = lg.a.f27369a;
        String a11 = com.transsion.baselib.report.a.f52567a.a();
        String str = this.f2106d;
        String subjectId = downloadBean.getSubjectId();
        String subtitleResId = downloadBean.getSubtitleResId();
        aVar.c(a11, str + " 打开字幕弹窗检测字幕，subjectId:" + subjectId + " subtitleResId:" + subtitleResId, true);
        t(this, downloadBean, (Function1) null, 2, (Object) null);
    }

    public void init() {
        SubtitleSearchHelper.f2113c.a().j();
        SubtitleDownloadManager subtitleDownloadManager = SubtitleDownloadManager.f2118a;
        subtitleDownloadManager.l(new i());
        subtitleDownloadManager.k(SubtitleAppType.MB);
        p.f71502a.a(Utils.a()).F(this.f2108f);
        C();
    }

    public void j(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        SubtitleDownloadManager.f2118a.d(aVar.b());
    }

    public void reset() {
    }
}
