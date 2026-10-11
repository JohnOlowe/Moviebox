/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsnet.downloader.callback.DownloadTaskStat;
import com.transsnet.downloader.manager.DownloadStatusIconManager$a;
import com.transsnet.downloader.manager.DownloadStatusIconManager$initDownloadUnreadList$1;
import com.transsnet.downloader.manager.DownloadStatusIconManager$onChange$1;
import com.transsnet.downloader.manager.g;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.manager.p$a;
import com.transsnet.downloader.manager.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ny.b;
import ny.e;

public final class DownloadStatusIconManager
implements b {
    public static final DownloadStatusIconManager$a h;
    private static final Lazy i;
    private final Lazy a;
    private final List b;
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean g;

    static {
        Object object = new DownloadStatusIconManager$a(null);
        h = object;
        object = new q();
        i = LazyKt.b((Function0)object);
    }

    public DownloadStatusIconManager() {
        boolean bl;
        ArrayList arrayList = new ArrayList();
        arrayList = LazyKt.b((Function0)((Object)arrayList));
        this.a = arrayList;
        this.b = arrayList = new ArrayList();
        this.g = bl = com.transsion.baselib.report.launch.b.a.b().getBoolean("k_download_done_status", true);
        this.q().n(this);
    }

    public static /* synthetic */ g b() {
        return DownloadStatusIconManager.p();
    }

    public static /* synthetic */ DownloadStatusIconManager c() {
        return DownloadStatusIconManager.s();
    }

    public static final /* synthetic */ int d(DownloadStatusIconManager downloadStatusIconManager) {
        return downloadStatusIconManager.d;
    }

    public static final /* synthetic */ int e(DownloadStatusIconManager downloadStatusIconManager) {
        return downloadStatusIconManager.c;
    }

    public static final /* synthetic */ Lazy f() {
        return i;
    }

    public static final /* synthetic */ int g(DownloadStatusIconManager downloadStatusIconManager) {
        return downloadStatusIconManager.e;
    }

    public static final /* synthetic */ int h(DownloadStatusIconManager downloadStatusIconManager) {
        return downloadStatusIconManager.f;
    }

    public static final /* synthetic */ boolean i(DownloadStatusIconManager downloadStatusIconManager) {
        return downloadStatusIconManager.g;
    }

    public static final /* synthetic */ void j(DownloadStatusIconManager downloadStatusIconManager, int n8, int n9) {
        downloadStatusIconManager.t(n8, n9);
    }

    public static final /* synthetic */ void k(DownloadStatusIconManager downloadStatusIconManager, int n8) {
        downloadStatusIconManager.d = n8;
    }

    public static final /* synthetic */ void l(DownloadStatusIconManager downloadStatusIconManager, int n8) {
        downloadStatusIconManager.c = n8;
    }

    public static final /* synthetic */ void m(DownloadStatusIconManager downloadStatusIconManager, int n8) {
        downloadStatusIconManager.e = n8;
    }

    public static final /* synthetic */ void n(DownloadStatusIconManager downloadStatusIconManager, int n8) {
        downloadStatusIconManager.f = n8;
    }

    private static final g p() {
        p$a p$a = p.a;
        Application application = Utils.a();
        return p$a.a(application);
    }

    private final g q() {
        return (g)this.a.getValue();
    }

    private static final DownloadStatusIconManager s() {
        DownloadStatusIconManager downloadStatusIconManager = new DownloadStatusIconManager();
        return downloadStatusIconManager;
    }

    private final void t(int n8, int n9) {
        boolean bl;
        Iterator iterator = ((Iterable)this.b).iterator();
        while (bl = iterator.hasNext()) {
            e e9 = (e)iterator.next();
            e9.a(n8, n9);
        }
    }

    static /* synthetic */ void u(DownloadStatusIconManager downloadStatusIconManager, int n8, int n9, int n10, Object object) {
        if ((n10 &= 2) != 0) {
            n9 = -1;
        }
        downloadStatusIconManager.t(n8, n9);
    }

    public void a(DownloadTaskStat downloadTaskStat) {
        Intrinsics.h(downloadTaskStat, "downloadTaskStat");
        n0 n02 = o0.a(y0.c());
        DownloadStatusIconManager$onChange$1 downloadStatusIconManager$onChange$1 = new DownloadStatusIconManager$onChange$1(this, downloadTaskStat, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadStatusIconManager$onChange$1, 3, null);
    }

    public final void o(e e9) {
        Intrinsics.h(e9, "listener");
        List list2 = this.b;
        boolean bl = list2.contains(e9);
        if (!bl) {
            list2 = this.b;
            list2.add(e9);
        }
        this.q().E();
    }

    public final void r() {
        n0 n02 = o0.a(y0.c());
        DownloadStatusIconManager$initDownloadUnreadList$1 downloadStatusIconManager$initDownloadUnreadList$1 = new DownloadStatusIconManager$initDownloadUnreadList$1(this, null);
        kotlinx.coroutines.i.d(n02, null, null, downloadStatusIconManager$initDownloadUnreadList$1, 3, null);
    }

    public final void v(e e9) {
        Intrinsics.h(e9, "listener");
        this.b.remove(e9);
    }

    public final void w(boolean bl) {
        com.transsion.baselib.report.launch.b.a.b().putBoolean("k_download_done_status", bl);
        this.g = bl;
    }
}

