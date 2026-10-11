package com.transsion.api.gateway.utils;

/* compiled from: source */
public class PermissionUtils {
    public static boolean lacksPermission(String str) {
        try {
            if (ContextUtils.getContext().checkSelfPermission(str) == -1) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean lacksPermissions(String... strArr) {
        for (String lacksPermission : strArr) {
            if (lacksPermission(lacksPermission)) {
                return true;
            }
        }
        return false;
    }
}
