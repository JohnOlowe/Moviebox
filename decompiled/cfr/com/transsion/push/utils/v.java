/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import com.transsion.push.bean.ConfigInfo$Config;
import com.transsion.push.config.PushRepository;
import com.transsion.push.utils.n;

public final class v {
    public static int a() {
        int n8;
        ConfigInfo$Config configInfo$Config = PushRepository.getInstance().getConfig();
        if (configInfo$Config != null && (n8 = configInfo$Config.version) > 0) {
            return n8;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static long b() {
        int n8 = n.c();
        int n9 = -1;
        Integer n10 = n9;
        if (n8 != 0) {
            Object object = PushRepository.getInstance().getConfig();
            if (object != null && (n8 = ((ConfigInfo$Config)object).uploadInterval) > 0) {
                return n8 * 1000;
            }
            object = PushRepository.getInstance();
            String string2 = "app_upload_interval";
            n8 = (Integer)(object = (Integer)((PushRepository)object).getSpValue(string2, n10));
            if (n8 <= 0) return 14400000L;
            return n8 * 1000;
        }
        Object object = PushRepository.getInstance().getConfig();
        if (object != null && (n8 = ((ConfigInfo$Config)object).mobileUploadInterval) > 0) {
            return n8 * 1000;
        }
        object = PushRepository.getInstance();
        String string3 = "app_m_upload_interval";
        n8 = (Integer)(object = (Integer)((PushRepository)object).getSpValue(string3, n10));
        if (n8 <= 0) return 14400000L;
        return n8 * 1000;
    }

    public static int c() {
        int n8;
        ConfigInfo$Config configInfo$Config = PushRepository.getInstance().getConfig();
        if (configInfo$Config != null && (n8 = configInfo$Config.retryCount) > 0) {
            return n8;
        }
        return 2;
    }

    public static long d() {
        int n8;
        ConfigInfo$Config configInfo$Config = PushRepository.getInstance().getConfig();
        if (configInfo$Config != null && (n8 = configInfo$Config.retryInterval) > 0) {
            return n8 * 1000;
        }
        return 20000L;
    }

    public static long e() {
        PushRepository pushRepository = PushRepository.getInstance();
        Integer n8 = 86400;
        return (Integer)pushRepository.getSpValue("push_self_destroying_interval", n8) * 1000;
    }

    public static long f() {
        PushRepository pushRepository = PushRepository.getInstance();
        Long l8 = -1;
        long l9 = (Long)pushRepository.getSpValue("tracker_report_interval", l8);
        l9 = Math.max(900000L, l9);
        return Math.min(86400000L, l9);
    }

    public static boolean g() {
        PushRepository pushRepository = PushRepository.getInstance();
        Boolean bl = Boolean.FALSE;
        return (Boolean)pushRepository.getSpValue("is_immediately_tracker", bl);
    }

    public static boolean h() {
        Object object = PushRepository.getInstance();
        int n8 = 2;
        String string2 = "push_self_destroying";
        boolean bl = true;
        Integer n9 = bl ? 1 : 0;
        int n10 = (Integer)(object = (Integer)((PushRepository)object).getSpValue(string2, n9));
        if (n8 != n10) {
            bl = false;
        }
        return bl;
    }
}

