package com.transsion.usercenter.laboratory;

import androidx.compose.foundation.e;
import com.transsion.ad.db.mcc.LocalMcc;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class g1 {

    /* renamed from: a  reason: collision with root package name */
    private boolean f68969a;

    /* renamed from: b  reason: collision with root package name */
    private final LocalMcc f68970b;

    public g1(boolean z10, LocalMcc localMcc) {
        Intrinsics.h(localMcc, "localMcc");
        this.f68969a = z10;
        this.f68970b = localMcc;
    }

    public final LocalMcc a() {
        return this.f68970b;
    }

    public final boolean b() {
        return this.f68969a;
    }

    public final void c(boolean z10) {
        this.f68969a = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (this.f68969a == g1Var.f68969a && Intrinsics.c(this.f68970b, g1Var.f68970b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (e.a(this.f68969a) * 31) + this.f68970b.hashCode();
    }

    public String toString() {
        boolean z10 = this.f68969a;
        LocalMcc localMcc = this.f68970b;
        return "NationalInformationEntity(isChecked=" + z10 + ", localMcc=" + localMcc + ")";
    }
}
