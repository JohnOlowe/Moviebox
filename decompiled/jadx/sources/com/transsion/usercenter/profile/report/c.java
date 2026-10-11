package com.transsion.usercenter.profile.report;

import androidx.compose.foundation.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private String f69360a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f69361b;

    public c(String str, boolean z10) {
        Intrinsics.h(str, "reportName");
        this.f69360a = str;
        this.f69361b = z10;
    }

    public final String a() {
        return this.f69360a;
    }

    public final boolean b() {
        return this.f69361b;
    }

    public final void c(boolean z10) {
        this.f69361b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.c(this.f69360a, cVar.f69360a) && this.f69361b == cVar.f69361b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f69360a.hashCode() * 31) + e.a(this.f69361b);
    }

    public String toString() {
        String str = this.f69360a;
        boolean z10 = this.f69361b;
        return "ReportBean(reportName=" + str + ", isChecked=" + z10 + ")";
    }
}
