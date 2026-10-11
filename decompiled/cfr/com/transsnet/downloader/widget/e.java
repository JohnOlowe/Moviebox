/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import kotlin.jvm.internal.Intrinsics;

public final class e {
    private final String a;
    private boolean b;

    public e(String string2, boolean bl) {
        Intrinsics.h(string2, "name");
        this.a = string2;
        this.b = bl;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(boolean bl) {
        this.b = bl;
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
        bl2 = this.b;
        boolean bl3 = ((e)object).b;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = this.a.hashCode() * 31;
        int n9 = androidx.compose.foundation.e.a(this.b);
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.a;
        boolean bl = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadGridTabBean(name=");
        stringBuilder.append(string2);
        stringBuilder.append(", isSelected=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

