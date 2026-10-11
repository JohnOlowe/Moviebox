/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.utils;

import com.transsion.lib_web.download_render.c;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.utils.CacheType;
import com.transsion.lib_web.download_render.utils.DownloadData;
import com.transsion.lib_web.download_render.utils.FileScoreData;
import com.transsion.lib_web.download_render.utils.RenderSource;
import com.transsion.lib_web.download_render.utils.RenderStage;
import com.transsion.lib_web.download_render.utils.ReportUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;
    private static final ConcurrentHashMap b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        b = concurrentHashMap = new ConcurrentHashMap();
    }

    private a() {
    }

    private final RenderStage c(String string2) {
        ConcurrentHashMap concurrentHashMap;
        try {
            concurrentHashMap = b;
        }
        catch (Throwable throwable) {
            return null;
        }
        string2 = concurrentHashMap.get(string2);
        return (RenderStage)((Object)string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void l(String string2) {
        ConcurrentHashMap concurrentHashMap;
        try {
            concurrentHashMap = b;
        }
        catch (Throwable throwable) {
            return;
        }
        concurrentHashMap.remove(string2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(String string2, RenderSource renderSource) {
        RenderStage renderStage;
        ConcurrentHashMap concurrentHashMap;
        Intrinsics.h(string2, "url");
        Object object = "source";
        Intrinsics.h((Object)renderSource, (String)object);
        try {
            concurrentHashMap = b;
        }
        catch (Throwable throwable) {
            return;
        }
        concurrentHashMap.remove(string2);
        String string3 = renderSource.getDes();
        long l8 = System.currentTimeMillis();
        int n8 = 1016;
        object = renderStage;
        renderStage = null;
        ((RenderStage)object)(string2, string3, l8, false, false, false, null, null, null, null, n8, null);
        concurrentHashMap.put(string2, object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b() {
        try {
            Object object = c.a;
            Iterator iterator = ((c)object).l();
            if (iterator == null || (iterator = ((PageListData)((Object)iterator)).getH5Pages()) == null) {
                iterator = CollectionsKt.l();
            }
            if ((object = ((c)object).l()) == null || (object = ((PageListData)object).getLocalH5Pages()) == null) {
                object = MapsKt.h();
            }
            LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
            iterator = (Iterable)((Object)iterator);
            iterator = iterator.iterator();
            while (true) {
                Object object2;
                int n8;
                if ((n8 = iterator.hasNext()) == 0) {
                    object = ReportUtil.a;
                    ((ReportUtil)object).a(linkedHashMap);
                    return;
                }
                Object object3 = iterator.next();
                String string2 = ((PageData)(object3 = (PageData)object3)).getUrl();
                if (string2 == null) continue;
                Object object4 = object.get(string2);
                object4 = (PageData)object4;
                Object object5 = "";
                int n9 = 0;
                if (object4 == null) {
                    object2 = ((PageData)object3).getVersionCode();
                    if (object2 != null) {
                        object5 = object2;
                    }
                    object3 = ((PageData)object3).getFiles();
                    if (object3 != null) {
                        n8 = object3.size();
                    } else {
                        n8 = 0;
                        object3 = null;
                    }
                    object4 = new DownloadData(string2, (String)object5, n8, 0);
                    linkedHashMap.put(string2, object4);
                    continue;
                }
                String string3 = ((PageData)object3).getVersionCode();
                if (string3 != null) {
                    object5 = string3;
                }
                object3 = ((PageData)object3).getFiles();
                if (object3 != null) {
                    n9 = object3.size();
                }
                object3 = ((PageData)object4).getLocalFileMap();
                n8 = object3.size();
                object2 = new DownloadData(string2, (String)object5, n9, n8);
                linkedHashMap.put(string2, object2);
            }
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public final void d(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getException() + 1;
                ((FileScoreData)object2).setException(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getException() + 1;
                ((FileScoreData)object2).setException(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getException() + 1;
                ((FileScoreData)object).setException(n10);
            }
        }
    }

    public final void e(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getFileDataNull() + 1;
                ((FileScoreData)object2).setFileDataNull(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getFileDataNull() + 1;
                ((FileScoreData)object2).setFileDataNull(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getFileDataNull() + 1;
                ((FileScoreData)object).setFileDataNull(n10);
            }
        }
    }

    public final void f(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getFileOperateStatusAbort() + 1;
                ((FileScoreData)object2).setFileOperateStatusAbort(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getFileOperateStatusAbort() + 1;
                ((FileScoreData)object2).setFileOperateStatusAbort(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getFileOperateStatusAbort() + 1;
                ((FileScoreData)object).setFileOperateStatusAbort(n10);
            }
        }
    }

    public final void g(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getFileUnExist() + 1;
                ((FileScoreData)object2).setFileUnExist(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getFileUnExist() + 1;
                ((FileScoreData)object2).setFileUnExist(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getFileUnExist() + 1;
                ((FileScoreData)object).setFileUnExist(n10);
            }
        }
    }

    public final void h(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getHtmlFromRemote() + 1;
                ((FileScoreData)object2).setHtmlFromRemote(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getHtmlFromRemote() + 1;
                ((FileScoreData)object2).setHtmlFromRemote(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getHtmlFromRemote() + 1;
                ((FileScoreData)object).setHtmlFromRemote(n10);
            }
        }
    }

    public final void i(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl;
            boolean bl2;
            int n8;
            object2 = ((RenderStage)object).getStage1();
            boolean n9 = ((FileScoreData)object2).getStageFinished();
            if (!n9) {
                object2 = ((RenderStage)object).getStage1();
                n8 = ((FileScoreData)object2).getScore() + 1;
                ((FileScoreData)object2).setScore(n8);
            }
            if (!(bl2 = ((FileScoreData)(object2 = ((RenderStage)object).getStage2())).getStageFinished())) {
                object2 = ((RenderStage)object).getStage2();
                n8 = ((FileScoreData)object2).getScore() + 1;
                ((FileScoreData)object2).setScore(n8);
            }
            if (!(bl = ((FileScoreData)(object2 = ((RenderStage)object).getStage3())).getStageFinished())) {
                object = ((RenderStage)object).getStage3();
                int n10 = ((FileScoreData)object).getScore() + 1;
                ((FileScoreData)object).setScore(n10);
            }
        }
    }

    public final void j(String object) {
        String string2 = "url";
        Intrinsics.h(object, string2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl = true;
            ((RenderStage)object).setNeedReport(bl);
        }
    }

    public final void k(String string2, String string3, int n8) {
        Intrinsics.h(string2, "url");
        String string4 = "originalUrl";
        Intrinsics.h(string3, string4);
        int n9 = Intrinsics.c(string2, string3);
        if (n9 != 0 && n8 == (n9 = 100)) {
            this.p(string2);
        }
    }

    public final void m(String object) {
        String string2 = "url";
        Intrinsics.h(object, string2);
        object = this.c((String)object);
        if (object != null) {
            boolean bl = true;
            ((RenderStage)object).setRenderWithDownload(bl);
        }
    }

    public final void n() {
        Object object = b;
        boolean bl = object.isEmpty();
        if (!bl) {
            Object object2 = ((ConcurrentHashMap)object).keySet();
            Intrinsics.g(object2, "<get-keys>(...)");
            object2 = CollectionsKt.h0((Iterable)object2);
            Intrinsics.g(object2, "first(...)");
            object2 = (String)object2;
            this.q((String)object2);
            ReportUtil reportUtil = ReportUtil.a;
            object = ((ConcurrentHashMap)object).values();
            String string2 = "<get-values>(...)";
            Intrinsics.g(object, string2);
            object = (RenderStage)CollectionsKt.h0((Iterable)object);
            reportUtil.c((RenderStage)object);
            this.l((String)object2);
        }
    }

    public final void o(String object, CacheType object2) {
        Intrinsics.h(object, "url");
        String string2 = "cacheType";
        Intrinsics.h(object2, string2);
        object = this.c((String)object);
        if (object != null) {
            object2 = object2.getDes();
            ((RenderStage)object).setType((String)object2);
        }
    }

    public final void p(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            object2 = ((RenderStage)object).getStage1();
            boolean bl = true;
            ((FileScoreData)object2).setStageFinished(bl);
            object2 = ((RenderStage)object).getStage1();
            long l8 = System.currentTimeMillis();
            long l9 = ((RenderStage)object).getRenderStartTime();
            ((FileScoreData)object2).setRenderTime(l8 -= l9);
        }
    }

    public final void q(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            object2 = ((RenderStage)object).getStage3();
            boolean bl = true;
            ((FileScoreData)object2).setStageFinished(bl);
            object2 = ((RenderStage)object).getStage3();
            long l8 = System.currentTimeMillis();
            long l9 = ((RenderStage)object).getRenderStartTime();
            ((FileScoreData)object2).setRenderTime(l8 -= l9);
        }
    }

    public final void r(String object) {
        Object object2 = "url";
        Intrinsics.h(object, (String)object2);
        object = this.c((String)object);
        if (object != null) {
            object2 = ((RenderStage)object).getStage2();
            boolean bl = true;
            ((FileScoreData)object2).setStageFinished(bl);
            object2 = ((RenderStage)object).getStage2();
            long l8 = System.currentTimeMillis();
            long l9 = ((RenderStage)object).getRenderStartTime();
            ((FileScoreData)object2).setRenderTime(l8 -= l9);
        }
    }
}

