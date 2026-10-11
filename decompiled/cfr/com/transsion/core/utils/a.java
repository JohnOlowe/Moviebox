/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

public class a {
    public static String a() {
        return qk.a.a().getPackageName();
    }

    public static int b() {
        int n8;
        block5: {
            Object object = qk.a.a();
            n8 = -1;
            PackageManager packageManager = ((Context)object).getPackageManager();
            object = ((Context)object).getPackageName();
            object = packageManager.getPackageInfo((String)object, 0);
            if (object == null) break block5;
            try {
                n8 = ((PackageInfo)object).versionCode;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return n8;
    }

    public static String c() {
        String string2;
        block5: {
            string2 = "";
            Object object = qk.a.a();
            PackageManager packageManager = ((Context)object).getPackageManager();
            object = ((Context)object).getPackageName();
            object = packageManager.getPackageInfo((String)object, 0);
            if (object == null) break block5;
            try {
                string2 = ((PackageInfo)object).versionName;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return string2;
    }
}

