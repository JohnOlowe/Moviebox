package com.transsion.member;

import com.mbridge.msdk.foundation.entity.RewardPlus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    private final String f55475a;

    /* renamed from: b  reason: collision with root package name */
    private final String f55476b;

    /* renamed from: c  reason: collision with root package name */
    private final String f55477c;

    /* renamed from: d  reason: collision with root package name */
    private final i f55478d;

    /* renamed from: e  reason: collision with root package name */
    private final i f55479e;

    public h(String str, String str2, String str3, i iVar, i iVar2) {
        Intrinsics.h(str, RewardPlus.ICON);
        Intrinsics.h(str2, "name");
        Intrinsics.h(str3, "showQuestion");
        Intrinsics.h(iVar, "basic");
        Intrinsics.h(iVar2, "pro");
        this.f55475a = str;
        this.f55476b = str2;
        this.f55477c = str3;
        this.f55478d = iVar;
        this.f55479e = iVar2;
    }

    public final i a() {
        return this.f55478d;
    }

    public final String b() {
        return this.f55475a;
    }

    public final String c() {
        return this.f55476b;
    }

    public final i d() {
        return this.f55479e;
    }

    public final String e() {
        return this.f55477c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.c(this.f55475a, hVar.f55475a) && Intrinsics.c(this.f55476b, hVar.f55476b) && Intrinsics.c(this.f55477c, hVar.f55477c) && Intrinsics.c(this.f55478d, hVar.f55478d) && Intrinsics.c(this.f55479e, hVar.f55479e)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.f55475a.hashCode() * 31) + this.f55476b.hashCode()) * 31) + this.f55477c.hashCode()) * 31) + this.f55478d.hashCode()) * 31) + this.f55479e.hashCode();
    }

    public String toString() {
        String str = this.f55475a;
        String str2 = this.f55476b;
        String str3 = this.f55477c;
        i iVar = this.f55478d;
        i iVar2 = this.f55479e;
        return "MemberFeatureUiModel(icon=" + str + ", name=" + str2 + ", showQuestion=" + str3 + ", basic=" + iVar + ", pro=" + iVar2 + ")";
    }
}
