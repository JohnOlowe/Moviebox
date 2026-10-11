package com.transsion.subtitle_download.task;

import android.app.Application;
import android.os.Environment;
import com.blankj.utilcode.util.Utils;
import com.transsion.subtitle_download.SubtitleDownloadManager;
import com.transsion.subtitle_download.db.SubtitleDownloadDatabase;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: source */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f67152a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final String f67153b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final String f67154c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final Lazy f67155d = LazyKt.b(new a());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final OkHttpClient b() {
            return (OkHttpClient) b.f67155d.getValue();
        }

        public final String c() {
            return b.f67153b;
        }

        public final String d() {
            return b.f67154c;
        }

        private a() {
        }
    }

    /* renamed from: com.transsion.subtitle_download.task.b$b  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0759b implements Callback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f67156a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SubtitleDownloadTable f67157b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Function0 f67158c;

        C0759b(b bVar, SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
            this.f67156a = bVar;
            this.f67157b = subtitleDownloadTable;
            this.f67158c = function0;
        }

        public void onFailure(Call call, IOException iOException) {
            Intrinsics.h(call, "call");
            Intrinsics.h(iOException, "e");
            this.f67156a.h(this.f67157b, new RuntimeException(iOException.getMessage()));
            this.f67158c.invoke();
        }

        public void onResponse(Call call, Response response) {
            int code;
            Intrinsics.h(call, "call");
            Intrinsics.h(response, "response");
            if (response.isSuccessful()) {
                this.f67156a.i(response, this.f67157b);
                this.f67158c.invoke();
            } else if (response.code() == 404 || 400 > (code = response.code()) || code >= 600) {
                this.f67156a.h(this.f67157b, new RuntimeException(response.message()));
                this.f67158c.invoke();
            } else {
                this.f67156a.g(response, this.f67157b, this.f67158c);
            }
        }
    }

    static {
        String str;
        String str2 = null;
        File externalFilesDir = Utils.a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            str = externalFilesDir.getAbsolutePath();
        } else {
            str = null;
        }
        char c11 = File.separatorChar;
        f67153b = str + c11 + "subtitle";
        File externalFilesDir2 = Utils.a().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir2 != null) {
            str2 = externalFilesDir2.getAbsolutePath();
        }
        f67154c = str2 + c11 + "subtitle_zip";
    }

    /* access modifiers changed from: private */
    public static final OkHttpClient f() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builder.connectTimeout(30, timeUnit).writeTimeout(30, timeUnit).readTimeout(30, timeUnit).cache((Cache) null).build();
    }

    /* access modifiers changed from: private */
    public final void g(Response response, SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        h(subtitleDownloadTable, new RuntimeException(response.message()));
        function0.invoke();
    }

    public final void h(SubtitleDownloadTable subtitleDownloadTable, Exception exc) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Intrinsics.h(exc, "e");
        subtitleDownloadTable.setFailCount(subtitleDownloadTable.getFailCount() + 1);
        com.transsion.subtitle_download.utils.b bVar = com.transsion.subtitle_download.utils.b.f67179a;
        String l11 = l();
        String message = exc.getMessage();
        String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
        int failCount = subtitleDownloadTable.getFailCount();
        bVar.b(l11 + " --> disposeOnFailure() --> e = " + message + " -- getSubtitleInfo = " + subtitleInfo + " --> dbBean.failCount = " + failCount);
        subtitleDownloadTable.setStatus(6);
        if (subtitleDownloadTable.getType() == 2 || subtitleDownloadTable.getType() == 4 || subtitleDownloadTable.getType() == 5 || subtitleDownloadTable.getFailCount() > 5) {
            String l12 = l();
            String subtitleInfo2 = subtitleDownloadTable.getSubtitleInfo();
            int failCount2 = subtitleDownloadTable.getFailCount();
            bVar.b(l12 + " --> disposeOnFailure() --> delete(dbBean) --> 如果是搜索字幕，下载失败就从数据库移除 --> getSubtitleInfo = " + subtitleInfo2 + " --> failCount = " + failCount2);
            SubtitleDownloadDatabase.d dVar = SubtitleDownloadDatabase.f67139p;
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            dVar.b(a11).l0().g(subtitleDownloadTable);
        } else {
            SubtitleDownloadDatabase.d dVar2 = SubtitleDownloadDatabase.f67139p;
            Application a12 = Utils.a();
            Intrinsics.g(a12, "getApp(...)");
            dVar2.b(a12).l0().f(subtitleDownloadTable);
        }
        SubtitleDownloadManager.f2118a.o(exc, subtitleDownloadTable);
    }

    public abstract void i(Response response, SubtitleDownloadTable subtitleDownloadTable);

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00b3, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        kotlin.io.CloseableKt.a(r9, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b7, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean j(okhttp3.Response r9, java.lang.String r10, long r11, com.transsion.subtitle_download.db.SubtitleDownloadTable r13, kotlin.jvm.functions.Function1 r14, kotlin.jvm.functions.Function0 r15) {
        /*
            r8 = this;
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            java.lang.String r0 = "destination"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            java.lang.String r0 = "dbBean"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            java.lang.String r0 = "progressCallback"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            java.lang.String r0 = "completeCallback"
            kotlin.jvm.internal.Intrinsics.h(r15, r0)
            r0 = 0
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            r1 = 0
            if (r0 > 0) goto L_0x0047
            boolean r0 = r13.isOpenSbNewApi()
            if (r0 != 0) goto L_0x0047
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r10 = r8.l()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r10)
            java.lang.String r10 = " --> disposeOutputStream --> length <= 0 --> length = "
            r14.append(r10)
            r14.append(r11)
            java.lang.String r10 = r14.toString()
            r9.<init>(r10)
            r8.h(r13, r9)
            return r1
        L_0x0047:
            com.transsion.subtitle_download.utils.e r0 = com.transsion.subtitle_download.utils.e.f67182a
            java.lang.String r2 = f67153b
            r0.a(r2)
            java.lang.String r2 = f67154c
            r0.a(r2)
            okhttp3.ResponseBody r9 = r9.body()     // Catch:{ Exception -> 0x005f }
            r0 = 0
            if (r9 == 0) goto L_0x0061
            java.io.InputStream r9 = r9.byteStream()     // Catch:{ Exception -> 0x005f }
            goto L_0x0062
        L_0x005f:
            r9 = move-exception
            goto L_0x00b8
        L_0x0061:
            r9 = r0
        L_0x0062:
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch:{ all -> 0x00aa }
            r2.<init>(r10)     // Catch:{ all -> 0x00aa }
            r10 = 102400(0x19000, float:1.43493E-40)
            byte[] r10 = new byte[r10]     // Catch:{ all -> 0x0080 }
            r3 = 2
            r13.setStatus(r3)     // Catch:{ all -> 0x0080 }
            r3 = r1
            r4 = r3
        L_0x0072:
            r5 = 1
            if (r9 == 0) goto L_0x007e
            int r3 = r9.read(r10)     // Catch:{ all -> 0x0080 }
            r6 = -1
            if (r3 != r6) goto L_0x007e
            r6 = r5
            goto L_0x0082
        L_0x007e:
            r6 = r1
            goto L_0x0082
        L_0x0080:
            r10 = move-exception
            goto L_0x00ac
        L_0x0082:
            if (r6 != 0) goto L_0x00a0
            r2.write(r10, r1, r3)     // Catch:{ all -> 0x0080 }
            int r4 = r4 + r3
            float r5 = (float) r4     // Catch:{ all -> 0x0080 }
            r6 = 1065353216(0x3f800000, float:1.0)
            float r5 = r5 * r6
            float r6 = (float) r11     // Catch:{ all -> 0x0080 }
            float r5 = r5 / r6
            r6 = 100
            float r7 = (float) r6     // Catch:{ all -> 0x0080 }
            float r5 = r5 * r7
            int r5 = (int) r5     // Catch:{ all -> 0x0080 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0080 }
            r14.invoke(r7)     // Catch:{ all -> 0x0080 }
            if (r5 < r6) goto L_0x0072
            r15.invoke()     // Catch:{ all -> 0x0080 }
            goto L_0x0072
        L_0x00a0:
            kotlin.Unit r10 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0080 }
            kotlin.io.CloseableKt.a(r2, r0)     // Catch:{ all -> 0x00aa }
            kotlin.io.CloseableKt.a(r9, r0)     // Catch:{ Exception -> 0x005f }
            r1 = r5
            goto L_0x00dc
        L_0x00aa:
            r10 = move-exception
            goto L_0x00b2
        L_0x00ac:
            throw r10     // Catch:{ all -> 0x00ad }
        L_0x00ad:
            r11 = move-exception
            kotlin.io.CloseableKt.a(r2, r10)     // Catch:{ all -> 0x00aa }
            throw r11     // Catch:{ all -> 0x00aa }
        L_0x00b2:
            throw r10     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            r11 = move-exception
            kotlin.io.CloseableKt.a(r9, r10)     // Catch:{ Exception -> 0x005f }
            throw r11     // Catch:{ Exception -> 0x005f }
        L_0x00b8:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException
            java.lang.String r11 = r8.l()
            java.lang.String r9 = r9.getMessage()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r11)
            java.lang.String r11 = " --> disposeOutputStream --> 字幕下载出问题了,e = "
            r12.append(r11)
            r12.append(r9)
            java.lang.String r9 = r12.toString()
            r10.<init>(r9)
            r8.h(r13, r10)
        L_0x00dc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.task.b.j(okhttp3.Response, java.lang.String, long, com.transsion.subtitle_download.db.SubtitleDownloadTable, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):boolean");
    }

    public final void k(SubtitleDownloadTable subtitleDownloadTable, Function0 function0) {
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        Intrinsics.h(function0, "callback");
        com.transsion.subtitle_download.utils.b bVar = com.transsion.subtitle_download.utils.b.f67179a;
        String l11 = l();
        String subtitleInfo = subtitleDownloadTable.getSubtitleInfo();
        bVar.a(l11 + " --> download() --> 字幕下载 --> 开始执行下载任务了 --> getSubtitleInfo = " + subtitleInfo);
        String url = subtitleDownloadTable.getUrl();
        bVar.a("开始执行下载任务了 --> url = " + url);
        Request.Builder builder = new Request.Builder();
        String url2 = subtitleDownloadTable.getUrl();
        if (url2 == null) {
            url2 = "";
        }
        f67152a.b().newCall(builder.url(url2).build()).enqueue(new C0759b(this, subtitleDownloadTable, function0));
    }

    public final String l() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}
