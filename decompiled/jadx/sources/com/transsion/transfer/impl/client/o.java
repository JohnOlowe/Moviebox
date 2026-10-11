package com.transsion.transfer.impl.client;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.AsyncHttpClient;
import com.transsion.transfer.androidasync.http.h;
import com.transsion.transfer.androidasync.http.k;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.entity.FileData;
import com.transsion.transfer.impl.f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class o {

    /* renamed from: r  reason: collision with root package name */
    public static final a f67860r = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final AsyncHttpClient f67861a;

    /* renamed from: b  reason: collision with root package name */
    private final String f67862b;

    /* renamed from: c  reason: collision with root package name */
    private final String f67863c;

    /* renamed from: d  reason: collision with root package name */
    private final String f67864d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final f f67865e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final Function2 f67866f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f67867g;

    /* renamed from: h  reason: collision with root package name */
    private com.transsion.transfer.androidasync.future.f f67868h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public long f67869i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final List f67870j = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final List f67871k = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final List f67872l = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final List f67873m = new ArrayList();
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final Map f67874n = new LinkedHashMap();
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f67875o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public Long f67876p = 0L;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final c f67877q = new c(this);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends AsyncHttpClient.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f67878a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FileData f67879b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ long f67880c;

        b(o oVar, FileData fileData, long j11) {
            this.f67878a = oVar;
            this.f67879b = fileData;
            this.f67880c = j11;
        }

        public void a(k kVar, long j11, long j12) {
            if (this.f67878a.f67867g && kVar != null) {
                kVar.close();
            }
            super.a(kVar, j11, j12);
            if (System.currentTimeMillis() - this.f67878a.f67869i >= 2000) {
                this.f67878a.f67869i = System.currentTimeMillis();
                f g11 = this.f67878a.f67865e;
                String fileRemotePath = this.f67879b.getFileRemotePath();
                long j13 = this.f67880c;
                g11.B(fileRemotePath, j11 + j13, j12 + j13);
            }
        }

        public void b(k kVar) {
            this.f67878a.f67865e.I(this.f67879b.getFileRemotePath(), TaskState.TRANSFERRING, this.f67880c, this.f67879b.getFileSize(), 0, (String) null);
        }

        /* renamed from: d */
        public void c(Exception exc, k kVar, File file) {
            Integer num;
            this.f67878a.f67875o = false;
            if (kVar != null) {
                num = Integer.valueOf(kVar.b());
            } else {
                num = null;
            }
            this.f67878a.f67877q.a(this.f67879b, num, exc);
        }
    }

    /* compiled from: source */
    public static final class c implements Function3 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f67881a;

        c(o oVar) {
            this.f67881a = oVar;
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v47, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v13, resolved type: com.transsion.transfer.impl.entity.FileData} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v12, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(com.transsion.transfer.impl.entity.FileData r21, java.lang.Integer r22, java.lang.Exception r23) {
            /*
                r20 = this;
                r0 = r20
                r1 = r22
                java.lang.String r2 = "data"
                r3 = r21
                kotlin.jvm.internal.Intrinsics.h(r3, r2)
                long r4 = java.lang.System.currentTimeMillis()
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.lang.Long r2 = r2.f67876p
                r6 = 0
                if (r2 == 0) goto L_0x001e
                long r8 = r2.longValue()
                goto L_0x001f
            L_0x001e:
                r8 = r6
            L_0x001f:
                long r17 = r4 - r8
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                r4 = 0
                r2.f67876p = r4
                if (r23 != 0) goto L_0x017c
                kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
                r5 = 200(0xc8, float:2.8E-43)
                r8 = 299(0x12b, float:4.19E-43)
                r2.<init>(r5, r8)
                if (r1 == 0) goto L_0x017c
                int r5 = r22.intValue()
                boolean r2 = r2.o(r5)
                if (r2 == 0) goto L_0x017c
                com.transsion.transfer.impl.client.o r1 = r0.f67881a
                java.util.List r1 = r1.f67871k
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
            L_0x004a:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L_0x0066
                java.lang.Object r2 = r1.next()
                r5 = r2
                com.transsion.transfer.impl.entity.FileData r5 = (com.transsion.transfer.impl.entity.FileData) r5
                java.lang.String r5 = r5.getFileRemotePath()
                java.lang.String r8 = r21.getFileRemotePath()
                boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r8)
                if (r5 == 0) goto L_0x004a
                r4 = r2
            L_0x0066:
                com.transsion.transfer.impl.entity.FileData r4 = (com.transsion.transfer.impl.entity.FileData) r4
                if (r4 == 0) goto L_0x0225
                java.io.File r1 = r4.getFinalFile()
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.List r2 = r2.f67871k
                r2.remove(r4)
                boolean r2 = r4.verifyFile()
                if (r2 == 0) goto L_0x0104
                jv.e r2 = new jv.e
                r2.<init>(r4)
                com.transsnet.flow.event.AppScopeVMlProvider r3 = com.transsnet.flow.event.AppScopeVMlProvider.INSTANCE
                java.lang.Class<com.transsnet.flow.event.FlowEventBus> r5 = com.transsnet.flow.event.FlowEventBus.class
                androidx.lifecycle.t0 r3 = r3.getApplicationScopeViewModel(r5)
                com.transsnet.flow.event.FlowEventBus r3 = (com.transsnet.flow.event.FlowEventBus) r3
                java.lang.Class<jv.e> r5 = jv.e.class
                java.lang.String r5 = r5.getName()
                java.lang.String r8 = "getName(...)"
                kotlin.jvm.internal.Intrinsics.g(r5, r8)
                r3.postEvent(r5, r2, r6)
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.List r2 = r2.f67873m
                r2.add(r4)
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                com.transsion.transfer.impl.f r10 = r2.f67865e
                java.lang.String r11 = r4.getFileRemotePath()
                com.transsion.transfer.impl.TaskState r12 = com.transsion.transfer.impl.TaskState.FINISH
                long r13 = r1.length()
                long r15 = r4.getFileSize()
                r19 = 0
                r10.I(r11, r12, r13, r15, r17, r19)
                com.transsion.transfer.impl.client.o r1 = r0.f67881a
                kotlin.jvm.functions.Function2 r1 = r1.f67866f
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.List r2 = r2.f67873m
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r3 = new java.util.ArrayList
                r4 = 10
                int r4 = kotlin.collections.CollectionsKt.v(r2, r4)
                r3.<init>(r4)
                java.util.Iterator r2 = r2.iterator()
            L_0x00d9:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L_0x00ed
                java.lang.Object r4 = r2.next()
                com.transsion.transfer.impl.entity.FileData r4 = (com.transsion.transfer.impl.entity.FileData) r4
                java.lang.String r4 = r4.getFileRemotePath()
                r3.add(r4)
                goto L_0x00d9
            L_0x00ed:
                java.util.List r2 = kotlin.collections.CollectionsKt.U0(r3)
                com.transsion.transfer.impl.client.o r3 = r0.f67881a
                java.util.List r3 = r3.f67870j
                boolean r3 = r3.isEmpty()
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                r1.invoke(r2, r3)
                goto L_0x0225
            L_0x0104:
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.Map r2 = r2.f67874n
                java.lang.String r3 = r4.getFileRemotePath()
                java.lang.Object r2 = r2.get(r3)
                java.lang.Integer r2 = (java.lang.Integer) r2
                if (r2 == 0) goto L_0x011b
                int r2 = r2.intValue()
                goto L_0x011c
            L_0x011b:
                r2 = 0
            L_0x011c:
                r3 = 1
                if (r2 <= r3) goto L_0x015f
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                com.transsion.transfer.impl.f r10 = r2.f67865e
                java.lang.String r11 = r4.getFileRemotePath()
                com.transsion.transfer.impl.TaskState r12 = com.transsion.transfer.impl.TaskState.ERROR
                long r13 = r4.getDownloadedSize()
                long r15 = r4.getFileSize()
                java.lang.String r19 = "verify file failed"
                r10.I(r11, r12, r13, r15, r17, r19)
                long r2 = r4.getFileSize()
                long r5 = r1.length()
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r7 = "invoke: verify file fail，fileSize:"
                r1.append(r7)
                r1.append(r2)
                java.lang.String r2 = ", saveFile.size:"
                r1.append(r2)
                r1.append(r5)
                java.lang.String r2 = ", and delete cache file ,and retry"
                r1.append(r2)
                r4.clearFile()
                goto L_0x0225
            L_0x015f:
                com.transsion.transfer.impl.client.o r1 = r0.f67881a
                java.util.Map r1 = r1.f67874n
                java.lang.String r5 = r4.getFileRemotePath()
                int r2 = r2 + r3
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.put(r5, r2)
                com.transsion.transfer.impl.client.o r1 = r0.f67881a
                java.util.List r1 = r1.f67871k
                r1.add(r4)
                goto L_0x0225
            L_0x017c:
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.List r2 = r2.f67871k
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.Iterator r2 = r2.iterator()
            L_0x0188:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L_0x01a4
                java.lang.Object r5 = r2.next()
                r6 = r5
                com.transsion.transfer.impl.entity.FileData r6 = (com.transsion.transfer.impl.entity.FileData) r6
                java.lang.String r6 = r6.getFileRemotePath()
                java.lang.String r7 = r21.getFileRemotePath()
                boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
                if (r6 == 0) goto L_0x0188
                goto L_0x01a5
            L_0x01a4:
                r5 = r4
            L_0x01a5:
                com.transsion.transfer.impl.entity.FileData r5 = (com.transsion.transfer.impl.entity.FileData) r5
                if (r5 == 0) goto L_0x0208
                com.transsion.transfer.impl.client.o r2 = r0.f67881a
                java.util.List r3 = r2.f67871k
                r3.remove(r5)
                java.util.List r3 = r2.f67872l
                r3.add(r5)
                com.transsion.transfer.impl.f r10 = r2.f67865e
                java.lang.String r11 = r5.getFileRemotePath()
                if (r1 != 0) goto L_0x01c4
                goto L_0x01d0
            L_0x01c4:
                int r2 = r22.intValue()
                r3 = 404(0x194, float:5.66E-43)
                if (r2 != r3) goto L_0x01d0
                com.transsion.transfer.impl.TaskState r2 = com.transsion.transfer.impl.TaskState.NO_FILE
            L_0x01ce:
                r12 = r2
                goto L_0x01d3
            L_0x01d0:
                com.transsion.transfer.impl.TaskState r2 = com.transsion.transfer.impl.TaskState.ERROR
                goto L_0x01ce
            L_0x01d3:
                java.io.File r2 = new java.io.File
                java.lang.String r3 = r5.getFileReceiveCachePath()
                r2.<init>(r3)
                long r13 = r2.length()
                long r15 = r5.getFileSize()
                if (r23 == 0) goto L_0x01eb
                java.lang.String r2 = r23.getMessage()
                goto L_0x01ec
            L_0x01eb:
                r2 = r4
            L_0x01ec:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                java.lang.String r5 = "errorCode:"
                r3.append(r5)
                r3.append(r1)
                java.lang.String r1 = ", errorMsg:"
                r3.append(r1)
                r3.append(r2)
                java.lang.String r19 = r3.toString()
                r10.I(r11, r12, r13, r15, r17, r19)
            L_0x0208:
                if (r23 == 0) goto L_0x020d
                r23.printStackTrace()
            L_0x020d:
                if (r23 == 0) goto L_0x0213
                java.lang.String r4 = r23.getMessage()
            L_0x0213:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "invoke: send file error:"
                r1.append(r2)
                r1.append(r4)
                java.lang.String r2 = ", skip it and send next"
                r1.append(r2)
            L_0x0225:
                com.transsion.transfer.impl.client.o r1 = r0.f67881a
                r1.r()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.client.o.c.a(com.transsion.transfer.impl.entity.FileData, java.lang.Integer, java.lang.Exception):void");
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((FileData) obj, (Integer) obj2, (Exception) obj3);
            return Unit.f74408a;
        }
    }

    public o(AsyncHttpClient asyncHttpClient, String str, String str2, String str3, f fVar, Function2 function2) {
        Intrinsics.h(asyncHttpClient, "httpClient");
        Intrinsics.h(str, "clientIp");
        Intrinsics.h(str2, "transferId");
        Intrinsics.h(str3, "urlPath");
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.h(function2, "completeListener");
        this.f67861a = asyncHttpClient;
        this.f67862b = str;
        this.f67863c = str2;
        this.f67864d = str3;
        this.f67865e = fVar;
        this.f67866f = function2;
    }

    /* access modifiers changed from: private */
    public final void r() {
        if (!this.f67867g) {
            if (this.f67871k.isEmpty() && !this.f67870j.isEmpty()) {
                this.f67871k.add(this.f67870j.remove(0));
            }
            if (!this.f67871k.isEmpty() && !this.f67875o) {
                s((FileData) this.f67871k.get(0));
            }
        }
    }

    private final void s(FileData fileData) {
        long j11;
        File file;
        File parentFile = new File(fileData.getFileReceiveCachePath()).getParentFile();
        long j12 = 0;
        if (parentFile != null) {
            j11 = parentFile.getFreeSpace();
        } else {
            j11 = 0;
        }
        if (j11 < fileData.getFileSize()) {
            this.f67865e.I(fileData.getFileRemotePath(), TaskState.SPACE_LIMIT, 0, fileData.getFileSize(), 0, (String) null);
            this.f67871k.remove(fileData);
            r();
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("receiveFile:start:");
        sb2.append(fileData);
        sb2.append(" ");
        this.f67875o = true;
        FileData.a aVar = FileData.Companion;
        TaskState taskState = TaskState.CONNECTING;
        fileData.setState(aVar.a(taskState));
        fileData.filePrepare();
        File tempFile = fileData.getTempFile();
        File tempBackFile = fileData.getTempBackFile();
        if (tempFile.exists()) {
            file = tempBackFile;
        } else {
            file = tempFile;
        }
        if (tempFile.exists()) {
            j12 = tempFile.length();
        }
        this.f67876p = Long.valueOf(System.currentTimeMillis());
        this.f67865e.I(fileData.getFileRemotePath(), taskState, j12, fileData.getFileSize(), 0, (String) null);
        AsyncHttpClient asyncHttpClient = this.f67861a;
        h c11 = TransferClient.f67800t.c(this.f67864d + "/client/fetchFile?file=" + jv.a.b(fileData.getFileRemotePath()), this.f67862b, this.f67863c);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("transferFile: bytes=");
        sb3.append(j12);
        sb3.append("-");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("transferFile: fileData=");
        sb4.append(fileData);
        c11.h().a("Range", "bytes=" + j12 + "-");
        Unit unit = Unit.f74408a;
        this.f67868h = asyncHttpClient.t(c11, file.getAbsolutePath(), new b(this, fileData, j12));
    }

    public final void p(List list) {
        Object obj;
        Object obj2;
        Intrinsics.h(list, "files");
        this.f67867g = false;
        ArrayList arrayList = new ArrayList();
        Iterable<FileData> iterable = list;
        for (FileData fileData : iterable) {
            Iterator it = this.f67871k.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.c(fileData.getFileRemotePath(), ((FileData) obj2).getFileRemotePath())) {
                    break;
                }
            }
            if (obj2 == null) {
                Iterator it2 = this.f67870j.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.c(fileData.getFileRemotePath(), ((FileData) next).getFileRemotePath())) {
                        obj = next;
                        break;
                    }
                }
                if (obj == null) {
                }
            }
            arrayList.add(fileData);
        }
        if (!arrayList.isEmpty()) {
            list.removeAll(arrayList);
        }
        Iterable iterable2 = this.f67870j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(iterable2, 10)), 16));
        for (Object next2 : iterable2) {
            linkedHashMap.put(((FileData) next2).getFileRemotePath(), next2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.f(MapsKt.e(CollectionsKt.v(iterable, 10)), 16));
        for (Object next3 : iterable) {
            linkedHashMap2.put(((FileData) next3).getFileRemotePath(), next3);
        }
        List R0 = CollectionsKt.R0(MapsKt.o(linkedHashMap, linkedHashMap2).values());
        this.f67870j.clear();
        this.f67870j.addAll(R0);
        r();
    }

    public final void q() {
        com.transsion.transfer.androidasync.future.f fVar = this.f67868h;
        if (fVar != null) {
            fVar.cancel(true);
        }
        this.f67867g = true;
        this.f67871k.clear();
        this.f67870j.clear();
        this.f67873m.clear();
        this.f67872l.clear();
        this.f67874n.clear();
    }

    public final void t(FileData fileData) {
        if (fileData != null) {
            if (!this.f67871k.contains(fileData)) {
                this.f67870j.remove(fileData);
            }
            this.f67871k.remove(fileData);
            this.f67871k.add(0, fileData);
        }
        r();
    }
}
