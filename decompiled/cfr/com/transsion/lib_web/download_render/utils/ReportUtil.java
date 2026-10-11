/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import com.transsion.lib_web.download_render.utils.RenderStage;
import com.transsion.lib_web.download_render.utils.ReportUtil$reportManifestDownload$1;
import com.transsion.lib_web.download_render.utils.ReportUtil$reportPageDownload$1;
import com.transsion.lib_web.download_render.utils.ReportUtil$reportRender$1;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.m1;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;

public final class ReportUtil {
    public static final ReportUtil a;
    private static final n0 b;

    static {
        Object object = new ReportUtil();
        a = object;
        object = Executors.newSingleThreadExecutor();
        Intrinsics.g(object, "newSingleThreadExecutor(...)");
        b = o0.a(m1.c((ExecutorService)object));
    }

    private ReportUtil() {
    }

    public final void a(Map map2) {
        Intrinsics.h(map2, "datas");
        n0 n02 = b;
        ReportUtil$reportManifestDownload$1 reportUtil$reportManifestDownload$1 = new ReportUtil$reportManifestDownload$1(map2, null);
        i.d(n02, null, null, reportUtil$reportManifestDownload$1, 3, null);
    }

    public final void b(String object, String string2, int n8, int n9, int n10, int n11, int n12, long l8, boolean bl, long l9, long l10) {
        Intrinsics.h(object, "url");
        Intrinsics.h(string2, "versionCode");
        n0 n02 = b;
        ReportUtil$reportPageDownload$1 reportUtil$reportPageDownload$1 = new ReportUtil$reportPageDownload$1((String)object, string2, n8, n9, n10, n11, l8, bl, n12, l9, l10, null);
        object = n02;
        n10 = 3;
        i.d(n02, null, null, reportUtil$reportPageDownload$1, n10, null);
    }

    public final void c(RenderStage renderStage) {
        n0 n02 = b;
        ReportUtil$reportRender$1 reportUtil$reportRender$1 = new ReportUtil$reportRender$1(renderStage, null);
        i.d(n02, null, null, reportUtil$reportRender$1, 3, null);
    }
}

