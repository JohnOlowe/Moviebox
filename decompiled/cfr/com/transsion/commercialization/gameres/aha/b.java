/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import com.transsion.commercialization.gameres.aha.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    private Integer a;
    private String b;
    private Long c;
    private c d;

    public b() {
        this(null, null, null, null, 15, null);
    }

    public b(Integer n8, String string2, Long l8, c c9) {
        this.a = n8;
        this.b = string2;
        this.c = l8;
        this.d = c9;
    }

    public /* synthetic */ b(Integer n8, String string2, Long l8, c c9, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            l8 = null;
        }
        if ((n9 &= 8) != 0) {
            c9 = null;
        }
        this(n8, string2, l8, c9);
    }

    public final Integer a() {
        return this.a;
    }

    public final c b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof b;
        if (!bl2) {
            return false;
        }
        object = (b)object;
        Object object2 = this.a;
        Object object3 = ((b)object).a;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.b;
        object3 = ((b)object).b;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.c;
        object3 = ((b)object).c;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.d;
        object = ((b)object).d;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.a;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.b;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.c;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.d;
        if (object != null) {
            n11 = ((c)object).hashCode();
        }
        return n9 + n11;
    }

    public String toString() {
        Integer n8 = this.a;
        String string2 = this.b;
        Long l8 = this.c;
        c c9 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AHAGameResDto(code=");
        stringBuilder.append(n8);
        stringBuilder.append(", message=");
        stringBuilder.append(string2);
        stringBuilder.append(", timestamp=");
        stringBuilder.append(l8);
        stringBuilder.append(", data=");
        stringBuilder.append(c9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

