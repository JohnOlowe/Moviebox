package com.transsion.member;

import androidx.compose.foundation.e;
import com.transsion.member.bean.request.MemberPromoCodeRes;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class y0 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f55811a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55812b;

    /* renamed from: c  reason: collision with root package name */
    private final String f55813c;

    /* renamed from: d  reason: collision with root package name */
    private final MemberPromoCodeRes f55814d;

    public y0(boolean z10, String str, String str2, MemberPromoCodeRes memberPromoCodeRes) {
        this.f55811a = z10;
        this.f55812b = str;
        this.f55813c = str2;
        this.f55814d = memberPromoCodeRes;
    }

    public final String a() {
        return this.f55812b;
    }

    public final MemberPromoCodeRes b() {
        return this.f55814d;
    }

    public final boolean c() {
        return this.f55811a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (this.f55811a == y0Var.f55811a && Intrinsics.c(this.f55812b, y0Var.f55812b) && Intrinsics.c(this.f55813c, y0Var.f55813c) && Intrinsics.c(this.f55814d, y0Var.f55814d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i11;
        int i12;
        int a11 = e.a(this.f55811a) * 31;
        String str = this.f55812b;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = (a11 + i11) * 31;
        String str2 = this.f55813c;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        MemberPromoCodeRes memberPromoCodeRes = this.f55814d;
        if (memberPromoCodeRes != null) {
            i13 = memberPromoCodeRes.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        boolean z10 = this.f55811a;
        String str = this.f55812b;
        String str2 = this.f55813c;
        MemberPromoCodeRes memberPromoCodeRes = this.f55814d;
        return "PromoCodeRes(res=" + z10 + ", code=" + str + ", message=" + str2 + ", data=" + memberPromoCodeRes + ")";
    }
}
