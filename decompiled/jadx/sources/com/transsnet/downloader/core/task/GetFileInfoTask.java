package com.transsnet.downloader.core.task;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.blankj.utilcode.util.c0;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadException;
import com.transsnet.downloader.core.c;
import com.transsnet.downloader.exception.DownloadPauseException;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.proxy.b;
import java.io.File;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/transsnet/downloader/core/task/GetFileInfoTask;", "Ljava/lang/Runnable;", "Lcom/transsnet/downloader/core/c;", "downloadResponse", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadInfo", "Lcom/transsnet/downloader/proxy/b;", "proxyHelper", "Lcom/transsnet/downloader/core/task/GetFileInfoTask$a;", "onGetFileInfoListener", "<init>", "(Lcom/transsnet/downloader/core/c;Lcom/transsion/baselib/db/download/DownloadBean;Lcom/transsnet/downloader/proxy/b;Lcom/transsnet/downloader/core/task/GetFileInfoTask$a;)V", "", "executeConnection", "()V", "Ljava/net/HttpURLConnection;", "httpConnection", "", "isAcceptRanges", "parseHttpResponse", "(Ljava/net/HttpURLConnection;Z)V", "checkIfPause", "run", "Lcom/transsnet/downloader/proxy/b;", "Lcom/transsnet/downloader/core/c;", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lcom/transsnet/downloader/core/task/GetFileInfoTask$a;", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class GetFileInfoTask implements Runnable {
    private final DownloadBean downloadInfo;
    private final c downloadResponse;
    private final a onGetFileInfoListener;
    private final b proxyHelper;

    /* compiled from: source */
    public interface a {
    }

    public GetFileInfoTask(c cVar, DownloadBean downloadBean, b bVar, a aVar) {
        Intrinsics.h(cVar, "downloadResponse");
        Intrinsics.h(downloadBean, "downloadInfo");
        Intrinsics.h(bVar, "proxyHelper");
        Intrinsics.h(aVar, "onGetFileInfoListener");
        this.proxyHelper = bVar;
        this.downloadResponse = cVar;
        this.downloadInfo = downloadBean;
    }

    private final void checkIfPause() {
        if (this.downloadInfo.isPause()) {
            throw new DownloadPauseException(7);
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x00a8 */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a2 A[Catch:{ all -> 0x004d }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00d7 A[Catch:{ all -> 0x004d }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00e5 A[Catch:{ all -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:33:0x009a=Splitter:B:33:0x009a, B:43:0x00cf=Splitter:B:43:0x00cf} */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:39:0x00a8=Splitter:B:39:0x00a8, B:49:0x00dd=Splitter:B:49:0x00dd} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void executeConnection() throws com.transsion.baselib.db.download.DownloadException {
        /*
            r9 = this;
            r0 = 4
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            com.transsion.baselib.db.download.DownloadBean r3 = r9.downloadInfo     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.lang.String r3 = r3.getUrl()     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            r2.<init>(r3)     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.net.URLConnection r2 = r2.openConnection()     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.lang.Object r2 = com.google.firebase.perf.network.FirebasePerfUrlConnection.instrument(r2)     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.net.URLConnection r2 = (java.net.URLConnection) r2     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.lang.String r3 = "null cannot be cast to non-null type java.net.HttpURLConnection"
            kotlin.jvm.internal.Intrinsics.f(r2, r3)     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ MalformedURLException -> 0x0098, ProtocolException -> 0x0093, DownloadPauseException -> 0x00a8, Exception -> 0x008e }
            r1 = 60000(0xea60, float:8.4078E-41)
            r2.setConnectTimeout(r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            r2.setReadTimeout(r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r1 = "GET"
            r2.setRequestMethod(r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r1 = "Range"
            java.lang.String r3 = "bytes=0-"
            r2.setRequestProperty(r1, r3)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            int r1 = r2.getResponseCode()     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            com.transsnet.downloader.proxy.b r3 = r9.proxyHelper     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r4 = r2.getContentType()     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r5 = "getContentType(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            com.transsion.baselib.db.download.DownloadBean r5 = r9.downloadInfo     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r5 = r5.getResourceId()     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            if (r5 != 0) goto L_0x005c
            java.lang.String r5 = ""
            goto L_0x005c
        L_0x004d:
            r0 = move-exception
            r1 = r2
            goto L_0x00ec
        L_0x0051:
            r1 = move-exception
            goto L_0x009a
        L_0x0053:
            r1 = r2
            goto L_0x00a8
        L_0x0055:
            r1 = move-exception
            goto L_0x00cf
        L_0x0058:
            r0 = move-exception
            r1 = r2
            goto L_0x00dd
        L_0x005c:
            r3.j(r4, r5)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            r3 = 200(0xc8, float:2.8E-43)
            if (r1 == r3) goto L_0x0084
            r3 = 206(0xce, float:2.89E-43)
            if (r1 != r3) goto L_0x006c
            r1 = 1
            r9.parseHttpResponse(r2, r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            goto L_0x0088
        L_0x006c:
            com.transsion.baselib.db.download.DownloadException r3 = new com.transsion.baselib.db.download.DownloadException     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            r4.<init>()     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r5 = "error response code:"
            r4.append(r5)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            r4.append(r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            java.lang.String r1 = r4.toString()     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            r4 = 3
            r3.<init>((int) r4, (java.lang.String) r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
            throw r3     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
        L_0x0084:
            r1 = 0
            r9.parseHttpResponse(r2, r1)     // Catch:{ MalformedURLException -> 0x0058, ProtocolException -> 0x0055, DownloadPauseException -> 0x0053, Exception -> 0x0051 }
        L_0x0088:
            r2.disconnect()
            goto L_0x00ce
        L_0x008c:
            r0 = move-exception
            goto L_0x00ec
        L_0x008e:
            r2 = move-exception
            r8 = r2
            r2 = r1
            r1 = r8
            goto L_0x009a
        L_0x0093:
            r2 = move-exception
            r8 = r2
            r2 = r1
            r1 = r8
            goto L_0x00cf
        L_0x0098:
            r0 = move-exception
            goto L_0x00dd
        L_0x009a:
            com.transsion.baselib.db.download.DownloadException r3 = new com.transsion.baselib.db.download.DownloadException     // Catch:{ all -> 0x004d }
            java.lang.String r4 = r1.getMessage()     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x00a4
            java.lang.String r4 = "header error"
        L_0x00a4:
            r3.<init>(r0, r4, r1)     // Catch:{ all -> 0x004d }
            throw r3     // Catch:{ all -> 0x004d }
        L_0x00a8:
            lg.a$a r2 = lg.a.f27369a     // Catch:{ all -> 0x008c }
            java.lang.String r3 = "download"
            com.transsion.baselib.db.download.DownloadBean r0 = r9.downloadInfo     // Catch:{ all -> 0x008c }
            java.lang.String r0 = r0.getUrl()     // Catch:{ all -> 0x008c }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x008c }
            r4.<init>()     // Catch:{ all -> 0x008c }
            java.lang.String r5 = "file downloadPauseException downloadInfo: "
            r4.append(r5)     // Catch:{ all -> 0x008c }
            r4.append(r0)     // Catch:{ all -> 0x008c }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x008c }
            r6 = 4
            r7 = 0
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x008c }
            if (r1 == 0) goto L_0x00ce
            r1.disconnect()
        L_0x00ce:
            return
        L_0x00cf:
            com.transsion.baselib.db.download.DownloadException r3 = new com.transsion.baselib.db.download.DownloadException     // Catch:{ all -> 0x004d }
            java.lang.String r4 = r1.getMessage()     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x00d9
            java.lang.String r4 = "Protocol error"
        L_0x00d9:
            r3.<init>(r0, r4, r1)     // Catch:{ all -> 0x004d }
            throw r3     // Catch:{ all -> 0x004d }
        L_0x00dd:
            com.transsion.baselib.db.download.DownloadException r2 = new com.transsion.baselib.db.download.DownloadException     // Catch:{ all -> 0x008c }
            java.lang.String r3 = r0.getMessage()     // Catch:{ all -> 0x008c }
            if (r3 != 0) goto L_0x00e7
            java.lang.String r3 = "Bad url."
        L_0x00e7:
            r4 = 2
            r2.<init>(r4, r3, r0)     // Catch:{ all -> 0x008c }
            throw r2     // Catch:{ all -> 0x008c }
        L_0x00ec:
            if (r1 == 0) goto L_0x00f1
            r1.disconnect()
        L_0x00f1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.core.task.GetFileInfoTask.executeConnection():void");
    }

    private final void parseHttpResponse(HttpURLConnection httpURLConnection, boolean z10) throws DownloadException {
        String str;
        Long l11;
        String str2;
        List list;
        if (httpURLConnection == null || (str = httpURLConnection.getHeaderField(HttpHeaders.CONTENT_LENGTH)) == null) {
            str = "0";
        }
        if (!TextUtils.isEmpty(str) && !Intrinsics.c(str, "0") && !Intrinsics.c(str, TmcConstants.COLD_OPEN_TYPE)) {
            l11 = Long.valueOf(Long.parseLong(str));
        } else if (httpURLConnection != null) {
            l11 = Long.valueOf((long) httpURLConnection.getContentLength());
        } else {
            l11 = null;
        }
        if (TextUtils.isEmpty(this.downloadInfo.getName())) {
            this.downloadInfo.setName(c0.h(System.currentTimeMillis()) + "-" + new Random().nextInt(100));
        }
        if (httpURLConnection != null) {
            str2 = httpURLConnection.getHeaderField(HttpHeaders.CONTENT_DISPOSITION);
        } else {
            str2 = null;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "download", "file contentDis  " + str2, false, 4, (Object) null);
        if (str2 != null) {
            list = StringsKt.S0(str2, new String[]{"filename="}, false, 0, 6, (Object) null);
        } else {
            list = null;
        }
        if (list == null || !(!list.isEmpty()) || list.size() <= 1) {
            this.downloadInfo.setPath(DownloadEsHelper.f2194m.a().h().getAbsolutePath() + File.separatorChar + Uri.decode(this.downloadInfo.getName()).hashCode());
        } else {
            String replace = new Regex("[\\\\/:*?\"<>|]").replace((CharSequence) Uri.decode((String) list.get(1)).toString(), "");
            this.downloadInfo.setPath(DownloadEsHelper.f2194m.a().h().getAbsolutePath() + File.separatorChar + replace);
        }
        a.C0299a.f(aVar, "download", "filename  " + this.downloadInfo.getPath(), false, 4, (Object) null);
        if (l11 == null || l11.longValue() <= 0) {
            throw new DownloadException(6, "content-length <= 0");
        }
        checkIfPause();
        throw null;
    }

    public void run() {
        try {
            executeConnection();
        } catch (DownloadException e11) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.j("GetFileInfoTask --> run() --> executeConnection() --> e = " + e11, true);
            this.downloadResponse.b(this.downloadInfo, e11);
        } catch (Exception e12) {
            a.C0299a aVar2 = lg.a.f27369a;
            aVar2.j("GetFileInfoTask --> run() --> executeConnection() --> e = " + e12, true);
            this.downloadResponse.b(this.downloadInfo, new DownloadException(9, (Throwable) e12));
        }
    }
}
