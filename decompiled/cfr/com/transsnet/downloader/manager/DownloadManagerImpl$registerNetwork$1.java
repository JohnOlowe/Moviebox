/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import android.net.Network;
import android.net.NetworkCapabilities;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.b$a;
import com.transsnet.downloader.manager.DownloadManagerImpl;
import com.transsnet.downloader.manager.DownloadManagerImpl$registerNetwork$1$netConnected$3;
import com.transsnet.downloader.proxy.b;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;
import nh.n;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;

public final class DownloadManagerImpl$registerNetwork$1
implements n {
    final /* synthetic */ DownloadManagerImpl a;

    DownloadManagerImpl$registerNetwork$1(DownloadManagerImpl downloadManagerImpl) {
        this.a = downloadManagerImpl;
    }

    private final void a() {
        Object object;
        int n8;
        Object object2 = lg.a.a;
        Object object3 = DownloadManagerImpl.c0(this.a);
        int n9 = 4;
        int n10 = 0;
        Object object4 = "---------Download, Network onConnected";
        int n11 = 0;
        a$a a$a = null;
        Object object5 = object2;
        a$a.f((a$a)object2, (String)object3, (String)object4, false, n9, null);
        object5 = DownloadManagerImpl.Z(this.a);
        DownloadBean downloadBean = ((b)object5).d();
        String string2 = ",  cur status = ";
        String string3 = ",epse = ";
        boolean bl = true;
        if (downloadBean != null) {
            DownloadManagerImpl downloadManagerImpl = this.a;
            boolean bl2 = downloadBean.isRemoved();
            if (!bl2) {
                object3 = DownloadManagerImpl.c0(downloadManagerImpl);
                object5 = downloadBean.getName();
                n8 = downloadBean.getEpse();
                n11 = downloadBean.getStatus();
                object = new StringBuilder();
                ((StringBuilder)object).append("onConnected, start DownloadingPlay, name = ");
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append(string3);
                ((StringBuilder)object).append(n8);
                ((StringBuilder)object).append(string2);
                ((StringBuilder)object).append(n11);
                object4 = ((StringBuilder)object).toString();
                n9 = 4;
                n10 = 0;
                n11 = 0;
                a$a = null;
                object5 = object2;
                a$a.f((a$a)object2, (String)object3, (String)object4, false, n9, null);
                downloadManagerImpl.t(downloadBean, bl);
            }
        }
        object5 = DownloadManagerImpl.W(this.a);
        object3 = this.a;
        object5 = object5.iterator();
        while ((n8 = object5.hasNext()) != 0) {
            object4 = (DownloadBean)object5.next();
            n11 = ((DownloadBean)object4).getStatus();
            n9 = 6;
            n10 = 3;
            if (n11 != n9 && (n11 = ((DownloadBean)object4).getStatus()) != n10 && (n11 = (int)(((DownloadBean)object4).isDownloading() ? 1 : 0)) == 0) continue;
            a$a = lg.a.a;
            object = DownloadManagerImpl.c0((DownloadManagerImpl)object3);
            object2 = ((DownloadBean)object4).getName();
            int n12 = ((DownloadBean)object4).getEpse();
            int n13 = ((DownloadBean)object4).getStatus();
            StringBuilder stringBuilder = new StringBuilder();
            String string4 = "onConnected, caches, name = ";
            stringBuilder.append(string4);
            stringBuilder.append((String)object2);
            stringBuilder.append(string3);
            stringBuilder.append(n12);
            stringBuilder.append(string2);
            stringBuilder.append(n13);
            object2 = stringBuilder.toString();
            a$a.c((String)object, (String)object2, bl);
            n11 = ((DownloadBean)object4).isDownloading() ? 1 : 0;
            if (n11 != 0) {
                n11 = 0;
                a$a = null;
                ((DownloadBean)object4).setPreDownload(false);
                ((DownloadBean)object4).setStatus(n10);
            }
            ((DownloadManagerImpl)object3).t((DownloadBean)object4, bl);
        }
        object3 = o0.a(y0.b());
        object5 = this.a;
        object = new DownloadManagerImpl$registerNetwork$1$netConnected$3((DownloadManagerImpl)object5, null);
        i.d((n0)object3, null, null, (Function2)object, 3, null);
    }

    public void onConnected() {
        this.a();
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        this.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onDisconnected() {
        Object object = lg.a.a;
        String string2 = DownloadManagerImpl.c0(this.a);
        int n8 = 4;
        String string3 = "---------Download, Network onDisconnected, cancel all request---------";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        try {
            object = com.transsnet.downloader.core.b.c;
            object = ((b$a)object).a();
            object = ((com.transsnet.downloader.core.b)object).c();
            object = ((OkHttpClient)object).dispatcher();
            ((Dispatcher)object).cancelAll();
        }
        catch (Throwable throwable) {}
        DownloadManagerImpl.S(this.a).clear();
        DownloadManagerImpl.Y(this.a).clear();
        DownloadManagerImpl.T(this.a).clear();
    }
}

