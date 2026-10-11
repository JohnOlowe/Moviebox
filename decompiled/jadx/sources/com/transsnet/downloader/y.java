package com.transsnet.downloader;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.baseui.R$string;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lj.b;

/* compiled from: source */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public static final y f72193a = new y();

    private y() {
    }

    private final String b(String str) {
        try {
            if (new File(str).exists()) {
                a.f27369a.c("resource_save", "是否有相同文件，exists = true", true);
                String str2 = "." + StringsKt.f1(StringsKt.h1(str, UrlUtils.QUESTION_MARK, (String) null, 2, (Object) null), ".", (String) null, 2, (Object) null);
                String str3 = "_" + new SimpleDateFormat("yyMMddHHmmss").format(Long.valueOf(System.currentTimeMillis())) + str2;
                a.f27369a.c("resource_save", "有相同文件，加个后缀下载, fileSuffix = " + str2 + ", newFileSuffix = " + str3, true);
                return StringsKt.Q(str, str2, str3, false, 4, (Object) null);
            }
            a.f27369a.c("resource_save", "是否有相同文件，exists = false", true);
            return str;
        } catch (Throwable th2) {
            a.f27369a.c("resource_save", "是否有相同文件，报错， = " + th2, true);
            th2.printStackTrace();
        }
    }

    private final void c(Context context, ContentResolver contentResolver, File file, Uri uri, Function2 function2) {
        if (Build.VERSION.SDK_INT >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) {
            Intrinsics.e(uri);
            OutputStream openOutputStream = contentResolver.openOutputStream(uri);
            FileInputStream fileInputStream = new FileInputStream(file);
            long length = file.length();
            byte[] bArr = new byte[65536];
            long j11 = 0;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                if (openOutputStream != null) {
                    openOutputStream.write(bArr, 0, read);
                }
                j11 += (long) read;
                function2.invoke(Long.valueOf(j11), Long.valueOf(length));
            }
            fileInputStream.close();
            if (openOutputStream != null) {
                openOutputStream.close();
            }
        }
    }

    private final List f(Context context) {
        ArrayList<String> arrayList = new ArrayList<>();
        Set<String> a11 = MediaStore.getExternalVolumeNames(context);
        Intrinsics.g(a11, "getExternalVolumeNames(...)");
        for (String str : a11) {
            if (!Intrinsics.c(str, "external_primary")) {
                Intrinsics.e(str);
                arrayList.add(0, str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (String a12 : arrayList) {
            Uri a13 = MediaStore.Downloads.getContentUri(a12);
            Intrinsics.g(a13, "getContentUri(...)");
            arrayList2.add(a13);
        }
        return arrayList2;
    }

    private final boolean j(Context context, String str, String str2, Function2 function2, Function1 function1) {
        Function1 function12 = function1;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            String Q = StringsKt.Q(str, str2, b.f62524a.a(), false, 4, (Object) null);
            try {
                String b11 = b(Q);
                a.C0299a aVar = a.f27369a;
                aVar.c("resource_save", "saveVideoToAlbumAfterQ targetPath = " + Q + ", beforeRootPath = " + str2, true);
                String f12 = StringsKt.f1(b11, "/", (String) null, 2, (Object) null);
                if (function12 != null) {
                    function12.invoke(b11);
                }
                File file = new File(str);
                ContentValues h11 = h(context, file, f12, System.currentTimeMillis());
                Uri insert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, h11);
                Intrinsics.e(contentResolver);
                c(context, contentResolver, file, insert, function2);
                h11.clear();
                h11.put("is_pending", 0);
                ContentResolver contentResolver2 = context.getContentResolver();
                Intrinsics.e(insert);
                contentResolver2.update(insert, h11, (String) null, (String[]) null);
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", insert));
                return true;
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
                a.C0299a aVar2 = a.f27369a;
                aVar2.i("resource_save", "saveVideoToAlbumAfterQ error = " + th, true);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            th.printStackTrace();
            a.C0299a aVar22 = a.f27369a;
            aVar22.i("resource_save", "saveVideoToAlbumAfterQ error = " + th, true);
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b6 A[SYNTHETIC, Splitter:B:22:0x00b6] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d0 A[Catch:{ Exception -> 0x00ca, all -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d6 A[Catch:{ Exception -> 0x00ca, all -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e4 A[Catch:{ Exception -> 0x00ca, all -> 0x00c5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00ec A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ed A[SYNTHETIC, Splitter:B:38:0x00ed] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0160 A[SYNTHETIC, Splitter:B:64:0x0160] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0168 A[Catch:{ all -> 0x0164 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0174 A[SYNTHETIC, Splitter:B:74:0x0174] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x017c A[Catch:{ all -> 0x0178 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean k(android.content.Context r17, java.lang.String r18, kotlin.jvm.functions.Function2 r19, kotlin.jvm.functions.Function1 r20) {
        /*
            r16 = this;
            r1 = r17
            r2 = r18
            r0 = r20
            java.lang.String r3 = android.os.Environment.DIRECTORY_DCIM
            java.io.File r3 = android.os.Environment.getExternalStoragePublicDirectory(r3)
            java.io.File r4 = new java.io.File
            r4.<init>(r2)
            java.lang.String r5 = "content"
            r6 = 0
            r7 = 2
            r8 = 0
            boolean r5 = kotlin.text.StringsKt.W(r2, r5, r6, r7, r8)
            if (r5 == 0) goto L_0x0023
            java.lang.String r9 = "%2F"
            java.lang.String r7 = kotlin.text.StringsKt.f1(r2, r9, r8, r7, r8)
            goto L_0x0027
        L_0x0023:
            java.lang.String r7 = r4.getName()
        L_0x0027:
            java.lang.String r3 = r3.getAbsolutePath()
            java.lang.String r9 = java.io.File.separator
            android.content.res.Resources r10 = r17.getResources()
            int r11 = com.transsion.baseui.R$string.base_app_name
            java.lang.String r10 = r10.getString(r11)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r3)
            r11.append(r9)
            r11.append(r10)
            r11.append(r9)
            r11.append(r7)
            java.lang.String r3 = r11.toString()
            r7 = r16
            java.lang.String r3 = r7.b(r3)
            if (r0 == 0) goto L_0x005a
            r0.invoke(r3)
        L_0x005a:
            java.io.File r9 = new java.io.File
            r9.<init>(r3)
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "saveVideoToAlbumBeforeQ, isUri = "
            r10.append(r11)
            r10.append(r5)
            java.lang.String r11 = ",newPath = "
            r10.append(r11)
            r10.append(r3)
            java.lang.String r3 = r10.toString()
            java.lang.String r10 = "resource_save"
            r11 = 1
            r0.c(r10, r3, r11)
            java.io.File r0 = r9.getParentFile()     // Catch:{ all -> 0x008d }
            if (r0 == 0) goto L_0x008f
            boolean r0 = r0.exists()     // Catch:{ all -> 0x008d }
            if (r0 != r11) goto L_0x008f
            goto L_0x00b2
        L_0x008d:
            r0 = move-exception
            goto L_0x0099
        L_0x008f:
            java.io.File r0 = r9.getParentFile()     // Catch:{ all -> 0x008d }
            if (r0 == 0) goto L_0x00b2
            r0.mkdirs()     // Catch:{ all -> 0x008d }
            goto L_0x00b2
        L_0x0099:
            lg.a$a r3 = lg.a.f27369a
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "saveVideoToAlbumBeforeQ, mkdirs fail, e = "
            r12.append(r13)
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            r3.x(r10, r12, r11)
            r0.printStackTrace()
        L_0x00b2:
            r12 = 0
            if (r5 == 0) goto L_0x00d0
            android.net.Uri r0 = android.net.Uri.parse(r18)     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            k1.a r0 = k1.a.g(r1, r0)     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            if (r0 == 0) goto L_0x00ce
            long r14 = r0.k()     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            goto L_0x00d4
        L_0x00c5:
            r0 = move-exception
            r1 = r0
            r3 = r8
            goto L_0x0172
        L_0x00ca:
            r0 = move-exception
            r3 = r8
            goto L_0x0145
        L_0x00ce:
            r14 = r12
            goto L_0x00d4
        L_0x00d0:
            long r14 = r4.length()     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
        L_0x00d4:
            if (r5 == 0) goto L_0x00e4
            android.content.ContentResolver r0 = r17.getContentResolver()     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            android.net.Uri r2 = android.net.Uri.parse(r18)     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            java.io.InputStream r0 = r0.openInputStream(r2)     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
        L_0x00e2:
            r2 = r0
            goto L_0x00ea
        L_0x00e4:
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x00ca, all -> 0x00c5 }
            goto L_0x00e2
        L_0x00ea:
            if (r2 != 0) goto L_0x00ed
            return r6
        L_0x00ed:
            java.io.BufferedOutputStream r3 = new java.io.BufferedOutputStream     // Catch:{ Exception -> 0x0142, all -> 0x013e }
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ Exception -> 0x0142, all -> 0x013e }
            r0.<init>(r9)     // Catch:{ Exception -> 0x0142, all -> 0x013e }
            r3.<init>(r0)     // Catch:{ Exception -> 0x0142, all -> 0x013e }
            r0 = 65536(0x10000, float:9.1835E-41)
            byte[] r0 = new byte[r0]     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
        L_0x00fb:
            int r4 = r2.read(r0)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            if (r4 <= 0) goto L_0x011b
            r3.write(r0, r6, r4)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            long r4 = (long) r4     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            long r12 = r12 + r4
            java.lang.Long r4 = java.lang.Long.valueOf(r12)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            java.lang.Long r5 = java.lang.Long.valueOf(r14)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            r8 = r19
            r8.invoke(r4, r5)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            goto L_0x00fb
        L_0x0114:
            r0 = move-exception
            r1 = r0
        L_0x0116:
            r8 = r2
            goto L_0x0172
        L_0x0118:
            r0 = move-exception
        L_0x0119:
            r8 = r2
            goto L_0x0145
        L_0x011b:
            java.lang.String r0 = r9.getAbsolutePath()     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            java.lang.String r4 = "video/*"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            com.transsnet.downloader.x r5 = new com.transsnet.downloader.x     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            r5.<init>()     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            android.media.MediaScannerConnection.scanFile(r1, r0, r4, r5)     // Catch:{ Exception -> 0x0118, all -> 0x0114 }
            r2.close()     // Catch:{ all -> 0x0138 }
            r3.close()     // Catch:{ all -> 0x0138 }
            goto L_0x013c
        L_0x0138:
            r0 = move-exception
            r0.printStackTrace()
        L_0x013c:
            r6 = r11
            goto L_0x016f
        L_0x013e:
            r0 = move-exception
            r1 = r0
            r3 = r8
            goto L_0x0116
        L_0x0142:
            r0 = move-exception
            r3 = r8
            goto L_0x0119
        L_0x0145:
            r0.printStackTrace()     // Catch:{ all -> 0x0170 }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x0170 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0170 }
            r2.<init>()     // Catch:{ all -> 0x0170 }
            java.lang.String r4 = "saveVideoToAlbumBeforeQ, save fail, e = "
            r2.append(r4)     // Catch:{ all -> 0x0170 }
            r2.append(r0)     // Catch:{ all -> 0x0170 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0170 }
            r1.i(r10, r0, r11)     // Catch:{ all -> 0x0170 }
            if (r8 == 0) goto L_0x0166
            r8.close()     // Catch:{ all -> 0x0164 }
            goto L_0x0166
        L_0x0164:
            r0 = move-exception
            goto L_0x016c
        L_0x0166:
            if (r3 == 0) goto L_0x016f
            r3.close()     // Catch:{ all -> 0x0164 }
            goto L_0x016f
        L_0x016c:
            r0.printStackTrace()
        L_0x016f:
            return r6
        L_0x0170:
            r0 = move-exception
            r1 = r0
        L_0x0172:
            if (r8 == 0) goto L_0x017a
            r8.close()     // Catch:{ all -> 0x0178 }
            goto L_0x017a
        L_0x0178:
            r0 = move-exception
            goto L_0x0180
        L_0x017a:
            if (r3 == 0) goto L_0x0183
            r3.close()     // Catch:{ all -> 0x0178 }
            goto L_0x0183
        L_0x0180:
            r0.printStackTrace()
        L_0x0183:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.y.k(android.content.Context, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):boolean");
    }

    /* access modifiers changed from: private */
    public static final void l(String str, Uri uri) {
        Intrinsics.h(str, "path");
        Intrinsics.h(uri, "uri");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("saveVideoToAlbum: ");
        sb2.append(str);
        sb2.append(" ");
        sb2.append(uri);
    }

    private final boolean n(Context context, String str, String str2, String str3, Function2 function2, Function1 function1) {
        Function1 function12 = function1;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            String Q = StringsKt.Q(str, str2, str3, false, 4, (Object) null);
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "resource_save", "saveVideoToSDCardAfterQ targetPath = " + Q + ", beforeRootPath = " + str2 + ", targetRootPath = " + str3, false, 4, (Object) null);
            try {
                String b11 = b(Q);
                String f12 = StringsKt.f1(b11, "/", (String) null, 2, (Object) null);
                if (function12 != null) {
                    function12.invoke(b11);
                }
                File file = new File(str);
                ContentValues g11 = g(context, file, f12, System.currentTimeMillis());
                List f11 = f(context);
                if (f11 == null || !(!f11.isEmpty())) {
                    return false;
                }
                Uri insert = contentResolver.insert((Uri) f11.get(0), g11);
                Intrinsics.e(contentResolver);
                c(context, contentResolver, file, insert, function2);
                g11.clear();
                g11.put("is_pending", 0);
                ContentResolver contentResolver2 = context.getContentResolver();
                Intrinsics.e(insert);
                contentResolver2.update(insert, g11, (String) null, (String[]) null);
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", insert));
                return true;
            } catch (Throwable th2) {
                th = th2;
                a.C0299a aVar2 = a.f27369a;
                aVar2.i("resource_save", "saveVideoToSDCardAfterQ error = " + th, true);
                th.printStackTrace();
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            a.C0299a aVar22 = a.f27369a;
            aVar22.i("resource_save", "saveVideoToSDCardAfterQ error = " + th, true);
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c0 A[Catch:{ all -> 0x00a6, all -> 0x00db }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00de A[SYNTHETIC, Splitter:B:37:0x00de] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x011d A[Catch:{ all -> 0x0130 }, LOOP:0: B:47:0x0114->B:49:0x011d, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0132 A[SYNTHETIC, Splitter:B:51:0x0132] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x015c A[SYNTHETIC, Splitter:B:60:0x015c] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0164 A[Catch:{ all -> 0x0160 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean o(android.content.Context r18, java.lang.String r19, java.lang.String r20, kotlin.jvm.functions.Function2 r21, kotlin.jvm.functions.Function1 r22) {
        /*
            r17 = this;
            r1 = r18
            r2 = r19
            r0 = r20
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "videoFile:"
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "resource_save"
            android.util.Log.e(r5, r3)
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            r6 = 1
            r7 = 0
            r8 = 0
            java.lang.String r15 = r3.getName()     // Catch:{ all -> 0x004e }
            kotlin.jvm.internal.Intrinsics.e(r15)     // Catch:{ all -> 0x004e }
            java.lang.String r9 = "%2F"
            r14 = 2
            boolean r9 = kotlin.text.StringsKt.c0(r15, r9, r7, r14, r8)     // Catch:{ all -> 0x004e }
            if (r9 == 0) goto L_0x0054
            java.lang.String r10 = "%2F"
            r13 = 6
            r16 = 0
            r11 = 0
            r12 = 0
            r9 = r15
            r14 = r16
            int r9 = kotlin.text.StringsKt.v0(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x004e }
            int r9 = r9 + 3
            java.lang.String r15 = r15.substring(r9)     // Catch:{ all -> 0x004e }
            java.lang.String r9 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r15, r9)     // Catch:{ all -> 0x004e }
            goto L_0x0054
        L_0x004e:
            r0 = move-exception
            r10 = r17
        L_0x0051:
            r2 = r8
            goto L_0x0141
        L_0x0054:
            java.lang.String r9 = java.io.File.separator     // Catch:{ all -> 0x004e }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x004e }
            r10.<init>()     // Catch:{ all -> 0x004e }
            r10.append(r0)     // Catch:{ all -> 0x004e }
            r10.append(r9)     // Catch:{ all -> 0x004e }
            r10.append(r15)     // Catch:{ all -> 0x004e }
            java.lang.String r9 = r10.toString()     // Catch:{ all -> 0x004e }
            r10 = r17
            java.lang.String r9 = r10.b(r9)     // Catch:{ all -> 0x00db }
            lg.a$a r11 = lg.a.f27369a     // Catch:{ all -> 0x00db }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x00db }
            r12.<init>()     // Catch:{ all -> 0x00db }
            java.lang.String r13 = "targetRootPath = "
            r12.append(r13)     // Catch:{ all -> 0x00db }
            r12.append(r0)     // Catch:{ all -> 0x00db }
            java.lang.String r0 = ", targetPath = "
            r12.append(r0)     // Catch:{ all -> 0x00db }
            r12.append(r15)     // Catch:{ all -> 0x00db }
            java.lang.String r0 = " newPath:"
            r12.append(r0)     // Catch:{ all -> 0x00db }
            r12.append(r9)     // Catch:{ all -> 0x00db }
            java.lang.String r0 = r12.toString()     // Catch:{ all -> 0x00db }
            r11.c(r5, r0, r6)     // Catch:{ all -> 0x00db }
            java.io.File r11 = new java.io.File     // Catch:{ all -> 0x00db }
            r11.<init>(r9)     // Catch:{ all -> 0x00db }
            java.io.File r0 = r11.getParentFile()     // Catch:{ all -> 0x00a6 }
            if (r0 == 0) goto L_0x00a8
            boolean r0 = r0.exists()     // Catch:{ all -> 0x00a6 }
            if (r0 != r6) goto L_0x00a8
            goto L_0x00b5
        L_0x00a6:
            r0 = move-exception
            goto L_0x00b2
        L_0x00a8:
            java.io.File r0 = r11.getParentFile()     // Catch:{ all -> 0x00a6 }
            if (r0 == 0) goto L_0x00b5
            r0.mkdirs()     // Catch:{ all -> 0x00a6 }
            goto L_0x00b5
        L_0x00b2:
            r0.printStackTrace()     // Catch:{ all -> 0x00db }
        L_0x00b5:
            java.lang.String r0 = "content://"
            r9 = 2
            boolean r0 = kotlin.text.StringsKt.W(r2, r0, r7, r9, r8)     // Catch:{ all -> 0x00db }
            r12 = 0
            if (r0 == 0) goto L_0x00de
            android.content.ContentResolver r0 = r18.getContentResolver()     // Catch:{ all -> 0x00db }
            android.net.Uri r3 = android.net.Uri.parse(r19)     // Catch:{ all -> 0x00db }
            java.io.InputStream r3 = r0.openInputStream(r3)     // Catch:{ all -> 0x00db }
            if (r3 == 0) goto L_0x00d9
            int r0 = r3.available()     // Catch:{ all -> 0x00d4 }
            long r14 = (long) r0
            goto L_0x00e9
        L_0x00d4:
            r0 = move-exception
            r2 = r8
        L_0x00d6:
            r8 = r3
            goto L_0x0141
        L_0x00d9:
            r14 = r12
            goto L_0x00e9
        L_0x00db:
            r0 = move-exception
            goto L_0x0051
        L_0x00de:
            com.transsnet.downloader.util.DocumentsUtils r0 = com.transsnet.downloader.util.DocumentsUtils.f71871a     // Catch:{ all -> 0x00db }
            java.io.InputStream r9 = r0.h(r1, r3)     // Catch:{ all -> 0x00db }
            long r14 = r3.length()     // Catch:{ all -> 0x013e }
            r3 = r9
        L_0x00e9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x00d4 }
            r0.<init>()     // Catch:{ all -> 0x00d4 }
            r0.append(r4)     // Catch:{ all -> 0x00d4 }
            r0.append(r2)     // Catch:{ all -> 0x00d4 }
            java.lang.String r2 = "  fileSize:"
            r0.append(r2)     // Catch:{ all -> 0x00d4 }
            r0.append(r14)     // Catch:{ all -> 0x00d4 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00d4 }
            android.util.Log.e(r5, r0)     // Catch:{ all -> 0x00d4 }
            java.io.BufferedOutputStream r2 = new java.io.BufferedOutputStream     // Catch:{ all -> 0x00d4 }
            com.transsnet.downloader.util.DocumentsUtils r0 = com.transsnet.downloader.util.DocumentsUtils.f71871a     // Catch:{ all -> 0x00d4 }
            r4 = r22
            java.io.OutputStream r0 = r0.i(r1, r11, r4)     // Catch:{ all -> 0x00d4 }
            r2.<init>(r0)     // Catch:{ all -> 0x00d4 }
            r0 = 65536(0x10000, float:9.1835E-41)
            byte[] r0 = new byte[r0]     // Catch:{ all -> 0x0130 }
        L_0x0114:
            kotlin.jvm.internal.Intrinsics.e(r3)     // Catch:{ all -> 0x0130 }
            int r1 = r3.read(r0)     // Catch:{ all -> 0x0130 }
            if (r1 <= 0) goto L_0x0132
            r2.write(r0, r7, r1)     // Catch:{ all -> 0x0130 }
            long r8 = (long) r1     // Catch:{ all -> 0x0130 }
            long r12 = r12 + r8
            java.lang.Long r1 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x0130 }
            java.lang.Long r4 = java.lang.Long.valueOf(r14)     // Catch:{ all -> 0x0130 }
            r8 = r21
            r8.invoke(r1, r4)     // Catch:{ all -> 0x0130 }
            goto L_0x0114
        L_0x0130:
            r0 = move-exception
            goto L_0x00d6
        L_0x0132:
            r3.close()     // Catch:{ all -> 0x0139 }
            r2.close()     // Catch:{ all -> 0x0139 }
            goto L_0x016c
        L_0x0139:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x016c
        L_0x013e:
            r0 = move-exception
            r2 = r8
            r8 = r9
        L_0x0141:
            r0.printStackTrace()     // Catch:{ all -> 0x016d }
            lg.a$a r1 = lg.a.f27369a     // Catch:{ all -> 0x016d }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x016d }
            r3.<init>()     // Catch:{ all -> 0x016d }
            java.lang.String r4 = "saveVideoToSDCardBeforeQ, save fail, e = "
            r3.append(r4)     // Catch:{ all -> 0x016d }
            r3.append(r0)     // Catch:{ all -> 0x016d }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x016d }
            r1.x(r5, r0, r6)     // Catch:{ all -> 0x016d }
            if (r8 == 0) goto L_0x0162
            r8.close()     // Catch:{ all -> 0x0160 }
            goto L_0x0162
        L_0x0160:
            r0 = move-exception
            goto L_0x0168
        L_0x0162:
            if (r2 == 0) goto L_0x016b
            r2.close()     // Catch:{ all -> 0x0160 }
            goto L_0x016b
        L_0x0168:
            r0.printStackTrace()
        L_0x016b:
            r6 = r7
        L_0x016c:
            return r6
        L_0x016d:
            r0 = move-exception
            r1 = r0
            if (r8 == 0) goto L_0x0177
            r8.close()     // Catch:{ all -> 0x0175 }
            goto L_0x0177
        L_0x0175:
            r0 = move-exception
            goto L_0x017d
        L_0x0177:
            if (r2 == 0) goto L_0x0180
            r2.close()     // Catch:{ all -> 0x0175 }
            goto L_0x0180
        L_0x017d:
            r0.printStackTrace()
        L_0x0180:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.y.o(android.content.Context, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1):boolean");
    }

    public final boolean d(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "oldPath");
        try {
            ContentResolver contentResolver = context.getContentResolver();
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "resource_save", "deleteAlbumAfterQ oldPath = " + str + "， where = " + "_data=?", false, 4, (Object) null);
            int delete = contentResolver.delete(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, "_data=?", new String[]{str});
            StringBuilder sb2 = new StringBuilder();
            sb2.append("deleteAlbumAfterQ row = ");
            sb2.append(delete);
            aVar.c("resource_save", sb2.toString(), true);
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    public final boolean e(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "oldPath");
        try {
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "resource_save", "deleteSDCardAfterQ oldPath = " + str, false, 4, (Object) null);
            ContentResolver contentResolver = context.getContentResolver();
            List f11 = f(context);
            if (f11 != null && (!f11.isEmpty())) {
                int delete = contentResolver.delete((Uri) f11.get(0), "_data=?", new String[]{str});
                aVar.c("resource_save", "deleteSDCardAfterQ row = " + delete, true);
                return true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return false;
    }

    public final ContentValues g(Context context, File file, String str, long j11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(file, "paramFile");
        Intrinsics.h(str, "newName");
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", b.f62524a.f());
        }
        if (str.length() == 0) {
            str = file.getName();
        }
        contentValues.put(CampaignEx.JSON_KEY_TITLE, str);
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("datetaken", Long.valueOf(j11));
        contentValues.put("date_modified", Long.valueOf(j11));
        contentValues.put("date_added", Long.valueOf(j11));
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }

    public final ContentValues h(Context context, File file, String str, long j11) {
        Intrinsics.h(context, "context");
        Intrinsics.h(file, "paramFile");
        Intrinsics.h(str, "newName");
        ContentValues contentValues = new ContentValues();
        if (Build.VERSION.SDK_INT >= 29) {
            String str2 = Environment.DIRECTORY_DCIM;
            String str3 = File.separator;
            String string = context.getResources().getString(R$string.base_app_name);
            contentValues.put("relative_path", str2 + str3 + string);
        }
        if (str.length() == 0) {
            str = file.getName();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("getVideoContentValues title = ");
        sb2.append(str);
        contentValues.put(CampaignEx.JSON_KEY_TITLE, str);
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", MimeTypes.VIDEO_MP4);
        contentValues.put("datetaken", Long.valueOf(j11));
        contentValues.put("date_modified", Long.valueOf(j11));
        contentValues.put("date_added", Long.valueOf(j11));
        contentValues.put("_size", Long.valueOf(file.length()));
        return contentValues;
    }

    public final boolean i(Context context, String str, String str2, Function2 function2, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "videoFile");
        Intrinsics.h(str2, "beforeRootPath");
        Intrinsics.h(function2, "callback");
        a.C0299a aVar = a.f27369a;
        aVar.c("resource_save", "saveVideoToAlbum() videoFile = [" + str + "]", true);
        if (Build.VERSION.SDK_INT < 29) {
            return k(context, str, function2, function1);
        }
        return j(context, str, str2, function2, function1);
    }

    public final boolean m(Context context, String str, String str2, String str3, Function2 function2, Function1 function1) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "videoFile");
        Intrinsics.h(str2, "beforeRootPath");
        Intrinsics.h(str3, "targetRootPath");
        Intrinsics.h(function2, "callback");
        a.C0299a aVar = a.f27369a;
        aVar.c("resource_save", "saveVideoToSDCard() videoFile = [" + str + "]", true);
        if (Build.VERSION.SDK_INT < 29) {
            return o(context, str, str3, function2, function1);
        }
        return n(context, str, str2, str3, function2, function1);
    }
}
