package com.transsion.shorttv.db;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private String f65230a;

    /* renamed from: b  reason: collision with root package name */
    private String f65231b;

    public e() {
        this((String) null, (String) null, 3, (DefaultConstructorMarker) null);
    }

    public final String a() {
        return this.f65230a;
    }

    public final String b() {
        return this.f65231b;
    }

    public final Set c() {
        if (StringsKt.q0(this.f65231b)) {
            return new LinkedHashSet();
        }
        ArrayList arrayList = new ArrayList();
        for (String n12 : StringsKt.S0(this.f65231b, new String[]{","}, false, 0, 6, (Object) null)) {
            Integer v11 = StringsKt.v(StringsKt.n1(n12).toString());
            if (v11 != null) {
                arrayList.add(v11);
            }
        }
        return CollectionsKt.V0(arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.c(this.f65230a, eVar.f65230a) && Intrinsics.c(this.f65231b, eVar.f65231b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f65230a.hashCode() * 31) + this.f65231b.hashCode();
    }

    public String toString() {
        String str = this.f65230a;
        String str2 = this.f65231b;
        return "ShortTvAdUnlockStateBean(subjectId=" + str + ", unlockedEps=" + str2 + ")";
    }

    public e(String str, String str2) {
        Intrinsics.h(str, "subjectId");
        Intrinsics.h(str2, "unlockedEps");
        this.f65230a = str;
        this.f65231b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2);
    }
}
