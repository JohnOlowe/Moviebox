/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.content.res.Resources;
import com.transsion.baseui.R$plurals;
import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lg.a;
import lg.a$a;

public abstract class j {
    public static final String a(long l8) {
        Object object;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            a$a a$a = a.a;
            int n8 = 4;
            String string2 = "error";
            String string3 = "formatNumber count< 0";
            a$a.f(a$a, string2, string3, false, n8, null);
            object = "0";
        } else {
            l9 = 1000L;
            long l12 = l8 - l9;
            l11 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l11 < 0) {
                object = String.valueOf(l8);
            } else {
                l9 = 1000000L;
                l11 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                String string4 = "divide(...)";
                int n9 = 4;
                int n10 = 1;
                if (l11 < 0) {
                    BigDecimal bigDecimal = new BigDecimal(l8);
                    int n11 = 1000;
                    object = new BigDecimal(n11);
                    object = bigDecimal.divide((BigDecimal)object, n10, n9);
                    Intrinsics.g(object, string4);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(object);
                    stringBuilder.append("K");
                    object = stringBuilder.toString();
                } else {
                    BigDecimal bigDecimal = new BigDecimal(l8);
                    int n12 = 1000000;
                    object = new BigDecimal(n12);
                    object = bigDecimal.divide((BigDecimal)object, n10, n9);
                    Intrinsics.g(object, string4);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(object);
                    stringBuilder.append("M");
                    object = stringBuilder.toString();
                }
            }
        }
        return object;
    }

    public static final String b(Integer n8) {
        if (n8 != null) {
            int n9 = n8 / 3600;
            int n10 = n8 % 3600 / 60;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n9);
            stringBuilder.append("h ");
            stringBuilder.append(n10);
            stringBuilder.append("m");
            return stringBuilder.toString();
        }
        return "";
    }

    public static final String c(String object, Context context) {
        String string2 = "context";
        Intrinsics.h(context, string2);
        long l8 = object != null && (object = StringsKt.x((String)object)) != null ? (Long)object : 0L;
        object = context.getResources();
        int n8 = R$plurals.str_views;
        int n9 = (int)l8;
        string2 = j.a(l8);
        Object[] objectArray = new Object[]{string2};
        object = ((Resources)object).getQuantityString(n8, n9, objectArray);
        Intrinsics.g(object, "getQuantityString(...)");
        return object;
    }
}

