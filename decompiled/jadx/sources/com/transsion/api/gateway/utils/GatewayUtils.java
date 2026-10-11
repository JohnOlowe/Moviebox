package com.transsion.api.gateway.utils;

import android.text.TextUtils;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.bean.GatewayHost;
import com.transsion.api.gateway.config.b;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: source */
public class GatewayUtils {
    public static ObjectLogUtils L = new ObjectLogUtils.Builder().setGlobalTag("gateway_sdk").setLogSwitch(false).setLogHeadSwitch(false).setBorderSwitch(false).create();

    public static boolean canUseGateWay(String str) {
        List<GatewayHost> list;
        if (b.a().f1576a.f1555b && (list = b.a().f1576a.f1563j) != null && !list.isEmpty()) {
            for (GatewayHost gatewayHost : list) {
                if (gatewayHost.host.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isExcludeRequest(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("/gateway/sdk/v1/config?app=") && !str.contains("/gateway/metric/add")) {
            return false;
        }
        return true;
    }

    public static boolean isRequireSign(String str, String str2) {
        List<String> activateSigHosts = GateWaySdk.getActivateSigHosts();
        List<String> activateSigPaths = GateWaySdk.getActivateSigPaths();
        if (activateSigHosts != null && activateSigHosts.size() > 0) {
            for (String contains : activateSigHosts) {
                if (str.contains(contains)) {
                    return true;
                }
            }
        }
        if (activateSigPaths == null || activateSigPaths.size() <= 0) {
            return false;
        }
        for (String contains2 : activateSigPaths) {
            if (str2.contains(contains2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0069, code lost:
        if (r11 != 3) goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] textToNumericFormatV4(java.lang.String r16) {
        /*
            r0 = 4
            byte[] r0 = new byte[r0]
            int r1 = r16.length()
            r2 = 0
            if (r1 == 0) goto L_0x008e
            r3 = 15
            if (r1 > r3) goto L_0x008e
            r3 = 0
            r9 = r3
            r7 = 0
            r8 = 1
            r11 = 0
        L_0x0014:
            r12 = 3
            r13 = 255(0xff, double:1.26E-321)
            if (r7 >= r1) goto L_0x004f
            r15 = r16
            char r5 = r15.charAt(r7)
            r6 = 46
            if (r5 != r6) goto L_0x003d
            if (r8 != 0) goto L_0x003c
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x003c
            int r5 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r5 > 0) goto L_0x003c
            if (r11 != r12) goto L_0x0030
            goto L_0x003c
        L_0x0030:
            int r5 = r11 + 1
            long r8 = r9 & r13
            int r6 = (int) r8
            byte r6 = (byte) r6
            r0[r11] = r6
            r9 = r3
            r11 = r5
            r8 = 1
            goto L_0x004c
        L_0x003c:
            return r2
        L_0x003d:
            r6 = 10
            int r5 = java.lang.Character.digit(r5, r6)
            if (r5 >= 0) goto L_0x0046
            return r2
        L_0x0046:
            r12 = 10
            long r9 = r9 * r12
            long r5 = (long) r5
            long r9 = r9 + r5
            r8 = 0
        L_0x004c:
            int r7 = r7 + 1
            goto L_0x0014
        L_0x004f:
            if (r8 != 0) goto L_0x008e
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 < 0) goto L_0x008e
            int r1 = 4 - r11
            r3 = 8
            int r1 = r1 * r3
            r4 = 1
            long r4 = r4 << r1
            int r1 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r1 >= 0) goto L_0x008e
            r1 = 2
            if (r11 == 0) goto L_0x006c
            r2 = 1
            if (r11 == r2) goto L_0x0076
            if (r11 == r1) goto L_0x0080
            if (r11 == r12) goto L_0x0087
            goto L_0x008d
        L_0x006c:
            r2 = 24
            long r4 = r9 >> r2
            long r4 = r4 & r13
            int r2 = (int) r4
            byte r2 = (byte) r2
            r4 = 0
            r0[r4] = r2
        L_0x0076:
            r2 = 16
            long r4 = r9 >> r2
            long r4 = r4 & r13
            int r2 = (int) r4
            byte r2 = (byte) r2
            r4 = 1
            r0[r4] = r2
        L_0x0080:
            long r2 = r9 >> r3
            long r2 = r2 & r13
            int r2 = (int) r2
            byte r2 = (byte) r2
            r0[r1] = r2
        L_0x0087:
            long r1 = r9 & r13
            int r1 = (int) r1
            byte r1 = (byte) r1
            r0[r12] = r1
        L_0x008d:
            return r0
        L_0x008e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.api.gateway.utils.GatewayUtils.textToNumericFormatV4(java.lang.String):byte[]");
    }

    public static boolean canUseGateWay(String str, String str2) {
        List list;
        boolean z10;
        if (!b.a().f1576a.f1555b || b.a().f1576a.f1564k.size() == 0 || (list = b.a().f1576a.f1563j) == null || list.isEmpty()) {
            return false;
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z10 = false;
                break;
            }
            GatewayHost gatewayHost = (GatewayHost) it.next();
            if (gatewayHost.host.contains(str)) {
                arrayList = gatewayHost.enablePath;
                arrayList2 = gatewayHost.disablePath;
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return false;
        }
        if (arrayList.size() == 0 && arrayList2.size() == 0) {
            return true;
        }
        if (arrayList.size() > 0 && arrayList.contains(str2)) {
            return true;
        }
        if (arrayList2.size() <= 0 || arrayList2.contains(str2)) {
            return false;
        }
        return true;
    }
}
