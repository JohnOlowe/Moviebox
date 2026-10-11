package com.transsnet.downloader.core;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import lj.m0;
import oy.c;
import sm.f;

/* compiled from: source */
public final class DownloadResponseImpl implements c {

    /* renamed from: j  reason: collision with root package name */
    public static final a f2166j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Set f2167a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final c f2168b;

    /* renamed from: c  reason: collision with root package name */
    private int f2169c = -1;

    /* renamed from: d  reason: collision with root package name */
    private String f2170d;

    /* renamed from: e  reason: collision with root package name */
    private Handler f2171e = new b(this, Looper.getMainLooper());

    /* renamed from: f  reason: collision with root package name */
    private final int f2172f = 40;

    /* renamed from: g  reason: collision with root package name */
    private g f2173g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f2174h = LazyKt.b(new d());

    /* renamed from: i  reason: collision with root package name */
    private n0 f2175i = o0.a(y0.b());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadResponseImpl f70659a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(DownloadResponseImpl downloadResponseImpl, Looper looper) {
            super(looper);
            this.f70659a = downloadResponseImpl;
        }

        public void handleMessage(Message message) {
            DownloadBean downloadBean;
            Intrinsics.h(message, NotificationCompat.CATEGORY_MESSAGE);
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj != null) {
                Intrinsics.f(obj, "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean");
                downloadBean = (DownloadBean) obj;
            } else {
                downloadBean = null;
            }
            if (downloadBean != null) {
                DownloadResponseImpl downloadResponseImpl = this.f70659a;
                int i11 = message.what;
                boolean z10 = true;
                if (message.arg1 != 1) {
                    z10 = false;
                }
                downloadResponseImpl.j(downloadBean, i11, z10);
            }
        }
    }

    public DownloadResponseImpl(g gVar, Set set, c cVar) {
        Intrinsics.h(gVar, "downloadManager");
        Intrinsics.h(set, "downloadListeners");
        this.f2167a = set;
        this.f2168b = cVar;
        this.f2173g = gVar;
    }

    private final void h(DownloadBean downloadBean) {
        if (downloadBean.getStatus() != 7) {
            t1 unused = k.d(this.f2175i, (CoroutineContext) null, (CoroutineStart) null, new DownloadResponseImpl$createOrUpdateDownloadInfo$1(downloadBean, this, (Continuation<? super DownloadResponseImpl$createOrUpdateDownloadInfo$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final lj.n0 i() {
        return (lj.n0) this.f2174h.getValue();
    }

    /* access modifiers changed from: private */
    public final void j(DownloadBean downloadBean, int i11, boolean z10) {
        long j11;
        a.C0299a aVar = lg.a.f27369a;
        int status = downloadBean.getStatus();
        String totalTitleName = downloadBean.getTotalTitleName();
        int identityHashCode = System.identityHashCode(downloadBean);
        a.C0299a.f(aVar, "DownloadImp-ResponseImpl", "onStatusChanged, handleMessage what = " + i11 + ", status = " + status + ", name = " + totalTitleName + ", code = " + identityHashCode, false, 4, (Object) null);
        if (i11 != 57) {
            switch (i11) {
                case 1:
                    m0 downloadListener = downloadBean.getDownloadListener();
                    if (downloadListener != null) {
                        downloadListener.g(downloadBean);
                    }
                    for (m0 g11 : this.f2167a) {
                        g11.g(downloadBean);
                    }
                    l(downloadBean);
                    break;
                case 2:
                    Long size = downloadBean.getSize();
                    if (size != null) {
                        j11 = size.longValue();
                    } else {
                        j11 = 0;
                    }
                    long progress = downloadBean.getProgress();
                    m0 downloadListener2 = downloadBean.getDownloadListener();
                    if (downloadListener2 != null) {
                        downloadListener2.c(downloadBean, progress, j11);
                    }
                    for (m0 c11 : this.f2167a) {
                        c11.c(downloadBean, progress, j11);
                    }
                    l(downloadBean);
                    break;
                case 3:
                    m0 downloadListener3 = downloadBean.getDownloadListener();
                    if (downloadListener3 != null) {
                        downloadListener3.d(downloadBean);
                    }
                    for (m0 d11 : this.f2167a) {
                        d11.d(downloadBean);
                    }
                    l(downloadBean);
                    break;
                case 4:
                    m0 downloadListener4 = downloadBean.getDownloadListener();
                    if (downloadListener4 != null) {
                        downloadListener4.f(downloadBean);
                    }
                    for (m0 f11 : this.f2167a) {
                        f11.f(downloadBean);
                    }
                    l(downloadBean);
                    break;
                case 5:
                    m0 downloadListener5 = downloadBean.getDownloadListener();
                    if (downloadListener5 != null) {
                        downloadListener5.e(downloadBean, downloadBean.getName());
                    }
                    for (m0 e11 : this.f2167a) {
                        e11.e(downloadBean, downloadBean.getName());
                    }
                    l(downloadBean);
                    break;
                case 6:
                    m0 downloadListener6 = downloadBean.getDownloadListener();
                    if (downloadListener6 != null) {
                        downloadListener6.a(downloadBean, downloadBean.getException());
                    }
                    for (m0 a11 : this.f2167a) {
                        a11.a(downloadBean, downloadBean.getException());
                    }
                    l(downloadBean);
                    break;
                case 7:
                    break;
            }
        }
        m0 downloadListener7 = downloadBean.getDownloadListener();
        if (downloadListener7 != null) {
            downloadListener7.b(downloadBean);
        }
        for (m0 b11 : this.f2167a) {
            b11.b(downloadBean);
        }
        l(downloadBean);
        if (!z10) {
            n(downloadBean);
        }
    }

    /* access modifiers changed from: private */
    public static final lj.n0 k() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).q1();
    }

    private final void l(DownloadBean downloadBean) {
        int i11;
        int i12;
        if (!downloadBean.isPreDownload()) {
            if (downloadBean.getStatus() == 6) {
                ConfigBean c11 = f.f2508c.a().c("download_error_opt_off", true);
                if (c11 == null || (i11 = c11.getValue()) == null) {
                    i11 = 0;
                }
                DownloadException exception = downloadBean.getException();
                if (exception == null || exception.getCode() != downloadBean.getPreErrorCode() || !Intrinsics.c(i11, 0)) {
                    DownloadException exception2 = downloadBean.getException();
                    if (exception2 != null) {
                        i12 = exception2.getCode();
                    } else {
                        i12 = DownloadException.Companion.a();
                    }
                    downloadBean.setPreErrorCode(i12);
                } else {
                    return;
                }
            }
            t1 unused = k.d(this.f2175i, (CoroutineContext) null, (CoroutineStart) null, new DownloadResponseImpl$report$1(downloadBean, this, (Continuation<? super DownloadResponseImpl$report$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006d, code lost:
        kotlin.ResultKt.b(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0136, code lost:
        r8 = r2;
        r7 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x013a, code lost:
        if (r7.element <= 0) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x013e, code lost:
        if (r8.element <= 0) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0140, code lost:
        r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m.a();
        r4 = r13.getResourceId();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x014a, code lost:
        if (r4 != null) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x014c, code lost:
        r4 = r13.getUrl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0150, code lost:
        r13 = r7.element;
        r5 = r8.element;
        r0.L$0 = r14;
        r0.L$1 = null;
        r0.L$2 = null;
        r0.L$3 = null;
        r0.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x0163, code lost:
        if (r2.i0(r4, r13, r5, r0) != r1) goto L_0x022f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0165, code lost:
        return r1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:117:0x0214  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x022d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(com.transsion.baselib.db.download.DownloadBean r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.transsnet.downloader.core.DownloadResponseImpl$tryUpdateVideoInfo$1
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.transsnet.downloader.core.DownloadResponseImpl$tryUpdateVideoInfo$1 r0 = (com.transsnet.downloader.core.DownloadResponseImpl$tryUpdateVideoInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.core.DownloadResponseImpl$tryUpdateVideoInfo$1 r0 = new com.transsnet.downloader.core.DownloadResponseImpl$tryUpdateVideoInfo$1
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            switch(r2) {
                case 0: goto L_0x0089;
                case 1: goto L_0x0072;
                case 2: goto L_0x0069;
                case 3: goto L_0x0051;
                case 4: goto L_0x004c;
                case 5: goto L_0x0035;
                case 6: goto L_0x002c;
                default: goto L_0x0024;
            }
        L_0x0024:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x002c:
            java.lang.Object r13 = r0.L$0
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            kotlin.ResultKt.b(r14)
            goto L_0x022e
        L_0x0035:
            java.lang.Object r13 = r0.L$3
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            java.lang.Object r5 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            kotlin.ResultKt.b(r14)
            r9 = r13
            r13 = r5
            goto L_0x01f9
        L_0x004c:
            java.lang.Object r13 = r0.L$0
            kotlin.Unit r13 = (kotlin.Unit) r13
            goto L_0x006d
        L_0x0051:
            java.lang.Object r13 = r0.L$3
            kotlin.Unit r13 = (kotlin.Unit) r13
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            java.lang.Object r5 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            kotlin.ResultKt.b(r14)
            r8 = r2
            r2 = r13
            r13 = r5
            goto L_0x019c
        L_0x0069:
            java.lang.Object r13 = r0.L$0
            android.media.MediaMetadataRetriever r13 = (android.media.MediaMetadataRetriever) r13
        L_0x006d:
            kotlin.ResultKt.b(r14)
            goto L_0x022f
        L_0x0072:
            java.lang.Object r13 = r0.L$3
            android.media.MediaMetadataRetriever r13 = (android.media.MediaMetadataRetriever) r13
            java.lang.Object r2 = r0.L$2
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r4 = r0.L$1
            kotlin.jvm.internal.Ref$IntRef r4 = (kotlin.jvm.internal.Ref.IntRef) r4
            java.lang.Object r5 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r5 = (com.transsion.baselib.db.download.DownloadBean) r5
            kotlin.ResultKt.b(r14)
            r14 = r13
            r13 = r5
            goto L_0x0136
        L_0x0089:
            kotlin.ResultKt.b(r14)
            int r14 = r13.getStatus()
            r2 = 5
            if (r14 != r2) goto L_0x022f
            java.lang.Long r14 = r13.getDuration()
            r4 = 0
            if (r14 == 0) goto L_0x00a0
            long r6 = r14.longValue()
            goto L_0x00a1
        L_0x00a0:
            r6 = r4
        L_0x00a1:
            int r14 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x00ab
            int r14 = r13.getVideoWidth()
            if (r14 > 0) goto L_0x022f
        L_0x00ab:
            android.media.MediaMetadataRetriever r14 = new android.media.MediaMetadataRetriever
            r14.<init>()
            kotlin.jvm.internal.Ref$LongRef r6 = new kotlin.jvm.internal.Ref$LongRef
            r6.<init>()
            kotlin.jvm.internal.Ref$IntRef r7 = new kotlin.jvm.internal.Ref$IntRef
            r7.<init>()
            kotlin.jvm.internal.Ref$IntRef r8 = new kotlin.jvm.internal.Ref$IntRef
            r8.<init>()
            java.lang.String r9 = r13.getPath()     // Catch:{ Exception -> 0x0168 }
            r14.setDataSource(r9)     // Catch:{ Exception -> 0x0168 }
            r2 = 9
            java.lang.String r2 = r14.extractMetadata(r2)     // Catch:{ all -> 0x00dc }
            if (r2 == 0) goto L_0x00d9
            java.lang.Long r2 = kotlin.text.StringsKt.x(r2)     // Catch:{ all -> 0x00dc }
            if (r2 == 0) goto L_0x00d9
            long r9 = r2.longValue()     // Catch:{ all -> 0x00dc }
            goto L_0x00da
        L_0x00d9:
            r9 = r4
        L_0x00da:
            r6.element = r9     // Catch:{ all -> 0x00dc }
        L_0x00dc:
            r2 = 18
            java.lang.String r2 = r14.extractMetadata(r2)     // Catch:{ all -> 0x0107 }
            r9 = 0
            if (r2 == 0) goto L_0x00f0
            java.lang.Integer r2 = kotlin.text.StringsKt.v(r2)     // Catch:{ all -> 0x0107 }
            if (r2 == 0) goto L_0x00f0
            int r2 = r2.intValue()     // Catch:{ all -> 0x0107 }
            goto L_0x00f1
        L_0x00f0:
            r2 = r9
        L_0x00f1:
            r7.element = r2     // Catch:{ all -> 0x0107 }
            r2 = 19
            java.lang.String r2 = r14.extractMetadata(r2)     // Catch:{ all -> 0x0107 }
            if (r2 == 0) goto L_0x0105
            java.lang.Integer r2 = kotlin.text.StringsKt.v(r2)     // Catch:{ all -> 0x0107 }
            if (r2 == 0) goto L_0x0105
            int r9 = r2.intValue()     // Catch:{ all -> 0x0107 }
        L_0x0105:
            r8.element = r9     // Catch:{ all -> 0x0107 }
        L_0x0107:
            r14.release()
            long r9 = r6.element
            int r2 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0138
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()
            java.lang.String r4 = r13.getResourceId()
            if (r4 != 0) goto L_0x0120
            java.lang.String r4 = r13.getUrl()
        L_0x0120:
            long r5 = r6.element
            r0.L$0 = r13
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r14
            r9 = 1
            r0.label = r9
            java.lang.Object r2 = r2.c0(r4, r5, r0)
            if (r2 != r1) goto L_0x0134
            return r1
        L_0x0134:
            r4 = r7
            r2 = r8
        L_0x0136:
            r8 = r2
            r7 = r4
        L_0x0138:
            int r2 = r7.element
            if (r2 <= 0) goto L_0x022f
            int r2 = r8.element
            if (r2 <= 0) goto L_0x022f
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()
            java.lang.String r4 = r13.getResourceId()
            if (r4 != 0) goto L_0x0150
            java.lang.String r4 = r13.getUrl()
        L_0x0150:
            int r13 = r7.element
            int r5 = r8.element
            r0.L$0 = r14
            r0.L$1 = r3
            r0.L$2 = r3
            r0.L$3 = r3
            r14 = 2
            r0.label = r14
            java.lang.Object r13 = r2.i0(r4, r13, r5, r0)
            if (r13 != r1) goto L_0x022f
            return r1
        L_0x0166:
            r9 = move-exception
            goto L_0x01cb
        L_0x0168:
            r9 = move-exception
            r9.printStackTrace()     // Catch:{ all -> 0x0166 }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0166 }
            r14.release()
            long r9 = r6.element
            int r14 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x019d
            com.transsnet.downloader.manager.DownloadEsHelper$a r14 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r14 = r14.a()
            java.lang.String r4 = r13.getResourceId()
            if (r4 != 0) goto L_0x0187
            java.lang.String r4 = r13.getUrl()
        L_0x0187:
            long r5 = r6.element
            r0.L$0 = r13
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r2
            r9 = 3
            r0.label = r9
            java.lang.Object r14 = r14.c0(r4, r5, r0)
            if (r14 != r1) goto L_0x019b
            return r1
        L_0x019b:
            r4 = r7
        L_0x019c:
            r7 = r4
        L_0x019d:
            int r14 = r7.element
            if (r14 <= 0) goto L_0x022f
            int r14 = r8.element
            if (r14 <= 0) goto L_0x022f
            com.transsnet.downloader.manager.DownloadEsHelper$a r14 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r14 = r14.a()
            java.lang.String r4 = r13.getResourceId()
            if (r4 != 0) goto L_0x01b5
            java.lang.String r4 = r13.getUrl()
        L_0x01b5:
            int r13 = r7.element
            int r5 = r8.element
            r0.L$0 = r2
            r0.L$1 = r3
            r0.L$2 = r3
            r0.L$3 = r3
            r2 = 4
            r0.label = r2
            java.lang.Object r13 = r14.i0(r4, r13, r5, r0)
            if (r13 != r1) goto L_0x022f
            return r1
        L_0x01cb:
            r14.release()
            long r10 = r6.element
            int r14 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r14 <= 0) goto L_0x01fe
            com.transsnet.downloader.manager.DownloadEsHelper$a r14 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r14 = r14.a()
            java.lang.String r4 = r13.getResourceId()
            if (r4 != 0) goto L_0x01e4
            java.lang.String r4 = r13.getUrl()
        L_0x01e4:
            long r5 = r6.element
            r0.L$0 = r13
            r0.L$1 = r7
            r0.L$2 = r8
            r0.L$3 = r9
            r0.label = r2
            java.lang.Object r14 = r14.c0(r4, r5, r0)
            if (r14 != r1) goto L_0x01f7
            return r1
        L_0x01f7:
            r4 = r7
            r2 = r8
        L_0x01f9:
            r14 = r13
            r8 = r2
            r7 = r4
        L_0x01fc:
            r13 = r9
            goto L_0x0200
        L_0x01fe:
            r14 = r13
            goto L_0x01fc
        L_0x0200:
            int r2 = r7.element
            if (r2 <= 0) goto L_0x022e
            int r2 = r8.element
            if (r2 <= 0) goto L_0x022e
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()
            java.lang.String r4 = r14.getResourceId()
            if (r4 != 0) goto L_0x0218
            java.lang.String r4 = r14.getUrl()
        L_0x0218:
            int r14 = r7.element
            int r5 = r8.element
            r0.L$0 = r13
            r0.L$1 = r3
            r0.L$2 = r3
            r0.L$3 = r3
            r3 = 6
            r0.label = r3
            java.lang.Object r14 = r2.i0(r4, r14, r5, r0)
            if (r14 != r1) goto L_0x022e
            return r1
        L_0x022e:
            throw r13
        L_0x022f:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.DownloadResponseImpl.m(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void n(DownloadBean downloadBean) {
        DownloadNotificationUtils.f2257a.I(downloadBean);
    }

    public void a(DownloadBean downloadBean) {
        int i11;
        String str;
        String str2;
        Integer num;
        Long l11;
        if (downloadBean != null) {
            i11 = downloadBean.getStatus();
        } else {
            i11 = -1;
        }
        if (downloadBean == null || !(!downloadBean.isDownloading()) || this.f2169c != i11 || !Intrinsics.c(this.f2170d, downloadBean.getResourceId())) {
            this.f2169c = i11;
            Long l12 = null;
            if (downloadBean != null) {
                str = downloadBean.getResourceId();
            } else {
                str = null;
            }
            this.f2170d = str;
            if (downloadBean != null) {
                h(downloadBean);
                if (ThreadUtils.j()) {
                    j(downloadBean, downloadBean.getStatus(), downloadBean.isPreDownload());
                } else {
                    Message obtainMessage = this.f2171e.obtainMessage(downloadBean.getStatus());
                    Intrinsics.g(obtainMessage, "obtainMessage(...)");
                    obtainMessage.obj = downloadBean;
                    obtainMessage.arg1 = downloadBean.isPreDownload() ? 1 : 0;
                    obtainMessage.sendToTarget();
                }
            }
            a.C0299a aVar = lg.a.f27369a;
            if (downloadBean != null) {
                str2 = downloadBean.getTotalTitleName();
            } else {
                str2 = null;
            }
            if (downloadBean != null) {
                num = Integer.valueOf(downloadBean.getStatus());
            } else {
                num = null;
            }
            if (downloadBean != null) {
                l11 = Long.valueOf(downloadBean.getProgress());
            } else {
                l11 = null;
            }
            if (downloadBean != null) {
                l12 = downloadBean.getSize();
            }
            String str3 = "onStatusChanged，name = " + str2 + ",status =" + num + ",  progress:" + l11 + ", size:" + l12 + ", " + downloadBean;
            boolean z10 = false;
            if (downloadBean != null && downloadBean.isDownloading()) {
                z10 = true;
            }
            aVar.c("DownloadImp-ResponseImpl", str3, !z10);
            return;
        }
        lg.a.f27369a.x("DownloadImp-ResponseImpl", "onStatusChanged, intercept status = " + i11 + " resourceId= " + downloadBean.getResourceId(), true);
    }

    public void b(DownloadBean downloadBean, DownloadException downloadException) {
        String str;
        Integer num;
        Integer num2;
        g gVar;
        String str2;
        if (downloadBean != null) {
            downloadBean.setStatus(6);
        }
        String str3 = null;
        if (this.f2169c == 6) {
            String str4 = this.f2170d;
            if (downloadBean != null) {
                str2 = downloadBean.getResourceId();
            } else {
                str2 = null;
            }
            if (Intrinsics.c(str4, str2)) {
                a.C0299a.f(lg.a.f27369a, "DownloadImp-ResponseImpl", "handleException, intercept", false, 4, (Object) null);
                return;
            }
        }
        this.f2169c = 6;
        if (downloadBean != null) {
            str = downloadBean.getResourceId();
        } else {
            str = null;
        }
        this.f2170d = str;
        if (downloadBean != null) {
            downloadBean.setException(downloadException);
        }
        if (downloadBean != null) {
            h(downloadBean);
            if (ThreadUtils.j()) {
                j(downloadBean, downloadBean.getStatus(), downloadBean.isPreDownload());
            } else {
                Message obtainMessage = this.f2171e.obtainMessage(6);
                Intrinsics.g(obtainMessage, "obtainMessage(...)");
                obtainMessage.obj = downloadBean;
                obtainMessage.arg1 = downloadBean.isPreDownload() ? 1 : 0;
                obtainMessage.sendToTarget();
            }
        }
        a.C0299a aVar = lg.a.f27369a;
        if (downloadException != null) {
            num = Integer.valueOf(downloadException.getCode());
        } else {
            num = null;
        }
        if (downloadException != null) {
            num2 = Integer.valueOf(downloadException.getResponseCode());
        } else {
            num2 = null;
        }
        if (downloadException != null) {
            str3 = downloadException.getLocalizedMessage();
        }
        aVar.x("download", "handleException: code = " + num + ",responseCode = " + num2 + ", msg = " + str3, true);
        if (downloadBean != null && (gVar = this.f2173g) != null) {
            gVar.v(downloadBean);
        }
    }
}
