/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class h$a {
    private h$a() {
    }

    public /* synthetic */ h$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final String b(String object) {
        long l8;
        long l9;
        long l10;
        long l11 = Long.parseLong((String)object);
        long l12 = l11 - (l10 = 0L);
        long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
        if (l13 < 0) {
            return "-";
        }
        l10 = 1000L;
        long l14 = l11 - l10;
        long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
        if (l15 < 0) {
            return ((String)object).toString();
        }
        l13 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
        int n8 = 1;
        if (l13 <= 0 && (l13 = (l9 = l11 - (l8 = 1000001L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            Object object2 = new BigDecimal((String)object);
            object = new BigDecimal("1000");
            object = ((BigDecimal)object2).divide((BigDecimal)object);
            object2 = RoundingMode.HALF_UP;
            object = ((BigDecimal)object).setScale(n8, (RoundingMode)((Object)object2));
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(object);
            ((StringBuilder)object2).append("k");
            return ((StringBuilder)object2).toString();
        }
        l8 = 1000000L;
        long l16 = l11 - l8;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 >= 0) {
            Object object3 = new BigDecimal((String)object);
            object = new BigDecimal("1000000");
            object = ((BigDecimal)object3).divide((BigDecimal)object);
            object3 = RoundingMode.HALF_UP;
            object = ((BigDecimal)object).setScale(n8, (RoundingMode)((Object)object3));
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(object);
            ((StringBuilder)object3).append("m");
            return ((StringBuilder)object3).toString();
        }
        return ((String)object).toString();
    }

    public final String a(String string2) {
        if (string2 == null) {
            return "0";
        }
        try {
            return this.b(string2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return string2;
        }
    }
}

