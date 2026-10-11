/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.transsion.push.utils.o;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class NotificationAssistUtils {
    private static boolean a() {
        String string2 = "android.app.AppOpsManager";
        try {
            Class.forName(string2);
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
    }

    private static boolean b(Context object) {
        int n8 = 2;
        int n9 = 3;
        boolean bl = false;
        Object object2 = "checkOpNoThrow";
        Object object3 = "OP_POST_NOTIFICATION";
        boolean bl2 = NotificationAssistUtils.a();
        boolean bl3 = true;
        if (!bl2) {
            return bl3;
        }
        Object object4 = "appops";
        try {
            object4 = ((Context)object).getSystemService((String)object4);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
        object4 = (AppOpsManager)object4;
        Object object5 = ((Context)object).getApplicationInfo();
        object = ((Context)object).getApplicationContext();
        object = ((Context)object).getPackageName();
        int n10 = ((ApplicationInfo)object5).uid;
        Class<Object> clazz = AppOpsManager.class;
        clazz = clazz.getName();
        clazz = Class.forName((String)((Object)clazz));
        Class[] classArray = new Class[n9];
        Class<Object> clazz2 = Integer.TYPE;
        classArray[0] = clazz2;
        classArray[bl3] = clazz2;
        clazz2 = String.class;
        classArray[n8] = clazz2;
        object2 = clazz.getMethod((String)object2, classArray);
        object3 = clazz.getDeclaredField((String)object3);
        clazz = Integer.class;
        object3 = ((Field)object3).get(clazz);
        object3 = (Integer)object3;
        ((Integer)object3).intValue();
        object5 = n10;
        Object[] objectArray = new Object[n9];
        objectArray[0] = object3;
        objectArray[bl3] = object5;
        objectArray[n8] = object;
        object = ((Method)object2).invoke(object4, objectArray);
        object = (Integer)object;
        int n11 = (Integer)object;
        if (n11 == 0) {
            bl = bl3;
        }
        return bl;
    }

    public static boolean isOpenNotification(Context context) {
        NotificationManager notificationManager = (NotificationManager)context.getSystemService("notification");
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            boolean bl;
            if (notificationManager != null && !(bl = o.a(notificationManager))) {
                bl = false;
                context = null;
            } else {
                bl = true;
            }
            return bl;
        }
        return NotificationAssistUtils.b(context);
    }
}

