/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.transsion.api.gateway.utils.ContextUtils;
import com.transsion.api.gateway.utils.DeviceUtils$1;
import com.transsion.api.gateway.utils.EncoderUtil;
import com.transsion.api.gateway.utils.PermissionUtils;
import com.transsion.api.gateway.utils.a;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.TimeZone;

public class DeviceUtils {
    private static String mAndroidId = "";
    private static String mGAId = "";
    private static String mImei = "";
    private static String osVersion = "";

    public static /* synthetic */ String access$000() {
        return mGAId;
    }

    public static /* synthetic */ String access$002(String string2) {
        mGAId = string2;
        return string2;
    }

    private static void appendNumber(StringBuilder stringBuilder, int n8, int n9) {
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
    private static String createGmtOffsetString(boolean bl, boolean bl2, int n8) {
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
        DeviceUtils.appendNumber(stringBuilder, n9, (int)var0_1);
        if (var1_3 != false) {
            char c9 = ':';
            stringBuilder.append(c9);
        }
        DeviceUtils.appendNumber(stringBuilder, n9, (int)(var2_4 %= 60));
        return stringBuilder.toString();
    }

    public static String getAndroidID() {
        Object object = mAndroidId;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            return mAndroidId;
        }
        object = ContextUtils.getContext().getContentResolver();
        String string2 = "android_id";
        boolean bl2 = TextUtils.isEmpty((CharSequence)(object = Settings.Secure.getString((ContentResolver)object, string2)));
        if (!bl2) {
            object = ((String)object).trim();
        }
        object = (bl2 = TextUtils.isEmpty((CharSequence)object)) ? "" : EncoderUtil.EncoderByAlgorithm((String)object);
        mAndroidId = object;
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getBTMAC() {
        String string2;
        BluetoothAdapter bluetoothAdapter;
        String string3 = "";
        try {
            bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
            string2 = "android.permission.BLUETOOTH";
        }
        catch (Exception exception) {
            return string3;
        }
        boolean bl = PermissionUtils.lacksPermission(string2);
        if (bl) return string3;
        if (bluetoothAdapter == null) return string3;
        return bluetoothAdapter.getAddress();
    }

    public static String getBatteryCapacity(Context object) {
        double d9;
        GenericDeclaration genericDeclaration = null;
        int n8 = 1;
        String string2 = "com.android.internal.os.PowerProfile";
        GenericDeclaration genericDeclaration2 = Class.forName(string2);
        Class[] classArray = new Class[n8];
        Class<Context> clazz = Context.class;
        classArray[0] = clazz;
        genericDeclaration2 = ((Class)genericDeclaration2).getConstructor(classArray);
        Object object2 = new Object[n8];
        object2[0] = object;
        object = ((Constructor)genericDeclaration2).newInstance(object2);
        genericDeclaration = Class.forName(string2);
        object2 = "getBatteryCapacity";
        string2 = null;
        genericDeclaration = ((Class)genericDeclaration).getMethod((String)object2, null);
        object = ((Method)genericDeclaration).invoke(object, null);
        object = (Double)object;
        try {
            d9 = (Double)object;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            d9 = 0.0;
        }
        object = new StringBuilder();
        ((StringBuilder)object).append(d9);
        ((StringBuilder)object).append(" mAh");
        return String.valueOf(((StringBuilder)object).toString());
    }

    public static String getCountryZipCode(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    public static String getGAId() {
        int n8;
        Object object = mGAId;
        if (object == null || (n8 = ((String)object).length()) == 0) {
            DeviceUtils$1 deviceUtils$1 = new DeviceUtils$1();
            object = new Thread(deviceUtils$1);
            ((Thread)object).start();
        }
        return mGAId;
    }

    public static String getIMEI(int n8) {
        Object object;
        block29: {
            int n9;
            block28: {
                Object object2;
                n9 = 0;
                int n10 = 1;
                try {
                    object2 = ContextUtils.getContext();
                }
                catch (Exception exception) {
                    return "";
                }
                object2 = ((Context)object2).getApplicationContext();
                object = "phone";
                object2 = ((Context)object2).getSystemService((String)object);
                object2 = (TelephonyManager)object2;
                object = object2.getClass();
                Object object3 = "getImei";
                Class<Integer> clazz = Integer.TYPE;
                Object[] objectArray = new Class[n10];
                objectArray[0] = clazz;
                object = ((Class)object).getMethod((String)object3, (Class<?>[])objectArray);
                object3 = n8;
                objectArray = new Object[n10];
                objectArray[0] = object3;
                object = ((Method)object).invoke(object2, objectArray);
                object = (String)object;
                boolean bl = TextUtils.isEmpty((CharSequence)object);
                if (!bl) break block28;
                object = object2.getClass();
                object3 = "getDeviceId";
                objectArray = new Class[n10];
                objectArray[0] = clazz;
                object = ((Class)object).getMethod((String)object3, (Class<?>[])objectArray);
                Object object4 = n8;
                Object[] objectArray2 = new Object[n10];
                objectArray2[0] = object4;
                object = object4 = ((Method)object).invoke(object2, objectArray2);
                object = (String)object4;
            }
            n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            if (n8 != 0) break block29;
            n8 = ((String)object).length();
            n9 = 15;
            if (n8 < n9) break block29;
            object = EncoderUtil.EncoderByAlgorithm(object);
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getIMSI() {
        String string2;
        block17: {
            int n8;
            Object object;
            Object object2;
            block16: {
                string2 = "";
                try {
                    object2 = ContextUtils.getContext();
                    object = "phone";
                }
                catch (Exception exception) {
                    return string2;
                }
                object = ((Context)object2).getSystemService((String)object);
                object = (TelephonyManager)object;
                PackageManager packageManager = ((Context)object2).getPackageManager();
                String string3 = "android.permission.READ_PHONE_STATE";
                object2 = ((Context)object2).getApplicationContext();
                object2 = ((Context)object2).getPackageName();
                n8 = packageManager.checkPermission(string3, (String)object2);
                if (n8 == 0) break block16;
                return DeviceUtils.getSimOperator();
            }
            if (object != null) {
                object2 = ((TelephonyManager)object).getSubscriberId();
            } else {
                n8 = 0;
                object2 = null;
            }
            if (object2 == null) {
                return string2;
            }
            int n9 = ((String)object2).length();
            int n10 = 8;
            if (n9 < n10) break block17;
            n9 = 0;
            object = null;
            return ((String)object2).substring(0, n10);
        }
        return string2;
    }

    public static String getIMSI(int n8) {
        block17: {
            Object object;
            boolean bl = false;
            int n9 = 1;
            try {
                object = ContextUtils.getContext();
            }
            catch (Exception exception) {}
            object = ((Context)object).getApplicationContext();
            Object object2 = "phone";
            object = ((Context)object).getSystemService((String)object2);
            object = (TelephonyManager)object;
            object2 = object.getClass();
            String string2 = "getSubscriberId";
            Class[] classArray = new Class[n9];
            Class<Integer> clazz = Integer.TYPE;
            classArray[0] = clazz;
            object2 = ((Class)object2).getMethod(string2, classArray);
            Object object3 = n8;
            Object[] objectArray = new Object[n9];
            objectArray[0] = object3;
            object3 = ((Method)object2).invoke(object, objectArray);
            object3 = (String)object3;
            bl = TextUtils.isEmpty((CharSequence)object3);
            if (bl) break block17;
            return EncoderUtil.EncoderByAlgorithm((String)object3);
        }
        return "";
    }

    public static String getMcc() {
        int n8;
        String string2 = DeviceUtils.getSimOperator();
        int n9 = TextUtils.isEmpty(string2);
        if (n9 == 0 && (n9 = string2.length()) >= (n8 = 3)) {
            return string2.substring(0, n8);
        }
        return "";
    }

    public static String getMnc() {
        int n8;
        String string2 = DeviceUtils.getSimOperator();
        int n9 = TextUtils.isEmpty(string2);
        if (n9 == 0 && (n9 = string2.length()) >= (n8 = 3)) {
            return string2.substring(n8);
        }
        return "";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getOSVersion() {
        block19: {
            String string2;
            int n8 = 1;
            int n9 = 2;
            String string3 = "";
            Object object = osVersion;
            boolean bl = TextUtils.isEmpty((CharSequence)object);
            if (!bl) return osVersion;
            object = "android.os.SystemProperties";
            try {
                object = Class.forName((String)object);
                string2 = "get";
            }
            catch (Exception exception) {
                return osVersion;
            }
            Class[] classArray = new Class[n9];
            Class<String> clazz = String.class;
            classArray[0] = clazz;
            classArray[n8] = clazz;
            object = ((Class)object).getMethod(string2, classArray);
            Object[] objectArray = new Object[n9];
            String string4 = "ro.tranos.version";
            objectArray[0] = string4;
            objectArray[n8] = string3;
            Object var6_12 = null;
            Object object2 = ((Method)object).invoke(null, objectArray);
            String string5 = (String)object2;
            osVersion = string5;
            boolean bl2 = TextUtils.isEmpty(string5);
            if (!bl2) break block19;
            Object[] objectArray2 = new Object[n9];
            String string6 = "ro.os_product.version";
            objectArray2[0] = string6;
            objectArray2[n8] = string3;
            Object object3 = ((Method)object).invoke(null, objectArray2);
            object3 = (String)object3;
            osVersion = object3;
        }
        return osVersion;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getSerialNumber() {
        Object object;
        boolean bl = false;
        Object object2 = null;
        int n8 = 1;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 26;
        String string2 = "";
        if (n9 >= n10) {
            try {
                object = a.a();
            }
            catch (Exception exception) {
                object = string2;
            }
        } else {
            object = Build.SERIAL;
        }
        try {
            Object object3;
            n10 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
            if (n10 != 0 || (n10 = (int)(((String)(object3 = "unknown")).equals(object) ? 1 : 0)) != 0) {
                Class<String> clazz;
                object3 = "android.os.SystemProperties";
                object3 = Class.forName((String)object3);
                Object object4 = "get";
                Class[] classArray = new Class[n8];
                classArray[0] = clazz = String.class;
                object4 = ((Class)object3).getMethod((String)object4, classArray);
                Object[] objectArray = new Object[n8];
                String string3 = "ro.serialno";
                objectArray[0] = string3;
                object2 = ((Method)object4).invoke(object3, objectArray);
                object = object2 = (String)object2;
            }
        }
        catch (Exception exception) {}
        if (!(bl = TextUtils.isEmpty((CharSequence)object))) return EncoderUtil.EncoderByAlgorithm((String)object);
        return string2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String getSimOperator() {
        String string2;
        block6: {
            String string3;
            Object object;
            string2 = "";
            try {
                object = ContextUtils.getContext();
                string3 = "phone";
            }
            catch (Exception exception) {
                return string2;
            }
            object = ((Context)object).getSystemService(string3);
            object = (TelephonyManager)object;
            if (object == null) break block6;
            return ((TelephonyManager)object).getSimOperator();
        }
        return string2;
    }

    public static String getTimeZone() {
        TimeZone timeZone;
        try {
            timeZone = TimeZone.getDefault();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return "";
        }
        int n8 = timeZone.getRawOffset();
        boolean bl = true;
        return DeviceUtils.createGmtOffsetString(bl, bl, n8);
    }

    public static long getTotalRAM(Context object) {
        Object object2 = "activity";
        try {
            object = ((Context)object).getSystemService((String)object2);
        }
        catch (Exception exception) {
            return 0L;
        }
        object = (ActivityManager)object;
        object2 = new ActivityManager.MemoryInfo();
        ((ActivityManager)object).getMemoryInfo((ActivityManager.MemoryInfo)object2);
        return ((ActivityManager.MemoryInfo)object2).totalMem;
    }

    public static long getTotalROM(Context object) {
        Object object2;
        try {
            object2 = Environment.getDataDirectory();
        }
        catch (Exception exception) {
            return 0L;
        }
        object2 = ((File)object2).getPath();
        object = new StatFs((String)object2);
        long l8 = ((StatFs)object).getBlockCountLong();
        long l9 = ((StatFs)object).getBlockSizeLong();
        return l8 * l9;
    }

    public static String getVersionName() {
        Object object;
        block7: {
            block6: {
                object = ContextUtils.getContext();
                PackageManager packageManager = ((Context)object).getPackageManager();
                object = ((Context)object).getPackageName();
                object = packageManager.getPackageInfo((String)object, 0);
                if (object == null) break block6;
                try {
                    object = ((PackageInfo)object).versionName;
                    break block7;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
            object = "";
        }
        return object;
    }

    private static boolean isCurrentMainThread() {
        boolean bl;
        Thread thread;
        Thread thread2 = Thread.currentThread();
        if (thread2 == (thread = Looper.getMainLooper().getThread())) {
            bl = true;
        } else {
            bl = false;
            thread2 = null;
        }
        return bl;
    }

    public static boolean isPad() {
        Object object = ContextUtils.getContext();
        Resources resources = ((Context)object).getResources();
        boolean bl = false;
        if (resources != null) {
            object = ((Context)object).getResources().getConfiguration();
            int n8 = ((Configuration)object).screenLayout & 0xF;
            int n9 = 3;
            if (n8 >= n9) {
                bl = true;
            }
        }
        return bl;
    }
}

