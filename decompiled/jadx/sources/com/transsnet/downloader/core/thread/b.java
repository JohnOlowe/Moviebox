package com.transsnet.downloader.core.thread;

import android.util.Log;
import com.cloud.config.utils.XLogUtil;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.exception.DownloadPauseException;
import com.transsnet.downloader.util.DownloadUtil;
import com.transsnet.downloader.util.h;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import oy.c;
import ry.e;

/* compiled from: source */
public abstract class b implements f {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private static final long MAX_SPEED_LIMIT_SLEEP_MS = 200;
    private static final double MIN_TARGET_SPEED_RATIO = 0.01d;
    private static final long NANOS_PER_MILLISECOND = 1000000;
    public static final int SPEED_THRESHOLD = 51200;
    public static final String TAG = "download";
    private Function0<Unit> breakCallback;
    private int bufferSize = lj.b.f62524a.d();
    private final c config;
    private final DownloadBean downloadInfo;
    private final d downloadProgressListener;
    private final DownloadRange downloadRange;
    private final com.transsnet.downloader.core.c downloadResponse;
    private boolean isBreak;
    private final com.transsnet.downloader.proxy.b proxyHelper;
    private int retryDownloadCount;
    private final int threadIndex;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(DownloadRange downloadRange2, com.transsnet.downloader.proxy.b bVar, int i11, com.transsnet.downloader.core.c cVar, c cVar2, DownloadBean downloadBean, d dVar) {
        Intrinsics.h(downloadRange2, "downloadRange");
        Intrinsics.h(bVar, "proxyHelper");
        Intrinsics.h(cVar, "downloadResponse");
        Intrinsics.h(cVar2, XLogUtil.TAG);
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(dVar, "downloadProgressListener");
        this.downloadRange = downloadRange2;
        this.proxyHelper = bVar;
        this.threadIndex = i11;
        this.downloadResponse = cVar;
        this.config = cVar2;
        this.downloadInfo = downloadBean;
        this.downloadProgressListener = dVar;
    }

    private final void b() {
        if (DownloadUtil.f2283a.i(this.downloadInfo)) {
            int h11 = this.config.h();
            if (h11 <= 0) {
                e.f77029c.a().k(this.downloadInfo, (Function0) null);
                j();
            } else if (new Random().nextInt(h11) + 1 == 1) {
                e.f77029c.a().k(this.downloadInfo, new a(this));
            } else {
                e.f77029c.a().k(this.downloadInfo, (Function0) null);
                j();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c(b bVar) {
        bVar.j();
        return Unit.f74408a;
    }

    private final void d() {
        if (this.downloadInfo.isPause()) {
            throw new DownloadPauseException(7);
        }
    }

    private final void e() {
        long j11;
        Long size = this.downloadInfo.getSize();
        if (size != null) {
            j11 = size.longValue();
        } else {
            j11 = 0;
        }
        if (this.downloadRange.getEnd() >= j11) {
            this.downloadRange.setEnd(j11 - 1);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v0, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v1, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v0, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v1, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v2, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v3, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v4, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v5, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v6, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v18, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v7, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v13, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v14, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v8, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v16, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v9, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v17, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v10, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v18, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v28, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v19, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v20, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v13, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v21, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v14, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v22, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v19, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v20, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v28, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v32, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v23, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v21, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v33, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v24, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v22, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v34, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v25, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v15, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v35, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v26, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v23, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v16, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v32, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v27, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v37, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v33, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v38, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v34, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v39, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v40, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v41, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v38, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v43, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v39, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v44, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v28, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v41, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v29, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v42, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v30, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v43, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v31, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v44, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v48, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v32, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v51, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v52, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v33, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v54, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v35, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v50, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v28, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v51, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v57, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v34, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v58, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v35, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v59, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v36, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v52, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v60, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v37, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v54, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v62, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v63, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v64, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v65, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v66, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v59, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v67, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v68, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v43, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v69, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v62, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v70, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v38, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v63, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v71, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v39, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v72, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v66, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v73, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v67, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v68, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v48, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v69, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v76, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v70, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v77, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v78, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v79, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v51, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v73, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v80, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v52, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v81, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v82, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v76, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v83, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v77, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v84, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v57, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v78, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v40, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v79, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v85, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v41, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v80, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v86, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v42, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v81, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v87, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v43, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v82, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v88, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v44, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v89, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v45, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v90, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v46, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v64, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v85, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v91, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v47, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v65, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v86, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v92, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v48, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v66, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v87, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v93, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v49, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v50, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v51, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v52, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v53, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v54, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v55, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v56, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v57, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v95, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v88, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v60, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v96, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v89, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v61, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v97, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v90, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v62, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v98, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v71, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v91, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v63, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v99, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v64, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v100, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v65, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v101, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v94, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v66, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v102, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v95, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v67, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v103, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v76, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v96, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v68, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v97, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v105, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v69, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v98, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v106, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v70, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v79, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v99, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v107, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v71, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v80, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v100, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v108, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v72, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v101, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v109, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v73, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v110, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v74, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v111, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v75, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v83, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v104, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v112, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v76, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v84, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v105, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v113, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v77, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v108, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v114, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v78, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v109, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v79, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v110, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v80, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v88, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v111, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v117, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v81, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v114, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v82, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v18, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v115, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v83, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v19, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v92, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v120, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v84, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v20, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v117, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v121, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v85, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v21, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v118, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v122, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v86, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v119, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v87, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v23, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v120, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v124, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v88, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v24, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v121, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v89, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v25, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v97, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v126, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v90, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v123, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v127, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v91, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v34, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v27, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v124, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v128, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v92, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v28, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v125, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v129, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v93, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v29, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v99, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v126, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v130, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v94, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v131, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v95, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v132, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v96, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v32, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v133, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v97, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v33, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v103, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v134, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v98, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v131, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v135, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v39, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v35, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v132, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v136, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v100, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v36, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v133, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v137, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v101, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v37, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v134, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v138, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v102, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v139, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v103, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v140, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v104, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v38, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v107, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v141, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v105, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v39, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v108, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v142, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v106, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v137, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v107, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v41, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v138, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v108, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v42, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v111, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v145, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v109, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v43, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v141, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v146, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v110, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v44, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v142, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v147, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v111, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v45, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v114, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v143, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v148, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v112, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v46, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v115, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v144, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v149, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v113, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v47, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v145, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v150, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v114, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v48, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v146, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v115, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v49, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v120, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v147, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v152, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v116, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v50, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v121, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v148, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v153, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v117, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v38, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v149, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v154, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v118, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v51, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v150, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v155, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v119, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v52, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v151, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v120, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v53, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v152, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v121, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v54, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v126, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v153, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v158, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v122, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v55, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v154, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v159, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v123, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v56, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v155, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v124, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v57, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v156, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v125, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v58, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v158, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v162, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v126, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v59, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v159, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v127, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v60, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v160, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v128, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v61, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v134, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v161, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v165, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v129, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v163, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v164, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v166, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v130, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v50, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v63, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v165, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v167, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v131, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v64, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v166, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v132, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v65, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v167, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v133, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v170, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v134, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v171, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v135, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v68, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v172, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v136, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v69, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v144, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v173, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v137, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v172, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v174, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v138, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v55, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v71, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v173, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v139, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v72, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v174, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v140, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v73, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v150, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v175, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v177, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v141, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v176, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v178, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v142, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v95, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v74, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v177, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v143, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v178, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v144, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v75, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v179, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v145, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v180, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v182, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v146, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v182, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v184, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v148, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v149, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v184, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v186, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v150, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v78, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v151, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v186, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v188, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v152, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v79, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v187, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v189, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v153, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v80, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v188, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v190, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v154, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v57, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v81, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v189, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v191, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v155, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v82, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v190, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v192, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v156, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v83, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v191, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v193, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v157, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v158, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v159, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v84, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v160, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v193, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v197, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v161, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v102, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v85, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v194, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v162, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v195, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v199, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v163, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v168, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v88, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v197, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v165, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v89, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v198, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v202, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v166, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v90, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v171, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v167, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v91, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v168, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v92, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v169, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v200, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v201, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v202, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v203, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v178, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v179, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v208, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v212, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v209, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v210, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v211, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v183, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v212, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v215, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v187, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v216, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v188, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v217, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v93, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v170, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v94, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v171, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v172, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v96, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v97, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v175, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v177, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v101, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v178, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v102, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v179, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v103, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v180, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v181, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v14, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v105, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v106, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v16, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v184, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v18, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v186, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v108, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v187, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v20, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v109, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v188, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v21, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v110, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v189, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v219, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v215, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v111, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v190, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v220, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v23, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v112, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v191, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v221, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v217, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v24, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v113, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v192, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v222, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v218, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v25, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v193, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v26, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v194, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v27, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v114, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v195, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v225, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v28, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v115, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v196, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v226, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v29, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v116, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v197, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v227, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v223, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v118, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v31, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v199, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v32, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v200, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v120, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v33, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v121, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v35, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v203, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v37, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v205, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v125, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v38, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v206, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v126, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v39, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v207, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v127, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v40, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v208, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v209, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v42, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v44, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v212, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v214, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v215, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v48, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v216, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v217, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v50, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v218, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v138, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v51, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v220, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v139, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v140, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v145, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v146, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v147, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v148, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v225, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v234, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v221, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v149, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v52, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v150, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v151, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v54, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v226, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v222, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v227, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v223, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v152, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v228, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v237, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v224, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v153, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v154, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v57, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v155, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v225, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v58, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v226, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v59, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v227, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v60, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v228, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v229, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v160, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r60v62, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v230, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v231, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v232, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v233, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v238, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v81, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v251, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v161, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v163, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v166, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v167, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v168, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v256, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v257, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v170, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v211, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v258, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v171, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v259, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v260, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v88, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v261, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v172, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v174, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v177, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v178, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v113, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v265, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v93, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v179, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v41, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v266, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v180, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v114, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v267, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v181, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v115, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v214, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v268, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v185, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v116, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v269, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v117, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v270, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v229, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v239, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v230, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v240, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v186, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v96, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v231, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v241, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v274, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v46, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v275, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v276, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v118, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v220, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v119, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v277, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v280, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v103, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v281, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v120, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v122, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v282, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v121, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v123, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v106, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v283, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v232, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v242, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v233, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v243, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v107, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v284, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v124, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v196, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v52, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v285, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v234, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v235, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v245, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v197, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v125, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v286, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v236, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v246, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v237, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v247, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v198, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v126, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v226, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v287, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v238, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v248, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v239, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v249, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v240, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v250, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v85, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v241, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v251, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v242, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v252, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v86, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v243, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v253, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v199, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v109, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v244, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v254, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v87, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v245, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v255, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v200, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v127, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v246, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v256, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v247, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v257, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v128, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v110, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v290, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v248, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v258, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r61v89, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v249, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v259, resolved type: com.transsnet.downloader.core.thread.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v291, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v292, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r16v54, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v293, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v129, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v202, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v230, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v294, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v130, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v297, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v115, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v206, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v298, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v131, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v299, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v132, resolved type: java.io.InputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v251, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v252, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v254, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v300, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v301, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r26v30, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v258, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v259, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v302, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v303, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v208, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v238, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v270, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v271, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v241, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v274, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v275, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v276, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v277, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v278, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v209, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v279, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v284, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v285, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v286, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v287, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v288, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v289, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v290, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r56v211, resolved type: okhttp3.Call} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v310, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r9v0 */
    /* JADX WARNING: type inference failed for: r9v10 */
    /* JADX WARNING: type inference failed for: r60v15 */
    /* JADX WARNING: type inference failed for: r8v244 */
    /* JADX WARNING: type inference failed for: r9v250 */
    /* JADX WARNING: type inference failed for: r9v253 */
    /* JADX WARNING: type inference failed for: r9v255 */
    /* JADX WARNING: type inference failed for: r9v256 */
    /* JADX WARNING: type inference failed for: r9v257 */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02ce, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x02cf, code lost:
        r15 = r1;
        r4 = r26;
        r10 = r27;
        r17 = null;
        r45 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x02f1, code lost:
        r56 = r1;
        r5 = r25;
        r11 = r26;
        r10 = r27;
        r15 = null;
        r16 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x02fe, code lost:
        r56 = r1;
        r5 = r25;
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x030b, code lost:
        r56 = r1;
        r5 = r25;
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0353, code lost:
        r15 = r1;
        r5 = r25;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x035a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x035b, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x035f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x0360, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:133:0x0363, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0364, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0367, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:136:0x0368, code lost:
        r5 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x036b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x036c, code lost:
        r4 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x036f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0370, code lost:
        r4 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0373, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:142:0x0374, code lost:
        r4 = r28;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0377, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0378, code lost:
        r4 = r28;
        r15 = r31;
        r2 = r0;
        r56 = r1;
        r14 = r29;
        r7 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:516:0x0ae8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:517:0x0ae9, code lost:
        r56 = r1;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:520:0x0b10, code lost:
        r56 = r1;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:522:0x0b21, code lost:
        r56 = r1;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:524:0x0b32, code lost:
        r56 = r1;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:530:0x0b6d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:531:0x0b6e, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:532:0x0b83, code lost:
        r56 = r1;
        r17 = r10;
        r45 = r11;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:534:0x0b92, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:535:0x0b93, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r42 = r7;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r4 = r28;
        r1 = r29;
        r12 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:536:0x0bb1, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:537:0x0bb2, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r42 = r7;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r1 = r29;
        r12 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:538:0x0bd2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:539:0x0bd3, code lost:
        r56 = r1;
        r43 = r6;
        r42 = r7;
        r17 = r10;
        r45 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r11 = r29;
        r12 = r30;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:566:0x0ce3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:567:0x0ce4, code lost:
        r56 = r1;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r1 = r0;
        r4 = r26;
        r15 = r56;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:572:0x0d14, code lost:
        r56 = r1;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r5 = r25;
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:574:0x0d24, code lost:
        r56 = r1;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r5 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:576:0x0d34, code lost:
        r56 = r1;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r5 = r25;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:590:0x0da7, code lost:
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r5 = r25;
        r15 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:593:0x0dc3, code lost:
        r30 = r12;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r4 = r28;
        r1 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:594:0x0dde, code lost:
        r30 = r12;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r1 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:595:0x0df9, code lost:
        r30 = r12;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r11 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:596:0x0e14, code lost:
        r30 = r12;
        r31 = r15;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r7 = r22;
        r4 = r28;
        r15 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:597:0x0e2a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:598:0x0e2b, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r42 = r7;
        r29 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:599:0x0e36, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:600:0x0e37, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r42 = r7;
        r29 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:601:0x0e42, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:602:0x0e43, code lost:
        r56 = r1;
        r43 = r6;
        r42 = r7;
        r29 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:603:0x0e4c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:604:0x0e4d, code lost:
        r56 = r1;
        r44 = r3;
        r43 = r6;
        r29 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:605:0x0e56, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:606:0x0e57, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r44 = r28;
        r43 = r29;
        r28 = r10;
        r29 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r4 = r28;
        r1 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:607:0x0e73, code lost:
        r12 = null;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:608:0x0e76, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:609:0x0e77, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r44 = r28;
        r43 = r29;
        r28 = r10;
        r29 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r1 = r29;
        r14 = r43;
        r6 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:610:0x0e99, code lost:
        r12 = null;
        r11 = r11;
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:611:0x0e9c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:612:0x0e9d, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r28 = r10;
        r10 = r27;
        r43 = r29;
        r29 = r11;
        r11 = r26;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r11 = r29;
        r14 = r43;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:613:0x0ebb, code lost:
        r12 = null;
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:614:0x0ebe, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:615:0x0ebf, code lost:
        r56 = r1;
        r44 = r28;
        r43 = r29;
        r28 = r10;
        r29 = r11;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r7 = r6;
        r4 = r28;
        r15 = r29;
        r14 = r43;
        r6 = r44;
        r12 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:616:0x0ee2, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:617:0x0ee3, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r11 = r26;
        r44 = r28;
        r43 = r29;
        r28 = r10;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r4 = r28;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:618:0x0efe, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:619:0x0eff, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r11 = r26;
        r44 = r28;
        r28 = r10;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r14 = r29;
        r6 = r44;
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:620:0x0f20, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:621:0x0f21, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r28 = r10;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r4 = r28;
        r14 = r29;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:622:0x0f3b, code lost:
        r11 = null;
        r56 = r56;
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:623:0x0f3e, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:624:0x0f3f, code lost:
        r56 = r1;
        r11 = r26;
        r44 = r28;
        r28 = r10;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r7 = r6;
        r4 = r28;
        r14 = r29;
        r6 = r44;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:625:0x0f5b, code lost:
        r12 = null;
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:626:0x0f5f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:627:0x0f60, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r11 = r26;
        r10 = r27;
        r44 = r28;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r1 = null;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:628:0x0f78, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:629:0x0f79, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r14 = r29;
        r6 = r28;
        r1 = null;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:630:0x0f97, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:631:0x0f98, code lost:
        r56 = r1;
        r22 = r6;
        r42 = r7;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r14 = r29;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:632:0x0fb0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:633:0x0fb1, code lost:
        r56 = r1;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r7 = r6;
        r14 = r29;
        r6 = r28;
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:634:0x0fcb, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:635:0x0fcc, code lost:
        r56 = r1;
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r44 = r28;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r1 = null;
        r4 = 0;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:636:0x0fe3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:637:0x0fe4, code lost:
        r56 = r1;
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r14 = r29;
        r6 = r28;
        r1 = null;
        r4 = 0;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:638:0x1001, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:639:0x1002, code lost:
        r56 = r1;
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r5 = r24;
        r14 = r29;
        r4 = 0;
        r7 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:640:0x101a, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:641:0x101b, code lost:
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:643:0x1029, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:644:0x102a, code lost:
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r44 = r28;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:646:0x1046, code lost:
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:650:0x1058, code lost:
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:654:0x106a, code lost:
        r11 = r26;
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:658:0x107c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:659:0x107d, code lost:
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r44 = r28;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:662:0x109f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:663:0x10a0, code lost:
        r22 = r6;
        r11 = r26;
        r10 = r27;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:666:0x10be, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:667:0x10bf, code lost:
        r11 = r26;
        r10 = r27;
        r44 = r28;
        r43 = r29;
        r61 = r9;
        r9 = r8;
        r8 = r61;
        r2 = r0;
        r7 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:670:0x10e0, code lost:
        r10 = r27;
        r61 = r9;
        r9 = r8;
        r8 = r61;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:737:0x11fd, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:738:0x11ff, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:739:0x1201, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:740:0x1203, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:742:0x1207, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:743:0x1208, code lost:
        r31 = "UnSupported response code:";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:744:0x120b, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:745:0x120c, code lost:
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:748:0x121f, code lost:
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:750:0x1226, code lost:
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:752:0x122d, code lost:
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:760:0x1258, code lost:
        r9 = "download";
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:762:0x125d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:763:0x125e, code lost:
        r44 = " message:";
        r43 = " headers: ";
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:764:0x1269, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:765:0x126a, code lost:
        r44 = " message:";
        r43 = " headers: ";
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:766:0x1275, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:767:0x1276, code lost:
        r43 = " headers: ";
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:768:0x127f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:769:0x1280, code lost:
        r31 = "UnSupported response code:";
        r44 = " message:";
        r43 = " headers: ";
        r9 = "download";
        r11 = r26;
        r10 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:788:0x12d6, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:789:0x12d7, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:790:0x12df, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:791:0x12e0, code lost:
        r44 = " message:";
        r43 = " headers: ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:792:0x12e4, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:793:0x12ec, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:795:0x12f4, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:797:0x12fc, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:799:0x1304, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:800:0x1305, code lost:
        r44 = " message:";
        r43 = " headers: ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:802:0x1311, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:803:0x1312, code lost:
        r43 = " headers: ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:805:0x131f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:806:0x1320, code lost:
        r31 = "UnSupported response code:";
        r44 = " message:";
        r43 = " headers: ";
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r2 = r0;
        r26 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:807:0x1331, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r26 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:809:0x133b, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:810:0x133c, code lost:
        r25 = "， status = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:811:0x133f, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r5 = "， status = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:813:0x1348, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r5 = "， status = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:815:0x1351, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r5 = "， status = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:817:0x135a, code lost:
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r5 = "， status = ";
        r26 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:819:0x1365, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:820:0x1366, code lost:
        r24 = " e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:821:0x1369, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:822:0x136a, code lost:
        r24 = " e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:823:0x136d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:824:0x136e, code lost:
        r24 = " e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:825:0x1371, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:826:0x1372, code lost:
        r24 = " e = ";
        r25 = "， status = ";
        r44 = " message:";
        r43 = " headers: ";
        r17 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:837:?, code lost:
        r15 = java.lang.Integer.valueOf(r7.code());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:844:0x13fb, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:848:0x141f, code lost:
        r5 = "， status = ";
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:853:0x1457, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:854:0x1458, code lost:
        r1 = r0;
        r4 = r11;
        r17 = r15;
        r45 = r16;
        r10 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:855:0x1460, code lost:
        r5 = "， status = ";
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:859:0x1498, code lost:
        r5 = "， status = ";
        r9 = "download";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:863:0x14d0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:864:0x14d1, code lost:
        r14 = " headers: ";
        r9 = "download";
        r6 = " message:";
        r5 = " e = ";
        r11 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r2 = r0;
        r22 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:872:?, code lost:
        r15 = java.lang.Integer.valueOf(r7.code());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:880:0x1533, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:886:0x155a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:887:0x155b, code lost:
        r5 = " e = ";
        r14 = " headers: ";
        r26 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r9 = "download";
        r2 = r0;
        r22 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:891:?, code lost:
        r15 = java.lang.Integer.valueOf(r7.code());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:894:0x1597, code lost:
        r9 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:895:?, code lost:
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:896:0x159d, code lost:
        r15 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:900:0x15c0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:901:0x15c1, code lost:
        r31 = "UnSupported response code:";
        r14 = " headers: ";
        r17 = r7;
        r26 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r9 = "download";
        r6 = " message:";
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:907:0x164a, code lost:
        r5 = "， status = ";
        r26 = r10;
        r10 = "RandomAccessFile close fail, e = ";
        r9 = "download";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:912:0x1681, code lost:
        r15.cancel();
        r1 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:916:?, code lost:
        r16.close();
        r1 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:917:0x1694, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:918:0x1695, code lost:
        lg.a.f27369a.i(r9, r10 + r0, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:921:?, code lost:
        r17.close();
        r1 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:922:0x16b3, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:923:0x16b4, code lost:
        lg.a.f27369a.i(r9, r26 + r0, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:929:0x16db, code lost:
        r15.cancel();
        r2 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:933:?, code lost:
        r45.close();
        r2 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:934:0x16ee, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:935:0x16ef, code lost:
        lg.a.f27369a.i(r9, r10 + r0, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:938:?, code lost:
        r17.close();
        r2 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:939:0x170d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:940:0x170e, code lost:
        lg.a.f27369a.i(r9, r4 + r0, true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:943:0x1728, code lost:
        r2.invoke();
        r2 = kotlin.Unit.f74408a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:952:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02ce A[ExcHandler: all (th java.lang.Throwable), Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:115:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:117:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:119:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:128:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x0363 A[ExcHandler: ProtocolException (e java.net.ProtocolException), Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x036b A[ExcHandler: Exception (e java.lang.Exception), Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x036f A[ExcHandler: IOException (e java.io.IOException), Splitter:B:97:0x0283] */
    /* JADX WARNING: Removed duplicated region for block: B:516:0x0ae8 A[ExcHandler: all (th java.lang.Throwable), PHI: r1 r8 r9 r10 r11 
      PHI: (r1v100 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v152 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v188 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v186 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v160 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:521:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), PHI: r1 r8 r9 r10 r11 
      PHI: (r1v99 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v150 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v186 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v184 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v158 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:523:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), PHI: r1 r8 r9 r10 r11 
      PHI: (r1v98 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v148 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v184 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v182 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v156 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:525:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), PHI: r1 r8 r9 r10 r11 
      PHI: (r1v97 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v146 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v182 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v180 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v154 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:530:0x0b6d A[ExcHandler: DownloadException (e com.transsion.baselib.db.download.DownloadException), PHI: r1 r3 r6 r8 r9 r10 r11 
      PHI: (r1v96 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r3v54 java.lang.String) = (r3v53 java.lang.String), (r3v53 java.lang.String), (r3v55 java.lang.String), (r3v55 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v46 java.lang.String) = (r6v41 java.lang.String), (r6v41 java.lang.String), (r6v49 java.lang.String), (r6v49 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v144 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v180 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v178 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v152 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:533:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), PHI: r1 r8 r9 r10 r11 
      PHI: (r1v95 okhttp3.Call) = (r1v68 okhttp3.Call), (r1v68 okhttp3.Call), (r1v102 okhttp3.Call), (r1v102 okhttp3.Call) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r8v142 java.lang.String) = (r8v59 java.lang.String), (r8v59 java.lang.String), (r8v161 java.lang.String), (r8v161 java.lang.String) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v178 com.transsnet.downloader.core.thread.b) = (r9v104 com.transsnet.downloader.core.thread.b), (r9v104 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b), (r9v197 com.transsnet.downloader.core.thread.b) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v176 java.io.InputStream) = (r10v163 java.io.InputStream), (r10v163 java.io.InputStream), (r10v193 java.io.InputStream), (r10v193 java.io.InputStream) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v151 java.io.RandomAccessFile) = (r11v146 java.io.RandomAccessFile), (r11v146 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile), (r11v165 java.io.RandomAccessFile) binds: [B:184:0x0459, B:185:?, B:187:0x046f, B:188:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:184:0x0459] */
    /* JADX WARNING: Removed duplicated region for block: B:566:0x0ce3 A[ExcHandler: all (r0v88 'th' java.lang.Throwable A[CUSTOM_DECLARE]), Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:573:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:575:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:577:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:591:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:632:0x0fb0 A[ExcHandler: DownloadException (r0v87 'e' com.transsion.baselib.db.download.DownloadException A[CUSTOM_DECLARE]), Splitter:B:83:0x025d] */
    /* JADX WARNING: Removed duplicated region for block: B:640:0x101a A[ExcHandler: all (th java.lang.Throwable), Splitter:B:35:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:647:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:35:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:651:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:35:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:655:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:35:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:671:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:35:0x010a] */
    /* JADX WARNING: Removed duplicated region for block: B:715:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:719:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:723:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:736:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:737:0x11fd A[ExcHandler: all (th java.lang.Throwable), Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:738:0x11ff A[ExcHandler: Exception (e java.lang.Exception), Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:739:0x1201 A[ExcHandler: IOException (e java.io.IOException), Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:740:0x1203 A[ExcHandler: ProtocolException (e java.net.ProtocolException), Splitter:B:24:0x0062] */
    /* JADX WARNING: Removed duplicated region for block: B:744:0x120b A[ExcHandler: all (th java.lang.Throwable), Splitter:B:18:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:749:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:18:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:751:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:18:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:753:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:18:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:761:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:18:0x0054] */
    /* JADX WARNING: Removed duplicated region for block: B:788:0x12d6 A[ExcHandler: all (th java.lang.Throwable), Splitter:B:1:0x0025] */
    /* JADX WARNING: Removed duplicated region for block: B:799:0x1304 A[ExcHandler: IOException (e java.io.IOException), Splitter:B:9:0x003c] */
    /* JADX WARNING: Removed duplicated region for block: B:802:0x1311 A[ExcHandler: ProtocolException (e java.net.ProtocolException), Splitter:B:9:0x003c] */
    /* JADX WARNING: Removed duplicated region for block: B:805:0x131f A[ExcHandler: DownloadException (r0v30 'e' com.transsion.baselib.db.download.DownloadException A[CUSTOM_DECLARE]), Splitter:B:6:0x0034] */
    /* JADX WARNING: Removed duplicated region for block: B:812:? A[ExcHandler: QuitDPRestartException (unused com.transsnet.downloader.core.thread.QuitDPRestartException), SYNTHETIC, Splitter:B:3:0x0027] */
    /* JADX WARNING: Removed duplicated region for block: B:814:? A[ExcHandler: ReDownloadException (unused com.transsnet.downloader.core.thread.ReDownloadException), SYNTHETIC, Splitter:B:3:0x0027] */
    /* JADX WARNING: Removed duplicated region for block: B:816:? A[ExcHandler: RestartException (unused com.transsnet.downloader.core.thread.RestartException), SYNTHETIC, Splitter:B:3:0x0027] */
    /* JADX WARNING: Removed duplicated region for block: B:818:? A[ExcHandler: DownloadPauseException (unused com.transsnet.downloader.exception.DownloadPauseException), SYNTHETIC, Splitter:B:3:0x0027] */
    /* JADX WARNING: Removed duplicated region for block: B:825:0x1371 A[ExcHandler: Exception (e java.lang.Exception), Splitter:B:1:0x0025] */
    /* JADX WARNING: Removed duplicated region for block: B:836:0x13e9 A[SYNTHETIC, Splitter:B:836:0x13e9] */
    /* JADX WARNING: Removed duplicated region for block: B:844:0x13fb A[Catch:{ all -> 0x13f2, all -> 0x13f8 }] */
    /* JADX WARNING: Removed duplicated region for block: B:871:0x151e A[SYNTHETIC, Splitter:B:871:0x151e] */
    /* JADX WARNING: Removed duplicated region for block: B:880:0x1533 A[Catch:{ all -> 0x1527, all -> 0x152d }] */
    /* JADX WARNING: Removed duplicated region for block: B:890:0x158d A[SYNTHETIC, Splitter:B:890:0x158d] */
    /* JADX WARNING: Removed duplicated region for block: B:896:0x159d A[Catch:{ all -> 0x1527, all -> 0x152d }] */
    /* JADX WARNING: Removed duplicated region for block: B:912:0x1681  */
    /* JADX WARNING: Removed duplicated region for block: B:915:0x168e A[SYNTHETIC, Splitter:B:915:0x168e] */
    /* JADX WARNING: Removed duplicated region for block: B:920:0x16ad A[SYNTHETIC, Splitter:B:920:0x16ad] */
    /* JADX WARNING: Removed duplicated region for block: B:929:0x16db  */
    /* JADX WARNING: Removed duplicated region for block: B:932:0x16e8 A[SYNTHETIC, Splitter:B:932:0x16e8] */
    /* JADX WARNING: Removed duplicated region for block: B:937:0x1707 A[SYNTHETIC, Splitter:B:937:0x1707] */
    /* JADX WARNING: Removed duplicated region for block: B:943:0x1728  */
    /* JADX WARNING: Removed duplicated region for block: B:952:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void f() {
        /*
            r62 = this;
            r8 = r62
            r9 = 1
            java.lang.String r1 = "UnSupported response code:"
            java.lang.String r2 = ", rangeId = "
            java.lang.String r3 = " e = "
            java.lang.String r10 = "inputStream close fail, e = "
            java.lang.String r11 = "RandomAccessFile close fail, e = "
            java.lang.String r4 = "， status = "
            java.lang.String r5 = " message:"
            java.lang.String r6 = " headers: "
            java.lang.String r12 = "download"
            java.lang.String r7 = ""
            com.transsion.baselib.db.download.DownloadBean r13 = r8.downloadInfo
            java.lang.String r13 = r13.getTotalTitleName()
            java.lang.Thread r14 = java.lang.Thread.currentThread()
            java.lang.String r14 = r14.getName()
            com.transsion.baselib.db.download.DownloadRange r15 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x164a, DownloadException -> 0x15c0, ProtocolException -> 0x155a, IOException -> 0x14d0, RestartException -> 0x1498, ReDownloadException -> 0x1460, QuitDPRestartException -> 0x141f, Exception -> 0x1371, all -> 0x12d6 }
            r15.setDownloading(r9)     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x1390, ProtocolException -> 0x1388, IOException -> 0x137e, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1371, all -> 0x12d6 }
            lg.a$a r15 = lg.a.f27369a     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x1390, ProtocolException -> 0x1388, IOException -> 0x137e, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1371, all -> 0x12d6 }
            com.transsion.baselib.db.download.DownloadBean r9 = r8.downloadInfo     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x1390, ProtocolException -> 0x1388, IOException -> 0x137e, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1371, all -> 0x12d6 }
            java.lang.String r9 = r9.getResourceId()     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x1390, ProtocolException -> 0x1388, IOException -> 0x137e, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1371, all -> 0x12d6 }
            r17 = r7
            com.transsion.baselib.db.download.DownloadBean r7 = r8.downloadInfo     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x131f, ProtocolException -> 0x136d, IOException -> 0x1369, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1365, all -> 0x12d6 }
            java.lang.String r7 = r7.getSubjectId()     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x131f, ProtocolException -> 0x136d, IOException -> 0x1369, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x1365, all -> 0x12d6 }
            r24 = r3
            com.transsion.baselib.db.download.DownloadBean r3 = r8.downloadInfo     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x131f, ProtocolException -> 0x1311, IOException -> 0x1304, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x133b, all -> 0x12d6 }
            java.lang.String r3 = r3.getUrl()     // Catch:{ DownloadPauseException -> 0x135a, DownloadException -> 0x131f, ProtocolException -> 0x1311, IOException -> 0x1304, RestartException -> 0x1351, ReDownloadException -> 0x1348, QuitDPRestartException -> 0x133f, Exception -> 0x133b, all -> 0x12d6 }
            r25 = r4
            com.transsion.baselib.db.download.DownloadRange r4 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x1331, DownloadException -> 0x131f, ProtocolException -> 0x1311, IOException -> 0x1304, RestartException -> 0x12fc, ReDownloadException -> 0x12f4, QuitDPRestartException -> 0x12ec, Exception -> 0x12df, all -> 0x12d6 }
            int r4 = r4.getThreadId()     // Catch:{ DownloadPauseException -> 0x1331, DownloadException -> 0x131f, ProtocolException -> 0x1311, IOException -> 0x1304, RestartException -> 0x12fc, ReDownloadException -> 0x12f4, QuitDPRestartException -> 0x12ec, Exception -> 0x12df, all -> 0x12d6 }
            r26 = r10
            com.transsion.baselib.db.download.DownloadRange r10 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x12d2, DownloadException -> 0x12c5, ProtocolException -> 0x12bc, IOException -> 0x12b1, RestartException -> 0x12ab, ReDownloadException -> 0x12a5, QuitDPRestartException -> 0x129f, Exception -> 0x1294, all -> 0x128d }
            int r10 = r10.getRangeId()     // Catch:{ DownloadPauseException -> 0x12d2, DownloadException -> 0x12c5, ProtocolException -> 0x12bc, IOException -> 0x12b1, RestartException -> 0x12ab, ReDownloadException -> 0x12a5, QuitDPRestartException -> 0x129f, Exception -> 0x1294, all -> 0x128d }
            r27 = r11
            com.transsion.baselib.db.download.DownloadRange r11 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x1258, DownloadException -> 0x127f, ProtocolException -> 0x1275, IOException -> 0x1269, RestartException -> 0x122d, ReDownloadException -> 0x1226, QuitDPRestartException -> 0x121f, Exception -> 0x125d, all -> 0x120b }
            r28 = r5
            r29 = r6
            long r5 = r11.getStart()     // Catch:{ DownloadPauseException -> 0x1258, DownloadException -> 0x124a, ProtocolException -> 0x1240, IOException -> 0x1234, RestartException -> 0x122d, ReDownloadException -> 0x1226, QuitDPRestartException -> 0x121f, Exception -> 0x1213, all -> 0x120b }
            com.transsion.baselib.db.download.DownloadRange r11 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x1258, DownloadException -> 0x124a, ProtocolException -> 0x1240, IOException -> 0x1234, RestartException -> 0x122d, ReDownloadException -> 0x1226, QuitDPRestartException -> 0x121f, Exception -> 0x1213, all -> 0x120b }
            r30 = r12
            long r11 = r11.getProgress()     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1207, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            r31 = r1
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1205, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            r18 = r11
            long r11 = r1.getEnd()     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1205, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            int r1 = r8.bufferSize     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1205, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            r20 = r15
            com.transsion.baselib.db.download.DownloadBean r15 = r8.downloadInfo     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1205, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            java.lang.String r15 = r15.getPath()     // Catch:{ DownloadPauseException -> 0x11f7, DownloadException -> 0x1205, ProtocolException -> 0x1203, IOException -> 0x1201, RestartException -> 0x11c2, ReDownloadException -> 0x11b8, QuitDPRestartException -> 0x11ae, Exception -> 0x11ff, all -> 0x11fd }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.<init>()     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r21 = r15
            java.lang.String r15 = "\n                OkHttp executeDownload----name = "
            r8.append(r15)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r13)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r15 = "，resourceId = "
            r8.append(r15)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r9)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r9 = "，subjectId = "
            r8.append(r9)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r7)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r7 = "，\n                thread = "
            r8.append(r7)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r14)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r7 = " , url = "
            r8.append(r7)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r3 = "\n                threadId = "
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r4)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r2)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r10)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r3 = " \n                range.start = "
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r5)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r3 = ", range.progress = "
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r3 = r18
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r3 = ", range.end ="
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r11)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r3 = ",buffer_size = "
            r8.append(r3)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r8.append(r1)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r1 = "\n                path = "
            r8.append(r1)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r1 = r21
            r8.append(r1)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r1 = "\n            "
            r8.append(r1)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r1 = r8.toString()     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String r1 = kotlin.text.StringsKt.n(r1)     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch:{ DownloadPauseException -> 0x11f5, DownloadException -> 0x11e6, ProtocolException -> 0x11d9, IOException -> 0x11ca, RestartException -> 0x11c0, ReDownloadException -> 0x11b6, QuitDPRestartException -> 0x11ac, Exception -> 0x119d, all -> 0x1192 }
            r3 = r20
            r8 = r30
            r4 = 1
            r3.p(r8, r1, r4)     // Catch:{ DownloadPauseException -> 0x118b, DownloadException -> 0x117e, ProtocolException -> 0x1173, IOException -> 0x1166, RestartException -> 0x115d, ReDownloadException -> 0x1154, QuitDPRestartException -> 0x114b, Exception -> 0x113e, all -> 0x1134 }
            r62.e()     // Catch:{ DownloadPauseException -> 0x118b, DownloadException -> 0x117e, ProtocolException -> 0x1173, IOException -> 0x1166, RestartException -> 0x115d, ReDownloadException -> 0x1154, QuitDPRestartException -> 0x114b, Exception -> 0x113e, all -> 0x1134 }
            com.transsnet.downloader.manager.DownloadEsHelper$a r1 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ DownloadPauseException -> 0x118b, DownloadException -> 0x117e, ProtocolException -> 0x1173, IOException -> 0x1166, RestartException -> 0x115d, ReDownloadException -> 0x1154, QuitDPRestartException -> 0x114b, Exception -> 0x113e, all -> 0x1134 }
            com.transsnet.downloader.manager.DownloadEsHelper r1 = r1.a()     // Catch:{ DownloadPauseException -> 0x118b, DownloadException -> 0x117e, ProtocolException -> 0x1173, IOException -> 0x1166, RestartException -> 0x115d, ReDownloadException -> 0x1154, QuitDPRestartException -> 0x114b, Exception -> 0x113e, all -> 0x1134 }
            r1.h()     // Catch:{ DownloadPauseException -> 0x118b, DownloadException -> 0x117e, ProtocolException -> 0x1173, IOException -> 0x1166, RestartException -> 0x115d, ReDownloadException -> 0x1154, QuitDPRestartException -> 0x114b, Exception -> 0x113e, all -> 0x1134 }
            r9 = r62
            com.transsion.baselib.db.download.DownloadRange r1 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            long r4 = r1.getStart()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            com.transsion.baselib.db.download.DownloadRange r1 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            long r6 = r1.getEnd()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            com.transsion.baselib.db.download.DownloadBean r1 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.Long r1 = r1.getSize()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r10 = 1
            if (r1 == 0) goto L_0x01ef
            long r18 = r1.longValue()     // Catch:{ DownloadPauseException -> 0x01df, DownloadException -> 0x01c5, ProtocolException -> 0x01aa, IOException -> 0x018b, RestartException -> 0x0179, ReDownloadException -> 0x0167, QuitDPRestartException -> 0x0155, Exception -> 0x0138, all -> 0x0126 }
            goto L_0x01f1
        L_0x0126:
            r0 = move-exception
            r1 = r0
            r4 = r26
            r10 = r27
            r15 = 0
            r17 = 0
            r45 = 0
        L_0x0131:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x16d9
        L_0x0138:
            r0 = move-exception
            r2 = r0
            r22 = r17
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r1 = 0
            r4 = 0
            r7 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
        L_0x014e:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x13a4
        L_0x0155:
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            r56 = 0
        L_0x0160:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x1428
        L_0x0167:
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            r56 = 0
        L_0x0172:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x1469
        L_0x0179:
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            r56 = 0
        L_0x0184:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x14a1
        L_0x018b:
            r0 = move-exception
            r2 = r0
            r22 = r17
            r5 = r24
            r11 = r26
            r10 = r27
            r6 = r28
            r14 = r29
            r1 = 0
            r4 = 0
            r7 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
        L_0x01a3:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x14e1
        L_0x01aa:
            r0 = move-exception
            r2 = r0
            r22 = r17
            r5 = r24
            r10 = r27
            r14 = r29
            r4 = 0
            r7 = 0
            r11 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
        L_0x01be:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x1568
        L_0x01c5:
            r0 = move-exception
            r2 = r0
            r7 = r17
            r10 = r27
            r6 = r28
            r14 = r29
            r4 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r45 = 0
            r56 = 0
        L_0x01d8:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x15ce
        L_0x01df:
            r5 = r25
            r10 = r27
            r15 = 0
        L_0x01e4:
            r16 = 0
            r17 = 0
        L_0x01e8:
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x1651
        L_0x01ef:
            r18 = r10
        L_0x01f1:
            int r1 = (r6 > r18 ? 1 : (r6 == r18 ? 0 : -1))
            if (r1 < 0) goto L_0x0205
            com.transsion.baselib.db.download.DownloadBean r1 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x01df, DownloadException -> 0x01c5, ProtocolException -> 0x01aa, IOException -> 0x018b, RestartException -> 0x0179, ReDownloadException -> 0x0167, QuitDPRestartException -> 0x0155, Exception -> 0x0138, all -> 0x0126 }
            java.lang.Long r1 = r1.getSize()     // Catch:{ DownloadPauseException -> 0x01df, DownloadException -> 0x01c5, ProtocolException -> 0x01aa, IOException -> 0x018b, RestartException -> 0x0179, ReDownloadException -> 0x0167, QuitDPRestartException -> 0x0155, Exception -> 0x0138, all -> 0x0126 }
            if (r1 == 0) goto L_0x0202
            long r6 = r1.longValue()     // Catch:{ DownloadPauseException -> 0x01df, DownloadException -> 0x01c5, ProtocolException -> 0x01aa, IOException -> 0x018b, RestartException -> 0x0179, ReDownloadException -> 0x0167, QuitDPRestartException -> 0x0155, Exception -> 0x0138, all -> 0x0126 }
            goto L_0x0203
        L_0x0202:
            r6 = r10
        L_0x0203:
            long r6 = r6 - r10
            goto L_0x020b
        L_0x0205:
            com.transsion.baselib.db.download.DownloadRange r1 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            long r6 = r1.getEnd()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
        L_0x020b:
            com.transsion.baselib.db.download.DownloadRange r1 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            long r18 = r1.getProgress()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            long r4 = r4 + r18
            com.transsnet.downloader.core.b$a r1 = com.transsnet.downloader.core.b.f70696c     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            com.transsnet.downloader.core.b r1 = r1.a()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            okhttp3.OkHttpClient r1 = r1.c()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            okhttp3.Request$Builder r12 = new okhttp3.Request$Builder     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r12.<init>()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            com.transsion.baselib.db.download.DownloadBean r15 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.String r15 = r15.getUrl()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r12.url((java.lang.String) r15)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r15.<init>()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r15.append(r4)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.String r10 = "-"
            r15.append(r10)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            r15.append(r6)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.String r6 = r15.toString()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x1122, ProtocolException -> 0x1112, IOException -> 0x10ff, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x10ec, all -> 0x101a }
            java.lang.String r7 = "Range"
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            r10.<init>()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            java.lang.String r11 = "bytes="
            r10.append(r11)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            r10.append(r6)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            java.lang.String r10 = r10.toString()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            r12.addHeader(r7, r10)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            okhttp3.Request r7 = r12.build()     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            okhttp3.Call r1 = r1.newCall(r7)     // Catch:{ DownloadPauseException -> 0x10e0, DownloadException -> 0x10be, ProtocolException -> 0x109f, IOException -> 0x107c, RestartException -> 0x106a, ReDownloadException -> 0x1058, QuitDPRestartException -> 0x1046, Exception -> 0x1029, all -> 0x101a }
            okhttp3.Response r7 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r1)     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0fb0, ProtocolException -> 0x1001, IOException -> 0x0fe3, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0fcb, all -> 0x0ce3 }
            int r10 = r7.code()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0fb0, ProtocolException -> 0x0f97, IOException -> 0x0f78, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0f5f, all -> 0x0ce3 }
            java.lang.String r11 = r7.message()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0f3e, ProtocolException -> 0x0f20, IOException -> 0x0efe, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0ee2, all -> 0x0ce3 }
            okhttp3.Headers r12 = r7.headers()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0ebe, ProtocolException -> 0x0e9c, IOException -> 0x0e76, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0e56, all -> 0x0ce3 }
            r15 = 206(0xce, float:2.89E-43)
            if (r10 == r15) goto L_0x0275
            r15 = 200(0xc8, float:2.8E-43)
            if (r10 != r15) goto L_0x0281
        L_0x0275:
            r22 = r6
            r3 = r28
            r6 = r29
            r15 = r31
            r28 = r10
            goto L_0x0384
        L_0x0281:
            java.lang.String r18 = "download"
            com.transsion.baselib.db.download.DownloadRange r2 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            int r2 = r2.getRangeId()     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r4.<init>()     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            java.lang.String r5 = "----download error, rangeId = "
            r4.append(r5)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r4.append(r2)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            java.lang.String r19 = r4.toString()     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r21 = 4
            r22 = 0
            r20 = 0
            r17 = r3
            lg.a.C0299a.f(r17, r18, r19, r20, r21, r22)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            com.transsion.baselib.db.download.DownloadException r2 = new com.transsion.baselib.db.download.DownloadException     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r3.<init>()     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0377, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r15 = r31
            r3.append(r15)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0373, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r3.append(r10)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0373, ProtocolException -> 0x0363, IOException -> 0x036f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x036b, all -> 0x02ce }
            r4 = r28
            r3.append(r4)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0367, ProtocolException -> 0x0363, IOException -> 0x035f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x035a, all -> 0x02ce }
            r3.append(r11)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0367, ProtocolException -> 0x0363, IOException -> 0x035f, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x035a, all -> 0x02ce }
            r5 = r29
            r3.append(r5)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0340, ProtocolException -> 0x032e, IOException -> 0x0318, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x02db, all -> 0x02ce }
            r3.append(r12)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0340, ProtocolException -> 0x032e, IOException -> 0x0318, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x02db, all -> 0x02ce }
            java.lang.String r3 = r3.toString()     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0340, ProtocolException -> 0x032e, IOException -> 0x0318, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x02db, all -> 0x02ce }
            r13 = 8
            r2.<init>((int) r13, (java.lang.String) r3)     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0340, ProtocolException -> 0x032e, IOException -> 0x0318, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x02db, all -> 0x02ce }
            throw r2     // Catch:{ DownloadPauseException -> 0x0353, DownloadException -> 0x0340, ProtocolException -> 0x032e, IOException -> 0x0318, RestartException -> 0x030b, ReDownloadException -> 0x02fe, QuitDPRestartException -> 0x02f1, Exception -> 0x02db, all -> 0x02ce }
        L_0x02ce:
            r0 = move-exception
            r15 = r1
            r4 = r26
            r10 = r27
            r17 = 0
            r45 = 0
        L_0x02d8:
            r1 = r0
            goto L_0x0131
        L_0x02db:
            r0 = move-exception
        L_0x02dc:
            r2 = r0
            r56 = r1
            r44 = r4
            r43 = r5
            r22 = r6
            r4 = r10
            r1 = r11
            r11 = r26
            r10 = r27
            r17 = 0
            r45 = 0
            goto L_0x014e
        L_0x02f1:
            r56 = r1
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            goto L_0x0160
        L_0x02fe:
            r56 = r1
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            goto L_0x0172
        L_0x030b:
            r56 = r1
            r5 = r25
            r11 = r26
            r10 = r27
            r15 = 0
            r16 = 0
            goto L_0x0184
        L_0x0318:
            r0 = move-exception
        L_0x0319:
            r2 = r0
            r56 = r1
            r14 = r5
            r22 = r6
            r1 = r11
            r5 = r24
            r11 = r26
            r17 = 0
            r45 = 0
            r6 = r4
            r4 = r10
            r10 = r27
            goto L_0x01a3
        L_0x032e:
            r0 = move-exception
        L_0x032f:
            r2 = r0
            r56 = r1
            r14 = r5
            r22 = r6
            r4 = r10
            r5 = r24
            r10 = r27
            r17 = 0
            r45 = 0
            goto L_0x01be
        L_0x0340:
            r0 = move-exception
        L_0x0341:
            r2 = r0
            r56 = r1
            r14 = r5
            r7 = r6
            r31 = r15
        L_0x0348:
            r16 = 0
            r45 = 0
            r6 = r4
            r4 = r10
            r15 = r11
            r10 = r27
            goto L_0x01d8
        L_0x0353:
            r15 = r1
            r5 = r25
            r10 = r27
            goto L_0x01e4
        L_0x035a:
            r0 = move-exception
        L_0x035b:
            r5 = r29
            goto L_0x02dc
        L_0x035f:
            r0 = move-exception
        L_0x0360:
            r5 = r29
            goto L_0x0319
        L_0x0363:
            r0 = move-exception
            r5 = r29
            goto L_0x032f
        L_0x0367:
            r0 = move-exception
        L_0x0368:
            r5 = r29
            goto L_0x0341
        L_0x036b:
            r0 = move-exception
            r4 = r28
            goto L_0x035b
        L_0x036f:
            r0 = move-exception
            r4 = r28
            goto L_0x0360
        L_0x0373:
            r0 = move-exception
            r4 = r28
            goto L_0x0368
        L_0x0377:
            r0 = move-exception
            r4 = r28
            r5 = r29
            r15 = r31
            r2 = r0
            r56 = r1
            r14 = r5
            r7 = r6
            goto L_0x0348
        L_0x0384:
            com.transsnet.downloader.proxy.b r10 = r9.proxyHelper     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0e4c, ProtocolException -> 0x0e42, IOException -> 0x0e36, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0e2a, all -> 0x0ce3 }
            r29 = r11
            java.lang.String r11 = "content-type"
            r30 = r12
            r12 = 2
            r31 = r15
            r15 = 0
            java.lang.String r11 = okhttp3.Response.header$default(r7, r11, r15, r12, r15)     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            if (r11 != 0) goto L_0x0430
            java.lang.String r11 = "video/mp4"
            goto L_0x0430
        L_0x039a:
            r0 = move-exception
            r17 = r15
            r45 = r17
            r4 = r26
            r10 = r27
            r15 = r1
            goto L_0x02d8
        L_0x03a6:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r44 = r3
            r43 = r6
            r17 = r15
            r45 = r17
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            goto L_0x014e
        L_0x03be:
            r56 = r1
            r16 = r15
        L_0x03c2:
            r5 = r25
            r11 = r26
            r10 = r27
            goto L_0x0160
        L_0x03ca:
            r56 = r1
            r16 = r15
        L_0x03ce:
            r5 = r25
            r11 = r26
            r10 = r27
            goto L_0x0172
        L_0x03d6:
            r56 = r1
            r16 = r15
        L_0x03da:
            r5 = r25
            r11 = r26
            r10 = r27
            goto L_0x0184
        L_0x03e2:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r14 = r6
            r17 = r15
            r45 = r17
            r5 = r24
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            r6 = r3
            goto L_0x01a3
        L_0x03fa:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r14 = r6
            r17 = r15
            r45 = r17
            r5 = r24
            r10 = r27
            r4 = r28
            r11 = r29
            r12 = r30
            goto L_0x01be
        L_0x040f:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r14 = r6
            r16 = r15
            r45 = r16
            r7 = r22
            r10 = r27
            r4 = r28
            r15 = r29
            r12 = r30
            r6 = r3
            goto L_0x01d8
        L_0x0425:
            r16 = r15
            r17 = r16
            r5 = r25
            r10 = r27
            r15 = r1
            goto L_0x01e8
        L_0x0430:
            com.transsion.baselib.db.download.DownloadBean r12 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            java.lang.String r12 = r12.getResourceId()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            if (r12 != 0) goto L_0x043a
            r12 = r17
        L_0x043a:
            r10.j(r11, r12)     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            r62.b()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            okhttp3.ResponseBody r10 = r7.body()     // Catch:{ DownloadPauseException -> 0x0da7, DownloadException -> 0x0d86, ProtocolException -> 0x0d67, IOException -> 0x0d44, RestartException -> 0x0d34, ReDownloadException -> 0x0d24, QuitDPRestartException -> 0x0d14, Exception -> 0x0cf7, all -> 0x0ce3 }
            if (r10 == 0) goto L_0x044b
            java.io.InputStream r10 = r10.byteStream()     // Catch:{ DownloadPauseException -> 0x0425, DownloadException -> 0x040f, ProtocolException -> 0x03fa, IOException -> 0x03e2, RestartException -> 0x03d6, ReDownloadException -> 0x03ca, QuitDPRestartException -> 0x03be, Exception -> 0x03a6, all -> 0x039a }
            goto L_0x044c
        L_0x044b:
            r10 = r15
        L_0x044c:
            java.io.RandomAccessFile r11 = new java.io.RandomAccessFile     // Catch:{ DownloadPauseException -> 0x0cd0, DownloadException -> 0x0cab, ProtocolException -> 0x0c8a, IOException -> 0x0c65, RestartException -> 0x0c50, ReDownloadException -> 0x0c3b, QuitDPRestartException -> 0x0c26, Exception -> 0x0c07, all -> 0x0bf1 }
            com.transsion.baselib.db.download.DownloadBean r12 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x0cd0, DownloadException -> 0x0cab, ProtocolException -> 0x0c8a, IOException -> 0x0c65, RestartException -> 0x0c50, ReDownloadException -> 0x0c3b, QuitDPRestartException -> 0x0c26, Exception -> 0x0c07, all -> 0x0bf1 }
            java.lang.String r12 = r12.getPath()     // Catch:{ DownloadPauseException -> 0x0cd0, DownloadException -> 0x0cab, ProtocolException -> 0x0c8a, IOException -> 0x0c65, RestartException -> 0x0c50, ReDownloadException -> 0x0c3b, QuitDPRestartException -> 0x0c26, Exception -> 0x0c07, all -> 0x0bf1 }
            java.lang.String r15 = "rwd"
            r11.<init>(r12, r15)     // Catch:{ DownloadPauseException -> 0x0cd0, DownloadException -> 0x0cab, ProtocolException -> 0x0c8a, IOException -> 0x0c65, RestartException -> 0x0c50, ReDownloadException -> 0x0c3b, QuitDPRestartException -> 0x0c26, Exception -> 0x0c07, all -> 0x0bf1 }
            r11.seek(r4)     // Catch:{ DownloadPauseException -> 0x0b83, DownloadException -> 0x0b6d, ProtocolException -> 0x0bd2, IOException -> 0x0bb1, RestartException -> 0x0b32, ReDownloadException -> 0x0b21, QuitDPRestartException -> 0x0b10, Exception -> 0x0b92, all -> 0x0ae8 }
            int r4 = r9.bufferSize     // Catch:{ DownloadPauseException -> 0x0b83, DownloadException -> 0x0b6d, ProtocolException -> 0x0bd2, IOException -> 0x0bb1, RestartException -> 0x0b32, ReDownloadException -> 0x0b21, QuitDPRestartException -> 0x0b10, Exception -> 0x0b92, all -> 0x0ae8 }
            byte[] r4 = new byte[r4]     // Catch:{ DownloadPauseException -> 0x0b83, DownloadException -> 0x0b6d, ProtocolException -> 0x0bd2, IOException -> 0x0bb1, RestartException -> 0x0b32, ReDownloadException -> 0x0b21, QuitDPRestartException -> 0x0b10, Exception -> 0x0b92, all -> 0x0ae8 }
            r32 = 0
            r42 = r7
            r34 = r32
            r36 = r34
            r38 = r36
            r40 = r38
            r5 = 0
            r12 = 0
            r15 = 0
        L_0x046f:
            boolean r7 = r9.isBreak     // Catch:{ DownloadPauseException -> 0x0b83, DownloadException -> 0x0b6d, ProtocolException -> 0x0b59, IOException -> 0x0b43, RestartException -> 0x0b32, ReDownloadException -> 0x0b21, QuitDPRestartException -> 0x0b10, Exception -> 0x0afa, all -> 0x0ae8 }
            if (r7 != 0) goto L_0x0937
            r43 = r6
            long r6 = java.lang.System.nanoTime()     // Catch:{ DownloadPauseException -> 0x092f, DownloadException -> 0x0924, ProtocolException -> 0x091b, IOException -> 0x0910, RestartException -> 0x0908, ReDownloadException -> 0x0900, QuitDPRestartException -> 0x08f8, Exception -> 0x08ed, all -> 0x08e4 }
            r44 = r3
            r3 = -1
            if (r10 == 0) goto L_0x0518
            int r17 = r10.read(r4)     // Catch:{ DownloadPauseException -> 0x050d, DownloadException -> 0x04f5, ProtocolException -> 0x04dd, IOException -> 0x04c1, RestartException -> 0x04ba, ReDownloadException -> 0x04b3, QuitDPRestartException -> 0x04ac, Exception -> 0x0496, all -> 0x048a }
            r61 = r17
            r17 = r10
            r10 = r61
            goto L_0x051b
        L_0x048a:
            r0 = move-exception
            r15 = r1
            r17 = r10
            r45 = r11
        L_0x0490:
            r4 = r26
            r10 = r27
            goto L_0x02d8
        L_0x0496:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r17 = r10
            r45 = r11
        L_0x049e:
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
            goto L_0x014e
        L_0x04ac:
            r56 = r1
            r15 = r10
            r16 = r11
            goto L_0x03c2
        L_0x04b3:
            r56 = r1
            r15 = r10
            r16 = r11
            goto L_0x03ce
        L_0x04ba:
            r56 = r1
            r15 = r10
            r16 = r11
            goto L_0x03da
        L_0x04c1:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r17 = r10
            r45 = r11
        L_0x04c9:
            r5 = r24
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
            r14 = r43
            r6 = r44
            goto L_0x01a3
        L_0x04dd:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r17 = r10
            r45 = r11
        L_0x04e5:
            r5 = r24
            r10 = r27
            r4 = r28
            r11 = r29
            r12 = r30
            r7 = r42
            r14 = r43
            goto L_0x01be
        L_0x04f5:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r16 = r10
            r45 = r11
        L_0x04fd:
            r7 = r22
            r10 = r27
            r4 = r28
            r15 = r29
            r12 = r30
            r14 = r43
            r6 = r44
            goto L_0x01d8
        L_0x050d:
            r15 = r1
            r17 = r10
            r16 = r11
            r5 = r25
            r10 = r27
            goto L_0x01e8
        L_0x0518:
            r17 = r10
            r10 = r3
        L_0x051b:
            if (r10 != r3) goto L_0x0528
            r56 = r1
            r57 = r2
            r60 = r8
            r8 = r9
        L_0x0524:
            r45 = r11
            goto L_0x0946
        L_0x0528:
            r3 = 0
            r11.write(r4, r3, r10)     // Catch:{ DownloadPauseException -> 0x08db, DownloadException -> 0x08d1, ProtocolException -> 0x08c7, IOException -> 0x08bd, RestartException -> 0x08b4, ReDownloadException -> 0x08ab, QuitDPRestartException -> 0x08a2, Exception -> 0x0898, all -> 0x088e }
            int r5 = r5 + r10
            com.transsion.baselib.db.download.DownloadRange r3 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x08db, DownloadException -> 0x08d1, ProtocolException -> 0x08c7, IOException -> 0x08bd, RestartException -> 0x08b4, ReDownloadException -> 0x08ab, QuitDPRestartException -> 0x08a2, Exception -> 0x0898, all -> 0x088e }
            r45 = r11
            long r10 = (long) r5
            long r10 = r18 + r10
            r3.setProgress(r10)     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            com.transsnet.downloader.core.thread.d r3 = r9.downloadProgressListener     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            r3.d()     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            r62.d()     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            com.transsion.baselib.db.download.DownloadBean r3 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            int r3 = r3.getStatus()     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            r10 = 5
            if (r3 != r10) goto L_0x0551
            r56 = r1
            r57 = r2
            r60 = r8
            r8 = r9
            goto L_0x0946
        L_0x0551:
            long r46 = java.lang.System.currentTimeMillis()     // Catch:{ DownloadPauseException -> 0x0887, DownloadException -> 0x087f, ProtocolException -> 0x0877, IOException -> 0x086f, RestartException -> 0x0868, ReDownloadException -> 0x0861, QuitDPRestartException -> 0x085a, Exception -> 0x0852, all -> 0x084a }
            long r48 = r46 - r34
            r50 = 30000(0x7530, double:1.4822E-319)
            int r3 = (r48 > r50 ? 1 : (r48 == r50 ? 0 : -1))
            if (r3 < 0) goto L_0x05b5
            r62.b()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            r34 = r46
            goto L_0x05b5
        L_0x0564:
            r0 = move-exception
            r15 = r1
            goto L_0x0490
        L_0x0568:
            r0 = move-exception
            r2 = r0
            r56 = r1
            goto L_0x049e
        L_0x056e:
            r56 = r1
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            goto L_0x0160
        L_0x057c:
            r56 = r1
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            goto L_0x0172
        L_0x058a:
            r56 = r1
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            goto L_0x0184
        L_0x0598:
            r0 = move-exception
            r2 = r0
            r56 = r1
            goto L_0x04c9
        L_0x059e:
            r0 = move-exception
            r2 = r0
            r56 = r1
            goto L_0x04e5
        L_0x05a4:
            r0 = move-exception
            r2 = r0
            r56 = r1
            r16 = r17
            goto L_0x04fd
        L_0x05ac:
            r15 = r1
            r5 = r25
            r10 = r27
            r16 = r45
            goto L_0x01e8
        L_0x05b5:
            long r48 = r46 - r36
            r50 = 1000(0x3e8, double:4.94E-321)
            int r3 = (r48 > r50 ? 1 : (r48 == r50 ? 0 : -1))
            if (r3 < 0) goto L_0x07fd
            r3 = 1000(0x3e8, float:1.401E-42)
            long r10 = (long) r3
            long r48 = r48 / r10
            int r3 = (r48 > r32 ? 1 : (r48 == r32 ? 0 : -1))
            if (r3 > 0) goto L_0x05c8
            r48 = 1
        L_0x05c8:
            int r3 = r5 - r12
            long r10 = (long) r3     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            long r10 = r10 / r48
            int r3 = (r10 > r32 ? 1 : (r10 == r32 ? 0 : -1))
            if (r3 > 0) goto L_0x05d4
            java.lang.String r3 = "0B"
            goto L_0x05da
        L_0x05d4:
            r3 = 1
            java.lang.String r12 = oh.b.a(r10, r3)     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            r3 = r12
        L_0x05da:
            int r12 = (r38 > r10 ? 1 : (r38 == r10 ? 0 : -1))
            r48 = r4
            r49 = r5
            if (r12 >= 0) goto L_0x05e4
            r4 = r10
            goto L_0x05e6
        L_0x05e4:
            r4 = r38
        L_0x05e6:
            long r10 = r40 + r10
            com.transsion.baselib.db.download.DownloadBean r12 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            java.lang.Long r12 = r12.getSize()     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            if (r12 == 0) goto L_0x05f5
            long r36 = r12.longValue()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            goto L_0x05f7
        L_0x05f5:
            r36 = 1
        L_0x05f7:
            r38 = 3145728(0x300000, double:1.554196E-317)
            int r12 = (r36 > r38 ? 1 : (r36 == r38 ? 0 : -1))
            if (r12 >= 0) goto L_0x0602
            r12 = 5
        L_0x05ff:
            r23 = 1
            goto L_0x0605
        L_0x0602:
            r12 = 10
            goto L_0x05ff
        L_0x0605:
            int r36 = r15 + 1
            if (r15 < r12) goto L_0x0644
            float r10 = (float) r10     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            r11 = 1065353216(0x3f800000, float:1.0)
            float r10 = r10 * r11
            float r12 = (float) r12     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            float r10 = r10 / r12
            float r12 = (float) r4     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            float r12 = r12 * r11
            r11 = 5
            float r11 = (float) r11     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            float r12 = r12 / r11
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 < 0) goto L_0x0620
            long r10 = r62.g()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            int r10 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r10 >= 0) goto L_0x062e
        L_0x0620:
            com.transsion.baselib.db.download.DownloadBean r10 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            int r10 = r10.getRestartDownloadCount()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            oy.c r11 = r9.config     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            int r11 = r11.i()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            if (r10 < r11) goto L_0x0633
        L_0x062e:
            r40 = r32
            r36 = 0
            goto L_0x0646
        L_0x0633:
            com.transsion.baselib.db.download.DownloadBean r2 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            int r3 = r2.getRestartDownloadCount()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            r4 = 1
            int r3 = r3 + r4
            r2.setRestartDownloadCount(r3)     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            com.transsnet.downloader.core.thread.RestartException r2 = new com.transsnet.downloader.core.thread.RestartException     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            r2.<init>()     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
            throw r2     // Catch:{ DownloadPauseException -> 0x05ac, DownloadException -> 0x05a4, ProtocolException -> 0x059e, IOException -> 0x0598, RestartException -> 0x058a, ReDownloadException -> 0x057c, QuitDPRestartException -> 0x056e, Exception -> 0x0568, all -> 0x0564 }
        L_0x0644:
            r40 = r10
        L_0x0646:
            lg.a$a r50 = lg.a.f27369a     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            java.lang.String r51 = "download"
            com.transsion.baselib.db.download.DownloadRange r10 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            int r10 = r10.getRangeId()     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            com.transsion.baselib.db.download.DownloadBean r11 = r9.downloadInfo     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            long r11 = r11.getProgress()     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            com.transsion.baselib.db.download.DownloadRange r15 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            r37 = r4
            long r4 = r15.getProgress()     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            com.transsion.baselib.db.download.DownloadRange r15 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x07fa, DownloadException -> 0x07f6, ProtocolException -> 0x07f2, IOException -> 0x07ee, RestartException -> 0x07eb, ReDownloadException -> 0x07e8, QuitDPRestartException -> 0x07e5, Exception -> 0x07e1, all -> 0x07dd }
            r56 = r1
            r57 = r2
            long r1 = r15.getStart()     // Catch:{ DownloadPauseException -> 0x07d0, DownloadException -> 0x07cc, ProtocolException -> 0x07c8, IOException -> 0x07c3, RestartException -> 0x07b4, ReDownloadException -> 0x07a5, QuitDPRestartException -> 0x0796, Exception -> 0x0791, all -> 0x078c }
            com.transsion.baselib.db.download.DownloadRange r15 = r9.downloadRange     // Catch:{ DownloadPauseException -> 0x07d0, DownloadException -> 0x07cc, ProtocolException -> 0x07c8, IOException -> 0x07c3, RestartException -> 0x07b4, ReDownloadException -> 0x07a5, QuitDPRestartException -> 0x0796, Exception -> 0x0791, all -> 0x078c }
            r58 = r6
            long r6 = r15.getEnd()     // Catch:{ DownloadPauseException -> 0x07d0, DownloadException -> 0x07cc, ProtocolException -> 0x07c8, IOException -> 0x07c3, RestartException -> 0x07b4, ReDownloadException -> 0x07a5, QuitDPRestartException -> 0x0796, Exception -> 0x0791, all -> 0x078c }
            oy.c r15 = r9.config     // Catch:{ DownloadPauseException -> 0x07d0, DownloadException -> 0x07cc, ProtocolException -> 0x07c8, IOException -> 0x07c3, RestartException -> 0x07b4, ReDownloadException -> 0x07a5, QuitDPRestartException -> 0x0796, Exception -> 0x0791, all -> 0x078c }
            r60 = r8
            double r8 = r15.d()     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.<init>()     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r52 = r8
            java.lang.String r8 = "downloading ---thread = "
            r15.append(r8)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r14)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r8 = ", name = "
            r15.append(r8)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r13)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r8 = ", speed = "
            r15.append(r8)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r3)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r3 = "/s， rangeId = "
            r15.append(r3)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r10)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r3 = ", totalProgress = "
            r15.append(r3)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r11)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r3 = " ,rangeProgress = "
            r15.append(r3)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r4)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r3 = ", start = "
            r15.append(r3)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r1)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r1 = ", end = "
            r15.append(r1)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r15.append(r6)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r1 = ", speedLimitRatio = "
            r15.append(r1)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r1 = r52
            r15.append(r1)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            java.lang.String r52 = r15.toString()     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r54 = 4
            r55 = 0
            r53 = 0
            lg.a.C0299a.f(r50, r51, r52, r53, r54, r55)     // Catch:{ DownloadPauseException -> 0x077e, DownloadException -> 0x0766, ProtocolException -> 0x0750, IOException -> 0x0736, RestartException -> 0x0726, ReDownloadException -> 0x0716, QuitDPRestartException -> 0x0706, Exception -> 0x06f2, all -> 0x06e4 }
            r8 = r62
            r15 = r36
            r38 = r37
            r36 = r46
            r12 = r49
            r1 = r58
            goto L_0x080a
        L_0x06e4:
            r0 = move-exception
        L_0x06e5:
            r8 = r62
        L_0x06e7:
            r1 = r0
            r4 = r26
            r10 = r27
            r15 = r56
            r9 = r60
            goto L_0x16d9
        L_0x06f2:
            r0 = move-exception
        L_0x06f3:
            r8 = r62
        L_0x06f5:
            r2 = r0
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
            r9 = r60
            goto L_0x13a4
        L_0x0706:
            r8 = r62
        L_0x0708:
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r9 = r60
            goto L_0x1428
        L_0x0716:
            r8 = r62
        L_0x0718:
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r9 = r60
            goto L_0x1469
        L_0x0726:
            r8 = r62
        L_0x0728:
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r9 = r60
            goto L_0x14a1
        L_0x0736:
            r0 = move-exception
        L_0x0737:
            r8 = r62
        L_0x0739:
            r2 = r0
            r5 = r24
            r11 = r26
            r10 = r27
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
            r14 = r43
            r6 = r44
            r9 = r60
            goto L_0x14e1
        L_0x0750:
            r0 = move-exception
        L_0x0751:
            r8 = r62
        L_0x0753:
            r2 = r0
            r5 = r24
            r10 = r27
            r4 = r28
            r11 = r29
            r12 = r30
            r7 = r42
            r14 = r43
            r9 = r60
            goto L_0x1568
        L_0x0766:
            r0 = move-exception
        L_0x0767:
            r8 = r62
        L_0x0769:
            r2 = r0
            r16 = r17
            r7 = r22
            r10 = r27
            r4 = r28
            r15 = r29
            r12 = r30
            r14 = r43
            r6 = r44
            r9 = r60
            goto L_0x15ce
        L_0x077e:
            r8 = r62
        L_0x0780:
            r5 = r25
            r10 = r27
            r16 = r45
            r15 = r56
            r9 = r60
            goto L_0x1651
        L_0x078c:
            r0 = move-exception
        L_0x078d:
            r60 = r8
            goto L_0x06e5
        L_0x0791:
            r0 = move-exception
        L_0x0792:
            r60 = r8
            goto L_0x06f3
        L_0x0796:
            r9 = r8
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r8 = r62
            goto L_0x1428
        L_0x07a5:
            r9 = r8
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r8 = r62
            goto L_0x1469
        L_0x07b4:
            r9 = r8
            r15 = r17
            r5 = r25
            r11 = r26
            r10 = r27
            r16 = r45
            r8 = r62
            goto L_0x14a1
        L_0x07c3:
            r0 = move-exception
        L_0x07c4:
            r60 = r8
            goto L_0x0737
        L_0x07c8:
            r0 = move-exception
        L_0x07c9:
            r60 = r8
            goto L_0x0751
        L_0x07cc:
            r0 = move-exception
        L_0x07cd:
            r60 = r8
            goto L_0x0767
        L_0x07d0:
            r9 = r8
            r5 = r25
            r10 = r27
            r16 = r45
            r15 = r56
            r8 = r62
            goto L_0x1651
        L_0x07dd:
            r0 = move-exception
            r56 = r1
            goto L_0x078d
        L_0x07e1:
            r0 = move-exception
            r56 = r1
            goto L_0x0792
        L_0x07e5:
            r56 = r1
            goto L_0x0796
        L_0x07e8:
            r56 = r1
            goto L_0x07a5
        L_0x07eb:
            r56 = r1
            goto L_0x07b4
        L_0x07ee:
            r0 = move-exception
            r56 = r1
            goto L_0x07c4
        L_0x07f2:
            r0 = move-exception
            r56 = r1
            goto L_0x07c9
        L_0x07f6:
            r0 = move-exception
            r56 = r1
            goto L_0x07cd
        L_0x07fa:
            r56 = r1
            goto L_0x07d0
        L_0x07fd:
            r56 = r1
            r57 = r2
            r48 = r4
            r49 = r5
            r60 = r8
            r8 = r62
            r1 = r6
        L_0x080a:
            r8.k(r1)     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            boolean r1 = r1.isRangeDownloadSuccess()     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            if (r1 == 0) goto L_0x0835
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            r2 = 0
            r1.setDownloading(r2)     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            com.transsnet.downloader.core.thread.d r1 = r8.downloadProgressListener     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            int r2 = r8.threadIndex     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            com.transsion.baselib.db.download.DownloadRange r3 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            r1.f(r8, r2, r3)     // Catch:{ DownloadPauseException -> 0x0780, DownloadException -> 0x0832, ProtocolException -> 0x082f, IOException -> 0x082c, RestartException -> 0x0728, ReDownloadException -> 0x0718, QuitDPRestartException -> 0x0708, Exception -> 0x0829, all -> 0x0826 }
            goto L_0x0946
        L_0x0826:
            r0 = move-exception
            goto L_0x06e7
        L_0x0829:
            r0 = move-exception
            goto L_0x06f5
        L_0x082c:
            r0 = move-exception
            goto L_0x0739
        L_0x082f:
            r0 = move-exception
            goto L_0x0753
        L_0x0832:
            r0 = move-exception
            goto L_0x0769
        L_0x0835:
            r9 = r8
            r10 = r17
            r6 = r43
            r3 = r44
            r11 = r45
            r4 = r48
            r5 = r49
            r1 = r56
            r2 = r57
            r8 = r60
            goto L_0x046f
        L_0x084a:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x06e7
        L_0x0852:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x06f5
        L_0x085a:
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0708
        L_0x0861:
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0718
        L_0x0868:
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0728
        L_0x086f:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0739
        L_0x0877:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0753
        L_0x087f:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0769
        L_0x0887:
            r56 = r1
            r60 = r8
            r8 = r9
            goto L_0x0780
        L_0x088e:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x0894:
            r45 = r11
            goto L_0x06e7
        L_0x0898:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x089e:
            r45 = r11
            goto L_0x06f5
        L_0x08a2:
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08a7:
            r45 = r11
            goto L_0x0708
        L_0x08ab:
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08b0:
            r45 = r11
            goto L_0x0718
        L_0x08b4:
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08b9:
            r45 = r11
            goto L_0x0728
        L_0x08bd:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08c3:
            r45 = r11
            goto L_0x0739
        L_0x08c7:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08cd:
            r45 = r11
            goto L_0x0753
        L_0x08d1:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08d7:
            r45 = r11
            goto L_0x0769
        L_0x08db:
            r56 = r1
            r60 = r8
            r8 = r9
        L_0x08e0:
            r45 = r11
            goto L_0x0780
        L_0x08e4:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x0894
        L_0x08ed:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x089e
        L_0x08f8:
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08a7
        L_0x0900:
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08b0
        L_0x0908:
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08b9
        L_0x0910:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08c3
        L_0x091b:
            r0 = move-exception
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08cd
        L_0x0924:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08d7
        L_0x092f:
            r56 = r1
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x08e0
        L_0x0937:
            r56 = r1
            r57 = r2
            r44 = r3
            r43 = r6
            r60 = r8
            r8 = r9
            r17 = r10
            goto L_0x0524
        L_0x0946:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            boolean r2 = r8.isBreak     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadRange r3 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            int r3 = r3.getThreadId()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadRange r4 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            int r4 = r4.getRangeId()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadRange r5 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            long r5 = r5.getStart()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadRange r7 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            long r9 = r7.getEnd()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadRange r7 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            long r11 = r7.getProgress()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            com.transsion.baselib.db.download.DownloadBean r7 = r8.downloadInfo     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            int r7 = r7.getStatus()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.<init>()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r14 = "range success or break, isBreak = "
            r13.append(r14)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = ", threadId = "
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r3)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r2 = r57
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r4)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = ", range.start："
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r5)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = ",,range.end："
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r9)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = " range.progress = "
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r11)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = ", status:"
            r13.append(r2)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r13.append(r7)     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            java.lang.String r2 = r13.toString()     // Catch:{ DownloadPauseException -> 0x0ae3, DownloadException -> 0x0adb, ProtocolException -> 0x0ad3, IOException -> 0x0acb, RestartException -> 0x0ac4, ReDownloadException -> 0x0abd, QuitDPRestartException -> 0x0ab5, Exception -> 0x0aac, all -> 0x0aa3 }
            r9 = r60
            r3 = 1
            r1.c(r9, r2, r3)     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            r8.isBreak = r3     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            r2 = 0
            r1.setDownloading(r2)     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            com.transsnet.downloader.core.thread.d r1 = r8.downloadProgressListener     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            r1.e()     // Catch:{ DownloadPauseException -> 0x0a99, DownloadException -> 0x0a83, ProtocolException -> 0x0a6f, IOException -> 0x0a59, RestartException -> 0x0a4d, ReDownloadException -> 0x0a41, QuitDPRestartException -> 0x0a35, Exception -> 0x0a25, all -> 0x0a1a }
            if (r56 == 0) goto L_0x09c9
            r56.cancel()
            kotlin.Unit r1 = kotlin.Unit.f74408a
        L_0x09c9:
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange
            r2 = 0
            r1.setDownloading(r2)
            r45.close()     // Catch:{ all -> 0x09d5 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x09d5 }
            goto L_0x09ee
        L_0x09d5:
            r0 = move-exception
            r1 = r0
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r10 = r27
            r3.append(r10)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 1
            r2.i(r9, r1, r3)
        L_0x09ee:
            if (r17 == 0) goto L_0x0a0f
            r17.close()     // Catch:{ all -> 0x09f6 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x09f6 }
            goto L_0x0a0f
        L_0x09f6:
            r0 = move-exception
            r1 = r0
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r11 = r26
            r3.append(r11)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 1
            r2.i(r9, r1, r3)
        L_0x0a0f:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r8.breakCallback
            if (r1 == 0) goto L_0x16d2
        L_0x0a13:
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f74408a
            goto L_0x16d2
        L_0x0a1a:
            r0 = move-exception
            r11 = r26
            r10 = r27
        L_0x0a1f:
            r1 = r0
            r4 = r11
        L_0x0a21:
            r15 = r56
            goto L_0x16d9
        L_0x0a25:
            r0 = move-exception
            r11 = r26
            r10 = r27
        L_0x0a2a:
            r2 = r0
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
            goto L_0x13a4
        L_0x0a35:
            r11 = r26
            r10 = r27
        L_0x0a39:
            r15 = r17
            r5 = r25
            r16 = r45
            goto L_0x1428
        L_0x0a41:
            r11 = r26
            r10 = r27
        L_0x0a45:
            r15 = r17
            r5 = r25
            r16 = r45
            goto L_0x1469
        L_0x0a4d:
            r11 = r26
            r10 = r27
        L_0x0a51:
            r15 = r17
            r5 = r25
            r16 = r45
            goto L_0x14a1
        L_0x0a59:
            r0 = move-exception
            r11 = r26
            r10 = r27
        L_0x0a5e:
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            r12 = r30
            r7 = r42
        L_0x0a69:
            r14 = r43
            r6 = r44
            goto L_0x14e1
        L_0x0a6f:
            r0 = move-exception
            r11 = r26
            r10 = r27
        L_0x0a74:
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            r12 = r30
            r7 = r42
        L_0x0a7f:
            r14 = r43
            goto L_0x1568
        L_0x0a83:
            r0 = move-exception
            r11 = r26
            r10 = r27
        L_0x0a88:
            r2 = r0
            r16 = r17
            r7 = r22
            r4 = r28
            r15 = r29
            r12 = r30
            r14 = r43
            r6 = r44
            goto L_0x15ce
        L_0x0a99:
            r10 = r27
        L_0x0a9b:
            r5 = r25
            r16 = r45
            r15 = r56
            goto L_0x1651
        L_0x0aa3:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a1f
        L_0x0aac:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a2a
        L_0x0ab5:
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a39
        L_0x0abd:
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a45
        L_0x0ac4:
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a51
        L_0x0acb:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a5e
        L_0x0ad3:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a74
        L_0x0adb:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r9 = r60
            goto L_0x0a88
        L_0x0ae3:
            r10 = r27
            r9 = r60
            goto L_0x0a9b
        L_0x0ae8:
            r0 = move-exception
            r56 = r1
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a1f
        L_0x0afa:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a2a
        L_0x0b10:
            r56 = r1
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a39
        L_0x0b21:
            r56 = r1
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a45
        L_0x0b32:
            r56 = r1
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a51
        L_0x0b43:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a5e
        L_0x0b59:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a74
        L_0x0b6d:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a88
        L_0x0b83:
            r56 = r1
            r17 = r10
            r45 = r11
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            goto L_0x0a9b
        L_0x0b92:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = r29
            r12 = r30
            goto L_0x13a4
        L_0x0bb1:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            r12 = r30
            goto L_0x0a69
        L_0x0bd2:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r42 = r7
            r17 = r10
            r45 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            r12 = r30
            goto L_0x0a7f
        L_0x0bf1:
            r0 = move-exception
            r56 = r1
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r1 = r0
            r4 = r11
            r15 = r56
        L_0x0c03:
            r45 = 0
            goto L_0x16d9
        L_0x0c07:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = r29
            r12 = r30
        L_0x0c22:
            r45 = 0
            goto L_0x13a4
        L_0x0c26:
            r56 = r1
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r15 = r17
            r5 = r25
        L_0x0c37:
            r16 = 0
            goto L_0x1428
        L_0x0c3b:
            r56 = r1
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r15 = r17
            r5 = r25
        L_0x0c4c:
            r16 = 0
            goto L_0x1469
        L_0x0c50:
            r56 = r1
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r15 = r17
            r5 = r25
        L_0x0c61:
            r16 = 0
            goto L_0x14a1
        L_0x0c65:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            r12 = r30
            r14 = r43
            r6 = r44
        L_0x0c86:
            r45 = 0
            goto L_0x14e1
        L_0x0c8a:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r42 = r7
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            r12 = r30
            r14 = r43
        L_0x0ca7:
            r45 = 0
            goto L_0x1568
        L_0x0cab:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r17 = r10
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r16 = r17
            r7 = r22
            r4 = r28
            r15 = r29
            r12 = r30
            r14 = r43
            r6 = r44
        L_0x0ccc:
            r45 = 0
            goto L_0x15ce
        L_0x0cd0:
            r56 = r1
            r17 = r10
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r5 = r25
            r15 = r56
            r16 = 0
            goto L_0x1651
        L_0x0ce3:
            r0 = move-exception
            r56 = r1
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r1 = r0
            r4 = r11
            r15 = r56
        L_0x0cf3:
            r17 = 0
            goto L_0x0c03
        L_0x0cf7:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = r29
            r12 = r30
        L_0x0d10:
            r17 = 0
            goto L_0x0c22
        L_0x0d14:
            r56 = r1
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r5 = r25
            r15 = 0
            goto L_0x0c37
        L_0x0d24:
            r56 = r1
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r5 = r25
            r15 = 0
            goto L_0x0c4c
        L_0x0d34:
            r56 = r1
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r5 = r25
            r15 = 0
            goto L_0x0c61
        L_0x0d44:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            r12 = r30
        L_0x0d5f:
            r14 = r43
            r6 = r44
        L_0x0d63:
            r17 = 0
            goto L_0x0c86
        L_0x0d67:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            r12 = r30
        L_0x0d80:
            r14 = r43
        L_0x0d82:
            r17 = 0
            goto L_0x0ca7
        L_0x0d86:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
            r4 = r28
            r15 = r29
            r12 = r30
        L_0x0d9f:
            r14 = r43
            r6 = r44
        L_0x0da3:
            r16 = 0
            goto L_0x0ccc
        L_0x0da7:
            r56 = r1
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r5 = r25
            r15 = r56
        L_0x0db4:
            r16 = 0
            r17 = 0
            goto L_0x1651
        L_0x0dba:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
        L_0x0dc3:
            r30 = r12
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = r29
            goto L_0x0d10
        L_0x0dd5:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
        L_0x0dde:
            r30 = r12
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            goto L_0x0d5f
        L_0x0df2:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r42 = r7
        L_0x0df9:
            r30 = r12
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            goto L_0x0d80
        L_0x0e0d:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
        L_0x0e14:
            r30 = r12
            r31 = r15
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
            r4 = r28
            r15 = r29
            goto L_0x0d9f
        L_0x0e2a:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r29 = r11
            goto L_0x0dc3
        L_0x0e36:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r42 = r7
            r29 = r11
            goto L_0x0dde
        L_0x0e42:
            r0 = move-exception
            r56 = r1
            r43 = r6
            r42 = r7
            r29 = r11
            goto L_0x0df9
        L_0x0e4c:
            r0 = move-exception
            r56 = r1
            r44 = r3
            r43 = r6
            r29 = r11
            goto L_0x0e14
        L_0x0e56:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r44 = r28
            r43 = r29
            r28 = r10
            r29 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = r29
        L_0x0e73:
            r12 = 0
            goto L_0x0d10
        L_0x0e76:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r44 = r28
            r43 = r29
            r28 = r10
            r29 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r1 = r29
            r14 = r43
            r6 = r44
        L_0x0e99:
            r12 = 0
            goto L_0x0d63
        L_0x0e9c:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r28 = r10
            r10 = r27
            r43 = r29
            r29 = r11
            r11 = r26
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r11 = r29
            r14 = r43
        L_0x0ebb:
            r12 = 0
            goto L_0x0d82
        L_0x0ebe:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r44 = r28
            r43 = r29
            r28 = r10
            r29 = r11
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
            r4 = r28
            r15 = r29
            r14 = r43
            r6 = r44
            r12 = 0
            goto L_0x0da3
        L_0x0ee2:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r11 = r26
            r44 = r28
            r43 = r29
            r28 = r10
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r4 = r28
            r1 = 0
            goto L_0x0e73
        L_0x0efe:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r11 = r26
            r44 = r28
            r43 = r29
            r28 = r10
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r14 = r43
            r6 = r44
            r1 = 0
            goto L_0x0e99
        L_0x0f20:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r28 = r10
            r11 = r26
            r10 = r27
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r4 = r28
            r14 = r43
        L_0x0f3b:
            r11 = 0
            goto L_0x0ebb
        L_0x0f3e:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r11 = r26
            r44 = r28
            r43 = r29
            r28 = r10
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
            r4 = r28
            r14 = r43
            r6 = r44
        L_0x0f5b:
            r12 = 0
            r15 = 0
            goto L_0x0da3
        L_0x0f5f:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r1 = 0
            r4 = 0
            goto L_0x0e73
        L_0x0f78:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r14 = r43
            r6 = r44
            r1 = 0
            r4 = 0
            goto L_0x0e99
        L_0x0f97:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r42 = r7
            r11 = r26
            r10 = r27
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r14 = r43
            r4 = 0
            goto L_0x0f3b
        L_0x0fb0:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
            r14 = r43
            r6 = r44
            r4 = 0
            goto L_0x0f5b
        L_0x0fcb:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r1 = 0
            r4 = 0
            r7 = 0
            goto L_0x0e73
        L_0x0fe3:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r14 = r43
            r6 = r44
            r1 = 0
            r4 = 0
            r7 = 0
            goto L_0x0e99
        L_0x1001:
            r0 = move-exception
            r56 = r1
            r22 = r6
            r11 = r26
            r10 = r27
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r5 = r24
            r14 = r43
            r4 = 0
            r7 = 0
            goto L_0x0f3b
        L_0x101a:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x1024:
            r1 = r0
            r4 = r11
            r15 = 0
            goto L_0x0cf3
        L_0x1029:
            r0 = move-exception
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
        L_0x103a:
            r1 = 0
            r4 = 0
            r7 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
            goto L_0x13a4
        L_0x1046:
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x104f:
            r5 = r25
        L_0x1051:
            r15 = 0
            r16 = 0
            r56 = 0
            goto L_0x1428
        L_0x1058:
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x1061:
            r5 = r25
        L_0x1063:
            r15 = 0
            r16 = 0
            r56 = 0
            goto L_0x1469
        L_0x106a:
            r11 = r26
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x1073:
            r5 = r25
        L_0x1075:
            r15 = 0
            r16 = 0
            r56 = 0
            goto L_0x14a1
        L_0x107c:
            r0 = move-exception
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
        L_0x108d:
            r5 = r24
            r14 = r43
            r6 = r44
        L_0x1093:
            r1 = 0
            r4 = 0
            r7 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
            goto L_0x14e1
        L_0x109f:
            r0 = move-exception
            r22 = r6
            r11 = r26
            r10 = r27
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
        L_0x10ae:
            r5 = r24
            r14 = r43
        L_0x10b2:
            r4 = 0
            r7 = 0
            r11 = 0
            r12 = 0
            r17 = 0
            r45 = 0
            r56 = 0
            goto L_0x1568
        L_0x10be:
            r0 = move-exception
            r22 = r6
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
            r2 = r0
            r7 = r22
        L_0x10d1:
            r14 = r43
            r6 = r44
        L_0x10d5:
            r4 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r45 = 0
            r56 = 0
            goto L_0x15ce
        L_0x10e0:
            r10 = r27
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x10e7:
            r5 = r25
        L_0x10e9:
            r15 = 0
            goto L_0x0db4
        L_0x10ec:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x10fa:
            r2 = r0
            r22 = r17
            goto L_0x103a
        L_0x10ff:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x110d:
            r2 = r0
            r22 = r17
            goto L_0x108d
        L_0x1112:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x111e:
            r2 = r0
        L_0x111f:
            r22 = r17
            goto L_0x10ae
        L_0x1122:
            r0 = move-exception
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r61 = r9
            r9 = r8
            r8 = r61
        L_0x1130:
            r2 = r0
        L_0x1131:
            r7 = r17
            goto L_0x10d1
        L_0x1134:
            r0 = move-exception
            r9 = r8
            r11 = r26
            r10 = r27
            r8 = r62
            goto L_0x1024
        L_0x113e:
            r0 = move-exception
            r9 = r8
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r8 = r62
            goto L_0x10fa
        L_0x114b:
            r9 = r8
            r11 = r26
            r10 = r27
            r8 = r62
            goto L_0x104f
        L_0x1154:
            r9 = r8
            r11 = r26
            r10 = r27
            r8 = r62
            goto L_0x1061
        L_0x115d:
            r9 = r8
            r11 = r26
            r10 = r27
            r8 = r62
            goto L_0x1073
        L_0x1166:
            r0 = move-exception
            r9 = r8
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r8 = r62
            goto L_0x110d
        L_0x1173:
            r0 = move-exception
            r9 = r8
            r11 = r26
            r10 = r27
            r43 = r29
            r8 = r62
            goto L_0x111e
        L_0x117e:
            r0 = move-exception
            r9 = r8
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r8 = r62
            goto L_0x1130
        L_0x118b:
            r9 = r8
            r10 = r27
            r8 = r62
            goto L_0x10e7
        L_0x1192:
            r0 = move-exception
            r8 = r62
        L_0x1195:
            r11 = r26
            r10 = r27
            r9 = r30
            goto L_0x1024
        L_0x119d:
            r0 = move-exception
            r8 = r62
        L_0x11a0:
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r9 = r30
            goto L_0x10fa
        L_0x11ac:
            r8 = r62
        L_0x11ae:
            r11 = r26
            r10 = r27
            r9 = r30
            goto L_0x104f
        L_0x11b6:
            r8 = r62
        L_0x11b8:
            r11 = r26
            r10 = r27
            r9 = r30
            goto L_0x1061
        L_0x11c0:
            r8 = r62
        L_0x11c2:
            r11 = r26
            r10 = r27
            r9 = r30
            goto L_0x1073
        L_0x11ca:
            r0 = move-exception
            r8 = r62
        L_0x11cd:
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r9 = r30
            goto L_0x110d
        L_0x11d9:
            r0 = move-exception
            r8 = r62
        L_0x11dc:
            r11 = r26
            r10 = r27
            r43 = r29
            r9 = r30
            goto L_0x111e
        L_0x11e6:
            r0 = move-exception
            r8 = r62
        L_0x11e9:
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            r9 = r30
            goto L_0x1130
        L_0x11f5:
            r8 = r62
        L_0x11f7:
            r10 = r27
            r9 = r30
            goto L_0x10e7
        L_0x11fd:
            r0 = move-exception
            goto L_0x1195
        L_0x11ff:
            r0 = move-exception
            goto L_0x11a0
        L_0x1201:
            r0 = move-exception
            goto L_0x11cd
        L_0x1203:
            r0 = move-exception
            goto L_0x11dc
        L_0x1205:
            r0 = move-exception
            goto L_0x11e9
        L_0x1207:
            r0 = move-exception
            r31 = r1
            goto L_0x11e9
        L_0x120b:
            r0 = move-exception
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x1024
        L_0x1213:
            r0 = move-exception
            r9 = r12
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            goto L_0x10fa
        L_0x121f:
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x104f
        L_0x1226:
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x1061
        L_0x122d:
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x1073
        L_0x1234:
            r0 = move-exception
            r9 = r12
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            goto L_0x110d
        L_0x1240:
            r0 = move-exception
            r9 = r12
            r11 = r26
            r10 = r27
            r43 = r29
            goto L_0x111e
        L_0x124a:
            r0 = move-exception
            r31 = r1
            r9 = r12
            r11 = r26
            r10 = r27
            r44 = r28
            r43 = r29
            goto L_0x1130
        L_0x1258:
            r9 = r12
            r10 = r27
            goto L_0x10e7
        L_0x125d:
            r0 = move-exception
            r44 = r5
            r43 = r6
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x10fa
        L_0x1269:
            r0 = move-exception
            r44 = r5
            r43 = r6
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x110d
        L_0x1275:
            r0 = move-exception
            r43 = r6
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x111e
        L_0x127f:
            r0 = move-exception
            r31 = r1
            r44 = r5
            r43 = r6
            r9 = r12
            r11 = r26
            r10 = r27
            goto L_0x1130
        L_0x128d:
            r0 = move-exception
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x1024
        L_0x1294:
            r0 = move-exception
            r44 = r5
            r43 = r6
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x10fa
        L_0x129f:
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x104f
        L_0x12a5:
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x1061
        L_0x12ab:
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x1073
        L_0x12b1:
            r0 = move-exception
            r44 = r5
            r43 = r6
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x110d
        L_0x12bc:
            r0 = move-exception
            r43 = r6
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x111e
        L_0x12c5:
            r0 = move-exception
            r31 = r1
            r44 = r5
            r43 = r6
            r10 = r11
            r9 = r12
            r11 = r26
            goto L_0x1130
        L_0x12d2:
            r10 = r11
            r9 = r12
            goto L_0x10e7
        L_0x12d6:
            r0 = move-exception
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1024
        L_0x12df:
            r0 = move-exception
        L_0x12e0:
            r44 = r5
            r43 = r6
        L_0x12e4:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x10fa
        L_0x12ec:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x104f
        L_0x12f4:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1061
        L_0x12fc:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1073
        L_0x1304:
            r0 = move-exception
        L_0x1305:
            r44 = r5
            r43 = r6
        L_0x1309:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x110d
        L_0x1311:
            r0 = move-exception
        L_0x1312:
            r43 = r6
        L_0x1314:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r2 = r0
            r26 = r11
            goto L_0x111f
        L_0x131f:
            r0 = move-exception
            r31 = r1
            r44 = r5
            r43 = r6
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r2 = r0
            r26 = r11
            goto L_0x1131
        L_0x1331:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r26 = r11
            goto L_0x10e7
        L_0x133b:
            r0 = move-exception
        L_0x133c:
            r25 = r4
            goto L_0x12e0
        L_0x133f:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r5 = r4
            goto L_0x1051
        L_0x1348:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r5 = r4
            goto L_0x1063
        L_0x1351:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r5 = r4
            goto L_0x1075
        L_0x135a:
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r5 = r4
            r26 = r11
            goto L_0x10e9
        L_0x1365:
            r0 = move-exception
            r24 = r3
            goto L_0x133c
        L_0x1369:
            r0 = move-exception
            r24 = r3
            goto L_0x1305
        L_0x136d:
            r0 = move-exception
            r24 = r3
            goto L_0x1312
        L_0x1371:
            r0 = move-exception
            r24 = r3
            r25 = r4
            r44 = r5
            r43 = r6
            r17 = r7
            goto L_0x12e4
        L_0x137e:
            r0 = move-exception
            r24 = r3
            r44 = r5
            r43 = r6
            r17 = r7
            goto L_0x1309
        L_0x1388:
            r0 = move-exception
            r24 = r3
            r43 = r6
            r17 = r7
            goto L_0x1314
        L_0x1390:
            r0 = move-exception
            r31 = r1
            r44 = r5
            r43 = r6
            r17 = r7
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            r2 = r0
            r26 = r11
            goto L_0x10d1
        L_0x13a4:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x13f8 }
            com.transsion.baselib.db.download.DownloadBean r5 = r8.downloadInfo     // Catch:{ all -> 0x13f8 }
            java.lang.String r5 = r5.getName()     // Catch:{ all -> 0x13f8 }
            com.transsion.baselib.db.download.DownloadBean r6 = r8.downloadInfo     // Catch:{ all -> 0x13f8 }
            int r6 = r6.getStatus()     // Catch:{ all -> 0x13f8 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x13f8 }
            r13.<init>()     // Catch:{ all -> 0x13f8 }
            java.lang.String r14 = "Exception, name: "
            r13.append(r14)     // Catch:{ all -> 0x13f8 }
            r13.append(r5)     // Catch:{ all -> 0x13f8 }
            r5 = r25
            r13.append(r5)     // Catch:{ all -> 0x13f8 }
            r13.append(r6)     // Catch:{ all -> 0x13f8 }
            r5 = r24
            r13.append(r5)     // Catch:{ all -> 0x13f8 }
            r13.append(r2)     // Catch:{ all -> 0x13f8 }
            r6 = r44
            r13.append(r6)     // Catch:{ all -> 0x13f8 }
            r13.append(r1)     // Catch:{ all -> 0x13f8 }
            r14 = r43
            r13.append(r14)     // Catch:{ all -> 0x13f8 }
            r13.append(r12)     // Catch:{ all -> 0x13f8 }
            java.lang.String r5 = r13.toString()     // Catch:{ all -> 0x13f8 }
            r6 = 1
            r3.i(r9, r5, r6)     // Catch:{ all -> 0x13f8 }
            if (r7 == 0) goto L_0x13fb
            int r3 = r7.code()     // Catch:{ all -> 0x13f2 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x13f2 }
            goto L_0x13fc
        L_0x13f2:
            r3 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x13f8 }
            goto L_0x13fd
        L_0x13f8:
            r0 = move-exception
            goto L_0x0a1f
        L_0x13fb:
            r15 = 0
        L_0x13fc:
            r5 = r15
        L_0x13fd:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x13f8 }
            r3.<init>()     // Catch:{ all -> 0x13f8 }
            java.lang.String r6 = "other error message:"
            r3.append(r6)     // Catch:{ all -> 0x13f8 }
            r3.append(r1)     // Catch:{ all -> 0x13f8 }
            r3.append(r14)     // Catch:{ all -> 0x13f8 }
            r3.append(r12)     // Catch:{ all -> 0x13f8 }
            java.lang.String r6 = r3.toString()     // Catch:{ all -> 0x13f8 }
            r3 = 9
            r1 = r62
            r7 = r22
            com.transsion.baselib.db.download.DownloadException r1 = r1.i(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x13f8 }
            throw r1     // Catch:{ all -> 0x13f8 }
        L_0x141f:
            r5 = r4
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1051
        L_0x1428:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r2 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r2.getName()     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r3 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            int r3 = r3.getStatus()     // Catch:{ all -> 0x1457 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x1457 }
            r4.<init>()     // Catch:{ all -> 0x1457 }
            java.lang.String r6 = "QuitDPRestartException  name: "
            r4.append(r6)     // Catch:{ all -> 0x1457 }
            r4.append(r2)     // Catch:{ all -> 0x1457 }
            r4.append(r5)     // Catch:{ all -> 0x1457 }
            r4.append(r3)     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x1457 }
            r3 = 1
            r1.i(r9, r2, r3)     // Catch:{ all -> 0x1457 }
            com.transsnet.downloader.core.thread.QuitDPRestartException r1 = new com.transsnet.downloader.core.thread.QuitDPRestartException     // Catch:{ all -> 0x1457 }
            r1.<init>()     // Catch:{ all -> 0x1457 }
            throw r1     // Catch:{ all -> 0x1457 }
        L_0x1457:
            r0 = move-exception
            r1 = r0
            r4 = r11
            r17 = r15
            r45 = r16
            goto L_0x0a21
        L_0x1460:
            r5 = r4
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1063
        L_0x1469:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r2 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r2.getName()     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r3 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            int r3 = r3.getStatus()     // Catch:{ all -> 0x1457 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x1457 }
            r4.<init>()     // Catch:{ all -> 0x1457 }
            java.lang.String r6 = "ReDownloadException size not match name: "
            r4.append(r6)     // Catch:{ all -> 0x1457 }
            r4.append(r2)     // Catch:{ all -> 0x1457 }
            r4.append(r5)     // Catch:{ all -> 0x1457 }
            r4.append(r3)     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x1457 }
            r3 = 1
            r1.i(r9, r2, r3)     // Catch:{ all -> 0x1457 }
            com.transsnet.downloader.core.thread.ReDownloadException r1 = new com.transsnet.downloader.core.thread.ReDownloadException     // Catch:{ all -> 0x1457 }
            r1.<init>()     // Catch:{ all -> 0x1457 }
            throw r1     // Catch:{ all -> 0x1457 }
        L_0x1498:
            r5 = r4
            r9 = r12
            r61 = r11
            r11 = r10
            r10 = r61
            goto L_0x1075
        L_0x14a1:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r2 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r2.getName()     // Catch:{ all -> 0x1457 }
            com.transsion.baselib.db.download.DownloadBean r3 = r8.downloadInfo     // Catch:{ all -> 0x1457 }
            int r3 = r3.getStatus()     // Catch:{ all -> 0x1457 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x1457 }
            r4.<init>()     // Catch:{ all -> 0x1457 }
            java.lang.String r6 = "RestartException too slow name: "
            r4.append(r6)     // Catch:{ all -> 0x1457 }
            r4.append(r2)     // Catch:{ all -> 0x1457 }
            r4.append(r5)     // Catch:{ all -> 0x1457 }
            r4.append(r3)     // Catch:{ all -> 0x1457 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x1457 }
            r3 = 1
            r1.i(r9, r2, r3)     // Catch:{ all -> 0x1457 }
            com.transsnet.downloader.core.thread.RestartException r1 = new com.transsnet.downloader.core.thread.RestartException     // Catch:{ all -> 0x1457 }
            r1.<init>()     // Catch:{ all -> 0x1457 }
            throw r1     // Catch:{ all -> 0x1457 }
        L_0x14d0:
            r0 = move-exception
            r14 = r6
            r17 = r7
            r9 = r12
            r6 = r5
            r5 = r3
            r61 = r11
            r11 = r10
            r10 = r61
            r2 = r0
            r22 = r17
            goto L_0x1093
        L_0x14e1:
            lg.a$a r3 = lg.a.f27369a     // Catch:{ all -> 0x1556 }
            nh.m r13 = nh.m.f34545a     // Catch:{ all -> 0x1556 }
            int r13 = r13.b()     // Catch:{ all -> 0x1556 }
            java.lang.StringBuilder r15 = new java.lang.StringBuilder     // Catch:{ all -> 0x1556 }
            r15.<init>()     // Catch:{ all -> 0x1556 }
            r26 = r11
            java.lang.String r11 = " IOException,netState="
            r15.append(r11)     // Catch:{ all -> 0x152d }
            r15.append(r13)     // Catch:{ all -> 0x152d }
            java.lang.String r11 = " responseCode="
            r15.append(r11)     // Catch:{ all -> 0x152d }
            r15.append(r4)     // Catch:{ all -> 0x152d }
            r15.append(r6)     // Catch:{ all -> 0x152d }
            r15.append(r1)     // Catch:{ all -> 0x152d }
            r15.append(r14)     // Catch:{ all -> 0x152d }
            r15.append(r12)     // Catch:{ all -> 0x152d }
            r15.append(r5)     // Catch:{ all -> 0x152d }
            r15.append(r2)     // Catch:{ all -> 0x152d }
            java.lang.String r5 = r15.toString()     // Catch:{ all -> 0x152d }
            r6 = 1
            r3.i(r9, r5, r6)     // Catch:{ all -> 0x152d }
            kotlin.Unit r3 = kotlin.Unit.f74408a     // Catch:{ all -> 0x152d }
            if (r7 == 0) goto L_0x1533
            int r3 = r7.code()     // Catch:{ all -> 0x1527 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x1527 }
            goto L_0x1534
        L_0x1527:
            r3 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x152d }
            goto L_0x1535
        L_0x152d:
            r0 = move-exception
        L_0x152e:
            r1 = r0
        L_0x152f:
            r4 = r26
            goto L_0x0a21
        L_0x1533:
            r15 = 0
        L_0x1534:
            r5 = r15
        L_0x1535:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x152d }
            r3.<init>()     // Catch:{ all -> 0x152d }
            java.lang.String r6 = "IO error message:"
            r3.append(r6)     // Catch:{ all -> 0x152d }
            r3.append(r1)     // Catch:{ all -> 0x152d }
            r3.append(r14)     // Catch:{ all -> 0x152d }
            r3.append(r12)     // Catch:{ all -> 0x152d }
            java.lang.String r6 = r3.toString()     // Catch:{ all -> 0x152d }
            r3 = 5
            r1 = r62
            r7 = r22
            com.transsion.baselib.db.download.DownloadException r1 = r1.i(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x152d }
            throw r1     // Catch:{ all -> 0x152d }
        L_0x1556:
            r0 = move-exception
            r26 = r11
            goto L_0x152e
        L_0x155a:
            r0 = move-exception
            r5 = r3
            r14 = r6
            r17 = r7
            r26 = r10
            r10 = r11
            r9 = r12
            r2 = r0
            r22 = r17
            goto L_0x10b2
        L_0x1568:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x152d }
            nh.m r3 = nh.m.f34545a     // Catch:{ all -> 0x152d }
            int r3 = r3.b()     // Catch:{ all -> 0x152d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x152d }
            r6.<init>()     // Catch:{ all -> 0x152d }
            java.lang.String r13 = " ProtocolException, netState="
            r6.append(r13)     // Catch:{ all -> 0x152d }
            r6.append(r3)     // Catch:{ all -> 0x152d }
            r6.append(r5)     // Catch:{ all -> 0x152d }
            r6.append(r2)     // Catch:{ all -> 0x152d }
            java.lang.String r3 = r6.toString()     // Catch:{ all -> 0x152d }
            r5 = 1
            r1.i(r9, r3, r5)     // Catch:{ all -> 0x152d }
            if (r7 == 0) goto L_0x159d
            int r1 = r7.code()     // Catch:{ all -> 0x1596 }
            java.lang.Integer r15 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x1596 }
            goto L_0x159e
        L_0x1596:
            r1 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x152d }
            r5 = r3
            goto L_0x159f
        L_0x159d:
            r15 = 0
        L_0x159e:
            r5 = r15
        L_0x159f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x152d }
            r1.<init>()     // Catch:{ all -> 0x152d }
            java.lang.String r3 = "Protocol error message:"
            r1.append(r3)     // Catch:{ all -> 0x152d }
            r1.append(r11)     // Catch:{ all -> 0x152d }
            r1.append(r14)     // Catch:{ all -> 0x152d }
            r1.append(r12)     // Catch:{ all -> 0x152d }
            java.lang.String r6 = r1.toString()     // Catch:{ all -> 0x152d }
            r3 = 4
            r1 = r62
            r7 = r22
            com.transsion.baselib.db.download.DownloadException r1 = r1.i(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x152d }
            throw r1     // Catch:{ all -> 0x152d }
        L_0x15c0:
            r0 = move-exception
            r31 = r1
            r14 = r6
            r17 = r7
            r26 = r10
            r10 = r11
            r9 = r12
            r6 = r5
            r2 = r0
            goto L_0x10d5
        L_0x15ce:
            r2.setResponseCode(r4)     // Catch:{ all -> 0x1644 }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x1644 }
            nh.m r3 = nh.m.f34545a     // Catch:{ all -> 0x1644 }
            int r3 = r3.b()     // Catch:{ all -> 0x1644 }
            com.transsion.baselib.db.download.DownloadBean r5 = r8.downloadInfo     // Catch:{ all -> 0x1644 }
            java.lang.String r5 = r5.getTotalTitleName()     // Catch:{ all -> 0x1644 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x1644 }
            r11.<init>()     // Catch:{ all -> 0x1644 }
            java.lang.String r13 = " DownloadException, netState="
            r11.append(r13)     // Catch:{ all -> 0x1644 }
            r11.append(r3)     // Catch:{ all -> 0x1644 }
            java.lang.String r3 = " name = "
            r11.append(r3)     // Catch:{ all -> 0x1644 }
            r11.append(r5)     // Catch:{ all -> 0x1644 }
            java.lang.String r3 = "，code = "
            r11.append(r3)     // Catch:{ all -> 0x1644 }
            r11.append(r4)     // Catch:{ all -> 0x1644 }
            r11.append(r6)     // Catch:{ all -> 0x1644 }
            r11.append(r15)     // Catch:{ all -> 0x1644 }
            r11.append(r14)     // Catch:{ all -> 0x1644 }
            r11.append(r12)     // Catch:{ all -> 0x1644 }
            java.lang.String r3 = ", e = "
            r11.append(r3)     // Catch:{ all -> 0x1644 }
            r11.append(r2)     // Catch:{ all -> 0x1644 }
            java.lang.String r3 = r11.toString()     // Catch:{ all -> 0x1644 }
            r5 = 1
            r1.i(r9, r3, r5)     // Catch:{ all -> 0x1644 }
            int r3 = r2.getCode()     // Catch:{ all -> 0x1644 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x1644 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x1644 }
            r1.<init>()     // Catch:{ all -> 0x1644 }
            r11 = r31
            r1.append(r11)     // Catch:{ all -> 0x1644 }
            r1.append(r4)     // Catch:{ all -> 0x1644 }
            r1.append(r6)     // Catch:{ all -> 0x1644 }
            r1.append(r15)     // Catch:{ all -> 0x1644 }
            r1.append(r14)     // Catch:{ all -> 0x1644 }
            r1.append(r12)     // Catch:{ all -> 0x1644 }
            java.lang.String r6 = r1.toString()     // Catch:{ all -> 0x1644 }
            r1 = r62
            com.transsion.baselib.db.download.DownloadException r1 = r1.i(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x1644 }
            throw r1     // Catch:{ all -> 0x1644 }
        L_0x1644:
            r0 = move-exception
            r1 = r0
            r17 = r16
            goto L_0x152f
        L_0x164a:
            r5 = r4
            r26 = r10
            r10 = r11
            r9 = r12
            goto L_0x10e9
        L_0x1651:
            com.transsnet.downloader.core.thread.d r1 = r8.downloadProgressListener     // Catch:{ all -> 0x16d3 }
            r1.d()     // Catch:{ all -> 0x16d3 }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x16d3 }
            com.transsion.baselib.db.download.DownloadBean r2 = r8.downloadInfo     // Catch:{ all -> 0x16d3 }
            java.lang.String r2 = r2.getTotalTitleName()     // Catch:{ all -> 0x16d3 }
            com.transsion.baselib.db.download.DownloadBean r3 = r8.downloadInfo     // Catch:{ all -> 0x16d3 }
            int r3 = r3.getStatus()     // Catch:{ all -> 0x16d3 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x16d3 }
            r4.<init>()     // Catch:{ all -> 0x16d3 }
            java.lang.String r6 = "downloadPauseException name: "
            r4.append(r6)     // Catch:{ all -> 0x16d3 }
            r4.append(r2)     // Catch:{ all -> 0x16d3 }
            r4.append(r5)     // Catch:{ all -> 0x16d3 }
            r4.append(r3)     // Catch:{ all -> 0x16d3 }
            java.lang.String r2 = r4.toString()     // Catch:{ all -> 0x16d3 }
            r3 = 1
            r1.i(r9, r2, r3)     // Catch:{ all -> 0x16d3 }
            if (r15 == 0) goto L_0x1686
            r15.cancel()
            kotlin.Unit r1 = kotlin.Unit.f74408a
        L_0x1686:
            com.transsion.baselib.db.download.DownloadRange r1 = r8.downloadRange
            r2 = 0
            r1.setDownloading(r2)
            if (r16 == 0) goto L_0x16ab
            r16.close()     // Catch:{ all -> 0x1694 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x1694 }
            goto L_0x16ab
        L_0x1694:
            r0 = move-exception
            r1 = r0
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r10)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 1
            r2.i(r9, r1, r3)
        L_0x16ab:
            if (r17 == 0) goto L_0x16cc
            r17.close()     // Catch:{ all -> 0x16b3 }
            kotlin.Unit r1 = kotlin.Unit.f74408a     // Catch:{ all -> 0x16b3 }
            goto L_0x16cc
        L_0x16b3:
            r0 = move-exception
            r1 = r0
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r26
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r3 = 1
            r2.i(r9, r1, r3)
        L_0x16cc:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r8.breakCallback
            if (r1 == 0) goto L_0x16d2
            goto L_0x0a13
        L_0x16d2:
            return
        L_0x16d3:
            r0 = move-exception
            r4 = r26
            r1 = r0
            r45 = r16
        L_0x16d9:
            if (r15 == 0) goto L_0x16e0
            r15.cancel()
            kotlin.Unit r2 = kotlin.Unit.f74408a
        L_0x16e0:
            com.transsion.baselib.db.download.DownloadRange r2 = r8.downloadRange
            r3 = 0
            r2.setDownloading(r3)
            if (r45 == 0) goto L_0x1705
            r45.close()     // Catch:{ all -> 0x16ee }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x16ee }
            goto L_0x1705
        L_0x16ee:
            r0 = move-exception
            r2 = r0
            lg.a$a r3 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r10)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r5 = 1
            r3.i(r9, r2, r5)
        L_0x1705:
            if (r17 == 0) goto L_0x1724
            r17.close()     // Catch:{ all -> 0x170d }
            kotlin.Unit r2 = kotlin.Unit.f74408a     // Catch:{ all -> 0x170d }
            goto L_0x1724
        L_0x170d:
            r0 = move-exception
            r2 = r0
            lg.a$a r3 = lg.a.f27369a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4 = 1
            r3.i(r9, r2, r4)
        L_0x1724:
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r8.breakCallback
            if (r2 == 0) goto L_0x172d
            r2.invoke()
            kotlin.Unit r2 = kotlin.Unit.f74408a
        L_0x172d:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.thread.b.f():void");
    }

    private final long g() {
        Double h11 = h();
        if (h11 == null) {
            return 51200;
        }
        return RangesKt.g((long) (((double) SPEED_THRESHOLD) * h11.doubleValue()), 1);
    }

    private final Double h() {
        if (h.f71910a.a()) {
            return null;
        }
        double k11 = RangesKt.k(this.config.d(), 0.0d, 1.0d);
        if (k11 <= 0.0d) {
            return null;
        }
        return Double.valueOf(RangesKt.d(1.0d - k11, MIN_TARGET_SPEED_RATIO));
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0052 A[SYNTHETIC, Splitter:B:19:0x0052] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.transsion.baselib.db.download.DownloadException i(java.lang.Exception r8, int r9, int r10, java.lang.Integer r11, java.lang.String r12, java.lang.String r13) {
        /*
            r7 = this;
            com.transsion.baselib.db.download.DownloadException$a r0 = com.transsion.baselib.db.download.DownloadException.Companion
            int r0 = r0.b(r8, r9)
            java.lang.String r1 = r8.getMessage()
            if (r1 != 0) goto L_0x000d
            goto L_0x000e
        L_0x000d:
            r12 = r1
        L_0x000e:
            r1 = 5
            if (r9 != r1) goto L_0x001d
            nh.m r2 = nh.m.f34545a
            boolean r2 = r2.e()
            if (r2 != 0) goto L_0x001d
            r0 = 9
            java.lang.String r12 = "noNetWork"
        L_0x001d:
            r2 = 0
            if (r9 != r1) goto L_0x004a
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r1 = r12.toLowerCase(r9)
            java.lang.String r3 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r1, r3)
            java.lang.String r4 = "ssl"
            r5 = 2
            r6 = 0
            boolean r1 = kotlin.text.StringsKt.c0(r1, r4, r2, r5, r6)
            if (r1 == 0) goto L_0x0038
            java.lang.String r9 = "ssl_error"
            goto L_0x004b
        L_0x0038:
            java.lang.String r9 = r12.toLowerCase(r9)
            kotlin.jvm.internal.Intrinsics.g(r9, r3)
            java.lang.String r1 = "failed to connect to"
            boolean r9 = kotlin.text.StringsKt.c0(r9, r1, r2, r5, r6)
            if (r9 == 0) goto L_0x004a
            java.lang.String r9 = "failed to connect to host"
            goto L_0x004b
        L_0x004a:
            r9 = r12
        L_0x004b:
            com.transsion.baselib.db.download.DownloadException r1 = new com.transsion.baselib.db.download.DownloadException
            r1.<init>(r0, r12, r8)
            if (r11 == 0) goto L_0x0058
            int r8 = r11.intValue()     // Catch:{ all -> 0x0059 }
            r10 = r8
            goto L_0x0059
        L_0x0058:
            r10 = r2
        L_0x0059:
            r1.setResponseCode(r10)
            r1.setFormatMessage(r9)
            r1.setRange(r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.thread.b.i(java.lang.Exception, int, int, java.lang.Integer, java.lang.String, java.lang.String):com.transsion.baselib.db.download.DownloadException");
    }

    private final void j() {
        this.downloadInfo.setProgress(0);
        for (DownloadRange downloadRange2 : this.downloadInfo.getDownloadRanges()) {
            downloadRange2.setProgress(0);
            if (downloadRange2.getRangeId() != this.downloadRange.getRangeId() && downloadRange2.isDownloading()) {
                downloadRange2.setReDownload(true);
            }
        }
        throw new ReDownloadException();
    }

    private final void k(long j11) {
        Double h11 = h();
        if (h11 != null) {
            double doubleValue = h11.doubleValue();
            long nanoTime = System.nanoTime() - j11;
            if (nanoTime > 0) {
                long j12 = (long) (((double) nanoTime) / doubleValue);
                while (true) {
                    j12 -= nanoTime;
                    if (j12 > 0 && !this.isBreak) {
                        d();
                        nanoTime = RangesKt.j(j12, 200000000);
                        long j13 = nanoTime / 1000000;
                        int i11 = (int) (nanoTime % 1000000);
                        if (j13 > 0 || i11 > 0) {
                            try {
                                Thread.sleep(j13, i11);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                this.isBreak = true;
                                return;
                            }
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void pause(Function0<Unit> function0) {
        Intrinsics.h(function0, "callback");
        this.isBreak = true;
        this.breakCallback = function0;
    }

    public void removeBreakCallback() {
        this.breakCallback = null;
    }

    public void startDownload() {
        lg.a.f27369a.c("download", "start thread: threadId = " + this.downloadRange.getThreadId() + ", rangeId = " + this.downloadRange.getRangeId() + ", isPause =  " + this.downloadInfo.isPause() + "   name =  " + this.downloadInfo.getName() + " , progress = " + this.downloadInfo.getProgress() + ", range.start = " + this.downloadRange.getStart() + ", range.progress = " + this.downloadRange.getProgress() + ",range.end = " + this.downloadRange.getEnd() + ", isBreak = " + this.isBreak + ", status = " + this.downloadInfo.getStatus(), true);
        this.downloadRange.setThreadIndex(this.threadIndex);
        this.isBreak = false;
        while (!this.downloadInfo.isPause() && !this.downloadRange.isRangeDownloadSuccess() && !this.isBreak) {
            try {
                d();
                f();
            } catch (DownloadPauseException unused) {
                this.downloadRange.setDownloading(false);
            } catch (DownloadPathException e11) {
                this.downloadRange.setDownloading(false);
                this.downloadResponse.b(this.downloadInfo, e11);
            } catch (DownloadException e12) {
                if (this.retryDownloadCount >= this.config.j()) {
                    this.downloadRange.setDownloading(false);
                    this.downloadResponse.b(this.downloadInfo, e12);
                    lg.a.f27369a.i("download", "失败重试已满 retry thread: name = " + this.downloadInfo.getName() + ", isPause =  " + this.downloadInfo.isPause() + ", isRangeDownloadSuccess=  " + this.downloadRange.isRangeDownloadSuccess() + ", isBreak = " + this.isBreak + ", progress:  " + this.downloadInfo.getProgress() + " ,rangeId = " + this.downloadRange.getRangeId() + "  ", true);
                    return;
                }
                this.retryDownloadCount++;
            } catch (RestartException unused2) {
                Log.e("download", "restart download thread, rangeId = " + this.downloadRange.getRangeId());
            } catch (ReDownloadException unused3) {
                this.downloadProgressListener.a(this, this.threadIndex, this.downloadRange);
                return;
            } catch (QuitDPRestartException unused4) {
                this.downloadRange.setDownloading(false);
                this.downloadProgressListener.c(this, this.threadIndex, this.downloadRange);
                return;
            }
        }
    }
}
