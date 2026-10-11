package com.transsion.push.utils;

import com.cloud.tmc.kernel.utils.NetworkUtil;
import com.transsion.core.utils.d;

/* compiled from: source */
public final class n {
    public static String a() {
        int c11 = d.c();
        if (c11 == -101) {
            return "wifi";
        }
        if (c11 == -1 || c11 == 0) {
            return "";
        }
        if (c11 == 1) {
            return NetworkUtil.NETWORK_TYPE_2G;
        }
        if (c11 == 2) {
            return NetworkUtil.NETWORK_TYPE_3G;
        }
        if (c11 != 3) {
            return "";
        }
        return NetworkUtil.NETWORK_TYPE_4G;
    }

    public static String b() {
        String a11 = a();
        if ("wifi".equals(a11)) {
            return "wifi";
        }
        if ("".equals(a11)) {
            return "no_network";
        }
        return "mobile";
    }

    public static boolean c() {
        return "wifi".equals(a());
    }
}
