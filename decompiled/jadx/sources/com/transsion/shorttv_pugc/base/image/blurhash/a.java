package com.transsion.shorttv_pugc.base.image.blurhash;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f65977a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final HashMap f65978b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final HashMap f65979c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private static final Map f65980d;

    static {
        Iterable o11 = CollectionsKt.o('0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '#', '$', '%', '*', '+', ',', '-', '.', ':', ';', '=', '?', '@', '[', ']', '^', '_', '{', '|', '}', '~');
        ArrayList arrayList = new ArrayList(CollectionsKt.v(o11, 10));
        int i11 = 0;
        for (Object next : o11) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            Character ch2 = (Character) next;
            ch2.charValue();
            arrayList.add(TuplesKt.a(ch2, Integer.valueOf(i11)));
            i11 = i12;
        }
        f65980d = MapsKt.s(arrayList);
    }

    private a() {
    }

    private final Bitmap a(int i11, int i12, int i13, int i14, float[][] fArr, boolean z10) {
        boolean z11;
        boolean z12;
        int i15 = i11;
        int i16 = i12;
        int i17 = i13;
        int i18 = i14;
        int[] iArr = new int[(i15 * i16)];
        if (!z10 || !f65978b.containsKey(Integer.valueOf(i15 * i17))) {
            z11 = true;
        } else {
            z11 = false;
        }
        double[] f11 = f(z11, i15, i17);
        if (!z10 || !f65979c.containsKey(Integer.valueOf(i16 * i18))) {
            z12 = true;
        } else {
            z12 = false;
        }
        double[] g11 = g(z12, i16, i18);
        int i19 = 0;
        while (i19 < i16) {
            int i20 = 0;
            while (i20 < i15) {
                float f12 = 0.0f;
                float f13 = 0.0f;
                float f14 = 0.0f;
                int i21 = 0;
                while (i21 < i18) {
                    float f15 = f12;
                    float f16 = f13;
                    float f17 = f14;
                    int i22 = 0;
                    while (i22 < i17) {
                        int i23 = i22;
                        int i24 = i21;
                        int i25 = i20;
                        boolean z13 = z12;
                        i19 = i19;
                        float h11 = (float) (h(g11, z13, i24, i14, i19, i12) * h(f11, z11, i23, i13, i25, i11));
                        float[] fArr2 = fArr[(i24 * i17) + i23];
                        f15 += fArr2[0] * h11;
                        f16 += fArr2[1] * h11;
                        f17 += fArr2[2] * h11;
                        i22 = i23 + 1;
                        i21 = i24;
                        i20 = i25;
                        z12 = z13;
                    }
                    int i26 = i20;
                    int i27 = i19;
                    boolean z14 = z12;
                    i21++;
                    f12 = f15;
                    f13 = f16;
                    f14 = f17;
                }
                int i28 = i20;
                boolean z15 = z12;
                iArr[i28 + (i15 * i19)] = Color.rgb(i(f12), i(f13), i(f14));
                i20 = i28 + 1;
            }
            boolean z16 = z12;
            i19++;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, i15, i16, Bitmap.Config.ARGB_8888);
        Intrinsics.g(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    private final int c(String str, int i11, int i12) {
        int i13;
        int i14 = 0;
        while (i11 < i12) {
            Integer num = (Integer) f65980d.get(Character.valueOf(str.charAt(i11)));
            if (num != null) {
                i13 = num.intValue();
            } else {
                i13 = -1;
            }
            if (i13 != -1) {
                i14 = (i14 * 83) + i13;
            }
            i11++;
        }
        return i14;
    }

    private final float[] d(int i11, float f11) {
        return new float[]{j(((float) ((i11 / 361) - 9)) / 9.0f) * f11, j(((float) (((i11 / 19) % 19) - 9)) / 9.0f) * f11, j(((float) ((i11 % 19) - 9)) / 9.0f) * f11};
    }

    private final float[] e(int i11) {
        return new float[]{k(i11 >> 16), k((i11 >> 8) & 255), k(i11 & 255)};
    }

    private final double[] f(boolean z10, int i11, int i12) {
        if (z10) {
            int i13 = i11 * i12;
            double[] dArr = new double[i13];
            f65978b.put(Integer.valueOf(i13), dArr);
            return dArr;
        }
        Object obj = f65978b.get(Integer.valueOf(i11 * i12));
        Intrinsics.e(obj);
        return (double[]) obj;
    }

    private final double[] g(boolean z10, int i11, int i12) {
        if (z10) {
            int i13 = i11 * i12;
            double[] dArr = new double[i13];
            f65979c.put(Integer.valueOf(i13), dArr);
            return dArr;
        }
        Object obj = f65979c.get(Integer.valueOf(i11 * i12));
        Intrinsics.e(obj);
        return (double[]) obj;
    }

    private final double h(double[] dArr, boolean z10, int i11, int i12, int i13, int i14) {
        if (z10) {
            dArr[(i12 * i13) + i11] = Math.cos(((((double) i13) * 3.141592653589793d) * ((double) i11)) / ((double) i14));
        }
        return dArr[i11 + (i12 * i13)];
    }

    private final int i(float f11) {
        float pow;
        float f12;
        float l11 = RangesKt.l(f11, 0.0f, 1.0f);
        if (l11 <= 0.0031308f) {
            pow = l11 * 12.92f;
            f12 = 255.0f;
        } else {
            pow = (((float) Math.pow((double) l11, (double) 0.41666666f)) * 1.055f) - 0.055f;
            f12 = (float) 255;
        }
        return (int) ((pow * f12) + 0.5f);
    }

    private final float j(float f11) {
        return Math.copySign((float) Math.pow((double) f11, (double) 2.0f), f11);
    }

    private final float k(int i11) {
        float f11 = ((float) i11) / 255.0f;
        if (f11 <= 0.04045f) {
            return f11 / 12.92f;
        }
        return (float) Math.pow((double) ((f11 + 0.055f) / 1.055f), (double) 2.4f);
    }

    public final Bitmap b(String str, int i11, int i12, float f11, boolean z10) {
        float[] fArr;
        if (str == null || str.length() < 6) {
            return null;
        }
        int c11 = c(str, 0, 1);
        int i13 = (c11 % 9) + 1;
        int i14 = (c11 / 9) + 1;
        if (str.length() != (i13 * 2 * i14) + 4) {
            return null;
        }
        float c12 = ((float) (c(str, 1, 2) + 1)) / 166.0f;
        int i15 = i13 * i14;
        float[][] fArr2 = new float[i15][];
        for (int i16 = 0; i16 < i15; i16++) {
            if (i16 == 0) {
                a aVar = f65977a;
                fArr = aVar.e(aVar.c(str, 2, 6));
            } else {
                int i17 = i16 * 2;
                a aVar2 = f65977a;
                fArr = aVar2.d(aVar2.c(str, i17 + 4, i17 + 6), c12 * f11);
            }
            fArr2[i16] = fArr;
        }
        return a(i11, i12, i13, i14, fArr2, z10);
    }
}
