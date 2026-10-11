package com.transsion.json;

import java.util.Arrays;

/* compiled from: source */
public class r {

    /* renamed from: a  reason: collision with root package name */
    final String[] f1926a;

    /* renamed from: b  reason: collision with root package name */
    boolean f1927b = false;

    /* renamed from: c  reason: collision with root package name */
    boolean f1928c = true;

    public r(String str, boolean z10) {
        boolean z11 = false;
        this.f1926a = str.split("\\.");
        this.f1927b = str.indexOf(42) >= 0 ? true : z11;
        this.f1928c = z10;
    }

    public boolean a() {
        return this.f1928c;
    }

    public boolean b(q qVar) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < qVar.c()) {
            String str = (String) qVar.b().get(i11);
            String[] strArr = this.f1926a;
            if (i12 >= strArr.length || !strArr[i12].equals("*")) {
                String[] strArr2 = this.f1926a;
                if (i12 >= strArr2.length || !strArr2[i12].equals(str)) {
                    int i13 = i12 - 1;
                    if (i13 < 0 || !this.f1926a[i13].equals("*")) {
                        return false;
                    }
                    i11++;
                } else {
                    i11++;
                }
            }
            i12++;
        }
        if (i12 <= 0 || !this.f1926a[i12 - 1].equals("*")) {
            if (i11 < qVar.c() || qVar.c() <= 0) {
                return false;
            }
            return true;
        } else if (i11 < qVar.c() || i12 < this.f1926a.length) {
            return false;
        } else {
            return true;
        }
    }

    public boolean c() {
        return this.f1927b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f1926a, ((r) obj).f1926a);
    }

    public int hashCode() {
        String[] strArr = this.f1926a;
        if (strArr != null) {
            return Arrays.hashCode(strArr);
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i11 = 0;
        while (true) {
            String[] strArr = this.f1926a;
            if (i11 < strArr.length) {
                sb2.append(strArr[i11]);
                if (i11 < this.f1926a.length - 1) {
                    sb2.append(",");
                }
                i11++;
            } else {
                sb2.append("]");
                return sb2.toString();
            }
        }
    }
}
