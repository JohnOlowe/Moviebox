/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Log;
import com.transsion.core.deviceinfo.DeviceInfo;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.PushLogUtils;
import java.util.TimeZone;
import qk.a;

public final class e {
    private static void a(StringBuilder stringBuilder, int n8, int n9) {
        String string2 = Integer.toString(n9);
        int n10 = 0;
        while (true) {
            int n11 = string2.length();
            if (n10 >= (n11 = n8 - n11)) break;
            n11 = 48;
            stringBuilder.append((char)n11);
            ++n10;
        }
        stringBuilder.append(string2);
    }

    /*
     * WARNING - void declaration
     */
    private static String b(boolean bl, boolean bl2, int n8) {
        void var1_3;
        void var2_4;
        int n9 = 60000;
        if ((var2_4 /= n9) < 0) {
            var2_4 = -var2_4;
            n9 = 45;
        } else {
            n9 = 43;
        }
        int n10 = 9;
        StringBuilder stringBuilder = new StringBuilder(n10);
        if (bl) {
            String string2 = "GMT";
            stringBuilder.append(string2);
        }
        stringBuilder.append((char)n9);
        void var0_1 = var2_4 / 60;
        n9 = 2;
        e.a(stringBuilder, n9, (int)var0_1);
        if (var1_3 != false) {
            char c9 = ':';
            stringBuilder.append(c9);
        }
        e.a(stringBuilder, n9, (int)(var2_4 %= 60));
        return stringBuilder.toString();
    }

    public static String c() {
        TimeZone timeZone;
        try {
            timeZone = TimeZone.getDefault();
        }
        catch (Throwable throwable) {
            ObjectLogUtils objectLogUtils = PushLogUtils.LOG;
            String string2 = Log.getStackTraceString(throwable);
            objectLogUtils.i(string2);
            return "";
        }
        int n8 = timeZone.getRawOffset();
        boolean bl = true;
        return e.b(bl, bl, n8);
    }

    public static int d() {
        int n8;
        String string2 = DeviceInfo.f();
        int n9 = TextUtils.isEmpty(string2);
        int n10 = 0;
        if (n9 == 0 && (n9 = string2.length()) >= (n8 = 3)) {
            string2 = string2.substring(0, n8);
            try {
                n10 = Integer.parseInt(string2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return n10;
    }

    public static int e() {
        int n8;
        block3: {
            int n9;
            String string2 = DeviceInfo.f();
            int n10 = TextUtils.isEmpty(string2);
            if (n10 == 0 && (n10 = string2.length()) >= (n9 = 4)) {
                n10 = 3;
                string2 = string2.substring(n10);
                try {
                    n8 = Integer.parseInt(string2);
                    break block3;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            n8 = 0;
            string2 = null;
        }
        return n8;
    }

    public static String f() {
        Context context;
        try {
            context = a.a();
        }
        catch (Exception exception) {
            return "";
        }
        return context.getPackageName();
    }

    public static String g(Context object) {
        PackageManager packageManager;
        try {
            packageManager = ((Context)object).getPackageManager();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return "";
        }
        object = ((Context)object).getPackageName();
        object = packageManager.getPackageInfo((String)object, 0);
        return ((PackageInfo)object).versionName;
    }

    public static boolean h(Context object) {
        object = ((Context)object).getResources().getConfiguration();
        int n8 = ((Configuration)object).screenLayout & 0xF;
        int n9 = 3;
        if (n8 >= n9) {
            n8 = 1;
        } else {
            n8 = 0;
            object = null;
        }
        return n8 != 0;
    }
}

