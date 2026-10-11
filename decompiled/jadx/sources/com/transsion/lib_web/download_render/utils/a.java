package com.transsion.lib_web.download_render.utils;

import androidx.core.view.PointerIconCompat;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.lib_web.download_render.c;
import com.transsion.lib_web.download_render.data.FileData;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55142a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentHashMap f55143b = new ConcurrentHashMap();

    private a() {
    }

    private final RenderStage c(String str) {
        try {
            return (RenderStage) f55143b.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private final void l(String str) {
        try {
            f55143b.remove(str);
        } catch (Throwable unused) {
        }
    }

    public final void a(String str, RenderSource renderSource) {
        String str2 = str;
        Intrinsics.h(str2, "url");
        Intrinsics.h(renderSource, EventConstants.KEY_SOURCE);
        try {
            ConcurrentHashMap concurrentHashMap = f55143b;
            concurrentHashMap.remove(str2);
            RenderStage renderStage = r0;
            RenderStage renderStage2 = new RenderStage(str, renderSource.getDes(), System.currentTimeMillis(), false, false, false, (String) null, (FileScoreData) null, (FileScoreData) null, (FileScoreData) null, PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (DefaultConstructorMarker) null);
            concurrentHashMap.put(str2, renderStage);
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        List<PageData> list;
        Map<String, PageData> map;
        int i11;
        try {
            c cVar = c.f55124a;
            PageListData l11 = cVar.l();
            if (l11 == null || (list = l11.getH5Pages()) == null) {
                list = CollectionsKt.l();
            }
            PageListData l12 = cVar.l();
            if (l12 == null || (map = l12.getLocalH5Pages()) == null) {
                map = MapsKt.h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (PageData pageData : list) {
                String url = pageData.getUrl();
                if (url != null) {
                    PageData pageData2 = map.get(url);
                    String str = "";
                    int i12 = 0;
                    if (pageData2 == null) {
                        String versionCode = pageData.getVersionCode();
                        if (versionCode != null) {
                            str = versionCode;
                        }
                        List<FileData> files = pageData.getFiles();
                        if (files != null) {
                            i11 = files.size();
                        } else {
                            i11 = 0;
                        }
                        linkedHashMap.put(url, new DownloadData(url, str, i11, 0));
                    } else {
                        String versionCode2 = pageData.getVersionCode();
                        if (versionCode2 != null) {
                            str = versionCode2;
                        }
                        List<FileData> files2 = pageData.getFiles();
                        if (files2 != null) {
                            i12 = files2.size();
                        }
                        linkedHashMap.put(url, new DownloadData(url, str, i12, pageData2.getLocalFileMap().size()));
                    }
                }
            }
            ReportUtil.f55140a.a(linkedHashMap);
        } catch (Throwable unused) {
        }
    }

    public final void d(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setException(stage1.getException() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setException(stage2.getException() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setException(stage3.getException() + 1);
            }
        }
    }

    public final void e(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setFileDataNull(stage1.getFileDataNull() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setFileDataNull(stage2.getFileDataNull() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setFileDataNull(stage3.getFileDataNull() + 1);
            }
        }
    }

    public final void f(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setFileOperateStatusAbort(stage1.getFileOperateStatusAbort() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setFileOperateStatusAbort(stage2.getFileOperateStatusAbort() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setFileOperateStatusAbort(stage3.getFileOperateStatusAbort() + 1);
            }
        }
    }

    public final void g(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setFileUnExist(stage1.getFileUnExist() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setFileUnExist(stage2.getFileUnExist() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setFileUnExist(stage3.getFileUnExist() + 1);
            }
        }
    }

    public final void h(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setHtmlFromRemote(stage1.getHtmlFromRemote() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setHtmlFromRemote(stage2.getHtmlFromRemote() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setHtmlFromRemote(stage3.getHtmlFromRemote() + 1);
            }
        }
    }

    public final void i(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            if (!c11.getStage1().getStageFinished()) {
                FileScoreData stage1 = c11.getStage1();
                stage1.setScore(stage1.getScore() + 1);
            }
            if (!c11.getStage2().getStageFinished()) {
                FileScoreData stage2 = c11.getStage2();
                stage2.setScore(stage2.getScore() + 1);
            }
            if (!c11.getStage3().getStageFinished()) {
                FileScoreData stage3 = c11.getStage3();
                stage3.setScore(stage3.getScore() + 1);
            }
        }
    }

    public final void j(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.setNeedReport(true);
        }
    }

    public final void k(String str, String str2, int i11) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "originalUrl");
        if (Intrinsics.c(str, str2) && i11 == 100) {
            p(str);
        }
    }

    public final void m(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.setRenderWithDownload(true);
        }
    }

    public final void n() {
        ConcurrentHashMap concurrentHashMap = f55143b;
        if (!concurrentHashMap.isEmpty()) {
            Set keySet = concurrentHashMap.keySet();
            Intrinsics.g(keySet, "<get-keys>(...)");
            Object h02 = CollectionsKt.h0(keySet);
            Intrinsics.g(h02, "first(...)");
            String str = (String) h02;
            q(str);
            ReportUtil reportUtil = ReportUtil.f55140a;
            Collection values = concurrentHashMap.values();
            Intrinsics.g(values, "<get-values>(...)");
            reportUtil.c((RenderStage) CollectionsKt.h0(values));
            l(str);
        }
    }

    public final void o(String str, CacheType cacheType) {
        Intrinsics.h(str, "url");
        Intrinsics.h(cacheType, "cacheType");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.setType(cacheType.getDes());
        }
    }

    public final void p(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.getStage1().setStageFinished(true);
            c11.getStage1().setRenderTime(System.currentTimeMillis() - c11.getRenderStartTime());
        }
    }

    public final void q(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.getStage3().setStageFinished(true);
            c11.getStage3().setRenderTime(System.currentTimeMillis() - c11.getRenderStartTime());
        }
    }

    public final void r(String str) {
        Intrinsics.h(str, "url");
        RenderStage c11 = c(str);
        if (c11 != null) {
            c11.getStage2().setStageFinished(true);
            c11.getStage2().setRenderTime(System.currentTimeMillis() - c11.getRenderStartTime());
        }
    }
}
