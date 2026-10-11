package com.transsion.api.gateway.utils;

import android.app.ActivityManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.cloud.tmc.kernel.constants.TmcConstants;
import java.lang.reflect.Method;
import java.util.TimeZone;

/* compiled from: source */
public class DeviceUtils {
    private static String mAndroidId = "";
    /* access modifiers changed from: private */
    public static String mGAId = "";
    private static String mImei = "";
    private static String osVersion = "";

    private static void appendNumber(StringBuilder sb2, int i11, int i12) {
        String num = Integer.toString(i12);
        for (int i13 = 0; i13 < i11 - num.length(); i13++) {
            sb2.append('0');
        }
        sb2.append(num);
    }

    private static String createGmtOffsetString(boolean z10, boolean z11, int i11) {
        char c11;
        int i12 = i11 / 60000;
        if (i12 < 0) {
            i12 = -i12;
            c11 = '-';
        } else {
            c11 = '+';
        }
        StringBuilder sb2 = new StringBuilder(9);
        if (z10) {
            sb2.append("GMT");
        }
        sb2.append(c11);
        appendNumber(sb2, 2, i12 / 60);
        if (z11) {
            sb2.append(':');
        }
        appendNumber(sb2, 2, i12 % 60);
        return sb2.toString();
    }

    public static String getAndroidID() {
        String str;
        if (!TextUtils.isEmpty(mAndroidId)) {
            return mAndroidId;
        }
        String string = Settings.Secure.getString(ContextUtils.getContext().getContentResolver(), "android_id");
        if (!TextUtils.isEmpty(string)) {
            string = string.trim();
        }
        if (TextUtils.isEmpty(string)) {
            str = "";
        } else {
            str = EncoderUtil.EncoderByAlgorithm(string);
        }
        mAndroidId = str;
        return str;
    }

    public static String getBTMAC() {
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (PermissionUtils.lacksPermission("android.permission.BLUETOOTH") || defaultAdapter == null) {
                return "";
            }
            return defaultAdapter.getAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getBatteryCapacity(Context context) {
        double d11;
        try {
            d11 = ((Double) Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", (Class[]) null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{context}), (Object[]) null)).doubleValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            d11 = 0.0d;
        }
        return String.valueOf(d11 + " mAh");
    }

    public static String getCountryZipCode(Context context) {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    public static String getGAId() {
        String str = mGAId;
        if (str == null || str.length() == 0) {
            new Thread(new Runnable() {
                public void run() {
                    try {
                        String unused = DeviceUtils.mGAId = AdvertisingIdClient.getAdvertisingIdInfo(ContextUtils.getContext()).getId();
                        ObjectLogUtils objectLogUtils = GatewayUtils.L;
                        objectLogUtils.d("advertisingId is " + DeviceUtils.mGAId);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }).start();
        }
        return mGAId;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v9, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String getIMEI(int r7) {
        /*
            r0 = 0
            r1 = 1
            android.content.Context r2 = com.transsion.api.gateway.utils.ContextUtils.getContext()     // Catch:{ Exception -> 0x0066 }
            android.content.Context r2 = r2.getApplicationContext()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r3 = "phone"
            java.lang.Object r2 = r2.getSystemService(r3)     // Catch:{ Exception -> 0x0066 }
            android.telephony.TelephonyManager r2 = (android.telephony.TelephonyManager) r2     // Catch:{ Exception -> 0x0066 }
            java.lang.Class r3 = r2.getClass()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r4 = "getImei"
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ Exception -> 0x0066 }
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x0066 }
            r6[r0] = r5     // Catch:{ Exception -> 0x0066 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch:{ Exception -> 0x0066 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x0066 }
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0066 }
            r6[r0] = r4     // Catch:{ Exception -> 0x0066 }
            java.lang.Object r3 = r3.invoke(r2, r6)     // Catch:{ Exception -> 0x0066 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0066 }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0066 }
            if (r4 == 0) goto L_0x0053
            java.lang.Class r3 = r2.getClass()     // Catch:{ Exception -> 0x0066 }
            java.lang.String r4 = "getDeviceId"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x0066 }
            r6[r0] = r5     // Catch:{ Exception -> 0x0066 }
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch:{ Exception -> 0x0066 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x0066 }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0066 }
            r1[r0] = r7     // Catch:{ Exception -> 0x0066 }
            java.lang.Object r7 = r3.invoke(r2, r1)     // Catch:{ Exception -> 0x0066 }
            r3 = r7
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x0066 }
        L_0x0053:
            boolean r7 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x0066 }
            if (r7 != 0) goto L_0x0065
            int r7 = r3.length()     // Catch:{ Exception -> 0x0066 }
            r0 = 15
            if (r7 < r0) goto L_0x0065
            java.lang.String r3 = com.transsion.api.gateway.utils.EncoderUtil.EncoderByAlgorithm(r3)     // Catch:{ Exception -> 0x0066 }
        L_0x0065:
            return r3
        L_0x0066:
            java.lang.String r7 = ""
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.utils.DeviceUtils.getIMEI(int):java.lang.String");
    }

    public static String getIMSI() {
        try {
            Context context = ContextUtils.getContext();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getApplicationContext().getPackageName()) != 0) {
                return getSimOperator();
            }
            String subscriberId = telephonyManager != null ? telephonyManager.getSubscriberId() : null;
            if (subscriberId == null) {
                return "";
            }
            if (subscriberId.length() < 8) {
                return "";
            }
            return subscriberId.substring(0, 8);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getMcc() {
        String simOperator = getSimOperator();
        if (TextUtils.isEmpty(simOperator) || simOperator.length() < 3) {
            return "";
        }
        return simOperator.substring(0, 3);
    }

    public static String getMnc() {
        String simOperator = getSimOperator();
        if (TextUtils.isEmpty(simOperator) || simOperator.length() < 3) {
            return "";
        }
        return simOperator.substring(3);
    }

    public static String getOSVersion() {
        if (TextUtils.isEmpty(osVersion)) {
            try {
                Class<String> cls = String.class;
                Method method = Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{cls, cls});
                String str = (String) method.invoke((Object) null, new Object[]{"ro.tranos.version", ""});
                osVersion = str;
                if (TextUtils.isEmpty(str)) {
                    osVersion = (String) method.invoke((Object) null, new Object[]{"ro.os_product.version", ""});
                }
            } catch (Exception unused) {
            }
        }
        return osVersion;
    }

    public static String getSerialNumber() {
        String str;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                str = Build.getSerial();
            } catch (Exception unused) {
                str = "";
            }
        } else {
            str = Build.SERIAL;
        }
        try {
            if (TextUtils.isEmpty(str) || TmcConstants.ROUTE_UNKNOWN.equals(str)) {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                str = (String) cls.getMethod("get", new Class[]{String.class}).invoke(cls, new Object[]{"ro.serialno"});
            }
        } catch (Exception unused2) {
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return EncoderUtil.EncoderByAlgorithm(str);
    }

    public static String getSimOperator() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getContext().getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getTimeZone() {
        try {
            return createGmtOffsetString(true, true, TimeZone.getDefault().getRawOffset());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    public static long getTotalRAM(Context context) {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            return memoryInfo.totalMem;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long getTotalROM(Context context) {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String getVersionName() {
        try {
            Context context = ContextUtils.getContext();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionName;
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return "";
    }

    private static boolean isCurrentMainThread() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public static boolean isPad() {
        Context context = ContextUtils.getContext();
        if (context.getResources() == null || (context.getResources().getConfiguration().screenLayout & 15) < 3) {
            return false;
        }
        return true;
    }

    public static String getIMSI(int i11) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) ContextUtils.getContext().getApplicationContext().getSystemService("phone");
            String str = (String) telephonyManager.getClass().getMethod("getSubscriberId", new Class[]{Integer.TYPE}).invoke(telephonyManager, new Object[]{Integer.valueOf(i11)});
            return !TextUtils.isEmpty(str) ? EncoderUtil.EncoderByAlgorithm(str) : "";
        } catch (Exception unused) {
            return "";
        }
    }
}
