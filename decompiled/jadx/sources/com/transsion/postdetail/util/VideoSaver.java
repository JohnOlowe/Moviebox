package com.transsion.postdetail.util;

/* compiled from: source */
public final class VideoSaver {

    /* renamed from: a  reason: collision with root package name */
    public static final VideoSaver f59046a = new VideoSaver();

    private VideoSaver() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0037, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        kotlin.io.CloseableKt.a(r6, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003b, code lost:
        throw r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object a(android.content.Context r4, java.io.InputStream r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r3 = this;
            r7 = 0
            java.lang.String r0 = android.os.Environment.DIRECTORY_MOVIES     // Catch:{ Exception -> 0x003c }
            java.io.File r0 = android.os.Environment.getExternalStoragePublicDirectory(r0)     // Catch:{ Exception -> 0x003c }
            boolean r1 = r0.exists()     // Catch:{ Exception -> 0x003c }
            if (r1 != 0) goto L_0x0010
            r0.mkdirs()     // Catch:{ Exception -> 0x003c }
        L_0x0010:
            java.io.File r1 = new java.io.File     // Catch:{ Exception -> 0x003c }
            r1.<init>(r0, r6)     // Catch:{ Exception -> 0x003c }
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x003c }
            r6.<init>(r1)     // Catch:{ Exception -> 0x003c }
            r0 = 0
            r2 = 2
            kotlin.io.ByteStreamsKt.b(r5, r6, r0, r2, r7)     // Catch:{ all -> 0x0035 }
            kotlin.io.CloseableKt.a(r6, r7)     // Catch:{ Exception -> 0x003c }
            com.transsion.postdetail.util.c r5 = com.transsion.postdetail.util.c.f59049a     // Catch:{ Exception -> 0x003c }
            java.lang.String r6 = r1.getAbsolutePath()     // Catch:{ Exception -> 0x003c }
            java.lang.String r0 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.g(r6, r0)     // Catch:{ Exception -> 0x003c }
            r5.a(r4, r6)     // Catch:{ Exception -> 0x003c }
            android.net.Uri r4 = android.net.Uri.fromFile(r1)     // Catch:{ Exception -> 0x003c }
            return r4
        L_0x0035:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r5 = move-exception
            kotlin.io.CloseableKt.a(r6, r4)     // Catch:{ Exception -> 0x003c }
            throw r5     // Catch:{ Exception -> 0x003c }
        L_0x003c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.VideoSaver.a(android.content.Context, java.io.InputStream, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004e, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        kotlin.io.CloseableKt.a(r2, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object b(android.content.Context r7, java.io.InputStream r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            java.lang.String r10 = "is_pending"
            r0 = 0
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch:{ Exception -> 0x0069 }
            r1.<init>()     // Catch:{ Exception -> 0x0069 }
            java.lang.String r2 = "_display_name"
            r1.put(r2, r9)     // Catch:{ Exception -> 0x0069 }
            java.lang.String r9 = "mime_type"
            java.lang.String r2 = "video/mp4"
            r1.put(r9, r2)     // Catch:{ Exception -> 0x0069 }
            r9 = 1
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.d(r9)     // Catch:{ Exception -> 0x0069 }
            r1.put(r10, r9)     // Catch:{ Exception -> 0x0069 }
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x0069 }
            r2 = 29
            if (r9 < r2) goto L_0x0029
            java.lang.String r9 = "external_primary"
            android.net.Uri r9 = android.provider.MediaStore.Video.Media.getContentUri(r9)     // Catch:{ Exception -> 0x0069 }
            goto L_0x002b
        L_0x0029:
            android.net.Uri r9 = android.provider.MediaStore.Video.Media.EXTERNAL_CONTENT_URI     // Catch:{ Exception -> 0x0069 }
        L_0x002b:
            android.content.ContentResolver r2 = r7.getContentResolver()     // Catch:{ Exception -> 0x0069 }
            android.net.Uri r9 = r2.insert(r9, r1)     // Catch:{ Exception -> 0x0069 }
            if (r9 == 0) goto L_0x0068
            android.content.ContentResolver r2 = r7.getContentResolver()     // Catch:{ Exception -> 0x0069 }
            java.io.OutputStream r2 = r2.openOutputStream(r9)     // Catch:{ Exception -> 0x0069 }
            r3 = 0
            if (r2 == 0) goto L_0x0053
            r4 = 2
            long r4 = kotlin.io.ByteStreamsKt.b(r8, r2, r3, r4, r0)     // Catch:{ all -> 0x004c }
            kotlin.coroutines.jvm.internal.Boxing.e(r4)     // Catch:{ all -> 0x004c }
            kotlin.io.CloseableKt.a(r2, r0)     // Catch:{ Exception -> 0x0069 }
            goto L_0x0053
        L_0x004c:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x004e }
        L_0x004e:
            r8 = move-exception
            kotlin.io.CloseableKt.a(r2, r7)     // Catch:{ Exception -> 0x0069 }
            throw r8     // Catch:{ Exception -> 0x0069 }
        L_0x0053:
            r1.clear()     // Catch:{ Exception -> 0x0069 }
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.d(r3)     // Catch:{ Exception -> 0x0069 }
            r1.put(r10, r8)     // Catch:{ Exception -> 0x0069 }
            android.content.ContentResolver r7 = r7.getContentResolver()     // Catch:{ Exception -> 0x0069 }
            int r7 = r7.update(r9, r1, r0, r0)     // Catch:{ Exception -> 0x0069 }
            kotlin.coroutines.jvm.internal.Boxing.d(r7)     // Catch:{ Exception -> 0x0069 }
        L_0x0068:
            return r9
        L_0x0069:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.VideoSaver.b(android.content.Context, java.io.InputStream, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object c(android.content.Context r6, java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1 r0 = (com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1 r0 = new com.transsion.postdetail.util.VideoSaver$saveVideoToGallery$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.b(r9)     // Catch:{ Exception -> 0x002c }
            goto L_0x0066
        L_0x002c:
            r6 = move-exception
            goto L_0x0069
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0036:
            kotlin.ResultKt.b(r9)     // Catch:{ Exception -> 0x002c }
            goto L_0x005a
        L_0x003a:
            kotlin.ResultKt.b(r9)
            java.net.URL r9 = new java.net.URL     // Catch:{ Exception -> 0x002c }
            r9.<init>(r7)     // Catch:{ Exception -> 0x002c }
            java.io.InputStream r7 = com.google.firebase.perf.network.FirebasePerfUrlConnection.openStream(r9)     // Catch:{ Exception -> 0x002c }
            java.lang.String r9 = "openStream(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r9)     // Catch:{ Exception -> 0x002c }
            int r9 = android.os.Build.VERSION.SDK_INT     // Catch:{ Exception -> 0x002c }
            r2 = 29
            if (r9 < r2) goto L_0x005d
            r0.label = r4     // Catch:{ Exception -> 0x002c }
            java.lang.Object r9 = r5.b(r6, r7, r8, r0)     // Catch:{ Exception -> 0x002c }
            if (r9 != r1) goto L_0x005a
            return r1
        L_0x005a:
            android.net.Uri r9 = (android.net.Uri) r9     // Catch:{ Exception -> 0x002c }
            goto L_0x006d
        L_0x005d:
            r0.label = r3     // Catch:{ Exception -> 0x002c }
            java.lang.Object r9 = r5.a(r6, r7, r8, r0)     // Catch:{ Exception -> 0x002c }
            if (r9 != r1) goto L_0x0066
            return r1
        L_0x0066:
            android.net.Uri r9 = (android.net.Uri) r9     // Catch:{ Exception -> 0x002c }
            goto L_0x006d
        L_0x0069:
            r6.printStackTrace()
            r9 = 0
        L_0x006d:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.VideoSaver.c(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
