/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.utils;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import com.transsion.core.log.ObjectLogUtils;
import com.transsion.push.utils.PushLogUtils;
import java.lang.reflect.Field;

public class StatusBarUtils {
    public static void setNavigationBarColor(Activity activity, int n8) {
        Window window = activity.getWindow();
        Resources resources = ((Context)activity).getResources();
        Resources.Theme theme = ((Context)activity).getTheme();
        n8 = resources.getColor(n8, theme);
        window.setNavigationBarColor(n8);
        activity.setImmersive(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void setNavigationBarLightMode(Activity object, boolean bl) {
        int n8;
        Class<View> clazz = View.class;
        Object object2 = "SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR";
        try {
            object2 = clazz.getField((String)object2);
            int n9 = ((Field)object2).getInt(clazz);
            if (n9 <= 0) return;
            object = ((Activity)object).getWindow();
            object = ((Window)object).getDecorView();
            if (!bl) {
                int n10 = ((View)object).getSystemUiVisibility() | n9;
                ((View)object).setSystemUiVisibility(n10);
                return;
            }
            int n8 = ((View)object).getSystemUiVisibility();
            n8 = n8 & (n9 ^= 0xFFFFFFFF);
        }
        catch (Exception exception) {
            object = PushLogUtils.LOG;
            String string2 = "not surport NavigationbarDarkMode";
            ((ObjectLogUtils)object).i(string2);
            return;
        }
        {
            ((View)object).setSystemUiVisibility(n8);
            return;
        }
    }

    public static void setStatusBarColor(Activity activity, int n8) {
        Window window = activity.getWindow();
        Resources resources = ((Context)activity).getResources();
        Resources.Theme theme = ((Context)activity).getTheme();
        n8 = resources.getColor(n8, theme);
        window.setStatusBarColor(n8);
        activity.setImmersive(true);
    }

    public static void setStatusBarLightMode(Window window, boolean bl) {
        int n8;
        View view = window.getDecorView();
        if (view == null) {
            return;
        }
        int n9 = view.getSystemUiVisibility();
        if (bl) {
            int n10 = -1 << -1;
            window.addFlags(n10);
            n8 = n9 | 0x2000;
        } else {
            n8 = n9 & 0xFFFFDFFF;
        }
        view.setSystemUiVisibility(n8);
    }
}

