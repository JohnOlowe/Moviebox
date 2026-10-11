package com.transsion.ad.strategy;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public static final h f51592a = new h();

    private h() {
    }

    private final String b() {
        String simpleName = h.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00b3, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        kotlin.io.CloseableKt.a(r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00b7, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00b9, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:?, code lost:
        kotlin.io.CloseableKt.a(r2, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00bd, code lost:
        throw r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = " --> url = "
            java.lang.String r1 = " --> downloadFile() --> 素材加载失败 --> destination = "
            java.lang.String r2 = "destination"
            kotlin.jvm.internal.Intrinsics.h(r14, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r13)
            r3 = 0
            if (r2 == 0) goto L_0x0011
            return r3
        L_0x0011:
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x001d }
            okhttp3.Request$Builder r2 = new okhttp3.Request$Builder     // Catch:{ all -> 0x001d }
            r2.<init>()     // Catch:{ all -> 0x001d }
            if (r13 != 0) goto L_0x0020
            java.lang.String r4 = ""
            goto L_0x0021
        L_0x001d:
            r2 = move-exception
            goto L_0x00e1
        L_0x0020:
            r4 = r13
        L_0x0021:
            okhttp3.Request$Builder r2 = r2.url((java.lang.String) r4)     // Catch:{ all -> 0x001d }
            okhttp3.Request r2 = r2.build()     // Catch:{ all -> 0x001d }
            ni.b r4 = ni.b.f62797a     // Catch:{ all -> 0x001d }
            okhttp3.OkHttpClient r4 = r4.d()     // Catch:{ all -> 0x001d }
            okhttp3.Call r2 = r4.newCall(r2)     // Catch:{ all -> 0x001d }
            okhttp3.Response r2 = com.google.firebase.perf.network.FirebasePerfOkHttpClient.execute(r2)     // Catch:{ all -> 0x001d }
            boolean r4 = r2.isSuccessful()     // Catch:{ all -> 0x001d }
            if (r4 != 0) goto L_0x0073
            oi.a r5 = oi.a.f62864a     // Catch:{ all -> 0x001d }
            com.transsion.ad.strategy.h r4 = f51592a     // Catch:{ all -> 0x001d }
            java.lang.String r4 = r4.b()     // Catch:{ all -> 0x001d }
            java.lang.String r2 = r2.message()     // Catch:{ all -> 0x001d }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x001d }
            r6.<init>()     // Catch:{ all -> 0x001d }
            r6.append(r4)     // Catch:{ all -> 0x001d }
            r6.append(r1)     // Catch:{ all -> 0x001d }
            r6.append(r14)     // Catch:{ all -> 0x001d }
            java.lang.String r4 = " --> response = "
            r6.append(r4)     // Catch:{ all -> 0x001d }
            r6.append(r2)     // Catch:{ all -> 0x001d }
            r6.append(r0)     // Catch:{ all -> 0x001d }
            r6.append(r13)     // Catch:{ all -> 0x001d }
            java.lang.String r7 = r6.toString()     // Catch:{ all -> 0x001d }
            r10 = 9
            r11 = 0
            r6 = 0
            r8 = 6
            r9 = 0
            oi.a.g(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x001d }
            return r3
        L_0x0073:
            okhttp3.ResponseBody r2 = r2.body()     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x00be
            java.io.InputStream r2 = r2.byteStream()     // Catch:{ all -> 0x001d }
            if (r2 == 0) goto L_0x00be
            java.io.BufferedInputStream r4 = new java.io.BufferedInputStream     // Catch:{ all -> 0x00a8 }
            r4.<init>(r2)     // Catch:{ all -> 0x00a8 }
            java.io.FileOutputStream r5 = new java.io.FileOutputStream     // Catch:{ all -> 0x00aa }
            r5.<init>(r14)     // Catch:{ all -> 0x00aa }
            r6 = 4096(0x1000, float:5.74E-42)
            byte[] r6 = new byte[r6]     // Catch:{ all -> 0x0098 }
        L_0x008d:
            int r7 = r4.read(r6)     // Catch:{ all -> 0x0098 }
            r8 = -1
            if (r7 == r8) goto L_0x009a
            r5.write(r6, r3, r7)     // Catch:{ all -> 0x0098 }
            goto L_0x008d
        L_0x0098:
            r6 = move-exception
            goto L_0x00ac
        L_0x009a:
            kotlin.Unit r6 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0098 }
            r6 = 0
            kotlin.io.CloseableKt.a(r5, r6)     // Catch:{ all -> 0x00aa }
            kotlin.io.CloseableKt.a(r4, r6)     // Catch:{ all -> 0x00a8 }
            kotlin.io.CloseableKt.a(r2, r6)     // Catch:{ all -> 0x001d }
            r13 = 1
            return r13
        L_0x00a8:
            r4 = move-exception
            goto L_0x00b8
        L_0x00aa:
            r5 = move-exception
            goto L_0x00b2
        L_0x00ac:
            throw r6     // Catch:{ all -> 0x00ad }
        L_0x00ad:
            r7 = move-exception
            kotlin.io.CloseableKt.a(r5, r6)     // Catch:{ all -> 0x00aa }
            throw r7     // Catch:{ all -> 0x00aa }
        L_0x00b2:
            throw r5     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            r6 = move-exception
            kotlin.io.CloseableKt.a(r4, r5)     // Catch:{ all -> 0x00a8 }
            throw r6     // Catch:{ all -> 0x00a8 }
        L_0x00b8:
            throw r4     // Catch:{ all -> 0x00b9 }
        L_0x00b9:
            r5 = move-exception
            kotlin.io.CloseableKt.a(r2, r4)     // Catch:{ all -> 0x001d }
            throw r5     // Catch:{ all -> 0x001d }
        L_0x00be:
            com.transsion.ad.strategy.h r2 = f51592a     // Catch:{ all -> 0x001d }
            oi.a r4 = oi.a.f62864a     // Catch:{ all -> 0x001d }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x001d }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x001d }
            r5.<init>()     // Catch:{ all -> 0x001d }
            r5.append(r2)     // Catch:{ all -> 0x001d }
            java.lang.String r2 = " --> downloadFile() --> 素材加载失败 --> response.body() == null || response.body?.byteStream()"
            r5.append(r2)     // Catch:{ all -> 0x001d }
            java.lang.String r6 = r5.toString()     // Catch:{ all -> 0x001d }
            r9 = 13
            r10 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            oi.a.g(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x001d }
            return r3
        L_0x00e1:
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.a(r2)
            java.lang.Object r2 = kotlin.Result.m1constructorimpl(r2)
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r2)
            if (r2 == 0) goto L_0x0123
            oi.a r4 = oi.a.f62864a
            com.transsion.ad.strategy.h r5 = f51592a
            java.lang.String r5 = r5.b()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            r6.append(r1)
            r6.append(r14)
            java.lang.String r14 = " --> it = "
            r6.append(r14)
            r6.append(r2)
            r6.append(r0)
            r6.append(r13)
            java.lang.String r6 = r6.toString()
            r9 = 9
            r10 = 0
            r5 = 0
            r7 = 6
            r8 = 0
            oi.a.g(r4, r5, r6, r7, r8, r9, r10)
            return r3
        L_0x0123:
            kotlin.KotlinNothingValueException r13 = new kotlin.KotlinNothingValueException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.strategy.h.a(java.lang.String, java.lang.String):boolean");
    }
}
