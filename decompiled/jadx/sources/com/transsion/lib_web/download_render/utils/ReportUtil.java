package com.transsion.lib_web.download_render.utils;

import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class ReportUtil {

    /* renamed from: a  reason: collision with root package name */
    public static final ReportUtil f55140a = new ReportUtil();

    /* renamed from: b  reason: collision with root package name */
    private static final n0 f55141b;

    static {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.g(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        f55141b = o0.a(m1.c(newSingleThreadExecutor));
    }

    private ReportUtil() {
    }

    public final void a(Map map) {
        Intrinsics.h(map, "datas");
        t1 unused = k.d(f55141b, (CoroutineContext) null, (CoroutineStart) null, new ReportUtil$reportManifestDownload$1(map, (Continuation<? super ReportUtil$reportManifestDownload$1>) null), 3, (Object) null);
    }

    public final void b(String str, String str2, int i11, int i12, int i13, int i14, int i15, long j11, boolean z10, long j12, long j13) {
        String str3 = str;
        Intrinsics.h(str3, "url");
        String str4 = str2;
        Intrinsics.h(str4, "versionCode");
        t1 unused = k.d(f55141b, (CoroutineContext) null, (CoroutineStart) null, new ReportUtil$reportPageDownload$1(str3, str4, i11, i12, i13, i14, j11, z10, i15, j12, j13, (Continuation<? super ReportUtil$reportPageDownload$1>) null), 3, (Object) null);
    }

    public final void c(RenderStage renderStage) {
        t1 unused = k.d(f55141b, (CoroutineContext) null, (CoroutineStart) null, new ReportUtil$reportRender$1(renderStage, (Continuation<? super ReportUtil$reportRender$1>) null), 3, (Object) null);
    }
}
