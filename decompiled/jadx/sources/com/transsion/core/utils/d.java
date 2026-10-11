package com.transsion.core.utils;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import qk.a;

/* compiled from: source */
public class d {
    public static boolean a() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfo;
        if (a.a().getApplicationContext() == null || (connectivityManager = (ConnectivityManager) a.a().getApplicationContext().getSystemService("connectivity")) == null) {
            return false;
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            networkInfo = null;
        }
        if (networkInfo == null || !networkInfo.isAvailable()) {
            return false;
        }
        return true;
    }

    private static int b(int i11) {
        int i12 = -101;
        if (i11 != -101) {
            i12 = -1;
            if (i11 != -1) {
                switch (i11) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 1;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 2;
                    case 13:
                        return 3;
                    default:
                        return 0;
                }
            }
        }
        return i12;
    }

    public static int c() {
        int i11 = 0;
        try {
            if (a.a().getApplicationContext() == null) {
                if (a.a().getApplicationContext().getSystemService("connectivity") == null) {
                    return 0;
                }
            }
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) a.a().getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable() || !activeNetworkInfo.isConnected()) {
                i11 = -1;
                return b(i11);
            }
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                i11 = -101;
            } else if (type == 0) {
                i11 = ((TelephonyManager) a.a().getApplicationContext().getSystemService("phone")).getNetworkType();
            }
            return b(i11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
