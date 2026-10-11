package com.transsion.core.deviceinfo;

import android.content.Context;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.transsion.core.log.LogUtils;
import com.transsion.core.utils.c;
import qk.a;

/* compiled from: source */
public class DeviceInfo {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static String f1703a = "";

    /* renamed from: b  reason: collision with root package name */
    private static String f1704b = "";

    public static String c() {
        String str;
        if (!TextUtils.isEmpty(f1704b)) {
            return f1704b;
        }
        String string = Settings.Secure.getString(a.a().getContentResolver(), "android_id");
        if (!TextUtils.isEmpty(string)) {
            string = string.trim();
        }
        if (TextUtils.isEmpty(string)) {
            str = "";
        } else {
            str = c.a(string);
        }
        f1704b = str;
        return str;
    }

    public static String d() {
        String str = f1703a;
        if (str == null || str.length() == 0) {
            new Thread(new Runnable() {
                public void run() {
                    try {
                        String unused = DeviceInfo.f1703a = a.a(a.a()).a();
                        LogUtils.g("advertisingId is " + DeviceInfo.f1703a);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }).start();
        }
        return f1703a;
    }

    public static String e() {
        if (g()) {
            return d();
        }
        String str = f1703a;
        if (str != null && str.length() != 0) {
            return f1703a;
        }
        try {
            f1703a = a.a(a.a()).a();
            LogUtils.g("advertisingId is " + f1703a);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return f1703a;
    }

    public static String f() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) a.a().getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Exception unused) {
            return "";
        }
    }

    private static boolean g() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return true;
        }
        return false;
    }

    public static boolean h() {
        Context a11 = a.a();
        if (a11.getResources() == null || (a11.getResources().getConfiguration().screenLayout & 15) < 3) {
            return false;
        }
        return true;
    }
}
