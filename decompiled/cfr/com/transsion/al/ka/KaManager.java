/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.ActivityManager;
import android.content.Context;
import com.transsion.al.ka.AccountUtils;
import com.transsion.al.ka.SystemApiUtil;
import com.transsion.al.ka.c;

public class KaManager {
    public static final String NOTIFICATION_GROUP_FULLSCREEN = "fullScreen";
    public static final String TAG = "KaManager";

    private static void addAutoStartList(Context context) {
        Object object = (ActivityManager)context.getSystemService("activity");
        String string2 = context.getPackageName();
        boolean bl = true;
        SystemApiUtil.setAutoStartEnable((ActivityManager)object, string2, bl);
        boolean bl2 = SystemApiUtil.isItel();
        if (bl2) {
            object = context.getPackageName();
            string2 = null;
            SystemApiUtil.setForbiddenAutoRunPackages(context, (String)object, false);
            object = context.getPackageName();
            SystemApiUtil.setForbiddenLinkRunPackages(context, (String)object, false);
        }
    }

    private static void addCleanProtectList(Context object) {
        ActivityManager activityManager = (ActivityManager)((Context)object).getSystemService("activity");
        object = ((Context)object).getPackageName();
        SystemApiUtil.setCleanProtect(activityManager, (String)object, true);
    }

    public static void init(Context object) {
        String string2 = TAG;
        KaManager.addAutoStartList((Context)object);
        KaManager.addCleanProtectList((Context)object);
        AccountUtils.autoSyncStart((Context)object);
        object = "hook auto live success";
        try {
            c.a(string2, (String)object);
        }
        catch (Throwable throwable) {
            String string3 = "";
            c.c(string2, throwable, string3);
        }
    }
}

