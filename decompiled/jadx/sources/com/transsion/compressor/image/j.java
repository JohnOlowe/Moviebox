package com.transsion.compressor.image;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* compiled from: source */
public abstract class j {
    public static int[] a(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        return new int[]{options.outWidth, options.outHeight};
    }

    private static boolean b(File file) {
        boolean z10 = true;
        if (file == null || file.exists()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists()) {
            return b(parentFile);
        }
        if (!file.mkdirs() && !file.exists()) {
            z10 = false;
        }
        if (!z10) {
            Log.e("FileUtil", "createFileDir fail " + file);
        }
        return z10;
    }

    public static void c(File file) {
        b(file);
        if (file.exists() && file.isDirectory()) {
            file.delete();
        }
        if (!file.exists()) {
            try {
                if (!file.createNewFile()) {
                    f("create file failure --> file.path = " + file.getAbsolutePath());
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public static void d(File file) {
        File[] listFiles;
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2 != null) {
                    if (file2.isFile()) {
                        file2.delete();
                    } else if (file2.isDirectory()) {
                        d(file2);
                    }
                }
            }
        }
    }

    public static File e(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            File file = new File(externalCacheDir, "tran_disk_cache");
            if (file.mkdirs() || (file.exists() && file.isDirectory())) {
                return file;
            }
            return null;
        }
        f("default disk cache dir is null");
        return null;
    }

    public static void f(String str) {
        if (Log.isLoggable("tran_c", 5)) {
            Log.w("tran_c", str);
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:15|16|17|18|19) */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0029, code lost:
        return new byte[0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x002d, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001a, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0024 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] g(java.io.InputStream r6) {
        /*
            r0 = 0
            if (r6 != 0) goto L_0x0006
            byte[] r6 = new byte[r0]
            return r6
        L_0x0006:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r2 = 4096(0x1000, float:5.74E-42)
            byte[] r3 = new byte[r2]
        L_0x000f:
            int r4 = r6.read(r3, r0, r2)     // Catch:{ Exception -> 0x0024 }
            r5 = -1
            if (r4 == r5) goto L_0x001c
            r1.write(r3, r0, r4)     // Catch:{ Exception -> 0x0024 }
            goto L_0x000f
        L_0x001a:
            r6 = move-exception
            goto L_0x002a
        L_0x001c:
            r1.close()     // Catch:{ IOException -> 0x001f }
        L_0x001f:
            byte[] r6 = r1.toByteArray()
            return r6
        L_0x0024:
            byte[] r6 = new byte[r0]     // Catch:{ all -> 0x001a }
            r1.close()     // Catch:{ IOException -> 0x0029 }
        L_0x0029:
            return r6
        L_0x002a:
            r1.close()     // Catch:{ IOException -> 0x002d }
        L_0x002d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.compressor.image.j.g(java.io.InputStream):byte[]");
    }
}
