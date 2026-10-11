package com.transsnet.downloader.proxy;

import android.content.Context;
import com.danikula.videocache.HttpProxyCacheServer;
import com.danikula.videocache.q;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private HttpProxyCacheServer f71566a;

    /* renamed from: b  reason: collision with root package name */
    private DownloadFileCache f71567b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f71568c;

    /* renamed from: d  reason: collision with root package name */
    private String f71569d = "";

    public final void a(String str, c cVar) {
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(cVar, "callback");
        DownloadFileCache downloadFileCache = this.f71567b;
        if (downloadFileCache != null) {
            downloadFileCache.f(str, cVar);
        }
    }

    public final void b() {
        DownloadFileCache downloadFileCache = this.f71567b;
        if (downloadFileCache != null) {
            downloadFileCache.B();
        }
    }

    public final void c() {
        HttpProxyCacheServer httpProxyCacheServer = this.f71566a;
        if (httpProxyCacheServer != null) {
            httpProxyCacheServer.g();
        }
    }

    public final DownloadBean d() {
        DownloadFileCache downloadFileCache;
        DownloadFileCache downloadFileCache2 = this.f71567b;
        if ((downloadFileCache2 == null || !downloadFileCache2.l()) && (downloadFileCache = this.f71567b) != null) {
            return downloadFileCache.i();
        }
        return null;
    }

    public final m0 e() {
        DownloadFileCache downloadFileCache = this.f71567b;
        if (downloadFileCache != null) {
            return downloadFileCache.j();
        }
        return null;
    }

    public final String f(DownloadBean downloadBean) {
        DownloadBean downloadBean2;
        String j11;
        DownloadFileCache downloadFileCache;
        Intrinsics.h(downloadBean, "bean");
        DownloadFileCache downloadFileCache2 = this.f71567b;
        if (downloadFileCache2 != null) {
            downloadBean2 = downloadFileCache2.i();
        } else {
            downloadBean2 = null;
        }
        if ((downloadBean2 == null || !Intrinsics.c(downloadBean2.getResourceId(), downloadBean.getResourceId())) && (downloadFileCache = this.f71567b) != null) {
            downloadFileCache.q(downloadBean);
        }
        String resourceId = downloadBean.getResourceId();
        if (resourceId == null) {
            resourceId = "";
        }
        this.f71569d = resourceId;
        HttpProxyCacheServer httpProxyCacheServer = this.f71566a;
        if (httpProxyCacheServer == null || (j11 = httpProxyCacheServer.j(downloadBean.getUrl(), downloadBean.getPath(), true)) == null) {
            return downloadBean.getUrl();
        }
        return j11;
    }

    public final void g(Context context) {
        Intrinsics.h(context, "context");
        if (!this.f71568c) {
            this.f71568c = true;
            q.d(false);
            this.f71567b = new DownloadFileCache();
            this.f71566a = new HttpProxyCacheServer.a(context).c(new File(DownloadEsHelper.f2194m.a().h().getAbsolutePath())).d(this.f71567b).a();
        }
    }

    public final void h() {
        this.f71569d = "";
        DownloadFileCache downloadFileCache = this.f71567b;
        if (downloadFileCache != null) {
            downloadFileCache.o();
        }
    }

    public final void i(String str) {
        Intrinsics.h(str, "resourceId");
        DownloadFileCache downloadFileCache = this.f71567b;
        if (downloadFileCache != null) {
            downloadFileCache.n(str);
        }
    }

    public final void j(String str, String str2) {
        Intrinsics.h(str, "contentType");
        Intrinsics.h(str2, "resourceId");
        if (this.f71569d.length() <= 0 || Intrinsics.c(this.f71569d, str2)) {
            DownloadFileCache downloadFileCache = this.f71567b;
            if (downloadFileCache != null) {
                downloadFileCache.p(str);
            }
            q.a("setCurDownloadContentType, contentType = " + str);
        }
    }
}
