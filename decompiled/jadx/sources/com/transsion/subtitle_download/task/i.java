package com.transsion.subtitle_download.task;

import android.app.Application;
import com.alibaba.sdk.android.oss.common.utils.HttpHeaders;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.subtitle_download.utils.b;
import com.transsion.subtitle_download.utils.e;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: source */
public final class i extends b {
    /* access modifiers changed from: private */
    public static final Unit o(SubtitleDownloadTable subtitleDownloadTable, int i11) {
        SubtitleDownloadManager.f2118a.p(i11, subtitleDownloadTable);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit p(SubtitleDownloadTable subtitleDownloadTable, String str, i iVar) {
        subtitleDownloadTable.setPath(str);
        e.f67182a.j(subtitleDownloadTable);
        subtitleDownloadTable.setStatus(5);
        SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        dVar.b(a11).l0().f(subtitleDownloadTable);
        b bVar = b.f67179a;
        String l11 = iVar.l();
        String resourceId = subtitleDownloadTable.getResourceId();
        String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
        bVar.a(l11 + " --> disposeOnResponse() --> 文件保存在 = " + str + " -- resourceId = " + resourceId + " --> getSubtitleInfo = " + subtitleInfo);
        SubtitleDownloadManager.f2118a.n(subtitleDownloadTable);
        return Unit.f74408a;
    }

    private final String q(Response response) {
        String header$default = Response.header$default(response, HttpHeaders.CONTENT_DISPOSITION, (String) null, 2, (Object) null);
        if (header$default != null) {
            Matcher matcher = Pattern.compile("filename=\"?([^\";]*)\"?").matcher(header$default);
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public void i(Response response, SubtitleDownloadTable subtitleDownloadTable) {
        long j11;
        String str;
        String h12;
        Intrinsics.h(response, "response");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        ResponseBody body = response.body();
        if (body != null) {
            j11 = body.contentLength();
        } else {
            j11 = 0;
        }
        long j12 = j11;
        if (response.body() == null) {
            b.f67179a.b(l() + " --> disposeOnResponse() --> null == response.body --> headers = " + response.headers());
        }
        String url = subtitleDownloadTable.getUrl();
        String str2 = null;
        if (!(url == null || (h12 = StringsKt.h1(url, UrlUtils.QUESTION_MARK, (String) null, 2, (Object) null)) == null)) {
            str2 = StringsKt.f1(h12, ".", (String) null, 2, (Object) null);
        }
        String valueOf = String.valueOf(str2);
        String q11 = q(response);
        if (q11 == null) {
            q11 = subtitleDownloadTable.getName() + "." + valueOf;
        }
        if (subtitleDownloadTable.getEp() > 0) {
            str = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName() + "_S" + subtitleDownloadTable.getSe() + "_E" + subtitleDownloadTable.getEp();
        } else {
            str = b.f67152a.c() + File.separatorChar + subtitleDownloadTable.getSubjectFileName();
        }
        e eVar = e.f67182a;
        eVar.a(str);
        String path = eVar.h(str, q11).getPath();
        b.f67179a.a(l() + " --> disposeOnResponse() --> 接口请求成功 开始保存数据到本 --> " + subtitleDownloadTable.getName() + "." + subtitleDownloadTable.getResourceId() + ",文件大小 = " + j12 + " --> destination = " + path);
        Intrinsics.e(path);
        j(response, path, j12, subtitleDownloadTable, new g(subtitleDownloadTable), new h(subtitleDownloadTable, path, this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0063, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        kotlin.io.CloseableKt.a(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0067, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j(okhttp3.Response r1, java.lang.String r2, long r3, com.transsion.subtitle_download.db.SubtitleDownloadTable r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.functions.Function0 r7) {
        /*
            r0 = this;
            java.lang.String r3 = "response"
            kotlin.jvm.internal.Intrinsics.h(r1, r3)
            java.lang.String r3 = "destination"
            kotlin.jvm.internal.Intrinsics.h(r2, r3)
            java.lang.String r3 = "dbBean"
            kotlin.jvm.internal.Intrinsics.h(r5, r3)
            java.lang.String r3 = "progressCallback"
            kotlin.jvm.internal.Intrinsics.h(r6, r3)
            java.lang.String r3 = "completeCallback"
            kotlin.jvm.internal.Intrinsics.h(r7, r3)
            com.transsion.subtitle_download.utils.e r3 = com.transsion.subtitle_download.utils.e.f67182a
            com.transsion.subtitle_download.task.b$a r4 = com.transsion.subtitle_download.task.b.f67152a
            java.lang.String r5 = r4.c()
            r3.a(r5)
            java.lang.String r4 = r4.d()
            r3.a(r4)
            r3 = 0
            okhttp3.ResponseBody r1 = r1.body()     // Catch:{ all -> 0x0068 }
            if (r1 == 0) goto L_0x0068
            java.io.InputStream r1 = r1.byteStream()     // Catch:{ all -> 0x0068 }
            if (r1 == 0) goto L_0x0068
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch:{ all -> 0x005a }
            r4.<init>(r2)     // Catch:{ all -> 0x005a }
            r2 = 8192(0x2000, float:1.148E-41)
            byte[] r2 = new byte[r2]     // Catch:{ all -> 0x004c }
        L_0x0041:
            int r5 = r1.read(r2)     // Catch:{ all -> 0x004c }
            r6 = -1
            if (r5 == r6) goto L_0x004e
            r4.write(r2, r3, r5)     // Catch:{ all -> 0x004c }
            goto L_0x0041
        L_0x004c:
            r2 = move-exception
            goto L_0x005c
        L_0x004e:
            r7.invoke()     // Catch:{ all -> 0x004c }
            r2 = 0
            kotlin.io.CloseableKt.a(r4, r2)     // Catch:{ all -> 0x005a }
            kotlin.io.CloseableKt.a(r1, r2)     // Catch:{ all -> 0x0068 }
            r3 = 1
            goto L_0x0068
        L_0x005a:
            r2 = move-exception
            goto L_0x0062
        L_0x005c:
            throw r2     // Catch:{ all -> 0x005d }
        L_0x005d:
            r5 = move-exception
            kotlin.io.CloseableKt.a(r4, r2)     // Catch:{ all -> 0x005a }
            throw r5     // Catch:{ all -> 0x005a }
        L_0x0062:
            throw r2     // Catch:{ all -> 0x0063 }
        L_0x0063:
            r4 = move-exception
            kotlin.io.CloseableKt.a(r1, r2)     // Catch:{ all -> 0x0068 }
            throw r4     // Catch:{ all -> 0x0068 }
        L_0x0068:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.i.j(okhttp3.Response, java.lang.String, long, com.transsion.subtitle_download.db.SubtitleDownloadTable, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):boolean");
    }
}
