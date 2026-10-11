/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import com.transsion.compressor.image.Checker;
import com.transsion.compressor.image.d;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class b {
    private final File a;
    private final d b;
    private int c;
    private int d;
    private final boolean e;

    b(d d9, File object, boolean bl) {
        int n8;
        this.a = object;
        this.b = d9;
        this.e = bl;
        object = new BitmapFactory.Options();
        ((BitmapFactory.Options)object).inJustDecodeBounds = bl = true;
        ((BitmapFactory.Options)object).inSampleSize = bl ? 1 : 0;
        BitmapFactory.decodeStream(d9.open(), null, (BitmapFactory.Options)object);
        this.c = n8 = ((BitmapFactory.Options)object).outWidth;
        this.d = n8 = ((BitmapFactory.Options)object).outHeight;
    }

    private int b() {
        double d9;
        double d10;
        double d11;
        double d12;
        int n8 = this.c;
        int n9 = n8 % 2;
        int n10 = 1;
        if (n9 == n10) {
            ++n8;
        }
        this.c = n8;
        n9 = this.d;
        int n11 = n9 % 2;
        if (n11 == n10) {
            ++n9;
        }
        this.d = n9;
        n8 = Math.max(n8, n9);
        n9 = this.c;
        n11 = this.d;
        n9 = Math.min(n9, n11);
        float f9 = n9;
        float f10 = n8;
        f9 /= f10;
        f10 = 1.0f;
        n11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        double d13 = 0.5625;
        if (n11 <= 0 && (n11 = (int)((d12 = (d11 = (double)f9) - d13) == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1))) > 0) {
            n9 = 1664;
            f9 = 2.332E-42f;
            if (n8 < n9) {
                return n10;
            }
            n9 = 4990;
            f9 = 6.992E-42f;
            if (n8 < n9) {
                return 2;
            }
            if (n8 > n9) {
                n9 = 10240;
                f9 = 1.4349E-41f;
                if (n8 < n9) {
                    return 4;
                }
            }
            return n8 / 1280;
        }
        d11 = f9;
        double d14 = d11 - d13;
        n9 = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
        if (n9 <= 0 && (n9 = (int)((d10 = d11 - (d9 = 0.5)) == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1))) > 0) {
            if ((n8 /= 1280) != 0) {
                n10 = n8;
            }
            return n10;
        }
        double d15 = n8;
        double d16 = 1280.0 / d11;
        return (int)Math.ceil(d15 / d16);
    }

    private Bitmap c(Bitmap bitmap2, int n8) {
        Matrix matrix = new Matrix();
        float f9 = n8;
        matrix.postRotate(f9);
        int n9 = bitmap2.getWidth();
        int n10 = bitmap2.getHeight();
        return Bitmap.createBitmap(bitmap2, 0, 0, n9, n10, matrix, true);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    File a() {
        void var4_7;
        Closeable closeable;
        Object object;
        block6: {
            int n8;
            object = new BitmapFactory.Options();
            ((BitmapFactory.Options)object).inSampleSize = n8 = this.b();
            closeable = this.b.open();
            byte[] byArray = null;
            object = BitmapFactory.decodeStream((InputStream)closeable, null, (BitmapFactory.Options)object);
            closeable = new ByteArrayOutputStream();
            Object object2 = Checker.SINGLE;
            InputStream inputStream = this.b.open();
            boolean n9 = ((Checker)((Object)object2)).isJpg(inputStream);
            if (n9) {
                inputStream = this.b.open();
                int n10 = ((Checker)((Object)object2)).getOrientation(inputStream);
                object = this.c((Bitmap)object, n10);
            }
            object2 = Bitmap.CompressFormat.WEBP;
            int n11 = 70;
            ((Bitmap)object).compress((Bitmap.CompressFormat)((Object)object2), n11, (OutputStream)closeable);
            ((Bitmap)object).recycle();
            try {
                object2 = this.a;
                object = new FileOutputStream((File)object2);
            }
            catch (Throwable throwable) {
                object = null;
                break block6;
            }
            try {
                byArray = ((ByteArrayOutputStream)closeable).toByteArray();
                ((FileOutputStream)object).write(byArray);
                ((OutputStream)object).flush();
            }
            catch (Throwable throwable) {
                break block6;
            }
            ((FileOutputStream)object).close();
            ((ByteArrayOutputStream)closeable).close();
            return this.a;
        }
        if (object != null) {
            ((FileOutputStream)object).close();
        }
        ((ByteArrayOutputStream)closeable).close();
        throw var4_7;
    }
}

