package com.transsion.lib_web.download_render;

import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.db.download.DownloadException;
import com.transsion.lib_web.download_render.data.FileData;
import com.transsion.lib_web.download_render.data.FileOperateStatus;
import com.transsion.lib_web.download_render.data.PageData;
import com.transsion.lib_web.download_render.data.PageListData;
import com.transsion.lib_web.download_render.utils.e;
import gm.i;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lh.a;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f55124a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static final Lazy f55125b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private static final AtomicBoolean f55126c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static final PageListData f55127d = new PageListData((String) null, new ArrayList(), new HashMap(), 1, (DefaultConstructorMarker) null);

    private c() {
    }

    private final MMKV j() {
        Object value = f55125b.getValue();
        Intrinsics.g(value, "getValue(...)");
        return (MMKV) value;
    }

    /* access modifiers changed from: private */
    public static final MMKV m() {
        return MMKV.I("web_file_download_with_render_page_list_data");
    }

    private final void n(PageData pageData) {
        String url = pageData.getUrl();
        if (url != null) {
            f55127d.getLocalH5Pages().put(url, pageData);
        }
    }

    private final PageData q(String str) {
        PageData pageData;
        boolean z10;
        String fileUrl;
        String str2 = null;
        try {
            PageData pageData2 = r8;
            PageData pageData3 = new PageData((String) null, (String) null, (Long) null, (String) null, (List) null, new LinkedHashMap(), (Long) null, (Long) null, (Boolean) null, 479, (DefaultConstructorMarker) null);
            MMKV I = MMKV.I("web_file_download_with_render_page_data_" + str);
            String[] a11 = I.a();
            boolean z11 = false;
            if (a11 == null) {
                a11 = new String[0];
            }
            String[] strArr = a11;
            if (strArr.length == 0) {
                return null;
            }
            int length = strArr.length;
            int i11 = 0;
            while (i11 < length) {
                String str3 = strArr[i11];
                if (!I.c(str3)) {
                    z10 = z11;
                    pageData = pageData2;
                } else {
                    if (Intrinsics.c(str3, "pageUrl")) {
                        String string = I.getString("pageUrl", str2);
                        i.f61582a.a("DR_FileDownloadDataManager", "<syncLocalPageData> url: " + string);
                        pageData = pageData2;
                        pageData.setUrl(string);
                    } else {
                        pageData = pageData2;
                        if (Intrinsics.c(str3, "pageVersion")) {
                            String string2 = I.getString("pageVersion", str2);
                            i.f61582a.a("DR_FileDownloadDataManager", "<syncLocalPageData> versionCode: " + string2);
                            pageData.setVersionCode(string2);
                        } else {
                            if (Intrinsics.c(str3, "pageUpgradeTime")) {
                                long j11 = I.getLong("pageUpgradeTime", 0);
                                i.f61582a.a("DR_FileDownloadDataManager", "<syncLocalPageData> upgradeTime: " + j11);
                                pageData.setUpgradeTime(Long.valueOf(j11));
                            } else if (Intrinsics.c(str3, "pageUsedTime")) {
                                long j12 = I.getLong("pageUsedTime", 0);
                                i.f61582a.a("DR_FileDownloadDataManager", "<syncLocalPageData> usedTime: " + j12);
                                pageData.setUsedTime(Long.valueOf(j12));
                            } else if (Intrinsics.c(str3, "pageDownloadStatus")) {
                                z10 = false;
                                boolean z12 = I.getBoolean("pageDownloadStatus", false);
                                i.f61582a.a("DR_FileDownloadDataManager", "<syncLocalPageData> downloadStatus: " + z12);
                                pageData.setDownloadStatus(Boolean.valueOf(z12));
                            } else {
                                z10 = false;
                                FileData fileData = (FileData) new Gson().fromJson(I.getString(str3, ""), FileData.class);
                                if (!(fileData == null || (fileUrl = fileData.getFileUrl()) == null)) {
                                    pageData.getLocalFileMap().put(fileUrl, fileData);
                                }
                            }
                            z10 = false;
                        }
                    }
                    z10 = z11;
                }
                i11++;
                z11 = z10;
                pageData2 = pageData;
                str2 = null;
            }
            PageData pageData4 = pageData2;
            try {
                n(pageData4);
                return pageData4;
            } catch (Throwable th2) {
                th = th2;
                i.f61582a.b("DR_FileDownloadDataManager", "<syncLocalPageData> fail: " + th);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void b(String str, String str2, FileData fileData) {
        FileData fileData2;
        String str3 = str;
        String str4 = str2;
        Intrinsics.h(str3, "url");
        Intrinsics.h(str4, "version");
        Intrinsics.h(fileData, "fileData");
        try {
            PageListData pageListData = f55127d;
            if (!pageListData.getLocalH5Pages().containsKey(str3)) {
                PageData pageData = r1;
                PageData pageData2 = new PageData(str, str2, (Long) null, (String) null, (List) null, (Map) null, (Long) null, (Long) null, (Boolean) null, DownloadException.EXCEPTION_IO_MALFORMED_URL, (DefaultConstructorMarker) null);
                pageListData.getLocalH5Pages().put(str3, pageData);
            }
            String fileUrl = fileData.getFileUrl();
            if (fileUrl != null) {
                PageData pageData3 = pageListData.getLocalH5Pages().get(str3);
                if (pageData3 != null) {
                    pageData3.setVersionCode(str4);
                    fileData2 = fileData;
                    pageData3.getLocalFileMap().put(fileUrl, fileData2);
                } else {
                    fileData2 = fileData;
                }
                a.C0406a aVar = a.f34404a;
                String a11 = aVar.a(str3);
                MMKV.I("web_file_download_with_render_page_data_" + a11).putString(aVar.a(fileUrl), new Gson().toJson((Object) fileData2));
            }
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<addLocalFile> fail: " + th2);
        }
    }

    public final void c(String str, String str2) {
        Map<String, FileData> localFileMap;
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "fileUrl");
        try {
            PageData pageData = f55127d.getLocalH5Pages().get(str);
            if (!(pageData == null || (localFileMap = pageData.getLocalFileMap()) == null)) {
                FileData remove = localFileMap.remove(str2);
            }
            a.C0406a aVar = a.f34404a;
            String a11 = aVar.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).remove(aVar.a(str2));
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<deleteLocalFile> fail: " + th2);
        }
    }

    public final void d(String str) {
        if (str != null && str.length() != 0) {
            try {
                f55127d.getLocalH5Pages().remove(str);
                String str2 = "web_file_download_with_render_page_data_" + a.f34404a.a(str);
                MMKV.I(str2).clearAll();
                String A = MMKV.A();
                File file = new File(A, str2);
                File file2 = new File(A, str2 + ".crc");
                if (file.exists()) {
                    i.f61582a.f("DR_FileDownloadDataManager", "<deleteLocalPageData> url:" + str + ", targetFile:" + file.getAbsolutePath());
                    file.delete();
                }
                if (file2.exists()) {
                    i.f61582a.f("DR_FileDownloadDataManager", "<deleteLocalPageData> url:" + str + ", targetCRCFile:" + file2.getAbsolutePath());
                    file2.delete();
                }
            } catch (Throwable th2) {
                i.f61582a.b("DR_FileDownloadDataManager", "<deleteLocalPageData> url:" + str + ", fail: " + th2);
            }
        }
    }

    public final FileData e(FileData fileData) {
        Intrinsics.h(fileData, "remoteFileData");
        String fileUrl = fileData.getFileUrl();
        String md5 = fileData.getMd5();
        for (PageData localFileMap : f55127d.getLocalH5Pages().values()) {
            Iterator<Map.Entry<String, FileData>> it = localFileMap.getLocalFileMap().entrySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    Map.Entry next = it.next();
                    FileData fileData2 = (FileData) next.getValue();
                    if (Intrinsics.c(fileUrl, (String) next.getKey())) {
                        String fileLocalPath$lib_web_release = fileData2.getFileLocalPath$lib_web_release();
                        if (fileLocalPath$lib_web_release == null) {
                            fileLocalPath$lib_web_release = "";
                        }
                        if (new File(fileLocalPath$lib_web_release).exists() && Intrinsics.c(md5, fileData2.getMd5())) {
                            fileData.setFileCopyOriginLocalPath$lib_web_release(fileData2.getFileLocalPath$lib_web_release());
                            fileData.setFileOperateStatus$lib_web_release(FileOperateStatus.COPY);
                            return fileData;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final FileData f(String str) {
        Intrinsics.h(str, "fileUrl");
        FileData fileData = null;
        for (Map.Entry<String, PageData> value : f55127d.getLocalH5Pages().entrySet()) {
            PageData pageData = (PageData) value.getValue();
            if (pageData.getLocalFileMap().containsKey(str)) {
                fileData = pageData.getLocalFileMap().get(str);
            }
        }
        return fileData;
    }

    public final PageData g(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return f55127d.getLocalH5Pages().get(str);
    }

    public final PageData h(String str) {
        Object obj;
        if (str == null || str.length() == 0) {
            return null;
        }
        String a11 = e.f55147a.a(str);
        Iterator it = f55127d.getLocalH5Pages().entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.c(e.f55147a.a((String) ((Map.Entry) obj).getKey()), a11)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry != null) {
            return (PageData) entry.getValue();
        }
        return null;
    }

    public final String i(String str) {
        if (!(str == null || str.length() == 0)) {
            MMKV I = MMKV.I("web_file_download_with_render_page_data_" + str);
            if (I.c("pageUrl")) {
                return I.getString("pageUrl", "");
            }
        }
        return null;
    }

    public final String k() {
        return j().getString("pageListVersion", (String) null);
    }

    public final PageListData l() {
        try {
            Collection h5Pages = f55127d.getH5Pages();
            if (h5Pages != null) {
                if (h5Pages.isEmpty()) {
                }
                return f55127d;
            }
            String[] a11 = j().a();
            if (a11 == null) {
                a11 = new String[0];
            }
            PageListData pageListData = new PageListData((String) null, new ArrayList(), (Map) null, 5, (DefaultConstructorMarker) null);
            for (String str : a11) {
                c cVar = f55124a;
                if (cVar.j().c(str)) {
                    if (Intrinsics.c(str, "pageListVersion")) {
                        pageListData.setVersion(cVar.j().getString("pageListVersion", (String) null));
                    } else {
                        PageData pageData = (PageData) o.d(cVar.j().getString(str, ""), PageData.class);
                        List<PageData> h5Pages2 = pageListData.getH5Pages();
                        if (h5Pages2 != null) {
                            Intrinsics.e(pageData);
                            h5Pages2.add(pageData);
                        }
                    }
                }
            }
            f55127d.setH5Pages(pageListData.getH5Pages());
            return f55127d;
        } catch (Throwable th2) {
            i.f61582a.b("DR_FileDownloadDataManager", "<getRemotePageListData> fail: " + th2);
            return null;
        }
    }

    public final void o(PageData pageData) {
        int i11;
        PageData pageData2;
        Intrinsics.h(pageData, "pageData");
        try {
            String url = pageData.getUrl();
            if (url != null) {
                List<PageData> h5Pages = f55127d.getH5Pages();
                if (h5Pages != null) {
                    Iterator<PageData> it = h5Pages.iterator();
                    i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        } else if (Intrinsics.c(it.next().getUrl(), url)) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                }
                i11 = -1;
                if (i11 != -1) {
                    PageListData pageListData = f55127d;
                    List<PageData> h5Pages2 = pageListData.getH5Pages();
                    String str = null;
                    if (h5Pages2 != null) {
                        pageData2 = h5Pages2.get(i11);
                    } else {
                        pageData2 = null;
                    }
                    if (pageData2 != null) {
                        str = pageData2.getVersionCode();
                    }
                    if (Intrinsics.c(str, pageData.getVersionCode())) {
                        List<PageData> h5Pages3 = pageListData.getH5Pages();
                        if (h5Pages3 != null) {
                            h5Pages3.add(i11, pageData);
                        }
                        j().putString(a.f34404a.a(url), o.j(pageData));
                        return;
                    }
                    return;
                }
                j().remove(a.f34404a.a(url));
            }
        } catch (Throwable th2) {
            i.f61582a.b("DR_FileDownloadDataManager", "<setRemotePageData> fail: " + th2);
        }
    }

    public final void p(PageListData pageListData) {
        Intrinsics.h(pageListData, "pageListData");
        try {
            String[] a11 = j().a();
            if (a11 == null) {
                a11 = new String[0];
            }
            PageListData pageListData2 = new PageListData((String) null, new ArrayList(), (Map) null, 5, (DefaultConstructorMarker) null);
            for (String str : a11) {
                c cVar = f55124a;
                if (cVar.j().c(str)) {
                    if (!Intrinsics.c(str, "pageListVersion")) {
                        PageData pageData = (PageData) o.d(cVar.j().getString(str, ""), PageData.class);
                        List<PageData> h5Pages = pageListData2.getH5Pages();
                        if (h5Pages != null) {
                            Intrinsics.e(pageData);
                            h5Pages.add(pageData);
                        }
                    }
                }
            }
            List<PageData> h5Pages2 = pageListData.getH5Pages();
            if (h5Pages2 != null) {
                for (PageData pageData2 : h5Pages2) {
                    List<PageData> h5Pages3 = pageListData2.getH5Pages();
                    if (h5Pages3 != null) {
                        Iterator it = h5Pages3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            PageData pageData3 = (PageData) it.next();
                            if (Intrinsics.c(pageData2.getUrl(), pageData3.getUrl()) && Intrinsics.c(pageData2.getVersionCode(), pageData3.getVersionCode())) {
                                pageData2.setFiles(pageData3.getFiles());
                                break;
                            }
                        }
                    }
                }
            }
            f55127d.setH5Pages(pageListData.getH5Pages());
            j().clearAll();
            j().putString("pageListVersion", pageListData.getVersion());
            List<PageData> h5Pages4 = pageListData.getH5Pages();
            if (h5Pages4 != null) {
                for (PageData pageData4 : h5Pages4) {
                    String url = pageData4.getUrl();
                    if (url != null) {
                        f55124a.j().putString(a.f34404a.a(url), o.j(pageData4));
                    }
                }
            }
        } catch (Throwable th2) {
            i.f61582a.b("DR_FileDownloadDataManager", "<setRemotePageListData> fail: " + th2);
        }
    }

    public final void r() {
        if (f55126c.compareAndSet(false, true)) {
            String absolutePath = new File(Utils.a().getFilesDir(), "DownloadRender").getAbsolutePath();
            com.transsion.lib_web.download_render.utils.c cVar = com.transsion.lib_web.download_render.utils.c.f55144a;
            Intrinsics.e(absolutePath);
            for (File name : cVar.c(absolutePath)) {
                c cVar2 = f55124a;
                String name2 = name.getName();
                Intrinsics.g(name2, "getName(...)");
                cVar2.q(name2);
            }
        }
    }

    public final void s(String str, boolean z10) {
        Intrinsics.h(str, "url");
        try {
            PageData pageData = f55127d.getLocalH5Pages().get(str);
            if (pageData != null) {
                pageData.setDownloadStatus(Boolean.valueOf(z10));
            }
            String a11 = a.f34404a.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).putBoolean("pageDownloadStatus", z10);
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<updateLocalPageDownloadStatus> fail: " + th2);
        }
    }

    public final void t(String str) {
        Intrinsics.h(str, "url");
        try {
            long currentTimeMillis = System.currentTimeMillis();
            PageData pageData = f55127d.getLocalH5Pages().get(str);
            if (pageData != null) {
                pageData.setUpgradeTime(Long.valueOf(currentTimeMillis));
            }
            String a11 = a.f34404a.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).putLong("pageUpgradeTime", currentTimeMillis);
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<updateLocalPageUpgradeTime> fail: " + th2);
        }
    }

    public final void u(String str) {
        Intrinsics.h(str, "url");
        try {
            String a11 = a.f34404a.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).putString("pageUrl", str);
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<updateLocalPageUrl> fail: " + th2);
        }
    }

    public final void v(String str) {
        Intrinsics.h(str, "url");
        try {
            long currentTimeMillis = System.currentTimeMillis();
            PageData pageData = f55127d.getLocalH5Pages().get(str);
            if (pageData != null) {
                pageData.setUsedTime(Long.valueOf(currentTimeMillis));
            }
            String a11 = a.f34404a.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).putLong("pageUsedTime", currentTimeMillis);
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<updateLocalPageUsedTime> fail: " + th2);
        }
    }

    public final void w(String str, String str2) {
        Intrinsics.h(str, "url");
        Intrinsics.h(str2, "versionCode");
        try {
            PageData pageData = f55127d.getLocalH5Pages().get(str);
            if (pageData != null) {
                pageData.setVersionCode(str2);
            }
            String a11 = a.f34404a.a(str);
            MMKV.I("web_file_download_with_render_page_data_" + a11).putString("pageVersion", str2);
        } catch (Throwable th2) {
            i iVar = i.f61582a;
            iVar.b("DR_FileDownloadDataManager", "<updateLocalPageVersion> fail: " + th2);
        }
    }
}
