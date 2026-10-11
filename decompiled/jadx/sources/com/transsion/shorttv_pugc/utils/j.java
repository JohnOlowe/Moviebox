package com.transsion.shorttv_pugc.utils;

/* compiled from: source */
public abstract class j {
    public static final String a(int i11) {
        Integer num;
        Object obj;
        Object obj2;
        int i12 = i11 / 1000;
        int i13 = i12 % 60;
        int i14 = (i12 / 60) % 60;
        int i15 = i12 / 3600;
        if (i15 > 0) {
            if (i13 < 10) {
                obj2 = "0" + i13;
            } else {
                obj2 = Integer.valueOf(i13);
            }
            return i15 + ":" + i14 + ":" + obj2;
        }
        if (i14 > 0) {
            num = Integer.valueOf(i14);
        } else {
            num = "0";
        }
        if (i13 < 10) {
            obj = "0" + i13;
        } else {
            obj = Integer.valueOf(i13);
        }
        return num + ":" + obj;
    }
}
