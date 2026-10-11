package com.transsion.mbwidget.data;

import com.transsion.moviedetailapi.bean.Subject;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f55223a;

    /* renamed from: b  reason: collision with root package name */
    private final Subject f55224b;

    public b(int i11, Subject subject) {
        Intrinsics.h(subject, "subject");
        this.f55223a = i11;
        this.f55224b = subject;
    }

    public final int a() {
        return this.f55223a;
    }

    public final Subject b() {
        return this.f55224b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f55223a == bVar.f55223a && Intrinsics.c(this.f55224b, bVar.f55224b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f55223a * 31) + this.f55224b.hashCode();
    }

    public String toString() {
        int i11 = this.f55223a;
        Subject subject = this.f55224b;
        return "ShowItem(position=" + i11 + ", subject=" + subject + ")";
    }
}
