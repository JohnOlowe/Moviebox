/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class e {
    private String a;
    private String b;

    public e() {
        this(null, null, 3, null);
    }

    public e(String string2, String string3) {
        Intrinsics.h(string2, "subjectId");
        Intrinsics.h(string3, "unlockedEps");
        this.a = string2;
        this.b = string3;
    }

    public /* synthetic */ e(String string2, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n8 &= 2) != 0) {
            string3 = string4;
        }
        this(string2, string3);
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final Set c() {
        boolean bl;
        Object object = this.b;
        boolean bl2 = StringsKt.q0((CharSequence)object);
        if (bl2) {
            object = new LinkedHashSet();
            return object;
        }
        ArrayList<String[]> arrayList = this.b;
        Object object2 = new String[]{","};
        int n8 = 6;
        object = StringsKt.S0((CharSequence)((Object)arrayList), object2, false, 0, n8, null);
        arrayList = new ArrayList<String[]>();
        object = object.iterator();
        while (bl = object.hasNext()) {
            object2 = StringsKt.v(((Object)StringsKt.n1((String)object.next())).toString());
            if (object2 == null) continue;
            arrayList.add((String[])object2);
        }
        return CollectionsKt.V0(arrayList);
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof e;
        if (!bl2) {
            return false;
        }
        object = (e)object;
        String string2 = this.a;
        String string3 = ((e)object).a;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.b;
        object = ((e)object).b;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        String string3 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ShortTvAdUnlockStateBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", unlockedEps=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

