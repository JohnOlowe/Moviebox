/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.proxy;

import android.content.Context;
import com.danikula.videocache.HttpProxyCacheServer;
import com.danikula.videocache.HttpProxyCacheServer$a;
import com.danikula.videocache.a;
import com.danikula.videocache.q;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.proxy.DownloadFileCache;
import com.transsnet.downloader.proxy.c;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import lj.m0;

public final class b {
    private HttpProxyCacheServer a;
    private DownloadFileCache b;
    private boolean c;
    private String d = "";

    public final void a(String string2, c c9) {
        Intrinsics.h(string2, "resourceId");
        Intrinsics.h(c9, "callback");
        DownloadFileCache downloadFileCache = this.b;
        if (downloadFileCache != null) {
            downloadFileCache.f(string2, c9);
        }
    }

    public final void b() {
        DownloadFileCache downloadFileCache = this.b;
        if (downloadFileCache != null) {
            downloadFileCache.B();
        }
    }

    public final void c() {
        HttpProxyCacheServer httpProxyCacheServer = this.a;
        if (httpProxyCacheServer != null) {
            httpProxyCacheServer.g();
        }
    }

    public final DownloadBean d() {
        boolean bl;
        boolean bl2;
        DownloadFileCache downloadFileCache = this.b;
        DownloadBean downloadBean = null;
        if (downloadFileCache != null && (bl2 = downloadFileCache.l()) == (bl = true)) {
            return null;
        }
        downloadFileCache = this.b;
        if (downloadFileCache != null) {
            downloadBean = downloadFileCache.i();
        }
        return downloadBean;
    }

    public final m0 e() {
        Object object = this.b;
        object = object != null ? ((DownloadFileCache)object).j() : null;
        return object;
    }

    public final String f(DownloadBean downloadBean) {
        boolean bl;
        String string2;
        String string3;
        boolean bl2;
        Intrinsics.h(downloadBean, "bean");
        Object object = this.b;
        if (object != null) {
            object = ((DownloadFileCache)object).i();
        } else {
            bl2 = false;
            object = null;
        }
        if (!(object != null && (bl2 = Intrinsics.c(object = ((DownloadBean)object).getResourceId(), string3 = downloadBean.getResourceId())) || (object = this.b) == null)) {
            ((DownloadFileCache)object).q(downloadBean);
        }
        if ((object = downloadBean.getResourceId()) == null) {
            object = "";
        }
        this.d = object;
        object = this.a;
        if (object == null || (object = ((HttpProxyCacheServer)object).j(string3 = downloadBean.getUrl(), string2 = downloadBean.getPath(), bl = true)) == null) {
            object = downloadBean.getUrl();
        }
        return object;
    }

    public final void g(Context object) {
        Object object2 = "context";
        Intrinsics.h(object, (String)object2);
        boolean bl = this.c;
        if (bl) {
            return;
        }
        this.c = true;
        q.d(false);
        this.b = object2 = new DownloadFileCache();
        object2 = new HttpProxyCacheServer$a((Context)object);
        String string2 = DownloadEsHelper.m.a().h().getAbsolutePath();
        object = new File(string2);
        object = ((HttpProxyCacheServer$a)object2).c((File)object);
        object2 = this.b;
        this.a = object = ((HttpProxyCacheServer$a)object).d((a)object2).a();
    }

    public final void h() {
        this.d = "";
        DownloadFileCache downloadFileCache = this.b;
        if (downloadFileCache != null) {
            downloadFileCache.o();
        }
    }

    public final void i(String string2) {
        Intrinsics.h(string2, "resourceId");
        DownloadFileCache downloadFileCache = this.b;
        if (downloadFileCache != null) {
            downloadFileCache.n(string2);
        }
    }

    public final void j(String string2, String object) {
        boolean bl;
        Intrinsics.h(string2, "contentType");
        Intrinsics.h(object, "resourceId");
        String string3 = this.d;
        int n8 = string3.length();
        if (n8 > 0 && !(bl = Intrinsics.c(string3 = this.d, object))) {
            return;
        }
        object = this.b;
        if (object != null) {
            ((DownloadFileCache)object).p(string2);
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("setCurDownloadContentType, contentType = ");
        ((StringBuilder)object).append(string2);
        q.a(((StringBuilder)object).toString());
    }
}

