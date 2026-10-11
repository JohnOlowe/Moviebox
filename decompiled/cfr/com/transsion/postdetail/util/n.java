/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.blankj.utilcode.util.c0;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

public abstract class n {
    public static final String a(long l8) {
        String string2;
        Cloneable cloneable = Calendar.getInstance();
        int n8 = 1;
        int n9 = cloneable.get(n8);
        Object object = c0.d("yyyy-MM-dd HH:mm:ss");
        object = c0.j(l8, (DateFormat)object);
        Calendar calendar = Calendar.getInstance();
        object = c0.k((String)object);
        calendar.setTime((Date)object);
        n8 = calendar.get(n8);
        if (n9 == n8) {
            cloneable = c0.d("MM-dd HH:mm");
            string2 = c0.j(l8, (DateFormat)cloneable);
            Intrinsics.e(string2);
        } else {
            cloneable = c0.d("yyyy-MM-dd HH:mm");
            string2 = c0.j(l8, (DateFormat)cloneable);
            Intrinsics.e(string2);
        }
        return string2;
    }

    public static final String b(long l8) {
        String string2;
        SimpleDateFormat simpleDateFormat;
        Date date;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 == false) {
            return "";
        }
        l9 = System.currentTimeMillis();
        Object object = Calendar.getInstance();
        ((Calendar)object).setTimeInMillis(l9);
        l11 = 1;
        int n8 = ((Calendar)object).get((int)l11);
        object = Calendar.getInstance();
        ((Calendar)object).setTimeInMillis(l8);
        int n9 = ((Calendar)object).get((int)l11);
        if (n9 == n8) {
            n8 = (int)l11;
        } else {
            n8 = 0;
            date = null;
        }
        n9 = 6;
        int n10 = ((Calendar)object).get(n9);
        Calendar calendar = Calendar.getInstance();
        n9 = calendar.get(n9);
        if (n10 != n9) {
            l11 = 0;
            simpleDateFormat = null;
        }
        object = "format(...)";
        if (n8 != 0 && l11 != false) {
            Locale locale = Locale.getDefault();
            simpleDateFormat = new SimpleDateFormat("HH:mm", locale);
            date = new Date(l8);
            string2 = simpleDateFormat.format(date);
            Intrinsics.g(string2, (String)object);
        } else if (n8 != 0 && l11 == false) {
            Locale locale = Locale.getDefault();
            simpleDateFormat = new SimpleDateFormat("dd/MM", locale);
            date = new Date(l8);
            string2 = simpleDateFormat.format(date);
            Intrinsics.g(string2, (String)object);
        } else {
            Locale locale = Locale.getDefault();
            simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy", locale);
            date = new Date(l8);
            string2 = simpleDateFormat.format(date);
            Intrinsics.g(string2, (String)object);
        }
        return string2;
    }

    public static final String c(int n8) {
        Object object;
        int n9 = (n8 /= 1000) % 60;
        int n10 = n8 / 60 % 60;
        int n11 = 10;
        String string2 = ":";
        String string3 = "0";
        if ((n8 /= 3600) > 0) {
            Object object2;
            StringBuilder stringBuilder;
            if (n9 < n11) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(n9);
                object2 = stringBuilder.toString();
            } else {
                object2 = n9;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(n8);
            stringBuilder.append(string2);
            stringBuilder.append(n10);
            stringBuilder.append(string2);
            stringBuilder.append(object2);
            object = stringBuilder.toString();
        } else {
            Object object3;
            StringBuilder stringBuilder;
            object = n10 > 0 ? Integer.valueOf(n10) : string3;
            if (n9 < n11) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(n9);
                object3 = stringBuilder.toString();
            } else {
                object3 = n9;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append(object);
            stringBuilder.append(string2);
            stringBuilder.append(object3);
            object = stringBuilder.toString();
        }
        return object;
    }

    public static final String d(long l8) {
        SimpleDateFormat simpleDateFormat;
        Object object;
        long l9 = 3600000L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 >= 0) {
            object = "H:mm:ss";
            simpleDateFormat = new SimpleDateFormat((String)object);
        } else {
            object = "mm:ss";
            simpleDateFormat = new SimpleDateFormat((String)object);
        }
        object = TimeZone.getTimeZone("GMT+0:00");
        simpleDateFormat.setTimeZone((TimeZone)object);
        Object object2 = l8;
        object2 = simpleDateFormat.format(object2);
        Intrinsics.g(object2, "format(...)");
        return object2;
    }
}

