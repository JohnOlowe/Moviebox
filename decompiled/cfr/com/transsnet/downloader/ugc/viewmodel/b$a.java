/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.viewmodel;

import androidx.compose.foundation.e;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b$a {
    private final List a;
    private String b;
    private boolean c;

    public b$a() {
        this(null, null, false, 7, null);
    }

    public b$a(List list2, String string2, boolean bl) {
        Intrinsics.h(list2, "videos");
        this.a = list2;
        this.b = string2;
        this.c = bl;
    }

    public /* synthetic */ b$a(List list2, String string2, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = null;
        }
        if ((n8 &= 4) != 0) {
            bl = true;
        }
        this(list2, string2, bl);
    }

    public final boolean a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final List c() {
        return this.a;
    }

    public final void d(boolean bl) {
        this.c = bl;
    }

    public final void e(String string2) {
        this.b = string2;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof b$a;
        if (!bl2) {
            return false;
        }
        object = (b$a)object;
        Object object2 = this.a;
        Object object3 = ((b$a)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((b$a)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.c;
        boolean bl3 = ((b$a)object).c;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        List list2 = this.a;
        int n9 = ((Object)list2).hashCode() * 31;
        String string2 = this.b;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.c);
        return n9 + n8;
    }

    public String toString() {
        List list2 = this.a;
        String string2 = this.b;
        boolean bl = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CacheData(videos=");
        stringBuilder.append(list2);
        stringBuilder.append(", nextPage=");
        stringBuilder.append(string2);
        stringBuilder.append(", hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

