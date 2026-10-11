/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import androidx.collection.s;
import androidx.compose.foundation.e;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class BaseSwipeDismissDialog$a {
    private final float a;
    private final float b;
    private final long c;
    private final long d;
    private final float e;
    private final boolean f;

    public BaseSwipeDismissDialog$a() {
        this(0.0f, 0.0f, 0L, 0L, 0.0f, false, 63, null);
    }

    public BaseSwipeDismissDialog$a(float f9, float f10, long l8, long l9, float f11, boolean bl) {
        this.a = f9;
        this.b = f10;
        this.c = l8;
        this.d = l9;
        this.e = f11;
        this.f = bl;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ BaseSwipeDismissDialog$a(float f9, float f10, long l8, long l9, float f11, boolean bl, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        void var23_23;
        float f12;
        float f13;
        float f14;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 1128792064;
            f14 = 200.0f;
        } else {
            f14 = f9;
        }
        int n10 = n8 & 2;
        if (n10 != 0) {
            n10 = 0x44480000;
            f13 = 800.0f;
        } else {
            f13 = f10;
        }
        int n11 = n8 & 4;
        long l10 = n11 != 0 ? 250L : l8;
        int n12 = n8 & 8;
        long l11 = n12 != 0 ? 200L : l9;
        int n13 = n8 & 0x10;
        if (n13 != 0) {
            n13 = 1058642330;
            f12 = 0.6f;
        } else {
            f12 = f11;
        }
        int n14 = n8 & 0x20;
        if (n14 != 0) {
            boolean bl2 = false;
        } else {
            boolean bl3 = bl;
        }
        f10 = f14;
        void var9_8 = var23_23;
        this(f14, f13, l10, l11, f12, (boolean)var23_23);
    }

    public final boolean a() {
        return this.f;
    }

    public final long b() {
        return this.d;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final long e() {
        return this.c;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof BaseSwipeDismissDialog$a;
        if (n8 == 0) {
            return false;
        }
        object = (BaseSwipeDismissDialog$a)object;
        float f9 = this.a;
        float f10 = ((BaseSwipeDismissDialog$a)object).a;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        f9 = this.b;
        f10 = ((BaseSwipeDismissDialog$a)object).b;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        long l8 = this.c;
        long l9 = ((BaseSwipeDismissDialog$a)object).c;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        l8 = this.d;
        l9 = ((BaseSwipeDismissDialog$a)object).d;
        long l11 = l8 - l9;
        n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        f9 = this.e;
        f10 = ((BaseSwipeDismissDialog$a)object).e;
        n8 = Float.compare(f9, f10);
        if (n8 != 0) {
            return false;
        }
        n8 = this.f ? 1 : 0;
        int n9 = ((BaseSwipeDismissDialog$a)object).f;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        int n8 = Float.floatToIntBits(this.a) * 31;
        int n9 = Float.floatToIntBits(this.b);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.c);
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.d);
        n8 = (n8 + n9) * 31;
        n9 = Float.floatToIntBits(this.e);
        n8 = (n8 + n9) * 31;
        n9 = androidx.compose.foundation.e.a(this.f);
        return n8 + n9;
    }

    public String toString() {
        float f9 = this.a;
        float f10 = this.b;
        long l8 = this.c;
        long l9 = this.d;
        float f11 = this.e;
        boolean bl = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SwipeConfig(dismissThreshold=");
        stringBuilder.append(f9);
        stringBuilder.append(", dismissVelocity=");
        stringBuilder.append(f10);
        stringBuilder.append(", restoreDuration=");
        stringBuilder.append(l8);
        stringBuilder.append(", dismissDuration=");
        stringBuilder.append(l9);
        stringBuilder.append(", minAlpha=");
        stringBuilder.append(f11);
        stringBuilder.append(", dimWithContent=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

