package com.transsion.transfer.wifi.util;

import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.cloud.config.utils.XLogUtil;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f68097a = new a();

    private a() {
    }

    public final int a(WifiConfiguration wifiConfiguration) {
        Intrinsics.h(wifiConfiguration, "wifiConfig");
        try {
            return wifiConfiguration.getClass().getDeclaredField("numAssociation").getInt(wifiConfiguration);
        } catch (Exception unused) {
            return 0;
        }
    }

    public final String b(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return "OPEN";
        }
        String str2 = "WEP";
        if (!StringsKt.c0(str, str2, false, 2, (Object) null)) {
            str2 = "PSK";
            if (!StringsKt.c0(str, str2, false, 2, (Object) null) && !StringsKt.c0(str, "WPA", false, 2, (Object) null)) {
                str2 = "EAP";
                if (!StringsKt.c0(str, str2, false, 2, (Object) null)) {
                    str2 = "OTHER";
                    if (!StringsKt.c0(str, str2, false, 2, (Object) null)) {
                        return "OPEN";
                    }
                }
            }
        }
        return str2;
    }

    public final boolean c(String str) {
        int i11;
        if (str != null) {
            i11 = str.length();
        } else {
            i11 = 0;
        }
        if (i11 != 10 && i11 != 26 && i11 != 58) {
            return false;
        }
        Intrinsics.e(str);
        if (new Regex("[0-9A-Fa-f]*").matches(str)) {
            return true;
        }
        return false;
    }

    public final void d(WifiConfiguration wifiConfiguration) {
        Intrinsics.h(wifiConfiguration, "wifiConfig");
        try {
            Field declaredField = wifiConfiguration.getClass().getDeclaredField("numNoInternetAccessReports");
            declaredField.setAccessible(true);
            declaredField.setInt(wifiConfiguration, 1);
        } catch (Exception unused) {
        }
    }

    public final void e(WifiManager wifiManager, WifiConfiguration wifiConfiguration) {
        Intrinsics.h(wifiManager, "wifiManager");
        Intrinsics.h(wifiConfiguration, "wifiConfig");
        try {
            int i11 = 0;
            for (WifiConfiguration next : wifiManager.getConfiguredNetworks()) {
                a aVar = f68097a;
                Intrinsics.e(next);
                int a11 = aVar.a(next);
                if (a11 > i11) {
                    i11 = a11;
                }
            }
            Field declaredField = wifiConfiguration.getClass().getDeclaredField("numAssociation");
            declaredField.setAccessible(true);
            declaredField.setInt(wifiConfiguration, i11);
        } catch (Exception unused) {
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(android.net.wifi.WifiConfiguration r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.h(r6, r0)
            java.util.BitSet r0 = r6.allowedAuthAlgorithms
            r0.clear()
            java.util.BitSet r0 = r6.allowedGroupCiphers
            r0.clear()
            java.util.BitSet r0 = r6.allowedKeyManagement
            r0.clear()
            java.util.BitSet r0 = r6.allowedPairwiseCiphers
            r0.clear()
            java.util.BitSet r0 = r6.allowedProtocols
            r0.clear()
            java.lang.String r7 = r5.b(r7)
            int r0 = r7.hashCode()
            r1 = 3
            r2 = 2
            r3 = 0
            r4 = 1
            switch(r0) {
                case 68404: goto L_0x00d4;
                case 79528: goto L_0x0089;
                case 85826: goto L_0x003e;
                case 2432586: goto L_0x002f;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x00dc
        L_0x002f:
            java.lang.String r0 = "OPEN"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto L_0x00dc
            java.util.BitSet r7 = r6.allowedKeyManagement
            r7.set(r3)
            goto L_0x0131
        L_0x003e:
            java.lang.String r0 = "WEP"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0048
            goto L_0x00dc
        L_0x0048:
            r6.hiddenSSID = r4
            r6.wepTxKeyIndex = r3
            java.util.BitSet r7 = r6.allowedKeyManagement
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedAuthAlgorithms
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r2)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r4)
            r6.status = r2
            com.transsion.transfer.wifi.util.a r7 = f68097a
            boolean r7 = r7.c(r8)
            if (r7 == 0) goto L_0x007a
            java.lang.String[] r7 = r6.wepKeys
            r7[r3] = r8
            goto L_0x0131
        L_0x007a:
            java.lang.String[] r7 = r6.wepKeys
            com.transsion.transfer.wifi.util.WifiUtils r0 = com.transsion.transfer.wifi.util.WifiUtils.f68095a
            kotlin.jvm.internal.Intrinsics.e(r8)
            java.lang.String r8 = r0.d(r8)
            r7[r3] = r8
            goto L_0x0131
        L_0x0089:
            java.lang.String r0 = "PSK"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0092
            goto L_0x00dc
        L_0x0092:
            r6.hiddenSSID = r4
            java.util.BitSet r7 = r6.allowedAuthAlgorithms
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedProtocols
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedProtocols
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedKeyManagement
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r2)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r1)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r2)
            com.transsion.transfer.wifi.util.WifiUtils r7 = com.transsion.transfer.wifi.util.WifiUtils.f68095a
            kotlin.jvm.internal.Intrinsics.e(r8)
            java.lang.String r7 = r7.d(r8)
            r6.preSharedKey = r7
            r6.status = r2
            goto L_0x0131
        L_0x00d4:
            java.lang.String r0 = "EAP"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x00f4
        L_0x00dc:
            kotlin.jvm.internal.StringCompanionObject r7 = kotlin.jvm.internal.StringCompanionObject.f74635a
            java.lang.Object[] r7 = new java.lang.Object[r4]
            r7[r3] = r8
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r4)
            java.lang.String r8 = "\"%s\""
            java.lang.String r7 = java.lang.String.format(r8, r7)
            java.lang.String r8 = "format(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r8)
            r6.preSharedKey = r7
            goto L_0x0131
        L_0x00f4:
            java.util.BitSet r7 = r6.allowedProtocols
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedProtocols
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r3)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r2)
            java.util.BitSet r7 = r6.allowedGroupCiphers
            r7.set(r1)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r4)
            java.util.BitSet r7 = r6.allowedPairwiseCiphers
            r7.set(r2)
            java.util.BitSet r7 = r6.allowedKeyManagement
            r7.set(r2)
            java.util.BitSet r7 = r6.allowedKeyManagement
            r7.set(r1)
            com.transsion.transfer.wifi.util.WifiUtils r7 = com.transsion.transfer.wifi.util.WifiUtils.f68095a
            kotlin.jvm.internal.Intrinsics.e(r8)
            java.lang.String r7 = r7.d(r8)
            r6.preSharedKey = r7
        L_0x0131:
            r6.status = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.util.a.f(android.net.wifi.WifiConfiguration, java.lang.String, java.lang.String):void");
    }

    public final int g(WifiManager wifiManager, WifiConfiguration wifiConfiguration) {
        Intrinsics.h(wifiManager, "wifiManager");
        Intrinsics.h(wifiConfiguration, XLogUtil.TAG);
        a aVar = f68097a;
        aVar.e(wifiManager, wifiConfiguration);
        aVar.d(wifiConfiguration);
        return wifiManager.updateNetwork(wifiConfiguration);
    }
}
