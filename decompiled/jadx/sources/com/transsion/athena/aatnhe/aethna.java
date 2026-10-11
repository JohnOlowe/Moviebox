package com.transsion.athena.aatnhe;

import java.util.HashMap;
import java.util.Map;

/* compiled from: source */
public class aethna {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f51844a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: b  reason: collision with root package name */
    private static final Map<Character, Integer> f51845b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private long f51846c = 0;

    /* renamed from: d  reason: collision with root package name */
    private byte f51847d = 0;

    static {
        for (int i11 = 0; i11 < 32; i11++) {
            f51845b.put(Character.valueOf(f51844a[i11]), Integer.valueOf(i11));
        }
    }

    private aethna(double d11, double d12, int i11) {
        int min = Math.min(i11, 64);
        double[] dArr = {-90.0d, 90.0d};
        double[] dArr2 = {-180.0d, 180.0d};
        boolean z10 = true;
        while (this.f51847d < min) {
            if (z10) {
                a(d12, dArr2);
            } else {
                a(d11, dArr);
            }
            z10 = !z10;
        }
        this.f51846c <<= 64 - min;
    }

    public static aethna a(double d11, double d12, int i11) {
        if (i11 <= 12) {
            int i12 = i11 * 5;
            return new aethna(d11, d12, i12 <= 60 ? i12 : 60);
        }
        throw new IllegalArgumentException("A geohash can only be 12 character long.");
    }

    private void a(double d11, double[] dArr) {
        double d12 = (dArr[0] + dArr[1]) / 2.0d;
        if (d11 >= d12) {
            this.f51847d = (byte) (this.f51847d + 1);
            this.f51846c = (this.f51846c << 1) | 1;
            dArr[0] = d12;
            return;
        }
        this.f51847d = (byte) (this.f51847d + 1);
        this.f51846c <<= 1;
        dArr[1] = d12;
    }

    public String a() {
        if (this.f51847d % 5 == 0) {
            StringBuilder sb2 = new StringBuilder();
            long j11 = this.f51846c;
            int ceil = (int) Math.ceil(((double) this.f51847d) / 5.0d);
            for (int i11 = 0; i11 < ceil; i11++) {
                sb2.append(f51844a[(int) ((-576460752303423488L & j11) >>> 59)]);
                j11 <<= 5;
            }
            return sb2.toString();
        }
        throw new IllegalStateException("Cannot convert a geohash to base32 if the precision is not a multiple of 5.");
    }
}
