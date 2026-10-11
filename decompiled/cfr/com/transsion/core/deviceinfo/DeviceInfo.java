/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.deviceinfo;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.transsion.core.deviceinfo.DeviceInfo$1;
import com.transsion.core.deviceinfo.a;
import com.transsion.core.deviceinfo.a$b;
import com.transsion.core.log.LogUtils;
import com.transsion.core.utils.c;

public class DeviceInfo {
    private static String a = "";
    private static String b = "";

    static /* synthetic */ String a() {
        return a;
    }

    static /* synthetic */ String b(String string2) {
        a = string2;
        return string2;
    }

    public static String c() {
        Object object = b;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            return b;
        }
        object = qk.a.a().getContentResolver();
        String string2 = "android_id";
        boolean bl2 = TextUtils.isEmpty((CharSequence)(object = Settings.Secure.getString((ContentResolver)object, string2)));
        if (!bl2) {
            object = ((String)object).trim();
        }
        object = (bl2 = TextUtils.isEmpty((CharSequence)object)) ? "" : c.a((String)object);
        b = object;
        return object;
    }

    public static String d() {
        int n8;
        Object object = a;
        if (object == null || (n8 = ((String)object).length()) == 0) {
            DeviceInfo$1 deviceInfo$1 = new DeviceInfo$1();
            object = new Thread(deviceInfo$1);
            ((Thread)object).start();
        }
        return a;
    }

    public static String e() {
        int n8 = DeviceInfo.g();
        if (n8 != 0) {
            return DeviceInfo.d();
        }
        Object object = a;
        if (object != null && (n8 = ((String)object).length()) != 0) {
            return a;
        }
        object = qk.a.a();
        object = com.transsion.core.deviceinfo.a.a((Context)object);
        object = ((a$b)object).a();
        a = object;
        object = new StringBuilder();
        String string2 = "advertisingId is ";
        ((StringBuilder)object).append(string2);
        string2 = a;
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        try {
            LogUtils.g(object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String f() {
        Object object;
        block6: {
            String string2;
            String string3 = "";
            try {
                object = qk.a.a();
                string2 = "phone";
            }
            catch (Exception exception) {
                return string3;
            }
            object = ((Context)object).getSystemService(string2);
            object = (TelephonyManager)object;
            if (object != null) break block6;
            return string3;
        }
        return ((TelephonyManager)object).getSimOperator();
    }

    private static boolean g() {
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

    public static boolean h() {
        Object object = qk.a.a();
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

