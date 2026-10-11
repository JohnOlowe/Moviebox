package com.transsion.ninegridview.helper;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.b;
import androidx.lifecycle.v;
import com.cloud.tmc.offline.download.constants.OfflineConstantsKt;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class FileHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final FileHelper f56571a = new FileHelper();

    /* renamed from: b  reason: collision with root package name */
    private static final String f56572b = Environment.DIRECTORY_PICTURES;

    /* renamed from: c  reason: collision with root package name */
    private static final int f56573c = 100;

    /* renamed from: d  reason: collision with root package name */
    private static t1 f56574d;

    /* compiled from: source */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private File f56575a;

        public a() {
            this((File) null, 1, (DefaultConstructorMarker) null);
        }

        public final File a() {
            return this.f56575a;
        }

        public final void b(File file) {
            this.f56575a = file;
        }

        public a(File file) {
            this.f56575a = file;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(File file, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : file);
        }
    }

    private FileHelper() {
    }

    private final void d(AppCompatActivity appCompatActivity, Function0 function0) {
        if (Build.VERSION.SDK_INT >= 29) {
            function0.invoke();
        } else if (b.checkSelfPermission(appCompatActivity, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && b.checkSelfPermission(appCompatActivity, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            function0.invoke();
        } else {
            q(appCompatActivity);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.io.FileInputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.io.Closeable} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.io.File r13, android.content.Context r14, java.lang.String r15, java.lang.String r16, boolean r17, kotlin.coroutines.Continuation r18) {
        /*
            r12 = this;
            r0 = r13
            r1 = r18
            boolean r2 = r1 instanceof com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1
            if (r2 == 0) goto L_0x0018
            r2 = r1
            com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1 r2 = (com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0018
            int r3 = r3 - r4
            r2.label = r3
            r3 = r12
        L_0x0016:
            r10 = r2
            goto L_0x001f
        L_0x0018:
            com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1 r2 = new com.transsion.ninegridview.helper.FileHelper$copyToAlbum$1
            r3 = r12
            r2.<init>(r12, r1)
            goto L_0x0016
        L_0x001f:
            java.lang.Object r1 = r10.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r10.label
            r5 = 1
            r11 = 0
            if (r4 == 0) goto L_0x0041
            if (r4 != r5) goto L_0x0039
            java.lang.Object r0 = r10.L$0
            r2 = r0
            java.io.Closeable r2 = (java.io.Closeable) r2
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x0036 }
            goto L_0x006c
        L_0x0036:
            r0 = move-exception
        L_0x0037:
            r1 = r0
            goto L_0x0077
        L_0x0039:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0041:
            kotlin.ResultKt.b(r1)
            boolean r1 = r13.canRead()     // Catch:{ Exception -> 0x0072 }
            if (r1 == 0) goto L_0x007e
            boolean r1 = r13.exists()     // Catch:{ Exception -> 0x0072 }
            if (r1 != 0) goto L_0x0051
            goto L_0x007e
        L_0x0051:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ Exception -> 0x0072 }
            r1.<init>(r13)     // Catch:{ Exception -> 0x0072 }
            com.transsion.ninegridview.helper.FileHelper r4 = f56571a     // Catch:{ all -> 0x0074 }
            r10.L$0 = r1     // Catch:{ all -> 0x0074 }
            r10.label = r5     // Catch:{ all -> 0x0074 }
            r5 = r1
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            java.lang.Object r0 = r4.u(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0074 }
            if (r0 != r2) goto L_0x006a
            return r2
        L_0x006a:
            r2 = r1
            r1 = r0
        L_0x006c:
            android.net.Uri r1 = (android.net.Uri) r1     // Catch:{ all -> 0x0036 }
            kotlin.io.CloseableKt.a(r2, r11)     // Catch:{ Exception -> 0x0072 }
            return r1
        L_0x0072:
            r0 = move-exception
            goto L_0x00a3
        L_0x0074:
            r0 = move-exception
            r2 = r1
            goto L_0x0037
        L_0x0077:
            throw r1     // Catch:{ all -> 0x0078 }
        L_0x0078:
            r0 = move-exception
            r4 = r0
            kotlin.io.CloseableKt.a(r2, r1)     // Catch:{ Exception -> 0x0072 }
            throw r4     // Catch:{ Exception -> 0x0072 }
        L_0x007e:
            lg.a$a r1 = lg.a.f27369a     // Catch:{ Exception -> 0x0072 }
            java.lang.String r2 = "FileHelper"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0072 }
            r4.<init>()     // Catch:{ Exception -> 0x0072 }
            java.lang.String r5 = "check: read file error: "
            r4.append(r5)     // Catch:{ Exception -> 0x0072 }
            r4.append(r13)     // Catch:{ Exception -> 0x0072 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0072 }
            r4 = 4
            r5 = 0
            r6 = 0
            r13 = r1
            r14 = r2
            r15 = r0
            r16 = r6
            r17 = r4
            r18 = r5
            lg.a.C0299a.f(r13, r14, r15, r16, r17, r18)     // Catch:{ Exception -> 0x0072 }
            return r11
        L_0x00a3:
            r0.printStackTrace()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.FileHelper.e(java.io.File, android.content.Context, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void g(FileHelper fileHelper, File file, Context context, String str, String str2, boolean z10, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z10 = true;
        }
        fileHelper.f(file, context, str, str2, z10);
    }

    private final void h(Uri uri, Context context, ContentResolver contentResolver, File file) {
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT < 29) {
            if (file != null) {
                contentValues.put("_size", Long.valueOf(file.length()));
            }
            contentResolver.update(uri, contentValues, (String) null, (String[]) null);
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
            return;
        }
        contentValues.put("is_pending", 0);
        contentResolver.update(uri, contentValues, (String) null, (String[]) null);
    }

    private final Bitmap.CompressFormat i(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        if (StringsKt.G(lowerCase, ".png", false, 2, (Object) null)) {
            return Bitmap.CompressFormat.PNG;
        }
        if (StringsKt.G(lowerCase, ".jpg", false, 2, (Object) null) || StringsKt.G(lowerCase, ".jpeg", false, 2, (Object) null)) {
            return Bitmap.CompressFormat.JPEG;
        }
        if (!StringsKt.G(lowerCase, ".webp", false, 2, (Object) null)) {
            return Bitmap.CompressFormat.PNG;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return Bitmap.CompressFormat.WEBP_LOSSLESS;
        }
        return Bitmap.CompressFormat.WEBP;
    }

    private final String k(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        if (StringsKt.G(lowerCase, ".png", false, 2, (Object) null)) {
            return "image/png";
        }
        if (StringsKt.G(lowerCase, ".jpg", false, 2, (Object) null) || StringsKt.G(lowerCase, ".jpeg", false, 2, (Object) null)) {
            return "image/jpeg";
        }
        if (StringsKt.G(lowerCase, ".webp", false, 2, (Object) null)) {
            return "image/webp";
        }
        if (StringsKt.G(lowerCase, ".gif", false, 2, (Object) null)) {
            return "image/gif";
        }
        return null;
    }

    private final OutputStream o(Uri uri, ContentResolver contentResolver) {
        try {
            return contentResolver.openOutputStream(uri);
        } catch (FileNotFoundException e11) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "FileHelper", "save: open stream error: " + e11, false, 4, (Object) null);
            return null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009c, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x009d, code lost:
        kotlin.io.CloseableKt.a(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00a0, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final android.net.Uri p(android.content.ContentResolver r12, java.lang.String r13) {
        /*
            r11 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L_0x0008
            return r2
        L_0x0008:
            java.io.File r0 = new java.io.File
            r0.<init>(r13)
            boolean r1 = r0.canRead()
            java.lang.String r3 = "query: path: "
            if (r1 == 0) goto L_0x003e
            boolean r1 = r0.exists()
            if (r1 == 0) goto L_0x003e
            lg.a$a r4 = lg.a.f27369a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r3)
            r12.append(r13)
            java.lang.String r13 = " exists"
            r12.append(r13)
            java.lang.String r6 = r12.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "FileHelper"
            r7 = 0
            lg.a.C0299a.v(r4, r5, r6, r7, r8, r9)
            android.net.Uri r12 = android.net.Uri.fromFile(r0)
            return r12
        L_0x003e:
            android.net.Uri r0 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            java.lang.String r1 = "_data"
            java.lang.String r10 = "_id"
            java.lang.String[] r6 = new java.lang.String[]{r10, r1}
            java.lang.String[] r8 = new java.lang.String[]{r13}
            r9 = 0
            java.lang.String r7 = "_data == ?"
            r4 = r12
            r5 = r0
            android.database.Cursor r12 = r4.query(r5, r6, r7, r8, r9)
            if (r12 == 0) goto L_0x00a1
            boolean r1 = r12.moveToNext()     // Catch:{ all -> 0x0093 }
            if (r1 == 0) goto L_0x0095
            int r1 = r12.getColumnIndexOrThrow(r10)     // Catch:{ all -> 0x0093 }
            long r4 = r12.getLong(r1)     // Catch:{ all -> 0x0093 }
            android.net.Uri r0 = android.content.ContentUris.withAppendedId(r0, r4)     // Catch:{ all -> 0x0093 }
            java.lang.String r1 = "withAppendedId(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r1)     // Catch:{ all -> 0x0093 }
            lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x0093 }
            java.lang.String r5 = "FileHelper"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0093 }
            r1.<init>()     // Catch:{ all -> 0x0093 }
            r1.append(r3)     // Catch:{ all -> 0x0093 }
            r1.append(r13)     // Catch:{ all -> 0x0093 }
            java.lang.String r13 = " exists uri: "
            r1.append(r13)     // Catch:{ all -> 0x0093 }
            r1.append(r0)     // Catch:{ all -> 0x0093 }
            java.lang.String r6 = r1.toString()     // Catch:{ all -> 0x0093 }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.v(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0093 }
            kotlin.io.CloseableKt.a(r12, r2)
            return r0
        L_0x0093:
            r13 = move-exception
            goto L_0x009b
        L_0x0095:
            kotlin.Unit r13 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0093 }
            kotlin.io.CloseableKt.a(r12, r2)
            goto L_0x00a1
        L_0x009b:
            throw r13     // Catch:{ all -> 0x009c }
        L_0x009c:
            r0 = move-exception
            kotlin.io.CloseableKt.a(r12, r13)
            throw r0
        L_0x00a1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.FileHelper.p(android.content.ContentResolver, java.lang.String):android.net.Uri");
    }

    private final void q(AppCompatActivity appCompatActivity) {
        ActivityCompat.g(appCompatActivity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, f56573c);
    }

    /* access modifiers changed from: private */
    public static final Unit s(AppCompatActivity appCompatActivity, String str, Bitmap bitmap, Function2 function2) {
        t1 t1Var = f56574d;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        f56574d = k.d(v.a(appCompatActivity), y0.b(), (CoroutineStart) null, new FileHelper$saveBitmapToPicture$1$1(str, bitmap, appCompatActivity, function2, (Continuation<? super FileHelper$saveBitmapToPicture$1$1>) null), 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00b0, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b1, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00b7, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00b8, code lost:
        r5 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        kotlin.io.CloseableKt.a(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00bc, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:?, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00be, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00bf, code lost:
        r3 = r0;
        kotlin.io.CloseableKt.a(r4, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00c3, code lost:
        throw r3;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:31:0x00a9, B:39:0x00b6, B:46:0x00bd] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object u(java.io.InputStream r13, android.content.Context r14, java.lang.String r15, java.lang.String r16, boolean r17, kotlin.coroutines.Continuation r18) {
        /*
            r12 = this;
            r1 = r12
            r2 = r13
            r0 = r18
            boolean r3 = r0 instanceof com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1
            if (r3 == 0) goto L_0x0017
            r3 = r0
            com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1 r3 = (com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0017
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001c
        L_0x0017:
            com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1 r3 = new com.transsion.ninegridview.helper.FileHelper$saveToAlbum$1
            r3.<init>(r12, r0)
        L_0x001c:
            java.lang.Object r0 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r3.label
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x0047
            if (r5 != r6) goto L_0x003f
            java.lang.Object r2 = r3.L$2
            java.io.Closeable r2 = (java.io.Closeable) r2
            java.lang.Object r4 = r3.L$1
            java.io.Closeable r4 = (java.io.Closeable) r4
            java.lang.Object r3 = r3.L$0
            android.net.Uri r3 = (android.net.Uri) r3
            kotlin.ResultKt.b(r0)     // Catch:{ all -> 0x003b }
            goto L_0x00a7
        L_0x003b:
            r0 = move-exception
            r3 = r0
            goto L_0x00b6
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0047:
            kotlin.ResultKt.b(r0)
            android.content.ContentResolver r0 = r14.getContentResolver()
            com.transsion.ninegridview.helper.FileHelper$a r5 = new com.transsion.ninegridview.helper.FileHelper$a
            r5.<init>(r7, r6, r7)
            kotlin.jvm.internal.Intrinsics.e(r0)
            r8 = r15
            r9 = r16
            android.net.Uri r8 = r12.n(r0, r15, r9, r5)
            if (r8 != 0) goto L_0x0075
            lg.a$a r0 = lg.a.f27369a
            r2 = 4
            r3 = 0
            java.lang.String r4 = "FileHelper"
            java.lang.String r5 = "insert: error: uri == null"
            r6 = 0
            r13 = r0
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r2
            r18 = r3
            lg.a.C0299a.f(r13, r14, r15, r16, r17, r18)
            return r7
        L_0x0075:
            java.io.OutputStream r9 = r12.o(r8, r0)
            if (r9 != 0) goto L_0x007c
            return r7
        L_0x007c:
            r10 = 2
            r11 = 0
            kotlin.io.ByteStreamsKt.b(r13, r9, r11, r10, r7)     // Catch:{ all -> 0x00b3 }
            com.transsion.ninegridview.helper.FileHelper r10 = f56571a     // Catch:{ all -> 0x00b3 }
            java.io.File r5 = r5.a()     // Catch:{ all -> 0x00b3 }
            r11 = r14
            r10.h(r8, r14, r0, r5)     // Catch:{ all -> 0x00b3 }
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()     // Catch:{ all -> 0x00b3 }
            com.transsion.ninegridview.helper.FileHelper$saveToAlbum$2$1$1 r5 = new com.transsion.ninegridview.helper.FileHelper$saveToAlbum$2$1$1     // Catch:{ all -> 0x00b3 }
            r10 = r17
            r5.<init>(r10, r7)     // Catch:{ all -> 0x00b3 }
            r3.L$0 = r8     // Catch:{ all -> 0x00b3 }
            r3.L$1 = r9     // Catch:{ all -> 0x00b3 }
            r3.L$2 = r2     // Catch:{ all -> 0x00b3 }
            r3.label = r6     // Catch:{ all -> 0x00b3 }
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r5, r3)     // Catch:{ all -> 0x00b3 }
            if (r0 != r4) goto L_0x00a5
            return r4
        L_0x00a5:
            r3 = r8
            r4 = r9
        L_0x00a7:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x003b }
            kotlin.io.CloseableKt.a(r2, r7)     // Catch:{ all -> 0x00b0 }
            kotlin.io.CloseableKt.a(r4, r7)
            return r3
        L_0x00b0:
            r0 = move-exception
            r2 = r0
            goto L_0x00bd
        L_0x00b3:
            r0 = move-exception
            r3 = r0
            r4 = r9
        L_0x00b6:
            throw r3     // Catch:{ all -> 0x00b7 }
        L_0x00b7:
            r0 = move-exception
            r5 = r0
            kotlin.io.CloseableKt.a(r2, r3)     // Catch:{ all -> 0x00b0 }
            throw r5     // Catch:{ all -> 0x00b0 }
        L_0x00bd:
            throw r2     // Catch:{ all -> 0x00be }
        L_0x00be:
            r0 = move-exception
            r3 = r0
            kotlin.io.CloseableKt.a(r4, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.FileHelper.u(java.io.InputStream, android.content.Context, java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Uri v(FileHelper fileHelper, Bitmap bitmap, Context context, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            str2 = "MovieBox";
        }
        String str3 = str2;
        if ((i12 & 8) != 0) {
            i11 = 75;
        }
        return fileHelper.t(bitmap, context, str, str3, i11);
    }

    public final void f(File file, Context context, String str, String str2, boolean z10) {
        Intrinsics.h(file, OfflineConstantsKt.OFFLINE_DOWNLOAD_SEARCH_MODE_FILE);
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "fileName");
        try {
            Result.Companion companion = Result.Companion;
            Result.m1constructorimpl(k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new FileHelper$copyToAlbumAsync$1$1(this, file, context, str, str2, z10, (Continuation<? super FileHelper$copyToAlbumAsync$1$1>) null), 3, (Object) null));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String j(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ".jpg"
            if (r7 != 0) goto L_0x0018
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r1)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            return r7
        L_0x0018:
            android.app.Application r1 = com.blankj.utilcode.util.Utils.a()
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo()
            int r1 = r1.uid
            kotlin.text.Regex r2 = new kotlin.text.Regex
            java.lang.String r3 = "[?]"
            r2.<init>((java.lang.String) r3)
            r3 = 0
            java.util.List r7 = r2.split(r7, r3)
            boolean r2 = r7.isEmpty()
            r4 = 1
            if (r2 != 0) goto L_0x005c
            int r2 = r7.size()
            java.util.ListIterator r2 = r7.listIterator(r2)
        L_0x003d:
            boolean r5 = r2.hasPrevious()
            if (r5 == 0) goto L_0x005c
            java.lang.Object r5 = r2.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0050
            goto L_0x003d
        L_0x0050:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            int r2 = r2.nextIndex()
            int r2 = r2 + r4
            java.util.List r7 = kotlin.collections.CollectionsKt.K0(r7, r2)
            goto L_0x0060
        L_0x005c:
            java.util.List r7 = kotlin.collections.CollectionsKt.l()
        L_0x0060:
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.String[] r2 = new java.lang.String[r3]
            java.lang.Object[] r7 = r7.toArray(r2)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r2 = r7.length
            if (r2 != 0) goto L_0x006f
            r2 = r4
            goto L_0x0070
        L_0x006f:
            r2 = r3
        L_0x0070:
            if (r2 != 0) goto L_0x00d9
            r7 = r7[r3]
            kotlin.text.Regex r2 = new kotlin.text.Regex
            java.lang.String r5 = "/"
            r2.<init>((java.lang.String) r5)
            java.util.List r7 = r2.split(r7, r3)
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L_0x00ac
            int r2 = r7.size()
            java.util.ListIterator r2 = r7.listIterator(r2)
        L_0x008d:
            boolean r5 = r2.hasPrevious()
            if (r5 == 0) goto L_0x00ac
            java.lang.Object r5 = r2.previous()
            java.lang.String r5 = (java.lang.String) r5
            int r5 = r5.length()
            if (r5 != 0) goto L_0x00a0
            goto L_0x008d
        L_0x00a0:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            int r2 = r2.nextIndex()
            int r2 = r2 + r4
            java.util.List r7 = kotlin.collections.CollectionsKt.K0(r7, r2)
            goto L_0x00b0
        L_0x00ac:
            java.util.List r7 = kotlin.collections.CollectionsKt.l()
        L_0x00b0:
            java.util.Collection r7 = (java.util.Collection) r7
            java.lang.String[] r2 = new java.lang.String[r3]
            java.lang.Object[] r7 = r7.toArray(r2)
            java.lang.String[] r7 = (java.lang.String[]) r7
            int r2 = r7.length
            if (r2 != 0) goto L_0x00be
            r3 = r4
        L_0x00be:
            if (r3 != 0) goto L_0x00d9
            int r0 = r7.length
            int r0 = r0 - r4
            r7 = r7[r0]
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = "_"
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            return r7
        L_0x00d9:
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r1)
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.FileHelper.j(java.lang.String):java.lang.String");
    }

    public final int l() {
        return f56573c;
    }

    public final File m(String str) {
        Intrinsics.h(str, "fileName");
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        String str2 = File.separator;
        return new File(externalStoragePublicDirectory, "MovieBox" + str2 + str);
    }

    public final Uri n(ContentResolver contentResolver, String str, String str2, a aVar) {
        Uri uri;
        String str3;
        ContentResolver contentResolver2 = contentResolver;
        String str4 = str;
        String str5 = str2;
        a aVar2 = aVar;
        Intrinsics.h(contentResolver2, "<this>");
        Intrinsics.h(str4, "fileName");
        ContentValues contentValues = new ContentValues();
        String k11 = f56571a.k(str4);
        if (k11 != null) {
            contentValues.put("mime_type", k11);
        }
        long currentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        contentValues.put("date_added", Long.valueOf(currentTimeMillis));
        contentValues.put("date_modified", Long.valueOf(currentTimeMillis));
        int i11 = 1;
        if (Build.VERSION.SDK_INT >= 29) {
            if (str5 != null) {
                str3 = f56572b + "/" + str5;
            } else {
                str3 = f56572b;
            }
            contentValues.put("_display_name", str4);
            contentValues.put("relative_path", str3);
            contentValues.put("is_pending", 1);
            uri = MediaStore.Images.Media.getContentUri("external_primary");
            Intrinsics.g(uri, "getContentUri(...)");
        } else {
            File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(f56572b);
            if (str5 != null) {
                externalStoragePublicDirectory = new File(externalStoragePublicDirectory, str5);
            }
            if (externalStoragePublicDirectory.exists() || externalStoragePublicDirectory.mkdirs()) {
                File file = new File(externalStoragePublicDirectory, str4);
                String x10 = FilesKt.x(file);
                String w11 = FilesKt.w(file);
                String absolutePath = file.getAbsolutePath();
                Intrinsics.g(absolutePath, "getAbsolutePath(...)");
                Uri p11 = p(contentResolver2, absolutePath);
                while (p11 != null) {
                    int i12 = i11 + 1;
                    File file2 = new File(externalStoragePublicDirectory, x10 + "(" + i11 + ")." + w11);
                    String absolutePath2 = file2.getAbsolutePath();
                    Intrinsics.g(absolutePath2, "getAbsolutePath(...)");
                    Uri p12 = p(contentResolver2, absolutePath2);
                    i11 = i12;
                    file = file2;
                    p11 = p12;
                }
                contentValues.put("_display_name", file.getName());
                String absolutePath3 = file.getAbsolutePath();
                a.C0299a.v(lg.a.f27369a, "FileHelper", "save file: " + absolutePath3, false, 4, (Object) null);
                contentValues.put("_data", absolutePath3);
                if (aVar2 != null) {
                    aVar2.b(file);
                }
                uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                Intrinsics.g(uri, "EXTERNAL_CONTENT_URI");
            } else {
                a.C0299a.f(lg.a.f27369a, "FileHelper", "save: error: can't create Pictures directory", false, 4, (Object) null);
                return null;
            }
        }
        try {
            return contentResolver2.insert(uri, contentValues);
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void r(AppCompatActivity appCompatActivity, Bitmap bitmap, String str, Function2 function2) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(str, "fileName");
        if (bitmap != null) {
            d(appCompatActivity, new a(appCompatActivity, str, bitmap, function2));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0054, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0055, code lost:
        kotlin.io.CloseableKt.a(r2, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0058, code lost:
        throw r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.net.Uri t(android.graphics.Bitmap r11, android.content.Context r12, java.lang.String r13, java.lang.String r14, int r15) {
        /*
            r10 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.h(r11, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.h(r12, r0)
            java.lang.String r0 = "fileName"
            kotlin.jvm.internal.Intrinsics.h(r13, r0)
            java.lang.String r0 = "relativePath"
            kotlin.jvm.internal.Intrinsics.h(r14, r0)
            android.content.ContentResolver r0 = r12.getContentResolver()
            com.transsion.ninegridview.helper.FileHelper$a r1 = new com.transsion.ninegridview.helper.FileHelper$a
            r2 = 1
            r3 = 0
            r1.<init>(r3, r2, r3)
            kotlin.jvm.internal.Intrinsics.e(r0)
            android.net.Uri r14 = r10.n(r0, r13, r14, r1)
            if (r14 != 0) goto L_0x0035
            lg.a$a r4 = lg.a.f27369a
            r8 = 4
            r9 = 0
            java.lang.String r5 = "FileHelper"
            java.lang.String r6 = "insert: error: uri == null"
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)
            return r3
        L_0x0035:
            java.io.OutputStream r2 = r10.o(r14, r0)
            if (r2 != 0) goto L_0x003c
            return r3
        L_0x003c:
            com.transsion.ninegridview.helper.FileHelper r4 = f56571a     // Catch:{ all -> 0x0052 }
            android.graphics.Bitmap$CompressFormat r13 = r4.i(r13)     // Catch:{ all -> 0x0052 }
            r11.compress(r13, r15, r2)     // Catch:{ all -> 0x0052 }
            java.io.File r11 = r1.a()     // Catch:{ all -> 0x0052 }
            r4.h(r14, r12, r0, r11)     // Catch:{ all -> 0x0052 }
            kotlin.Unit r11 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0052 }
            kotlin.io.CloseableKt.a(r2, r3)
            return r14
        L_0x0052:
            r11 = move-exception
            throw r11     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r12 = move-exception
            kotlin.io.CloseableKt.a(r2, r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ninegridview.helper.FileHelper.t(android.graphics.Bitmap, android.content.Context, java.lang.String, java.lang.String, int):android.net.Uri");
    }
}
