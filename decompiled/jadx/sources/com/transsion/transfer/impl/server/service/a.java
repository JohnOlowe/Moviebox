package com.transsion.transfer.impl.server.service;

import bv.e;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.transsion.transfer.androidasync.http.Headers;
import com.transsion.transfer.androidasync.http.Multimap;
import com.transsion.transfer.androidasync.http.server.d;
import com.transsion.transfer.androidasync.http.server.q;
import com.transsion.transfer.impl.TaskState;
import com.transsion.transfer.impl.g;
import com.transsion.transfer.impl.i;
import iv.c;
import java.io.File;
import kotlin.Triple;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final class a implements q {

    /* renamed from: c  reason: collision with root package name */
    public static final C0764a f67928c = new C0764a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final String f67929d;

    /* renamed from: a  reason: collision with root package name */
    private final g f67930a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public i f67931b;

    /* renamed from: com.transsion.transfer.impl.server.service.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0764a {
        public /* synthetic */ C0764a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return a.f67929d;
        }

        private C0764a() {
        }
    }

    /* compiled from: source */
    public static final class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ a f67932a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f67933b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f67934c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f67935d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ long f67936e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ Ref.LongRef f67937f;

        b(a aVar, String str, String str2, Ref.LongRef longRef, long j11, Ref.LongRef longRef2) {
            this.f67932a = aVar;
            this.f67933b = str;
            this.f67934c = str2;
            this.f67935d = longRef;
            this.f67936e = j11;
            this.f67937f = longRef2;
        }

        public void a(long j11, long j12) {
            long currentTimeMillis = System.currentTimeMillis();
            Ref.LongRef longRef = this.f67937f;
            if (currentTimeMillis - longRef.element >= 2000) {
                longRef.element = System.currentTimeMillis();
                i a11 = this.f67932a.f67931b;
                String str = this.f67933b;
                String str2 = this.f67934c;
                long j13 = this.f67935d.element;
                a11.h(str, str2, j11 + j13, j12 + j13);
            }
        }

        public void b(Exception exc) {
            String str;
            TaskState taskState;
            a.f67928c.a();
            if (exc != null) {
                str = exc.getMessage();
            } else {
                str = null;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("transfer file onComplete: ");
            sb2.append(str);
            i a11 = this.f67932a.f67931b;
            String str2 = this.f67933b;
            String str3 = this.f67934c;
            if (exc == null) {
                taskState = TaskState.FINISH;
            } else {
                taskState = TaskState.ERROR;
            }
            TaskState taskState2 = taskState;
            long j11 = this.f67936e;
            a11.K(str2, str3, taskState2, j11, j11);
        }
    }

    static {
        String name = a.class.getName();
        f67929d = "Transfer-" + name;
    }

    public a(g gVar, i iVar) {
        Intrinsics.h(gVar, "fileHandler");
        Intrinsics.h(iVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f67930a = gVar;
        this.f67931b = iVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bc A[Catch:{ Exception -> 0x00d1 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00cb A[Catch:{ Exception -> 0x00d1 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final long d(com.transsion.transfer.androidasync.http.server.b r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L_0x0010
            com.transsion.transfer.androidasync.http.Headers r8 = r8.getHeaders()
            if (r8 == 0) goto L_0x0010
            java.lang.String r0 = "Range"
            java.lang.String r8 = r8.c(r0)
            if (r8 != 0) goto L_0x0012
        L_0x0010:
            java.lang.String r8 = ""
        L_0x0012:
            int r0 = r8.length()
            r1 = 0
            if (r0 <= 0) goto L_0x00d1
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r3 = "="
            r0.<init>((java.lang.String) r3)
            r3 = 0
            java.util.List r8 = r0.split(r8, r3)
            boolean r0 = r8.isEmpty()
            r4 = 1
            if (r0 != 0) goto L_0x0054
            int r0 = r8.size()
            java.util.ListIterator r0 = r8.listIterator(r0)
        L_0x0035:
            boolean r5 = r0.hasPrevious()
            if (r5 == 0) goto L_0x0054
            java.lang.Object r5 = r0.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0048
            goto L_0x0035
        L_0x0048:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            int r0 = r0.nextIndex()
            int r0 = r0 + r4
            java.util.List r8 = kotlin.collections.CollectionsKt.K0(r8, r0)
            goto L_0x0058
        L_0x0054:
            java.util.List r8 = kotlin.collections.CollectionsKt.l()
        L_0x0058:
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r8 = r8.toArray(r0)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r0 = r8.length
            r5 = 2
            if (r0 != r5) goto L_0x00d1
            java.lang.String r0 = "bytes"
            r6 = r8[r3]
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r6)
            if (r0 != 0) goto L_0x0071
            goto L_0x00d1
        L_0x0071:
            r8 = r8[r4]
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r6 = "-"
            r0.<init>((java.lang.String) r6)
            java.util.List r8 = r0.split(r8, r3)
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L_0x00ab
            int r0 = r8.size()
            java.util.ListIterator r0 = r8.listIterator(r0)
        L_0x008c:
            boolean r6 = r0.hasPrevious()
            if (r6 == 0) goto L_0x00ab
            java.lang.Object r6 = r0.previous()
            java.lang.String r6 = (java.lang.String) r6
            int r6 = r6.length()
            if (r6 != 0) goto L_0x009f
            goto L_0x008c
        L_0x009f:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            int r0 = r0.nextIndex()
            int r0 = r0 + r4
            java.util.List r8 = kotlin.collections.CollectionsKt.K0(r8, r0)
            goto L_0x00af
        L_0x00ab:
            java.util.List r8 = kotlin.collections.CollectionsKt.l()
        L_0x00af:
            java.util.Collection r8 = (java.util.Collection) r8
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r8 = r8.toArray(r0)
            java.lang.String[] r8 = (java.lang.String[]) r8
            int r0 = r8.length     // Catch:{ Exception -> 0x00d1 }
            if (r0 > r5) goto L_0x00cb
            r0 = r8[r3]     // Catch:{ Exception -> 0x00d1 }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x00d1 }
            if (r0 != 0) goto L_0x00d1
            r8 = r8[r3]     // Catch:{ Exception -> 0x00d1 }
            long r1 = java.lang.Long.parseLong(r8)     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00d1
        L_0x00cb:
            com.transsion.transfer.androidasync.http.server.MalformedRangeException r8 = new com.transsion.transfer.androidasync.http.server.MalformedRangeException     // Catch:{ Exception -> 0x00d1 }
            r8.<init>()     // Catch:{ Exception -> 0x00d1 }
            throw r8     // Catch:{ Exception -> 0x00d1 }
        L_0x00d1:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.impl.server.service.a.d(com.transsion.transfer.androidasync.http.server.b):long");
    }

    public void b(com.transsion.transfer.androidasync.http.server.b bVar, d dVar) {
        Headers headers;
        String str;
        Number number;
        d c11;
        Multimap h11;
        String string;
        d dVar2 = dVar;
        Ref.LongRef longRef = new Ref.LongRef();
        c.a aVar = c.f74098d;
        File file = null;
        if (bVar != null) {
            headers = bVar.getHeaders();
        } else {
            headers = null;
        }
        Triple c12 = aVar.c(headers);
        String str2 = (String) c12.getFirst();
        int intValue = ((Number) c12.getSecond()).intValue();
        String str3 = (String) c12.getThird();
        if (intValue >= 1) {
            if (bVar == null || (h11 = bVar.h()) == null || (string = h11.getString(OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE)) == null) {
                str = null;
            } else {
                str = jv.a.a(string);
            }
            if (str != null) {
                file = new File(str);
            }
            File file2 = file;
            long d11 = d(bVar);
            if (file2 != null) {
                number = Long.valueOf(file2.length());
            } else {
                number = Integer.MAX_VALUE;
            }
            long longValue = number.longValue();
            Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.element = d11;
            if (file2 == null || !file2.exists()) {
                if (str != null) {
                    this.f67931b.K(str3, str, TaskState.NO_FILE, 0, longValue);
                }
                String a11 = aVar.a(-1, "File not found," + str, "");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("createResponseJsonObj: ");
                sb2.append(a11);
                if (dVar2 != null && (c11 = dVar2.c(TTAdConstant.DEEPLINK_FALLBACK_CODE)) != null) {
                    c11.send(a11);
                }
            } else if (dVar2 != null) {
                dVar2.n(file2, new b(this, str3, str, longRef2, longValue, longRef));
            }
        } else if (dVar2 != null) {
            dVar2.send(aVar.a(-1, "protocol version compatible error", ""));
        }
    }
}
