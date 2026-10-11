package com.transsion.athena.taaneh;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.util.Log;
import com.transsion.core.log.ObjectLogUtils;

/* compiled from: source */
public class aatnhe {

    /* renamed from: a  reason: collision with root package name */
    private static int f52097a = -1;

    /* renamed from: b  reason: collision with root package name */
    private static aethna f52098b;

    @TargetApi(21)
    /* compiled from: source */
    private static class aethna extends ConnectivityManager.NetworkCallback {
        private aethna() {
        }

        public void onAvailable(Network network) {
            super.onAvailable(network);
            aatnhe.a();
        }

        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            aatnhe.a();
        }

        public void onLost(Network network) {
            super.onLost(network);
            aatnhe.a();
        }
    }

    public static void a() {
        f52097a = -1;
    }

    private static boolean b(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        if (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(4) || networkCapabilities.hasCapability(16)) {
            return true;
        }
        return false;
    }

    public static boolean c(Context context) {
        try {
            return b((ConnectivityManager) context.getSystemService("connectivity"));
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
            return false;
        }
    }

    public static boolean d(Context context) {
        try {
            if (!c(context)) {
                return false;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (c(connectivityManager) || a(connectivityManager)) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void e(Context context) {
        try {
            if (f52098b == null) {
                f52098b = new aethna();
            }
            NetworkRequest build = new NetworkRequest.Builder().build();
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(build, f52098b);
            }
        } catch (Exception e11) {
            ObjectLogUtils objectLogUtils = aethna.f52099a;
            aethna.b(Log.getStackTraceString(e11));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0073 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0075 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0077 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0078 A[RETURN] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int a(android.content.Context r4) {
        /*
            java.lang.String r0 = "phone"
            java.lang.Object r0 = r4.getSystemService(r0)
            android.telephony.TelephonyManager r0 = (android.telephony.TelephonyManager) r0
            r1 = 0
            if (r0 == 0) goto L_0x0029
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r2 >= r3) goto L_0x0016
            int r0 = r0.getNetworkType()
            goto L_0x002a
        L_0x0016:
            java.lang.String r2 = "android.permission.READ_PHONE_STATE"
            int r2 = androidx.core.content.b.checkSelfPermission(r4, r2)
            if (r2 == 0) goto L_0x0024
            boolean r2 = r0.hasCarrierPrivileges()
            if (r2 == 0) goto L_0x0029
        L_0x0024:
            int r0 = r0.getDataNetworkType()
            goto L_0x002a
        L_0x0029:
            r0 = r1
        L_0x002a:
            if (r0 != 0) goto L_0x0049
            android.content.Context r4 = r4.getApplicationContext()
            java.lang.String r2 = "connectivity"
            java.lang.Object r4 = r4.getSystemService(r2)
            android.net.ConnectivityManager r4 = (android.net.ConnectivityManager) r4
            if (r4 == 0) goto L_0x0049
            android.net.NetworkInfo r4 = r4.getActiveNetworkInfo()
            if (r4 == 0) goto L_0x0049
            int r0 = r4.getSubtype()
            java.lang.String r4 = r4.getSubtypeName()
            goto L_0x004b
        L_0x0049:
            java.lang.String r4 = ""
        L_0x004b:
            r2 = 3
            switch(r0) {
                case 1: goto L_0x0078;
                case 2: goto L_0x0078;
                case 3: goto L_0x0077;
                case 4: goto L_0x0078;
                case 5: goto L_0x0077;
                case 6: goto L_0x0077;
                case 7: goto L_0x0078;
                case 8: goto L_0x0077;
                case 9: goto L_0x0077;
                case 10: goto L_0x0077;
                case 11: goto L_0x0078;
                case 12: goto L_0x0077;
                case 13: goto L_0x0075;
                case 14: goto L_0x0077;
                case 15: goto L_0x0077;
                case 16: goto L_0x0078;
                case 17: goto L_0x0077;
                case 18: goto L_0x0075;
                case 19: goto L_0x0075;
                case 20: goto L_0x0073;
                default: goto L_0x004f;
            }
        L_0x004f:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L_0x0070
            java.lang.String r0 = "TD-SCDMA"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L_0x006f
            java.lang.String r0 = "WCDMA"
            boolean r0 = r4.equalsIgnoreCase(r0)
            if (r0 != 0) goto L_0x006f
            java.lang.String r0 = "CDMA2000"
            boolean r4 = r4.equalsIgnoreCase(r0)
            if (r4 == 0) goto L_0x006e
            goto L_0x006f
        L_0x006e:
            return r1
        L_0x006f:
            return r2
        L_0x0070:
            r4 = 99
            return r4
        L_0x0073:
            r4 = 5
            return r4
        L_0x0075:
            r4 = 4
            return r4
        L_0x0077:
            return r2
        L_0x0078:
            r4 = 2
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.taaneh.aatnhe.a(android.content.Context):int");
    }

    private static boolean c(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1);
    }

    public static int b(Context context) {
        NetworkCapabilities networkCapabilities;
        int i11 = f52097a;
        if (i11 != -1 && i11 != 0 && i11 != 99) {
            return i11;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (!b(connectivityManager)) {
                f52097a = 99;
                return 99;
            }
            if (c(connectivityManager)) {
                f52097a = 1;
            } else if (a(connectivityManager)) {
                f52097a = 6;
            } else {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                boolean z10 = false;
                if (!(activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null)) {
                    z10 = networkCapabilities.hasTransport(0);
                }
                if (z10) {
                    f52097a = a(context);
                } else {
                    f52097a = 100;
                }
            }
            return f52097a;
        } catch (Exception unused) {
            return 99;
        }
    }

    private static boolean a(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(3);
    }
}
