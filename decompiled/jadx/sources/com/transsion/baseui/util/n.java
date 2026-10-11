package com.transsion.baseui.util;

import java.text.DecimalFormat;

/* compiled from: source */
public abstract class n {
    public static final String a(int i11) {
        String format = new DecimalFormat("00").format(Integer.valueOf(i11));
        return "S" + format;
    }

    public static final String b(int i11, int i12, boolean z10) {
        String str;
        String str2;
        DecimalFormat decimalFormat = new DecimalFormat("00");
        if (i12 <= 0) {
            if (z10) {
                str2 = "EP";
            } else {
                str2 = "Ch";
            }
            String format = decimalFormat.format(Integer.valueOf(i11));
            return str2 + format;
        }
        String format2 = decimalFormat.format(Integer.valueOf(i12));
        if (z10) {
            str = " EP";
        } else {
            str = " Ch";
        }
        String format3 = decimalFormat.format(Integer.valueOf(i11));
        return "S" + format2 + str + format3;
    }

    public static final String c(int i11, boolean z10) {
        String str;
        String str2;
        DecimalFormat decimalFormat = new DecimalFormat("00");
        if (i11 < 100) {
            if (z10) {
                str2 = "EP";
            } else {
                str2 = "Ch";
            }
            String format = decimalFormat.format(Integer.valueOf(i11));
            return str2 + format;
        }
        int i12 = i11 / 100;
        int i13 = i11 % 100;
        String format2 = decimalFormat.format(Integer.valueOf(i12));
        if (z10) {
            str = " EP";
        } else {
            str = " Ch";
        }
        String format3 = decimalFormat.format(Integer.valueOf(i13));
        return "S" + format2 + str + format3;
    }
}
