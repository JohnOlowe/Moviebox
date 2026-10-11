/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import kotlin.jvm.internal.Intrinsics;

public final class d$b {
    private final String a;
    private final String b;

    public d$b(String string2, String string3) {
        Intrinsics.h(string2, "tvDownloadUrl");
        Intrinsics.h(string3, "webLinkUrl");
        this.a = string2;
        this.b = string3;
    }

    public final d$b a(String string2, String string3) {
        Intrinsics.h(string2, "tvDownloadUrl");
        Intrinsics.h(string3, "webLinkUrl");
        d$b d$b = new d$b(string2, string3);
        return d$b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof d$b;
        if (!bl2) {
            return false;
        }
        object = (d$b)object;
        String string2 = this.a;
        String string3 = ((d$b)object).a;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.b;
        object = ((d$b)object).b;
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
        stringBuilder.append("TvLinkUrls(tvDownloadUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", webLinkUrl=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

