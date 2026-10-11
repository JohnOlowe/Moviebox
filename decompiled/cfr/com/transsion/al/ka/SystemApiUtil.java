/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.al.ka;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.transsion.al.ka.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;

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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List getAutoStartList(ActivityManager object) {
        GenericDeclaration genericDeclaration = object.getClass();
        Object object2 = null;
        String string2 = "getAutoStartList";
        try {
            genericDeclaration = ((Class)genericDeclaration).getMethod(string2, null);
            object = ((Method)genericDeclaration).invoke(object, null);
            object2 = object = (List)object;
        }
        catch (Throwable throwable) {}
        if (object2 != null) return object2;
        return new ArrayList();
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static List getForbiddenAutoRunPackages(Context object) {
        Object object2 = new ArrayList();
        Object object3 = GET_TYPE;
        Object object4 = SystemApiUtil.getForceStopMethod((Context)object, GET_AUTO_METHOD, (String)object3);
        if (object4 != null) {
            object3 = "activity";
            object = ((Context)object).getSystemService((String)object3);
            object = (ActivityManager)object;
            boolean bl3 = false;
            object3 = null;
            object = ((Method)object4).invoke(object, null);
            return object = (ArrayList)object;
        }
        object4 = SP_AUTO_START;
        boolean bl = false;
        object3 = null;
        if ((object = ((Context)object).getSharedPreferences((String)object4, 0).getAll()) == null) return object2;
        boolean bl2 = object.isEmpty();
        if (bl2) return object2;
        object = object.entrySet().iterator();
        while (bl2 = object.hasNext()) {
            object4 = (Map.Entry)object.next();
            if (object4 == null || !(bl = ((Boolean)(object3 = (Boolean)object4.getValue())).booleanValue())) continue;
            object4 = (String)object4.getKey();
            ((ArrayList)object2).add(object4);
        }
        return object2;
        catch (Throwable throwable) {}
        return object2;
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static List getForbiddenLinkRunPackages(Context object) {
        Object object2 = new ArrayList();
        Object object3 = GET_TYPE;
        Object object4 = SystemApiUtil.getForceStopMethod((Context)object, GET_LINK_METHOD, (String)object3);
        if (object4 != null) {
            object3 = "activity";
            object = ((Context)object).getSystemService((String)object3);
            object = (ActivityManager)object;
            boolean bl3 = false;
            object3 = null;
            object = ((Method)object4).invoke(object, null);
            return object = (ArrayList)object;
        }
        object4 = SP_LINK_START;
        boolean bl = false;
        object3 = null;
        if ((object = ((Context)object).getSharedPreferences((String)object4, 0).getAll()) == null) return object2;
        boolean bl2 = object.isEmpty();
        if (bl2) return object2;
        object = object.entrySet().iterator();
        while (bl2 = object.hasNext()) {
            object4 = (Map.Entry)object.next();
            if (object4 == null || !(bl = ((Boolean)(object3 = (Boolean)object4.getValue())).booleanValue())) continue;
            object4 = (String)object4.getKey();
            ((ArrayList)object2).add(object4);
        }
        return object2;
        catch (Throwable throwable) {}
        return object2;
    }

    /*
     * Exception decompiling
     */
    private static Method getForceStopMethod(Context var0, String var1_2, String var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 14[TRYBLOCK] [15 : 311->314)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static String getMeizuFlymeOSFlag() {
        return SystemApiUtil.getSystemProperty("ro.build.display.id", "");
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getMiuiVersionName() {
        Object object;
        Object object2;
        block8: {
            object2 = new Properties();
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 26;
            if (n8 >= n9) break block8;
            File file = Environment.getRootDirectory();
            String string2 = "build.prop";
            File file2 = new File(file, string2);
            object = new FileInputStream(file2);
            ((Properties)object2).load((InputStream)object);
            {
                catch (Throwable throwable) {}
            }
            ((FileInputStream)object).close();
            catch (Throwable throwable) {
                n8 = 0;
                object = null;
                if (object == null) break block8;
                try {
                    ((FileInputStream)object).close();
                }
                catch (Throwable throwable2) {
                    throwable2.printStackTrace();
                }
            }
        }
        if ((object2 = ((Properties)object2).getProperty((String)(object = KEY_MIUI_VERSION_NAME), null)) == null) {
            object2 = SystemApiUtil.getSystemProperty((String)object, null);
        }
        if (object2 == null) return object2;
        return ((String)object2).toLowerCase();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getSystem() {
        Object object;
        Object object2;
        block22: {
            FileInputStream fileInputStream;
            block21: {
                String string2;
                block20: {
                    Object object3;
                    boolean bl;
                    object2 = "";
                    String string3 = KEY_MIUI_VERSION_NAME;
                    object = sysName;
                    if (object != null) {
                        return object;
                    }
                    object = null;
                    try {
                        string2 = SystemApiUtil.getSystemProperty(string3, (String)object2);
                        bl = ((String)object2).equals(string2);
                        string2 = SYS_MIUI;
                        if (!bl) {
                            return string2;
                        }
                        object2 = new Properties();
                        File file = Environment.getRootDirectory();
                        String string4 = "build.prop";
                        object3 = new File(file, string4);
                        fileInputStream = new FileInputStream((File)object3);
                    }
                    catch (Throwable throwable) {}
                    try {
                        ((Properties)object2).load(fileInputStream);
                        object3 = KEY_MIUI_VERSION_CODE;
                        object3 = ((Properties)object2).getProperty((String)object3, null);
                        if (object3 != null || (string3 = ((Properties)object2).getProperty(string3, null)) != null) break block20;
                        string3 = KEY_MIUI_INTERNAL_STORAGE;
                        if ((string3 = ((Properties)object2).getProperty(string3, null)) != null) break block20;
                        string3 = KEY_EMUI_API_LEVEL;
                        if ((string3 = ((Properties)object2).getProperty(string3, null)) == null) {
                            string3 = KEY_EMUI_VERSION;
                            if ((string3 = ((Properties)object2).getProperty(string3, null)) == null && (object2 = ((Properties)object2).getProperty(string3 = KEY_EMUI_CONFIG_HW_SYS_VERSION, null)) == null) {
                                object2 = SystemApiUtil.getMeizuFlymeOSFlag();
                                if (object2 == null) break block21;
                                object2 = SystemApiUtil.getMeizuFlymeOSFlag();
                                if ((object2 = ((String)object2).toLowerCase()) == null) break block21;
                                object2 = SystemApiUtil.getMeizuFlymeOSFlag();
                                bl = ((String)(object2 = ((String)object2).toLowerCase())).contains(string3 = "flyme");
                                if (bl) {
                                    sysName = object2 = SYS_FLYME;
                                }
                                break block21;
                            }
                        }
                        object2 = SYS_EMUI;
                        sysName = object2;
                        break block21;
                    }
                    catch (Throwable throwable) {
                        object = fileInputStream;
                        break block22;
                    }
                }
                sysName = string2;
            }
            try {
                fileInputStream.close();
                return sysName;
            }
            catch (Throwable throwable) {
                return sysName;
            }
        }
        try {
            object2 = sysName;
            return object2;
        }
        finally {
            if (object != null) {
                ((FileInputStream)object).close();
            }
        }
    }

    private static String getSystemProperty(String object, String string2) {
        Object object2;
        int n8 = 1;
        int n9 = 2;
        Object object3 = "android.os.SystemProperties";
        try {
            object3 = Class.forName((String)object3);
            object2 = GET_TYPE;
        }
        catch (Throwable throwable) {
            c.c("KaManager", throwable, "");
            return string2;
        }
        Class[] classArray = new Class[n9];
        Class<String> clazz = String.class;
        classArray[0] = clazz;
        classArray[n8] = clazz;
        object2 = ((Class)object3).getMethod((String)object2, classArray);
        Object[] objectArray = new Object[n9];
        objectArray[0] = object;
        objectArray[n8] = string2;
        object = ((Method)object2).invoke(object3, objectArray);
        return (String)object;
    }

    public static boolean isItel() {
        String string2;
        String string3 = "itel";
        String string4 = Build.MANUFACTURER;
        boolean bl = string3.equalsIgnoreCase(string4);
        if (!bl && !(bl = string3.equalsIgnoreCase(string4 = SystemApiUtil.getSystemProperty("ro.tranos.type", string2 = "")))) {
            bl = false;
            string4 = null;
        } else {
            bl = true;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List resetAutoStartList(ActivityManager object) {
        GenericDeclaration genericDeclaration = object.getClass();
        Object object2 = null;
        String string2 = "resetAutoStartList";
        try {
            genericDeclaration = ((Class)genericDeclaration).getMethod(string2, null);
            object = ((Method)genericDeclaration).invoke(object, null);
            object2 = object = (List)object;
        }
        catch (Throwable throwable) {}
        if (object2 != null) return object2;
        return new ArrayList();
    }

    public static boolean setAutoStartEnable(ActivityManager object, String string2, boolean bl) {
        Class clazz;
        Class[] classArray;
        int n8 = 2;
        boolean bl2 = true;
        String string3 = "KaManager";
        String string4 = "setAutoStartEnable";
        GenericDeclaration genericDeclaration = object.getClass();
        try {
            classArray = new Class[n8];
            clazz = String.class;
        }
        catch (Throwable throwable) {
            c.c(string3, throwable, string4);
            return false;
        }
        classArray[0] = clazz;
        clazz = Boolean.TYPE;
        classArray[bl2] = clazz;
        genericDeclaration = ((Class)genericDeclaration).getMethod(string4, classArray);
        Boolean bl3 = bl;
        Object[] objectArray = new Object[n8];
        objectArray[0] = string2;
        objectArray[bl2] = bl3;
        ((Method)genericDeclaration).invoke(object, objectArray);
        object = "hook setAutoStartEnable live success";
        c.a(string3, (String)object);
        return bl2;
    }

    public static boolean setCleanProtect(ActivityManager object, String string2, boolean bl) {
        Class clazz;
        Class[] classArray;
        int n8 = 2;
        boolean bl2 = true;
        String string3 = "KaManager";
        String string4 = "setCleanProtect";
        GenericDeclaration genericDeclaration = object.getClass();
        try {
            classArray = new Class[n8];
            clazz = String.class;
        }
        catch (Throwable throwable) {
            c.c(string3, throwable, string4);
            return false;
        }
        classArray[0] = clazz;
        clazz = Boolean.TYPE;
        classArray[bl2] = clazz;
        genericDeclaration = ((Class)genericDeclaration).getMethod(string4, classArray);
        Boolean bl3 = bl;
        Object[] objectArray = new Object[n8];
        objectArray[0] = string2;
        objectArray[bl2] = bl3;
        ((Method)genericDeclaration).invoke(object, objectArray);
        object = "hook setCleanProtect live success";
        c.a(string3, (String)object);
        return bl2;
    }

    public static void setForbiddenAutoRunPackages(Context object, String string2, boolean bl) {
        String string3 = "KaManager";
        Object[] objectArray = "set";
        Method method = SystemApiUtil.getForceStopMethod((Context)object, SET_AUTO_METHOD, (String)objectArray);
        if (method != null) {
            objectArray = "activity";
            object = ((Context)object).getSystemService((String)objectArray);
            object = (ActivityManager)object;
            Boolean bl2 = bl;
            int n8 = 2;
            objectArray = new Object[n8];
            objectArray[0] = string2;
            int n9 = 1;
            objectArray[n9] = bl2;
            method.invoke(object, objectArray);
            object = "hook setForbiddenAutoRunPackages live success";
            try {
                c.a(string3, (String)object);
            }
            catch (Throwable throwable) {
                string2 = "setForbiddenAutoRunPackages";
                c.c(string3, throwable, string2);
            }
        } else {
            string3 = SP_AUTO_START;
            object = ((Context)object).getSharedPreferences(string3, 0).edit().putBoolean(string2, bl);
            object.apply();
        }
    }

    public static void setForbiddenLinkRunPackages(Context object, String string2, boolean bl) {
        Object[] objectArray = "set";
        Object object2 = SystemApiUtil.getForceStopMethod((Context)object, SET_LINK_METHOD, (String)objectArray);
        if (object2 != null) {
            objectArray = "activity";
            object = ((Context)object).getSystemService((String)objectArray);
            object = (ActivityManager)object;
            Object object3 = bl;
            int n8 = 2;
            objectArray = new Object[n8];
            objectArray[0] = string2;
            int n9 = 1;
            objectArray[n9] = object3;
            try {
                ((Method)object2).invoke(object, objectArray);
            }
            catch (Throwable throwable) {
                string2 = "KaManager";
                object3 = "setForbiddenLinkRunPackages";
                c.c(string2, throwable, (String)object3);
            }
        } else {
            object2 = SP_LINK_START;
            object = ((Context)object).getSharedPreferences((String)object2, 0).edit().putBoolean(string2, bl);
            object.apply();
        }
    }
}

