/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.transsion.transfer.wifi.util.WifiUtils;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public final int a(WifiConfiguration wifiConfiguration) {
        String string2;
        Object object = "wifiConfig";
        Intrinsics.h(wifiConfiguration, (String)object);
        try {
            object = wifiConfiguration.getClass();
            string2 = "numAssociation";
        }
        catch (Exception exception) {
            return 0;
        }
        object = ((Class)object).getDeclaredField(string2);
        return ((Field)object).getInt(wifiConfiguration);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final String b(String string2) {
        String string3 = "OPEN";
        if (string2 == null) return string3;
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) return string3;
        String string4 = "WEP";
        int n8 = 2;
        boolean bl2 = StringsKt.c0(string2, string4, false, n8, null);
        if (bl2) return string4;
        string4 = "PSK";
        bl2 = StringsKt.c0(string2, string4, false, n8, null);
        if (bl2) return string4;
        String string5 = "WPA";
        bl2 = StringsKt.c0(string2, string5, false, n8, null);
        if (!bl2 && !(bl2 = StringsKt.c0(string2, string4 = "EAP", false, n8, null))) {
            string4 = "OTHER";
            boolean bl3 = StringsKt.c0(string2, string4, false, n8, null);
            if (!bl3) return string3;
        }
        return string4;
    }

    public final boolean c(String string2) {
        Regex regex;
        int n8;
        boolean bl = false;
        if (string2 != null) {
            n8 = string2.length();
        } else {
            n8 = 0;
            regex = null;
        }
        int n9 = 10;
        if (n8 == n9 || n8 == (n9 = 26) || n8 == (n9 = 58)) {
            Intrinsics.e(string2);
            String string3 = "[0-9A-Fa-f]*";
            regex = new Regex(string3);
            boolean bl2 = regex.matches(string2);
            if (bl2) {
                bl = true;
            }
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void d(WifiConfiguration wifiConfiguration) {
        String string2;
        Object object = "wifiConfig";
        Intrinsics.h(wifiConfiguration, (String)object);
        try {
            object = wifiConfiguration.getClass();
            string2 = "numNoInternetAccessReports";
        }
        catch (Exception exception) {
            return;
        }
        object = ((Class)object).getDeclaredField(string2);
        int n8 = 1;
        ((AccessibleObject)object).setAccessible(n8 != 0);
        ((Field)object).setInt(wifiConfiguration, n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void e(WifiManager object, WifiConfiguration wifiConfiguration) {
        String string2;
        int n8;
        Intrinsics.h(object, "wifiManager");
        String string3 = "wifiConfig";
        Intrinsics.h(wifiConfiguration, string3);
        object = ((WifiManager)object).getConfiguredNetworks();
        object = object.iterator();
        int n9 = 0;
        string3 = null;
        while (true) {
            n8 = object.hasNext();
            if (n8 == 0) break;
            Object e9 = object.next();
            WifiConfiguration wifiConfiguration2 = (WifiConfiguration)e9;
            a a9 = a;
            Intrinsics.e(wifiConfiguration2);
            n8 = a9.a(wifiConfiguration2);
            if (n8 <= n9) continue;
            n9 = n8;
            continue;
            break;
        }
        try {
            object = wifiConfiguration.getClass();
            string2 = "numAssociation";
        }
        catch (Exception exception) {
            return;
        }
        object = ((Class)object).getDeclaredField(string2);
        n8 = 1;
        ((AccessibleObject)object).setAccessible(n8 != 0);
        ((Field)object).setInt(wifiConfiguration, n9);
    }

    public final void f(WifiConfiguration wifiConfiguration, String object, String string2) {
        int n8;
        block8: {
            int n9;
            int n10;
            block9: {
                Intrinsics.h(wifiConfiguration, "config");
                wifiConfiguration.allowedAuthAlgorithms.clear();
                wifiConfiguration.allowedGroupCiphers.clear();
                wifiConfiguration.allowedKeyManagement.clear();
                wifiConfiguration.allowedPairwiseCiphers.clear();
                Object object2 = wifiConfiguration.allowedProtocols;
                ((BitSet)object2).clear();
                object = this.b((String)object);
                int n11 = ((String)object).hashCode();
                n10 = 3;
                n8 = 2;
                n9 = 1;
                switch (n11) {
                    default: {
                        break;
                    }
                    case 2432586: {
                        object2 = "OPEN";
                        boolean bl = ((String)object).equals(object2);
                        if (!bl) break;
                        object = wifiConfiguration.allowedKeyManagement;
                        ((BitSet)object).set(0);
                        break block8;
                    }
                    case 85826: {
                        object2 = "WEP";
                        boolean bl = ((String)object).equals(object2);
                        if (!bl) break;
                        wifiConfiguration.hiddenSSID = n9;
                        wifiConfiguration.wepTxKeyIndex = 0;
                        wifiConfiguration.allowedKeyManagement.set(0);
                        wifiConfiguration.allowedAuthAlgorithms.set(n9);
                        wifiConfiguration.allowedPairwiseCiphers.set(n8);
                        wifiConfiguration.allowedPairwiseCiphers.set(n9);
                        wifiConfiguration.allowedGroupCiphers.set(0);
                        wifiConfiguration.allowedGroupCiphers.set(n9);
                        wifiConfiguration.status = n8;
                        object = a;
                        bl = ((a)object).c(string2);
                        if (bl) {
                            object = wifiConfiguration.wepKeys;
                            object[0] = string2;
                        } else {
                            object = wifiConfiguration.wepKeys;
                            object2 = WifiUtils.a;
                            Intrinsics.e(string2);
                            string2 = ((WifiUtils)object2).d(string2);
                            object[0] = string2;
                        }
                        break block8;
                    }
                    case 79528: {
                        object2 = "PSK";
                        boolean bl = ((String)object).equals(object2);
                        if (!bl) break;
                        wifiConfiguration.hiddenSSID = n9;
                        wifiConfiguration.allowedAuthAlgorithms.set(0);
                        wifiConfiguration.allowedProtocols.set(n9);
                        wifiConfiguration.allowedProtocols.set(0);
                        wifiConfiguration.allowedKeyManagement.set(n9);
                        wifiConfiguration.allowedPairwiseCiphers.set(n8);
                        wifiConfiguration.allowedPairwiseCiphers.set(n9);
                        wifiConfiguration.allowedGroupCiphers.set(0);
                        wifiConfiguration.allowedGroupCiphers.set(n9);
                        wifiConfiguration.allowedGroupCiphers.set(n10);
                        wifiConfiguration.allowedGroupCiphers.set(n8);
                        object = WifiUtils.a;
                        Intrinsics.e(string2);
                        wifiConfiguration.preSharedKey = object = ((WifiUtils)object).d(string2);
                        wifiConfiguration.status = n8;
                        break block8;
                    }
                    case 68404: {
                        object2 = "EAP";
                        boolean bl = ((String)object).equals(object2);
                        if (bl) break block9;
                    }
                }
                object = StringCompanionObject.a;
                object = new Object[n9];
                object[0] = string2;
                object = Arrays.copyOf(object, n9);
                object = String.format("\"%s\"", (Object[])object);
                string2 = "format(...)";
                Intrinsics.g(object, string2);
                wifiConfiguration.preSharedKey = object;
                break block8;
            }
            wifiConfiguration.allowedProtocols.set(n9);
            wifiConfiguration.allowedProtocols.set(0);
            wifiConfiguration.allowedGroupCiphers.set(0);
            wifiConfiguration.allowedGroupCiphers.set(n9);
            wifiConfiguration.allowedGroupCiphers.set(n8);
            wifiConfiguration.allowedGroupCiphers.set(n10);
            wifiConfiguration.allowedPairwiseCiphers.set(n9);
            wifiConfiguration.allowedPairwiseCiphers.set(n8);
            wifiConfiguration.allowedKeyManagement.set(n8);
            wifiConfiguration.allowedKeyManagement.set(n10);
            object = WifiUtils.a;
            Intrinsics.e(string2);
            wifiConfiguration.preSharedKey = object = ((WifiUtils)object).d(string2);
        }
        wifiConfiguration.status = n8;
    }

    public final int g(WifiManager wifiManager, WifiConfiguration wifiConfiguration) {
        Intrinsics.h(wifiManager, "wifiManager");
        Intrinsics.h(wifiConfiguration, "config");
        a a9 = a;
        a9.e(wifiManager, wifiConfiguration);
        a9.d(wifiConfiguration);
        return wifiManager.updateNetwork(wifiConfiguration);
    }
}

