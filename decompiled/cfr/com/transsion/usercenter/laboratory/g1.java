/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import androidx.compose.foundation.e;
import com.transsion.ad.db.mcc.LocalMcc;
import kotlin.jvm.internal.Intrinsics;

public final class g1 {
    private boolean a;
    private final LocalMcc b;

    public g1(boolean bl, LocalMcc localMcc) {
        Intrinsics.h(localMcc, "localMcc");
        this.a = bl;
        this.b = localMcc;
    }

    public final LocalMcc a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    public final void c(boolean bl) {
        this.a = bl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof g1;
        if (!bl2) {
            return false;
        }
        object = (g1)object;
        bl2 = this.a;
        boolean bl3 = ((g1)object).a;
        if (bl2 != bl3) {
            return false;
        }
        LocalMcc localMcc = this.b;
        object = ((g1)object).b;
        boolean bl4 = Intrinsics.c(localMcc, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = e.a(this.a) * 31;
        int n9 = this.b.hashCode();
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.a;
        LocalMcc localMcc = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NationalInformationEntity(isChecked=");
        stringBuilder.append(bl);
        stringBuilder.append(", localMcc=");
        stringBuilder.append(localMcc);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

