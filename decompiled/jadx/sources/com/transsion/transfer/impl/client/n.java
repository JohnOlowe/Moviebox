package com.transsion.transfer.impl.client;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class n {

    /* renamed from: i  reason: collision with root package name */
    public static final a f67847i = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final AsyncHttpClient f67848a;

    /* renamed from: b  reason: collision with root package name */
    private final String f67849b;

    /* renamed from: c  reason: collision with root package name */
    private final String f67850c;

    /* renamed from: d  reason: collision with root package name */
    private final String f67851d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final f f67852e;

    /* renamed from: f  reason: collision with root package name */
    private final List f67853f = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final List f67854g = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public boolean f67855h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public n(AsyncHttpClient asyncHttpClient, String str, String str2, String str3, f fVar) {
        Intrinsics.h(asyncHttpClient, "httpClient");
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(str2, "transferId");
        Intrinsics.h(str3, "urlPath");
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67848a = asyncHttpClient;
        this.f67849b = str;
        this.f67850c = str2;
        this.f67851d = str3;
        this.f67852e = fVar;
    }

    /* access modifiers changed from: private */
    public final void f() {
        Object obj;
        if (this.f67854g.isEmpty() && !this.f67853f.isEmpty()) {
            this.f67854g.add(this.f67853f.remove(0));
        }
        if (!this.f67854g.isEmpty() && !this.f67855h) {
            try {
                Result.Companion companion = Result.Companion;
                g((FileData) this.f67854g.get(0));
                obj = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Result.m0boximpl(obj);
        }
    }

    private final void g(FileData fileData) {
        File tempCoverFile = fileData.getTempCoverFile();
        File coverFile = fileData.getCoverFile();
        if (!StringsKt.W(fileData.getCoverUrl(), "/", false, 2, (Object) null) || coverFile.exists()) {
            this.f67852e.o(fileData.getFileRemotePath());
            this.f67854g.remove(fileData);
            f();
            return;
        }
        this.f67855h = true;
        String coverUrl = fileData.getCoverUrl();
        String absolutePath = tempCoverFile.getAbsolutePath();
        AsyncHttpClient asyncHttpClient = this.f67848a;
        TransferClient.a aVar = TransferClient.f67800t;
        String str = this.f67851d;
        String b11 = jv.a.b(coverUrl);
        asyncHttpClient.t(aVar.c(str + "/client/fetchFile?file=" + b11, this.f67849b, this.f67850c), absolutePath, new b(this, tempCoverFile, coverFile, fileData));
    }

    public final synchronized void e(List list) {
        Intrinsics.h(list, "files");
        this.f67853f.addAll(list);
        f();
    }

    /* compiled from: source */
    public static final class b extends AsyncHttpClient.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f67856a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f67857b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f67858c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ FileData f67859d;

        b(n nVar, File file, File file2, FileData fileData) {
            this.f67856a = nVar;
            this.f67857b = file;
            this.f67858c = file2;
            this.f67859d = fileData;
        }

        public void a(k kVar, long j11, long j12) {
            super.a(kVar, j11, j12);
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, File file) {
            Boolean bool;
            Long l11;
            String str = null;
            if (file != null) {
                bool = Boolean.valueOf(file.exists());
            } else {
                bool = null;
            }
            if (file != null) {
                l11 = Long.valueOf(file.length());
            } else {
                l11 = null;
            }
            if (exc != null) {
                str = exc.getMessage();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onCompleted: exist:");
            sb2.append(bool);
            sb2.append(" , length:");
            sb2.append(l11);
            sb2.append(" , e:");
            sb2.append(str);
            this.f67856a.f67855h = false;
            if (exc == null) {
                this.f67857b.renameTo(this.f67858c);
                this.f67856a.f67852e.o(this.f67859d.getFileRemotePath());
            }
            this.f67856a.f67854g.remove(this.f67859d);
            this.f67856a.f();
        }

        public void b(k kVar) {
        }
    }
}
