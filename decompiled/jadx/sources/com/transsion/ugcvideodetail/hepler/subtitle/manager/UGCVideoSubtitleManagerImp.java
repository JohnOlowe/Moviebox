package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import hu.c;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;

/* compiled from: source */
public final class UGCVideoSubtitleManagerImp implements b {

    /* renamed from: f  reason: collision with root package name */
    public static final a f68531f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Set f68532b = new CopyOnWriteArraySet();
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final String f68533c = UGCVideoSubtitleManagerImp.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    private final n0 f68534d = o0.a(y0.c());

    /* renamed from: e  reason: collision with root package name */
    private final UGCVideoSubtitleManagerImp$resDownloadListener$1 f68535e = new UGCVideoSubtitleManagerImp$resDownloadListener$1(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void k(DownloadBean downloadBean, Function1 function1) {
        Function1 function12 = function1;
        if (!downloadBean.isVideo() || downloadBean.isMusic()) {
            a.C0299a aVar = lg.a.f27369a;
            String c11 = b.f68537a.c();
            String str = this.f68533c;
            a.C0299a.f(aVar, c11, str + " checkDownloadSubtitle fail， has no shorTvId", false, 4, (Object) null);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        } else if (!m.f34545a.e()) {
            a.C0299a aVar2 = lg.a.f27369a;
            String c12 = b.f68537a.c();
            String str2 = this.f68533c;
            aVar2.x(c12, str2 + " checkDownloadSubtitle ,无网络不做检测", true);
        } else {
            String ugcVideoId = downloadBean.getUgcVideoId();
            if (ugcVideoId == null || ugcVideoId.length() == 0) {
                a.C0299a aVar3 = lg.a.f27369a;
                String a11 = com.transsion.baselib.report.a.f52567a.a();
                String str3 = this.f68533c;
                a.C0299a.f(aVar3, a11, str3 + " checkUGCVideoSubtitle fail，UGC视频缺少ugcVideoId", false, 4, (Object) null);
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            String resourceId = downloadBean.getResourceId();
            if (resourceId == null || resourceId.length() == 0) {
                a.C0299a aVar4 = lg.a.f27369a;
                String a12 = com.transsion.baselib.report.a.f52567a.a();
                String str4 = this.f68533c;
                a.C0299a.f(aVar4, a12, str4 + " checkUGCVideoSubtitle fail，UGC视频缺少resourceId（videoResourceId）", false, 4, (Object) null);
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
            String str5 = subtitleIdType;
            a.C0299a aVar5 = lg.a.f27369a;
            String a13 = com.transsion.baselib.report.a.f52567a.a();
            String str6 = this.f68533c;
            String name = downloadBean.getName();
            String ugcVideoId2 = downloadBean.getUgcVideoId();
            String ugcVideoCollectionId = downloadBean.getUgcVideoCollectionId();
            aVar5.c(a13, str6 + " checkUGCVideoSubtitle, name = " + name + " ugcVideoId:" + ugcVideoId2 + " collectionId:" + ugcVideoCollectionId + " videoResourceId:" + resourceId + " idType:" + str5, true);
            SubtitleDownloadManager.f2118a.f(downloadBean.getSubjectId(), downloadBean.getSubtitleResId(), resourceId, downloadBean.getUgcVideoId(), downloadBean.getUgcVideoCollectionId(), downloadBean.getOps(), str5, new c(this, function12, downloadBean));
        }
    }

    static /* synthetic */ void l(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, DownloadBean downloadBean, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        uGCVideoSubtitleManagerImp.k(downloadBean, function1);
    }

    /* access modifiers changed from: private */
    public static final Unit m(UGCVideoSubtitleManagerImp uGCVideoSubtitleManagerImp, Function1 function1, DownloadBean downloadBean, boolean z10) {
        t1 unused = k.d(uGCVideoSubtitleManagerImp.f68534d, (CoroutineContext) null, (CoroutineStart) null, new UGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1(function1, z10, uGCVideoSubtitleManagerImp, downloadBean, (Continuation<? super UGCVideoSubtitleManagerImp$checkDownloadSubtitle$1$1>) null), 3, (Object) null);
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1 r0 = (com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1 r0 = new com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp$getSubtitleList$1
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
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.subtitle.manager.UGCVideoSubtitleManagerImp.a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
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
        this.f68532b.add(cVar);
    }

    public void e(DownloadBean downloadBean, Function1 function1) {
        Intrinsics.h(downloadBean, "bean");
        l(this, downloadBean, (Function1) null, 2, (Object) null);
    }

    public void f(c cVar) {
        Intrinsics.h(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f68532b.remove(cVar);
    }

    public void h(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        SubtitleDownloadManager.f2118a.d(aVar.b());
    }
}
