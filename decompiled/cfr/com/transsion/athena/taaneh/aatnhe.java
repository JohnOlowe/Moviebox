/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.b;
import com.transsion.athena.taaneh.aatnhe$aethna;
import com.transsion.athena.taaneh.aethna;
import com.transsion.core.log.ObjectLogUtils;
import nh.a;

public class aatnhe {
    private static int a = 255;
    private static aatnhe$aethna b;

    /*
     * Unable to fully structure code
     */
    private static int a(Context var0) {
        var1_1 = (TelephonyManager)var0.getSystemService("phone");
        if (var1_1 == null) ** GOTO lbl-1000
        var2_2 = Build.VERSION.SDK_INT;
        var3_3 = 30;
        if (var2_2 < var3_3) {
            var4_4 = var1_1.getNetworkType();
        } else {
            var5_5 = "android.permission.READ_PHONE_STATE";
            var2_2 = androidx.core.content.b.checkSelfPermission((Context)var0, var5_5);
            if (var2_2 == 0 || (var2_2 = (int)var1_1.hasCarrierPrivileges()) != 0) {
                var4_4 = nh.a.a((TelephonyManager)var1_1);
            } else lbl-1000:
            // 2 sources

            {
                var4_4 = 0;
                var1_1 = null;
            }
        }
        if (var4_4 != 0) ** GOTO lbl-1000
        var0 = var0.getApplicationContext();
        var5_5 = "connectivity";
        if ((var0 = (ConnectivityManager)var0.getSystemService(var5_5)) != null && (var0 = var0.getActiveNetworkInfo()) != null) {
            var4_4 = var0.getSubtype();
            var0 = var0.getSubtypeName();
        } else lbl-1000:
        // 2 sources

        {
            var0 = "";
        }
        var2_2 = 3;
        switch (var4_4) {
            default: {
                var4_4 = (int)TextUtils.isEmpty((CharSequence)var0);
                if (var4_4 == 0) {
                    var1_1 = "TD-SCDMA";
                    var4_4 = (int)var0.equalsIgnoreCase((String)var1_1);
                    if (var4_4 == 0 && (var4_4 = (int)var0.equalsIgnoreCase((String)(var1_1 = "WCDMA"))) == 0 && !(var6_6 = var0.equalsIgnoreCase((String)(var1_1 = "CDMA2000")))) {
                        return 0;
                    }
                    return var2_2;
                }
                return 99;
            }
            case 20: {
                return 5;
            }
            case 13: 
            case 18: 
            case 19: {
                return 4;
            }
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 9: 
            case 10: 
            case 12: 
            case 14: 
            case 15: 
            case 17: {
                return var2_2;
            }
            case 1: 
            case 2: 
            case 4: 
            case 7: 
            case 11: 
            case 16: 
        }
        return 2;
    }

    public static void a() {
        a = -1;
    }

    private static boolean a(ConnectivityManager object) {
        Network network = ((ConnectivityManager)object).getActiveNetwork();
        if (network != null && (object = ((ConnectivityManager)object).getNetworkCapabilities(network)) != null) {
            return ((NetworkCapabilities)object).hasTransport(3);
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int b(Context context) {
        int n8 = a;
        int n9 = -1;
        int n10 = 99;
        if (n8 != n9 && n8 != 0 && n8 != n10) {
            return n8;
        }
        Object object = "connectivity";
        try {
            int n11;
            object = context.getSystemService((String)object);
            object = (ConnectivityManager)object;
            n9 = aatnhe.b((ConnectivityManager)object) ? 1 : 0;
            if (n9 == 0) {
                a = n10;
                return n10;
            }
            n9 = aatnhe.c((ConnectivityManager)object) ? 1 : 0;
            if (n9 != 0) {
                int n12;
                a = n12 = 1;
                return a;
            }
            n9 = aatnhe.a((ConnectivityManager)object) ? 1 : 0;
            if (n9 != 0) {
                int n13;
                a = n13 = 6;
                return a;
            }
            Network network = ((ConnectivityManager)object).getActiveNetwork();
            boolean bl = false;
            if (network != null && (object = ((ConnectivityManager)object).getNetworkCapabilities(network)) != null) {
                bl = ((NetworkCapabilities)object).hasTransport(0);
            }
            if (bl) {
                int n14;
                a = n14 = aatnhe.a(context);
                return a;
            }
            a = n11 = 100;
            return a;
        }
        catch (Exception exception) {
            return n10;
        }
    }

    private static boolean b(ConnectivityManager object) {
        boolean bl;
        int n8;
        int n9;
        Network network;
        int n10 = 0;
        if (object != null && (network = ((ConnectivityManager)object).getActiveNetwork()) != null && (object = ((ConnectivityManager)object).getNetworkCapabilities(network)) != null && ((n9 = ((NetworkCapabilities)object).hasTransport(n8 = 1)) != 0 || (n9 = ((NetworkCapabilities)object).hasTransport(0)) != 0 || (n9 = ((NetworkCapabilities)object).hasTransport(3)) != 0 || (n9 = ((NetworkCapabilities)object).hasTransport(4)) != 0 || (bl = ((NetworkCapabilities)object).hasCapability(n9 = 16)))) {
            n10 = n8;
        }
        return n10 != 0;
    }

    public static boolean c(Context object) {
        Object object2 = "connectivity";
        try {
            object = ((Context)object).getSystemService((String)object2);
        }
        catch (Exception exception) {
            object2 = aethna.a;
            aethna.b(Log.getStackTraceString(exception));
            return false;
        }
        object = (ConnectivityManager)object;
        return aatnhe.b((ConnectivityManager)object);
    }

    private static boolean c(ConnectivityManager object) {
        Network network = ((ConnectivityManager)object).getActiveNetwork();
        if (network != null && (object = ((ConnectivityManager)object).getNetworkCapabilities(network)) != null) {
            return ((NetworkCapabilities)object).hasTransport(1);
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(Context object) {
        String string2;
        boolean bl;
        boolean bl2 = false;
        try {
            bl = aatnhe.c((Context)object);
            if (!bl) {
                return false;
            }
            string2 = "connectivity";
        }
        catch (Exception exception) {
            return bl2;
        }
        object = ((Context)object).getSystemService(string2);
        object = (ConnectivityManager)object;
        bl = aatnhe.c((ConnectivityManager)object);
        if (bl) return true;
        boolean bl3 = aatnhe.a((ConnectivityManager)object);
        if (!bl3) return bl2;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Context object) {
        Exception exception2;
        block3: {
            Object object2;
            Object object3;
            block2: {
                try {
                    object3 = b;
                    if (object3 != null) break block2;
                    object2 = null;
                    b = object3 = new aatnhe$aethna();
                }
                catch (Exception exception2) {
                    break block3;
                }
            }
            object3 = new NetworkRequest.Builder();
            object3 = ((NetworkRequest.Builder)object3).build();
            object2 = "connectivity";
            object = ((Context)object).getSystemService((String)object2);
            if ((object = (ConnectivityManager)object) == null) return;
            object2 = b;
            ((ConnectivityManager)object).registerNetworkCallback((NetworkRequest)object3, (ConnectivityManager.NetworkCallback)object2);
            return;
        }
        ObjectLogUtils objectLogUtils = aethna.a;
        String string2 = Log.getStackTraceString(exception2);
        aethna.b(string2);
    }
}

