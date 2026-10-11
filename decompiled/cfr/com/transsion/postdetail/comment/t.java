/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.comment;

import android.content.Context;
import com.transsion.postdetail.R$string;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

public final class t {
    public static final t a;

    static {
        t t8;
        a = t8 = new t();
    }

    private t() {
    }

    private final String b(Context object, long l8) {
        Date date;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            return "";
        }
        l9 = System.currentTimeMillis();
        object = Calendar.getInstance();
        ((Calendar)object).setTimeInMillis(l9);
        int n8 = 1;
        l11 = ((Calendar)object).get(n8);
        Object object2 = Calendar.getInstance();
        ((Calendar)object2).setTimeInMillis(l8);
        int n9 = ((Calendar)object2).get(n8);
        if (n9 == l11) {
            l11 = n8;
        } else {
            l11 = 0;
            object = null;
        }
        n9 = 6;
        int n10 = ((Calendar)object2).get(n9);
        Calendar calendar = Calendar.getInstance();
        n9 = calendar.get(n9);
        if (n10 != n9) {
            n8 = 0;
            date = null;
        }
        object2 = "format(...)";
        if (l11 != false && n8 == 0) {
            Locale locale = Locale.getDefault();
            object = new SimpleDateFormat("dd/MM", locale);
            date = new Date(l8);
            object = ((DateFormat)object).format(date);
            Intrinsics.g(object, (String)object2);
        } else {
            Locale locale = Locale.getDefault();
            object = new SimpleDateFormat("dd/MM/yyyy", locale);
            date = new Date(l8);
            object = ((DateFormat)object).format(date);
            Intrinsics.g(object, (String)object2);
        }
        return object;
    }

    public final String a(int n8) {
        Object object;
        int n9 = 1000;
        if (n8 < n9) {
            object = String.valueOf(n8);
        } else {
            String string2 = "divide(...)";
            int n10 = 4;
            int n11 = 1;
            int n12 = 1000000;
            if (n8 < n12) {
                BigDecimal bigDecimal = new BigDecimal(n8);
                object = new BigDecimal(n9);
                object = bigDecimal.divide((BigDecimal)object, n11, n10);
                Intrinsics.g(object, string2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(object);
                stringBuilder.append(" k");
                object = stringBuilder.toString();
            } else {
                Comparable<BigDecimal> comparable = new Comparable<BigDecimal>(n8);
                object = new BigDecimal(n12);
                object = ((BigDecimal)comparable).divide((BigDecimal)object, n11, n10);
                Intrinsics.g(object, string2);
                comparable = new Comparable<BigDecimal>();
                ((StringBuilder)comparable).append(object);
                ((StringBuilder)comparable).append(" m");
                object = ((StringBuilder)comparable).toString();
            }
        }
        return object;
    }

    public final String c(Context object, long l8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        long l9 = System.currentTimeMillis() - l8;
        long l10 = -30000L;
        long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
        if (l11 < 0) {
            return this.b((Context)object, l8);
        }
        long l12 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
        long l13 = 10000L;
        if (l12 <= 0 && (l12 = l9 == l13 ? 0 : (l9 < l13 ? -1 : 1)) < 0) {
            int n8 = R$string.comment_just_now;
            object = ((Context)object).getString(n8);
            Intrinsics.e(object);
        } else {
            l12 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
            l13 = 60000L;
            if (l12 <= 0 && (l12 = l9 == l13 ? 0 : (l9 < l13 ? -1 : 1)) < 0) {
                long l14 = 1000L;
                int n9 = (int)(l9 /= l14);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(n9);
                stringBuilder.append("s");
                object = stringBuilder.toString();
            } else {
                l12 = l13 == l9 ? 0 : (l13 < l9 ? -1 : 1);
                long l15 = 3600000L;
                if (l12 <= 0 && (l12 = l9 == l15 ? 0 : (l9 < l15 ? -1 : 1)) < 0) {
                    int n10 = (int)(l9 /= l13);
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(n10);
                    stringBuilder.append("min");
                    object = stringBuilder.toString();
                } else {
                    long l16;
                    l12 = l15 == l9 ? 0 : (l15 < l9 ? -1 : 1);
                    if (l12 <= 0 && (l12 = (l16 = l9 - (l10 = 86400000L)) == 0L ? 0 : (l16 < 0L ? -1 : 1)) < 0) {
                        int n11 = (int)(l9 /= l15);
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(n11);
                        stringBuilder.append("h");
                        object = stringBuilder.toString();
                    } else {
                        object = this.b((Context)object, l8);
                    }
                }
            }
        }
        return object;
    }
}

