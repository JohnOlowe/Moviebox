package com.transsion.compressor.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.io.File;

/* compiled from: source */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final File f53177a;

    /* renamed from: b  reason: collision with root package name */
    private final d f53178b;

    /* renamed from: c  reason: collision with root package name */
    private int f53179c;

    /* renamed from: d  reason: collision with root package name */
    private int f53180d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f53181e;

    b(d dVar, File file, boolean z10) {
        this.f53177a = file;
        this.f53178b = dVar;
        this.f53181e = z10;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        options.inSampleSize = 1;
        BitmapFactory.decodeStream(dVar.open(), (Rect) null, options);
        this.f53179c = options.outWidth;
        this.f53180d = options.outHeight;
    }

    private int b() {
        int i11 = this.f53179c;
        if (i11 % 2 == 1) {
            i11++;
        }
        this.f53179c = i11;
        int i12 = this.f53180d;
        if (i12 % 2 == 1) {
            i12++;
        }
        this.f53180d = i12;
        int max = Math.max(i11, i12);
        float min = ((float) Math.min(this.f53179c, this.f53180d)) / ((float) max);
        if (min > 1.0f || ((double) min) <= 0.5625d) {
            double d11 = (double) min;
            if (d11 > 0.5625d || d11 <= 0.5d) {
                return (int) Math.ceil(((double) max) / (1280.0d / d11));
            }
            int i13 = max / 1280;
            if (i13 == 0) {
                return 1;
            }
            return i13;
        } else if (max < 1664) {
            return 1;
        } else {
            if (max < 4990) {
                return 2;
            }
            if (max <= 4990 || max >= 10240) {
                return max / 1280;
            }
            return 4;
        }
    }

    private Bitmap c(Bitmap bitmap, int i11) {
        Matrix matrix = new Matrix();
        matrix.postRotate((float) i11);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0063  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.io.File a() {
        /*
            r6 = this;
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options
            r0.<init>()
            int r1 = r6.b()
            r0.inSampleSize = r1
            com.transsion.compressor.image.d r1 = r6.f53178b
            java.io.InputStream r1 = r1.open()
            r2 = 0
            android.graphics.Bitmap r0 = android.graphics.BitmapFactory.decodeStream(r1, r2, r0)
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            com.transsion.compressor.image.Checker r3 = com.transsion.compressor.image.Checker.SINGLE
            com.transsion.compressor.image.d r4 = r6.f53178b
            java.io.InputStream r4 = r4.open()
            boolean r4 = r3.isJpg((java.io.InputStream) r4)
            if (r4 == 0) goto L_0x0037
            com.transsion.compressor.image.d r4 = r6.f53178b
            java.io.InputStream r4 = r4.open()
            int r3 = r3.getOrientation((java.io.InputStream) r4)
            android.graphics.Bitmap r0 = r6.c(r0, r3)
        L_0x0037:
            android.graphics.Bitmap$CompressFormat r3 = android.graphics.Bitmap.CompressFormat.WEBP
            r4 = 70
            r0.compress(r3, r4, r1)
            r0.recycle()
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch:{ all -> 0x005d }
            java.io.File r3 = r6.f53177a     // Catch:{ all -> 0x005d }
            r0.<init>(r3)     // Catch:{ all -> 0x005d }
            byte[] r2 = r1.toByteArray()     // Catch:{ all -> 0x005b }
            r0.write(r2)     // Catch:{ all -> 0x005b }
            r0.flush()     // Catch:{ all -> 0x005b }
            r0.close()
            r1.close()
            java.io.File r0 = r6.f53177a
            return r0
        L_0x005b:
            r2 = move-exception
            goto L_0x0061
        L_0x005d:
            r0 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
        L_0x0061:
            if (r0 == 0) goto L_0x0066
            r0.close()
        L_0x0066:
            r1.close()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.compressor.image.b.a():java.io.File");
    }
}
