package com.transsion.compressor.image;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.Log;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: source */
public enum Checker {
    SINGLE;
    
    private static final int IS_JPG_TAG = 3;
    private static final byte[] JPEG_SIGNATURE = null;
    private static final String JPG = ".jpg";

    static {
        JPEG_SIGNATURE = new byte[]{-1, -40, -1};
    }

    private int pack(byte[] bArr, int i11, int i12, boolean z10) {
        int i13;
        if (z10) {
            i11 += i12 - 1;
            i13 = -1;
        } else {
            i13 = 1;
        }
        byte b11 = 0;
        while (true) {
            int i14 = i12 - 1;
            if (i12 <= 0) {
                return b11;
            }
            b11 = (bArr[i11] & 255) | (b11 << 8);
            i11 += i13;
            i12 = i14;
        }
    }

    /* access modifiers changed from: package-private */
    public String extSuffix(d dVar) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(dVar.open(), (Rect) null, options);
            return options.outMimeType.replace("image/", ".");
        } catch (Exception unused) {
            return JPG;
        }
    }

    /* access modifiers changed from: package-private */
    public int getOrientation(InputStream inputStream) {
        return getOrientation(j.g(inputStream));
    }

    /* access modifiers changed from: package-private */
    public boolean isJpg(InputStream inputStream) {
        return isJpg(j.g(inputStream));
    }

    /* access modifiers changed from: package-private */
    public boolean needCompress(int i11, String str) {
        if (i11 > 0) {
            try {
                File file = new File(str);
                if (!file.exists() || file.length() <= (((long) i11) << 10)) {
                    return false;
                }
                return true;
            } catch (Exception e11) {
                j.f(Log.getStackTraceString(e11));
            }
        }
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0060, code lost:
        r8 = 0;
        r1 = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0064, code lost:
        if (r8 <= 8) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0066, code lost:
        r2 = pack(r11, r1, 4, false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006d, code lost:
        if (r2 == 1229531648) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0072, code lost:
        if (r2 == 1296891946) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0074, code lost:
        com.transsion.compressor.image.j.f("Invalid byte order");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0079, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x007a, code lost:
        if (r2 != 1229531648) goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007c, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007e, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x007f, code lost:
        r3 = pack(r11, r1 + 4, 4, r2) + 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0088, code lost:
        if (r3 < 10) goto L_0x00ca;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008a, code lost:
        if (r3 <= r8) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x008d, code lost:
        r1 = r1 + r3;
        r8 = r8 - r3;
        r3 = pack(r11, r1 - 2, 2, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0095, code lost:
        r5 = r3 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0097, code lost:
        if (r3 <= 0) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x009b, code lost:
        if (r8 < 12) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a3, code lost:
        if (pack(r11, r1, 2, r2) != 274) goto L_0x00c4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00a5, code lost:
        r11 = pack(r11, r1 + 8, 2, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00aa, code lost:
        if (r11 == 1) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00ad, code lost:
        if (r11 == 3) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00b0, code lost:
        if (r11 == 6) goto L_0x00bd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00b2, code lost:
        if (r11 == 8) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00b4, code lost:
        com.transsion.compressor.image.j.f("Unsupported orientation");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00b9, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00ba, code lost:
        return 270;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00bd, code lost:
        return 90;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00c0, code lost:
        return 180;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00c3, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00c4, code lost:
        r1 = r1 + 12;
        r8 = r8 - 12;
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00ca, code lost:
        com.transsion.compressor.image.j.f("Invalid offset");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00cf, code lost:
        return 0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int getOrientation(byte[] r11) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L_0x0004
            return r0
        L_0x0004:
            r1 = r0
        L_0x0005:
            int r2 = r1 + 3
            int r3 = r11.length
            r4 = 1
            r5 = 4
            r6 = 8
            r7 = 2
            if (r2 >= r3) goto L_0x0063
            int r2 = r1 + 1
            byte r3 = r11[r1]
            r8 = 255(0xff, float:3.57E-43)
            r3 = r3 & r8
            if (r3 != r8) goto L_0x0060
            byte r3 = r11[r2]
            r3 = r3 & r8
            if (r3 != r8) goto L_0x001f
        L_0x001d:
            r1 = r2
            goto L_0x0005
        L_0x001f:
            int r2 = r1 + 2
            r8 = 216(0xd8, float:3.03E-43)
            if (r3 == r8) goto L_0x001d
            if (r3 != r4) goto L_0x0028
            goto L_0x001d
        L_0x0028:
            r8 = 217(0xd9, float:3.04E-43)
            if (r3 == r8) goto L_0x0060
            r8 = 218(0xda, float:3.05E-43)
            if (r3 != r8) goto L_0x0031
            goto L_0x0060
        L_0x0031:
            int r8 = r10.pack(r11, r2, r7, r0)
            if (r8 < r7) goto L_0x005a
            int r2 = r2 + r8
            int r9 = r11.length
            if (r2 <= r9) goto L_0x003c
            goto L_0x005a
        L_0x003c:
            r9 = 225(0xe1, float:3.15E-43)
            if (r3 != r9) goto L_0x001d
            if (r8 < r6) goto L_0x001d
            int r3 = r1 + 4
            int r3 = r10.pack(r11, r3, r5, r0)
            r9 = 1165519206(0x45786966, float:3974.5874)
            if (r3 != r9) goto L_0x001d
            int r3 = r1 + 8
            int r3 = r10.pack(r11, r3, r7, r0)
            if (r3 != 0) goto L_0x001d
            int r1 = r1 + 10
            int r8 = r8 + -8
            goto L_0x0064
        L_0x005a:
            java.lang.String r11 = "Invalid length"
            com.transsion.compressor.image.j.f(r11)
            return r0
        L_0x0060:
            r8 = r0
            r1 = r2
            goto L_0x0064
        L_0x0063:
            r8 = r0
        L_0x0064:
            if (r8 <= r6) goto L_0x00cf
            int r2 = r10.pack(r11, r1, r5, r0)
            r3 = 1229531648(0x49492a00, float:823968.0)
            if (r2 == r3) goto L_0x007a
            r9 = 1296891946(0x4d4d002a, float:2.1495875E8)
            if (r2 == r9) goto L_0x007a
            java.lang.String r11 = "Invalid byte order"
            com.transsion.compressor.image.j.f(r11)
            return r0
        L_0x007a:
            if (r2 != r3) goto L_0x007e
            r2 = r4
            goto L_0x007f
        L_0x007e:
            r2 = r0
        L_0x007f:
            int r3 = r1 + 4
            int r3 = r10.pack(r11, r3, r5, r2)
            int r3 = r3 + r7
            r5 = 10
            if (r3 < r5) goto L_0x00ca
            if (r3 <= r8) goto L_0x008d
            goto L_0x00ca
        L_0x008d:
            int r1 = r1 + r3
            int r8 = r8 - r3
            int r3 = r1 + -2
            int r3 = r10.pack(r11, r3, r7, r2)
        L_0x0095:
            int r5 = r3 + -1
            if (r3 <= 0) goto L_0x00cf
            r3 = 12
            if (r8 < r3) goto L_0x00cf
            int r3 = r10.pack(r11, r1, r7, r2)
            r9 = 274(0x112, float:3.84E-43)
            if (r3 != r9) goto L_0x00c4
            int r1 = r1 + r6
            int r11 = r10.pack(r11, r1, r7, r2)
            if (r11 == r4) goto L_0x00c3
            r1 = 3
            if (r11 == r1) goto L_0x00c0
            r1 = 6
            if (r11 == r1) goto L_0x00bd
            if (r11 == r6) goto L_0x00ba
            java.lang.String r11 = "Unsupported orientation"
            com.transsion.compressor.image.j.f(r11)
            return r0
        L_0x00ba:
            r11 = 270(0x10e, float:3.78E-43)
            return r11
        L_0x00bd:
            r11 = 90
            return r11
        L_0x00c0:
            r11 = 180(0xb4, float:2.52E-43)
            return r11
        L_0x00c3:
            return r0
        L_0x00c4:
            int r1 = r1 + 12
            int r8 = r8 + -12
            r3 = r5
            goto L_0x0095
        L_0x00ca:
            java.lang.String r11 = "Invalid offset"
            com.transsion.compressor.image.j.f(r11)
        L_0x00cf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.compressor.image.Checker.getOrientation(byte[]):int");
    }

    private boolean isJpg(byte[] bArr) {
        if (bArr == null || bArr.length < 3) {
            return false;
        }
        return Arrays.equals(JPEG_SIGNATURE, new byte[]{bArr[0], bArr[1], bArr[2]});
    }
}
