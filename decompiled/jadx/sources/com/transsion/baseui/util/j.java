package com.transsion.baseui.util;

import android.content.Context;
import com.transsion.baseui.R$plurals;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;

/* compiled from: source */
public abstract class j {
    public static final String a(long j11) {
        if (j11 < 0) {
            a.C0299a.f(a.f27369a, "error", "formatNumber count< 0", false, 4, (Object) null);
            return "0";
        } else if (j11 < 1000) {
            return String.valueOf(j11);
        } else {
            if (j11 < 1000000) {
                BigDecimal divide = new BigDecimal(j11).divide(new BigDecimal(1000), 1, 4);
                Intrinsics.g(divide, "divide(...)");
                return divide + "K";
            }
            BigDecimal divide2 = new BigDecimal(j11).divide(new BigDecimal(1000000), 1, 4);
            Intrinsics.g(divide2, "divide(...)");
            return divide2 + "M";
        }
    }

    public static final String b(Integer num) {
        if (num == null) {
            return "";
        }
        return (num.intValue() / 3600) + "h " + ((num.intValue() % 3600) / 60) + "m";
    }

    public static final String c(String str, Context context) {
        long j11;
        Long x10;
        Intrinsics.h(context, "context");
        if (str == null || (x10 = StringsKt.x(str)) == null) {
            j11 = 0;
        } else {
            j11 = x10.longValue();
        }
        String quantityString = context.getResources().getQuantityString(R$plurals.str_views, (int) j11, new Object[]{a(j11)});
        Intrinsics.g(quantityString, "getQuantityString(...)");
        return quantityString;
    }
}
