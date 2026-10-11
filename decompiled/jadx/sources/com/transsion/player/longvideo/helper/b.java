package com.transsion.player.longvideo.helper;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f56850a;

    /* renamed from: b  reason: collision with root package name */
    private final String f56851b;

    /* renamed from: c  reason: collision with root package name */
    private final String f56852c;

    /* renamed from: d  reason: collision with root package name */
    private final String f56853d;

    /* renamed from: e  reason: collision with root package name */
    private final String f56854e;

    /* renamed from: f  reason: collision with root package name */
    private final String f56855f;

    /* renamed from: g  reason: collision with root package name */
    private final String f56856g;

    /* renamed from: h  reason: collision with root package name */
    private final String f56857h;

    /* renamed from: i  reason: collision with root package name */
    private final int f56858i;

    /* renamed from: j  reason: collision with root package name */
    private final int f56859j;

    /* renamed from: k  reason: collision with root package name */
    private final int f56860k;

    /* renamed from: l  reason: collision with root package name */
    private final int f56861l;

    public b() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 0, 0, 0, 0, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public final String a() {
        return this.f56855f;
    }

    public final String b() {
        return this.f56856g;
    }

    public final int c() {
        return this.f56860k;
    }

    public final int d() {
        return this.f56859j;
    }

    public final String e() {
        return this.f56852c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.c(this.f56850a, bVar.f56850a) && Intrinsics.c(this.f56851b, bVar.f56851b) && Intrinsics.c(this.f56852c, bVar.f56852c) && Intrinsics.c(this.f56853d, bVar.f56853d) && Intrinsics.c(this.f56854e, bVar.f56854e) && Intrinsics.c(this.f56855f, bVar.f56855f) && Intrinsics.c(this.f56856g, bVar.f56856g) && Intrinsics.c(this.f56857h, bVar.f56857h) && this.f56858i == bVar.f56858i && this.f56859j == bVar.f56859j && this.f56860k == bVar.f56860k && this.f56861l == bVar.f56861l) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f56851b;
    }

    public final String g() {
        return this.f56850a;
    }

    public final String h() {
        return this.f56857h;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.f56850a;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.f56851b;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.f56852c;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        String str4 = this.f56853d;
        if (str4 == null) {
            i14 = 0;
        } else {
            i14 = str4.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str5 = this.f56854e;
        if (str5 == null) {
            i15 = 0;
        } else {
            i15 = str5.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        String str6 = this.f56855f;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        String str7 = this.f56856g;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        String str8 = this.f56857h;
        if (str8 != null) {
            i18 = str8.hashCode();
        }
        return ((((((((i25 + i18) * 31) + this.f56858i) * 31) + this.f56859j) * 31) + this.f56860k) * 31) + this.f56861l;
    }

    public final int i() {
        return this.f56858i;
    }

    public final int j() {
        return this.f56861l;
    }

    public final String k() {
        return this.f56854e;
    }

    public final String l() {
        return this.f56853d;
    }

    public String toString() {
        String str = this.f56850a;
        String str2 = this.f56851b;
        String str3 = this.f56852c;
        String str4 = this.f56853d;
        String str5 = this.f56854e;
        String str6 = this.f56855f;
        String str7 = this.f56856g;
        String str8 = this.f56857h;
        int i11 = this.f56858i;
        int i12 = this.f56859j;
        int i13 = this.f56860k;
        int i14 = this.f56861l;
        return "DataOperator(layoutTitle=" + str + ", layoutTips=" + str2 + ", layoutButton=" + str3 + ", title=" + str4 + ", tips=" + str5 + ", button=" + str6 + ", buttonIcon=" + str7 + ", link=" + str8 + ", normalDelay=" + i11 + ", fullscreenDelay=" + i12 + ", displayInterval=" + i13 + ", showDuration=" + i14 + ")";
    }

    public b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i11, int i12, int i13, int i14) {
        this.f56850a = str;
        this.f56851b = str2;
        this.f56852c = str3;
        this.f56853d = str4;
        this.f56854e = str5;
        this.f56855f = str6;
        this.f56856g = str7;
        this.f56857h = str8;
        this.f56858i = i11;
        this.f56859j = i12;
        this.f56860k = i13;
        this.f56861l = i14;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ b(java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, int r22, int r23, int r24, int r25, kotlin.jvm.internal.DefaultConstructorMarker r26) {
        /*
            r12 = this;
            r0 = r25
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r13
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r14
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r15
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x0020
        L_0x001e:
            r5 = r16
        L_0x0020:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0026
            r6 = r2
            goto L_0x0028
        L_0x0026:
            r6 = r17
        L_0x0028:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002e
            r7 = r2
            goto L_0x0030
        L_0x002e:
            r7 = r18
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0036
            r8 = r2
            goto L_0x0038
        L_0x0036:
            r8 = r19
        L_0x0038:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r2 = r20
        L_0x003f:
            r9 = r0 & 256(0x100, float:3.59E-43)
            r10 = 3
            if (r9 == 0) goto L_0x0046
            r9 = r10
            goto L_0x0048
        L_0x0046:
            r9 = r21
        L_0x0048:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x004d
            goto L_0x004f
        L_0x004d:
            r10 = r22
        L_0x004f:
            r11 = r0 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L_0x0056
            r11 = 24
            goto L_0x0058
        L_0x0056:
            r11 = r23
        L_0x0058:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005f
            r0 = 10
            goto L_0x0061
        L_0x005f:
            r0 = r24
        L_0x0061:
            r13 = r12
            r14 = r1
            r15 = r3
            r16 = r4
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r21 = r2
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r0
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.helper.b.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, int, int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
