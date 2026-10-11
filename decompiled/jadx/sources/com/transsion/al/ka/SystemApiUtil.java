package com.transsion.al.ka;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: source */
public class SystemApiUtil {
    private static final String GET_AUTO_METHOD = "get_auto_method";
    private static final String GET_LINK_METHOD = "get_Link_method";
    private static final String GET_TYPE = "get";
    private static final String KEY_EMUI_API_LEVEL = "ro.build.hw_emui_api_level";
    private static final String KEY_EMUI_CONFIG_HW_SYS_VERSION = "ro.confg.hw_systemversion";
    private static final String KEY_EMUI_VERSION = "ro.build.version.emui";
    private static final String KEY_MIUI_INTERNAL_STORAGE = "ro.miui.internal.storage";
    private static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String SET_AUTO_METHOD = "set_auto_method";
    private static final String SET_LINK_METHOD = "set_Link_method";
    private static final String SET_TYPE = "set";
    private static final String SP_AUTO_START = "auto_start";
    private static final String SP_LINK_START = "link_start";
    public static final String SYS_EMUI = "sys_emui";
    public static final String SYS_FLYME = "sys_flyme";
    public static final String SYS_MIUI = "sys_miui";
    private static String sysName;

    public static List<String> getAutoStartList(ActivityManager activityManager) {
        List<String> list = null;
        try {
            list = (List) activityManager.getClass().getMethod("getAutoStartList", (Class[]) null).invoke(activityManager, (Object[]) null);
        } catch (Throwable unused) {
        }
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static List<String> getForbiddenAutoRunPackages(Context context) {
        ArrayList arrayList = new ArrayList();
        Method forceStopMethod = getForceStopMethod(context, GET_AUTO_METHOD, GET_TYPE);
        if (forceStopMethod != null) {
            try {
                return (ArrayList) forceStopMethod.invoke((ActivityManager) context.getSystemService("activity"), (Object[]) null);
            } catch (Throwable unused) {
                return arrayList;
            }
        } else {
            Map<String, ?> all = context.getSharedPreferences(SP_AUTO_START, 0).getAll();
            if (all == null || all.isEmpty()) {
                return arrayList;
            }
            for (Map.Entry next : all.entrySet()) {
                if (next != null && ((Boolean) next.getValue()).booleanValue()) {
                    arrayList.add((String) next.getKey());
                }
            }
            return arrayList;
        }
    }

    public static List<String> getForbiddenLinkRunPackages(Context context) {
        ArrayList arrayList = new ArrayList();
        Method forceStopMethod = getForceStopMethod(context, GET_LINK_METHOD, GET_TYPE);
        if (forceStopMethod != null) {
            try {
                return (ArrayList) forceStopMethod.invoke((ActivityManager) context.getSystemService("activity"), (Object[]) null);
            } catch (Throwable unused) {
                return arrayList;
            }
        } else {
            Map<String, ?> all = context.getSharedPreferences(SP_LINK_START, 0).getAll();
            if (all == null || all.isEmpty()) {
                return arrayList;
            }
            for (Map.Entry next : all.entrySet()) {
                if (next != null && ((Boolean) next.getValue()).booleanValue()) {
                    arrayList.add((String) next.getKey());
                }
            }
            return arrayList;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0047, code lost:
        r8 = 65535;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0048, code lost:
        if (r8 == 0) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004a, code lost:
        if (r8 == 1) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x004c, code lost:
        if (r8 == 2) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x004e, code lost:
        if (r8 == 3) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0050, code lost:
        r8 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0052, code lost:
        r8 = "getForbiddenLinkRunPackages";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0055, code lost:
        r8 = "setForbiddenLinkRunPackages";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0058, code lost:
        r8 = "getForbiddenAutoRunPackages";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x005b, code lost:
        r8 = "setForbiddenAutoRunPackages";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x005d, code lost:
        if (r8 == null) goto L_0x0085;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0065, code lost:
        if (SET_TYPE.equals(r9) == false) goto L_0x007b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0067, code lost:
        r7 = r7.getClass().getMethod(r8, new java.lang.Class[]{java.lang.String.class, java.lang.Boolean.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007a, code lost:
        return r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r7 = r7.getClass().getMethod(r8, (java.lang.Class[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0084, code lost:
        return r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.reflect.Method getForceStopMethod(android.content.Context r7, java.lang.String r8, java.lang.String r9) {
        /*
            r0 = 0
            r1 = 2
            r2 = 1
            java.lang.Class<com.transsion.al.ka.SystemApiUtil> r3 = com.transsion.al.ka.SystemApiUtil.class
            monitor-enter(r3)
            r4 = 0
            java.lang.String r5 = "activity"
            java.lang.Object r7 = r7.getSystemService(r5)     // Catch:{ all -> 0x0085 }
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7     // Catch:{ all -> 0x0085 }
            if (r7 != 0) goto L_0x0016
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            return r4
        L_0x0013:
            r7 = move-exception
            goto L_0x0087
        L_0x0016:
            int r5 = r8.hashCode()     // Catch:{ all -> 0x0085 }
            r6 = 3
            switch(r5) {
                case -584672760: goto L_0x003d;
                case 326079764: goto L_0x0033;
                case 433280317: goto L_0x0029;
                case 1344032841: goto L_0x001f;
                default: goto L_0x001e;
            }     // Catch:{ all -> 0x0085 }
        L_0x001e:
            goto L_0x0047
        L_0x001f:
            java.lang.String r5 = "set_Link_method"
            boolean r8 = r8.equals(r5)     // Catch:{ all -> 0x0085 }
            if (r8 == 0) goto L_0x0047
            r8 = r1
            goto L_0x0048
        L_0x0029:
            java.lang.String r5 = "get_Link_method"
            boolean r8 = r8.equals(r5)     // Catch:{ all -> 0x0085 }
            if (r8 == 0) goto L_0x0047
            r8 = r6
            goto L_0x0048
        L_0x0033:
            java.lang.String r5 = "set_auto_method"
            boolean r8 = r8.equals(r5)     // Catch:{ all -> 0x0085 }
            if (r8 == 0) goto L_0x0047
            r8 = r0
            goto L_0x0048
        L_0x003d:
            java.lang.String r5 = "get_auto_method"
            boolean r8 = r8.equals(r5)     // Catch:{ all -> 0x0085 }
            if (r8 == 0) goto L_0x0047
            r8 = r2
            goto L_0x0048
        L_0x0047:
            r8 = -1
        L_0x0048:
            if (r8 == 0) goto L_0x005b
            if (r8 == r2) goto L_0x0058
            if (r8 == r1) goto L_0x0055
            if (r8 == r6) goto L_0x0052
            r8 = r4
            goto L_0x005d
        L_0x0052:
            java.lang.String r8 = "getForbiddenLinkRunPackages"
            goto L_0x005d
        L_0x0055:
            java.lang.String r8 = "setForbiddenLinkRunPackages"
            goto L_0x005d
        L_0x0058:
            java.lang.String r8 = "getForbiddenAutoRunPackages"
            goto L_0x005d
        L_0x005b:
            java.lang.String r8 = "setForbiddenAutoRunPackages"
        L_0x005d:
            if (r8 == 0) goto L_0x0085
            java.lang.String r5 = "set"
            boolean r9 = r5.equals(r9)     // Catch:{ all -> 0x0085 }
            if (r9 == 0) goto L_0x007b
            java.lang.Class r7 = r7.getClass()     // Catch:{ all -> 0x0085 }
            java.lang.Class[] r9 = new java.lang.Class[r1]     // Catch:{ all -> 0x0085 }
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r9[r0] = r1     // Catch:{ all -> 0x0085 }
            java.lang.Class r0 = java.lang.Boolean.TYPE     // Catch:{ all -> 0x0085 }
            r9[r2] = r0     // Catch:{ all -> 0x0085 }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x0085 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            return r7
        L_0x007b:
            java.lang.Class r7 = r7.getClass()     // Catch:{ all -> 0x0085 }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r4)     // Catch:{ all -> 0x0085 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            return r7
        L_0x0085:
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            return r4
        L_0x0087:
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.al.ka.SystemApiUtil.getForceStopMethod(android.content.Context, java.lang.String, java.lang.String):java.lang.reflect.Method");
    }

    public static String getMeizuFlymeOSFlag() {
        return getSystemProperty("ro.build.display.id", "");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002b A[SYNTHETIC, Splitter:B:14:0x002b] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getMiuiVersionName() {
        /*
            java.util.Properties r0 = new java.util.Properties
            r0.<init>()
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            r3 = 0
            if (r1 >= r2) goto L_0x002e
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch:{ all -> 0x0028 }
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x0028 }
            java.io.File r4 = android.os.Environment.getRootDirectory()     // Catch:{ all -> 0x0028 }
            java.lang.String r5 = "build.prop"
            r2.<init>(r4, r5)     // Catch:{ all -> 0x0028 }
            r1.<init>(r2)     // Catch:{ all -> 0x0028 }
            r0.load(r1)     // Catch:{ all -> 0x0029 }
            r1.close()     // Catch:{ all -> 0x0023 }
            goto L_0x002e
        L_0x0023:
            r1 = move-exception
            r1.printStackTrace()
            goto L_0x002e
        L_0x0028:
            r1 = r3
        L_0x0029:
            if (r1 == 0) goto L_0x002e
            r1.close()     // Catch:{ all -> 0x0023 }
        L_0x002e:
            java.lang.String r1 = "ro.miui.ui.version.name"
            java.lang.String r0 = r0.getProperty(r1, r3)
            if (r0 != 0) goto L_0x003a
            java.lang.String r0 = getSystemProperty(r1, r3)
        L_0x003a:
            if (r0 == 0) goto L_0x0040
            java.lang.String r0 = r0.toLowerCase()
        L_0x0040:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.al.ka.SystemApiUtil.getMiuiVersionName():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:42:0x0093 */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0097 A[SYNTHETIC, Splitter:B:45:0x0097] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getSystem() {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "ro.miui.ui.version.name"
            java.lang.String r2 = sysName
            if (r2 == 0) goto L_0x0009
            return r2
        L_0x0009:
            r2 = 0
            java.lang.String r3 = getSystemProperty(r1, r0)     // Catch:{ all -> 0x0093 }
            boolean r0 = r0.equals(r3)     // Catch:{ all -> 0x0093 }
            java.lang.String r3 = "sys_miui"
            if (r0 != 0) goto L_0x0017
            return r3
        L_0x0017:
            java.util.Properties r0 = new java.util.Properties     // Catch:{ all -> 0x0093 }
            r0.<init>()     // Catch:{ all -> 0x0093 }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ all -> 0x0093 }
            java.io.File r5 = new java.io.File     // Catch:{ all -> 0x0093 }
            java.io.File r6 = android.os.Environment.getRootDirectory()     // Catch:{ all -> 0x0093 }
            java.lang.String r7 = "build.prop"
            r5.<init>(r6, r7)     // Catch:{ all -> 0x0093 }
            r4.<init>(r5)     // Catch:{ all -> 0x0093 }
            r0.load(r4)     // Catch:{ all -> 0x0084 }
            java.lang.String r5 = "ro.miui.ui.version.code"
            java.lang.String r5 = r0.getProperty(r5, r2)     // Catch:{ all -> 0x0084 }
            if (r5 != 0) goto L_0x008b
            java.lang.String r1 = r0.getProperty(r1, r2)     // Catch:{ all -> 0x0084 }
            if (r1 != 0) goto L_0x008b
            java.lang.String r1 = "ro.miui.internal.storage"
            java.lang.String r1 = r0.getProperty(r1, r2)     // Catch:{ all -> 0x0084 }
            if (r1 == 0) goto L_0x0046
            goto L_0x008b
        L_0x0046:
            java.lang.String r1 = "ro.build.hw_emui_api_level"
            java.lang.String r1 = r0.getProperty(r1, r2)     // Catch:{ all -> 0x0084 }
            if (r1 != 0) goto L_0x0086
            java.lang.String r1 = "ro.build.version.emui"
            java.lang.String r1 = r0.getProperty(r1, r2)     // Catch:{ all -> 0x0084 }
            if (r1 != 0) goto L_0x0086
            java.lang.String r1 = "ro.confg.hw_systemversion"
            java.lang.String r0 = r0.getProperty(r1, r2)     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x005f
            goto L_0x0086
        L_0x005f:
            java.lang.String r0 = getMeizuFlymeOSFlag()     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x008d
            java.lang.String r0 = getMeizuFlymeOSFlag()     // Catch:{ all -> 0x0084 }
            java.lang.String r0 = r0.toLowerCase()     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x008d
            java.lang.String r0 = getMeizuFlymeOSFlag()     // Catch:{ all -> 0x0084 }
            java.lang.String r0 = r0.toLowerCase()     // Catch:{ all -> 0x0084 }
            java.lang.String r1 = "flyme"
            boolean r0 = r0.contains(r1)     // Catch:{ all -> 0x0084 }
            if (r0 == 0) goto L_0x008d
            java.lang.String r0 = "sys_flyme"
            sysName = r0     // Catch:{ all -> 0x0084 }
            goto L_0x008d
        L_0x0084:
            r2 = r4
            goto L_0x0093
        L_0x0086:
            java.lang.String r0 = "sys_emui"
            sysName = r0     // Catch:{ all -> 0x0084 }
            goto L_0x008d
        L_0x008b:
            sysName = r3     // Catch:{ all -> 0x0084 }
        L_0x008d:
            r4.close()     // Catch:{ all -> 0x0090 }
        L_0x0090:
            java.lang.String r0 = sysName
            return r0
        L_0x0093:
            java.lang.String r0 = sysName     // Catch:{ all -> 0x009b }
            if (r2 == 0) goto L_0x009a
            r2.close()     // Catch:{ all -> 0x009a }
        L_0x009a:
            return r0
        L_0x009b:
            r0 = move-exception
            if (r2 == 0) goto L_0x00a1
            r2.close()     // Catch:{ all -> 0x00a1 }
        L_0x00a1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.al.ka.SystemApiUtil.getSystem():java.lang.String");
    }

    private static String getSystemProperty(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Class<String> cls2 = String.class;
            return (String) cls.getMethod(GET_TYPE, new Class[]{cls2, cls2}).invoke(cls, new Object[]{str, str2});
        } catch (Throwable th2) {
            c.c(KaManager.TAG, th2, "");
            return str2;
        }
    }

    public static boolean isItel() {
        if ("itel".equalsIgnoreCase(Build.MANUFACTURER) || "itel".equalsIgnoreCase(getSystemProperty("ro.tranos.type", ""))) {
            return true;
        }
        return false;
    }

    public static List<String> resetAutoStartList(ActivityManager activityManager) {
        List<String> list = null;
        try {
            list = (List) activityManager.getClass().getMethod("resetAutoStartList", (Class[]) null).invoke(activityManager, (Object[]) null);
        } catch (Throwable unused) {
        }
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static boolean setAutoStartEnable(ActivityManager activityManager, String str, boolean z10) {
        Class<?> cls = activityManager.getClass();
        try {
            cls.getMethod("setAutoStartEnable", new Class[]{String.class, Boolean.TYPE}).invoke(activityManager, new Object[]{str, Boolean.valueOf(z10)});
            c.a(KaManager.TAG, "hook setAutoStartEnable live success");
            return true;
        } catch (Throwable th2) {
            c.c(KaManager.TAG, th2, "setAutoStartEnable");
            return false;
        }
    }

    public static boolean setCleanProtect(ActivityManager activityManager, String str, boolean z10) {
        Class<?> cls = activityManager.getClass();
        try {
            cls.getMethod("setCleanProtect", new Class[]{String.class, Boolean.TYPE}).invoke(activityManager, new Object[]{str, Boolean.valueOf(z10)});
            c.a(KaManager.TAG, "hook setCleanProtect live success");
            return true;
        } catch (Throwable th2) {
            c.c(KaManager.TAG, th2, "setCleanProtect");
            return false;
        }
    }

    public static void setForbiddenAutoRunPackages(Context context, String str, boolean z10) {
        Method forceStopMethod = getForceStopMethod(context, SET_AUTO_METHOD, SET_TYPE);
        if (forceStopMethod != null) {
            try {
                forceStopMethod.invoke((ActivityManager) context.getSystemService("activity"), new Object[]{str, Boolean.valueOf(z10)});
                c.a(KaManager.TAG, "hook setForbiddenAutoRunPackages live success");
            } catch (Throwable th2) {
                c.c(KaManager.TAG, th2, "setForbiddenAutoRunPackages");
            }
        } else {
            context.getSharedPreferences(SP_AUTO_START, 0).edit().putBoolean(str, z10).apply();
        }
    }

    public static void setForbiddenLinkRunPackages(Context context, String str, boolean z10) {
        Method forceStopMethod = getForceStopMethod(context, SET_LINK_METHOD, SET_TYPE);
        if (forceStopMethod != null) {
            try {
                forceStopMethod.invoke((ActivityManager) context.getSystemService("activity"), new Object[]{str, Boolean.valueOf(z10)});
            } catch (Throwable th2) {
                c.c(KaManager.TAG, th2, "setForbiddenLinkRunPackages");
            }
        } else {
            context.getSharedPreferences(SP_LINK_START, 0).edit().putBoolean(str, z10).apply();
        }
    }
}
