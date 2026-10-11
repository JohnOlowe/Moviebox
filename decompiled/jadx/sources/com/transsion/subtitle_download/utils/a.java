package com.transsion.subtitle_download.utils;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f67178a = new a();

    private a() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0063 A[SYNTHETIC, Splitter:B:27:0x0063] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006b A[Catch:{ all -> 0x0067 }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0070 A[Catch:{ all -> 0x0067 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "zipFilePath"
            kotlin.jvm.internal.Intrinsics.h(r7, r0)
            java.lang.String r0 = "destFilePath"
            kotlin.jvm.internal.Intrinsics.h(r8, r0)
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]
            r1 = 0
            r2 = 0
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ all -> 0x0044 }
            r3.<init>(r8)     // Catch:{ all -> 0x0044 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ all -> 0x0040 }
            r8.<init>(r7)     // Catch:{ all -> 0x0040 }
            java.util.zip.GZIPInputStream r7 = new java.util.zip.GZIPInputStream     // Catch:{ all -> 0x003d }
            r7.<init>(r8)     // Catch:{ all -> 0x003d }
        L_0x001f:
            int r2 = r7.read(r0)     // Catch:{ all -> 0x002a }
            r4 = -1
            if (r2 == r4) goto L_0x002d
            r3.write(r0, r1, r2)     // Catch:{ all -> 0x002a }
            goto L_0x001f
        L_0x002a:
            r0 = move-exception
        L_0x002b:
            r2 = r3
            goto L_0x0047
        L_0x002d:
            r7.close()     // Catch:{ all -> 0x0037 }
            r3.close()     // Catch:{ all -> 0x0037 }
            r8.close()     // Catch:{ all -> 0x0037 }
            goto L_0x003b
        L_0x0037:
            r7 = move-exception
            r7.printStackTrace()
        L_0x003b:
            r1 = 1
            goto L_0x0077
        L_0x003d:
            r0 = move-exception
            r7 = r2
            goto L_0x002b
        L_0x0040:
            r0 = move-exception
            r7 = r2
            r8 = r7
            goto L_0x002b
        L_0x0044:
            r0 = move-exception
            r7 = r2
            r8 = r7
        L_0x0047:
            com.transsion.subtitle_download.utils.b r3 = com.transsion.subtitle_download.utils.b.f67179a     // Catch:{ all -> 0x0078 }
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)     // Catch:{ all -> 0x0078 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0078 }
            r4.<init>()     // Catch:{ all -> 0x0078 }
            java.lang.String r5 = "GzipUti --> unGzip() --> "
            r4.append(r5)     // Catch:{ all -> 0x0078 }
            r4.append(r0)     // Catch:{ all -> 0x0078 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0078 }
            r3.b(r0)     // Catch:{ all -> 0x0078 }
            if (r7 == 0) goto L_0x0069
            r7.close()     // Catch:{ all -> 0x0067 }
            goto L_0x0069
        L_0x0067:
            r7 = move-exception
            goto L_0x0074
        L_0x0069:
            if (r2 == 0) goto L_0x006e
            r2.close()     // Catch:{ all -> 0x0067 }
        L_0x006e:
            if (r8 == 0) goto L_0x0077
            r8.close()     // Catch:{ all -> 0x0067 }
            goto L_0x0077
        L_0x0074:
            r7.printStackTrace()
        L_0x0077:
            return r1
        L_0x0078:
            r0 = move-exception
            if (r7 == 0) goto L_0x0081
            r7.close()     // Catch:{ all -> 0x007f }
            goto L_0x0081
        L_0x007f:
            r7 = move-exception
            goto L_0x008c
        L_0x0081:
            if (r2 == 0) goto L_0x0086
            r2.close()     // Catch:{ all -> 0x007f }
        L_0x0086:
            if (r8 == 0) goto L_0x008f
            r8.close()     // Catch:{ all -> 0x007f }
            goto L_0x008f
        L_0x008c:
            r7.printStackTrace()
        L_0x008f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle_download.utils.a.a(java.lang.String, java.lang.String):boolean");
    }
}
