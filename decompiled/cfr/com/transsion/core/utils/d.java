/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import qk.a;

public class d {
    public static boolean a() {
        boolean bl;
        Object object = a.a().getApplicationContext();
        if (object == null) {
            return false;
        }
        object = a.a().getApplicationContext();
        String string2 = "connectivity";
        if ((object = (ConnectivityManager)((Context)object).getSystemService(string2)) == null) {
            return false;
        }
        try {
            object = ((ConnectivityManager)object).getActiveNetworkInfo();
        }
        catch (Exception exception) {
            bl = false;
            object = null;
        }
        return object != null && (bl = ((NetworkInfo)object).isAvailable());
        {
        }
    }

    private static int b(int n8) {
        int n9 = -101;
        if (n8 != n9 && n8 != (n9 = -1)) {
            switch (n8) {
                default: {
                    return 0;
                }
                case 13: {
                    return 3;
                }
                case 3: 
                case 5: 
                case 6: 
                case 8: 
                case 9: 
                case 10: 
                case 12: 
                case 14: 
                case 15: {
                    return 2;
                }
                case 1: 
                case 2: 
                case 4: 
                case 7: 
                case 11: 
            }
            return 1;
        }
        return n9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int c() {
        Exception exception2;
        int n8;
        block6: {
            int n9;
            String string2;
            Object object;
            block5: {
                n8 = 0;
                try {
                    object = a.a();
                    object = ((Context)object).getApplicationContext();
                    string2 = "connectivity";
                    if (object != null) break block5;
                    object = a.a();
                    object = ((Context)object).getApplicationContext();
                    if ((object = ((Context)object).getSystemService(string2)) == null) {
                        return 0;
                    }
                }
                catch (Exception exception2) {
                    break block6;
                }
            }
            object = a.a();
            object = ((Context)object).getApplicationContext();
            object = ((Context)object).getSystemService(string2);
            object = (ConnectivityManager)object;
            if ((object = ((ConnectivityManager)object).getActiveNetworkInfo()) != null && (n9 = ((NetworkInfo)object).isAvailable()) != 0 && (n9 = ((NetworkInfo)object).isConnected()) != 0) {
                int n10 = ((NetworkInfo)object).getType();
                if (n10 == (n9 = 1)) {
                    n8 = -101;
                    return d.b(n8);
                }
                if (n10 != 0) return d.b(n8);
                object = a.a();
                object = ((Context)object).getApplicationContext();
                string2 = "phone";
                object = ((Context)object).getSystemService(string2);
                object = (TelephonyManager)object;
                n8 = ((TelephonyManager)object).getNetworkType();
                return d.b(n8);
            }
            n8 = -1;
            return d.b(n8);
        }
        exception2.printStackTrace();
        return d.b(n8);
    }
}

