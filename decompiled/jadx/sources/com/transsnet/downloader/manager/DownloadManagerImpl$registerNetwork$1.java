package com.transsnet.downloader.manager;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.n;

/* compiled from: source */
public final class DownloadManagerImpl$registerNetwork$1 implements n {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ DownloadManagerImpl f2234a;

    DownloadManagerImpl$registerNetwork$1(DownloadManagerImpl downloadManagerImpl) {
        this.f2234a = downloadManagerImpl;
    }

    private final void a() {
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, this.f2234a.f2210a, "---------Download, Network onConnected", false, 4, (Object) null);
        DownloadBean d11 = this.f2234a.f2229t.d();
        if (d11 != null) {
            DownloadManagerImpl downloadManagerImpl = this.f2234a;
            if (!d11.isRemoved()) {
                String c02 = downloadManagerImpl.f2210a;
                String name = d11.getName();
                int epse = d11.getEpse();
                int status = d11.getStatus();
                a.C0299a.f(aVar, c02, "onConnected, start DownloadingPlay, name = " + name + ",epse = " + epse + ",  cur status = " + status, false, 4, (Object) null);
                downloadManagerImpl.t(d11, true);
            }
        }
        DownloadManagerImpl downloadManagerImpl2 = this.f2234a;
        for (DownloadBean downloadBean : this.f2234a.f2212c) {
            if (downloadBean.getStatus() == 6 || downloadBean.getStatus() == 3 || downloadBean.isDownloading()) {
                a.C0299a aVar2 = a.f27369a;
                String c03 = downloadManagerImpl2.f2210a;
                String name2 = downloadBean.getName();
                int epse2 = downloadBean.getEpse();
                int status2 = downloadBean.getStatus();
                aVar2.c(c03, "onConnected, caches, name = " + name2 + ",epse = " + epse2 + ",  cur status = " + status2, true);
                if (downloadBean.isDownloading()) {
                    downloadBean.setPreDownload(false);
                    downloadBean.setStatus(3);
                }
                downloadManagerImpl2.t(downloadBean, true);
            }
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new DownloadManagerImpl$registerNetwork$1$netConnected$3(this.f2234a, (Continuation<? super DownloadManagerImpl$registerNetwork$1$netConnected$3>) null), 3, (Object) null);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        a();
    }

    public void onDisconnected() {
        a.C0299a.f(a.f27369a, this.f2234a.f2210a, "---------Download, Network onDisconnected, cancel all request---------", false, 4, (Object) null);
        try {
            b.f70696c.a().c().dispatcher().cancelAll();
        } catch (Throwable unused) {
        }
        this.f2234a.f2211b.clear();
        this.f2234a.f2218i.clear();
        this.f2234a.f2217h.clear();
    }

    public void onConnected() {
        a();
    }
}
