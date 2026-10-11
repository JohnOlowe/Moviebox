package com.transsion.commercialization.gameres.aha;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private Integer f52975a;

    /* renamed from: b  reason: collision with root package name */
    private String f52976b;

    /* renamed from: c  reason: collision with root package name */
    private Long f52977c;

    /* renamed from: d  reason: collision with root package name */
    private c f52978d;

    public b() {
        this((Integer) null, (String) null, (Long) null, (c) null, 15, (DefaultConstructorMarker) null);
    }

    public final Integer a() {
        return this.f52975a;
    }

    public final c b() {
        return this.f52978d;
    }

    public final String c() {
        return this.f52976b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.c(this.f52975a, bVar.f52975a) && Intrinsics.c(this.f52976b, bVar.f52976b) && Intrinsics.c(this.f52977c, bVar.f52977c) && Intrinsics.c(this.f52978d, bVar.f52978d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Integer num = this.f52975a;
        int i14 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i15 = i11 * 31;
        String str = this.f52976b;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Long l11 = this.f52977c;
        if (l11 == null) {
            i13 = 0;
        } else {
            i13 = l11.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        c cVar = this.f52978d;
        if (cVar != null) {
            i14 = cVar.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        Integer num = this.f52975a;
        String str = this.f52976b;
        Long l11 = this.f52977c;
        c cVar = this.f52978d;
        return "AHAGameResDto(code=" + num + ", message=" + str + ", timestamp=" + l11 + ", data=" + cVar + ")";
    }

    public b(Integer num, String str, Long l11, c cVar) {
        this.f52975a = num;
        this.f52976b = str;
        this.f52977c = l11;
        this.f52978d = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Integer num, String str, Long l11, c cVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : l11, (i11 & 8) != 0 ? null : cVar);
    }
}
