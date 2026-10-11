package com.transsion.commercialization.gameres.aha;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private String f52979a;

    /* renamed from: b  reason: collision with root package name */
    private String f52980b;

    /* renamed from: c  reason: collision with root package name */
    private Double f52981c;

    /* renamed from: d  reason: collision with root package name */
    private String f52982d;

    /* renamed from: e  reason: collision with root package name */
    private String f52983e;

    /* renamed from: f  reason: collision with root package name */
    private String f52984f;

    public c() {
        this((String) null, (String) null, (Double) null, (String) null, (String) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public final String a() {
        return this.f52984f;
    }

    public final String b() {
        return this.f52983e;
    }

    public final String c() {
        return this.f52980b;
    }

    public final String d() {
        return this.f52982d;
    }

    public final Double e() {
        return this.f52981c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.c(this.f52979a, cVar.f52979a) && Intrinsics.c(this.f52980b, cVar.f52980b) && Intrinsics.c(this.f52981c, cVar.f52981c) && Intrinsics.c(this.f52982d, cVar.f52982d) && Intrinsics.c(this.f52983e, cVar.f52983e) && Intrinsics.c(this.f52984f, cVar.f52984f)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f52979a;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.f52979a;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.f52980b;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        Double d11 = this.f52981c;
        if (d11 == null) {
            i13 = 0;
        } else {
            i13 = d11.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        String str3 = this.f52982d;
        if (str3 == null) {
            i14 = 0;
        } else {
            i14 = str3.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str4 = this.f52983e;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str5 = this.f52984f;
        if (str5 != null) {
            i16 = str5.hashCode();
        }
        return i21 + i16;
    }

    public String toString() {
        String str = this.f52979a;
        String str2 = this.f52980b;
        Double d11 = this.f52981c;
        String str3 = this.f52982d;
        String str4 = this.f52983e;
        String str5 = this.f52984f;
        return "AHAGameResInfo(title=" + str + ", icon=" + str2 + ", star=" + d11 + ", size=" + str3 + ", category=" + str4 + ", appLink=" + str5 + ")";
    }

    public c(String str, String str2, Double d11, String str3, String str4, String str5) {
        this.f52979a = str;
        this.f52980b = str2;
        this.f52981c = d11;
        this.f52982d = str3;
        this.f52983e = str4;
        this.f52984f = str5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ c(java.lang.String r6, java.lang.String r7, java.lang.Double r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.commercialization.gameres.aha.c.<init>(java.lang.String, java.lang.String, java.lang.Double, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
