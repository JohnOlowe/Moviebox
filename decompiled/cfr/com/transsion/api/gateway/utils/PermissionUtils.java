/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import com.transsion.api.gateway.utils.ContextUtils;

public class PermissionUtils {
    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean lacksPermission(String string2) {
        Context context;
        boolean bl = false;
        try {
            context = ContextUtils.getContext();
        }
        catch (Exception exception) {
            return bl;
        }
        int n8 = context.checkSelfPermission(string2);
        int n9 = -1;
        if (n8 != n9) return bl;
        return true;
    }

    public static boolean lacksPermissions(String ... stringArray) {
        for (String string2 : stringArray) {
            boolean bl = PermissionUtils.lacksPermission(string2);
            if (!bl) continue;
            return true;
        }
        return false;
    }
}

