/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.text.TextUtils;
import com.transsion.api.gateway.GateWaySdk;
import com.transsion.api.gateway.bean.GatewayHost;
import com.transsion.api.gateway.config.a;
import com.transsion.api.gateway.config.b;
import com.transsion.api.gateway.utils.ObjectLogUtils;
import com.transsion.api.gateway.utils.ObjectLogUtils$Builder;
import java.util.List;

public class GatewayUtils {
    public static ObjectLogUtils L;

    static {
        ObjectLogUtils$Builder objectLogUtils$Builder = new ObjectLogUtils$Builder();
        L = objectLogUtils$Builder.setGlobalTag("gateway_sdk").setLogSwitch(false).setLogHeadSwitch(false).setBorderSwitch(false).create();
    }

    public static boolean canUseGateWay(String string2) {
        boolean bl;
        Object object = b.a().a;
        boolean bl2 = ((a)object).b;
        if (!bl2) {
            return false;
        }
        object = b.a().a.j;
        if (object != null && !(bl = object.isEmpty())) {
            object = object.iterator();
            while (bl = object.hasNext()) {
                String string3 = ((GatewayHost)object.next()).host;
                bl = string3.contains(string2);
                if (!bl) continue;
                return true;
            }
        }
        return false;
    }

    public static boolean canUseGateWay(String string2, String string3) {
        int n8;
        block8: {
            int n9;
            int n10;
            List list2;
            List list3;
            block9: {
                block7: {
                    GatewayHost gatewayHost;
                    String string4;
                    boolean bl;
                    boolean bl2;
                    Object object = b.a().a;
                    int n11 = ((a)object).b;
                    n8 = 0;
                    if (n11 == 0) {
                        return false;
                    }
                    object = b.a().a.k;
                    n11 = object.size();
                    if (n11 == 0) {
                        return false;
                    }
                    object = b.a().a.j;
                    if (object == null || (bl2 = object.isEmpty())) break block8;
                    list3 = new List();
                    list2 = new List();
                    object = object.iterator();
                    do {
                        boolean bl3 = object.hasNext();
                        n10 = 1;
                        if (!bl3) break block7;
                        gatewayHost = (GatewayHost)object.next();
                    } while (!(bl = (string4 = gatewayHost.host).contains(string2)));
                    list3 = gatewayHost.enablePath;
                    list2 = gatewayHost.disablePath;
                    n9 = n10;
                    break block9;
                }
                n9 = 0;
                string2 = null;
            }
            if (!n9) {
                return false;
            }
            n9 = list3.size();
            if (!n9 && !(n9 = list2.size())) {
                return n10 != 0;
            }
            n9 = list3.size();
            if (n9 > 0 && (n9 = (int)(list3.contains(string3) ? 1 : 0))) {
                return n10 != 0;
            }
            n9 = list2.size();
            if (n9 > 0 && !(n9 = list2.contains(string3))) {
                n8 = n10;
            }
        }
        return n8 != 0;
    }

    public static boolean isExcludeRequest(String string2) {
        boolean bl;
        boolean bl2 = TextUtils.isEmpty(string2);
        boolean bl3 = true;
        if (bl2) {
            return bl3;
        }
        String string3 = "/gateway/sdk/v1/config?app=";
        bl2 = string2.contains(string3);
        if (!bl2 && !(bl = string2.contains(string3 = "/gateway/metric/add"))) {
            bl3 = false;
        }
        return bl3;
    }

    public static boolean isRequireSign(String object, String string2) {
        int n8;
        int n9;
        Object object2 = GateWaySdk.getActivateSigHosts();
        List list2 = GateWaySdk.getActivateSigPaths();
        boolean bl = true;
        if (object2 != null && (n9 = object2.size()) > 0) {
            object2 = object2.iterator();
            while ((n9 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                String string3 = (String)object2.next();
                n9 = ((String)object).contains(string3) ? 1 : 0;
                if (n9 == 0) continue;
                return bl;
            }
        }
        if (list2 != null && (n8 = list2.size()) > 0) {
            boolean bl2;
            object = list2.iterator();
            while (bl2 = object.hasNext()) {
                object2 = (String)object.next();
                bl2 = string2.contains((CharSequence)object2);
                if (!bl2) continue;
                return bl;
            }
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static byte[] textToNumericFormatV4(String string2) {
        long l8;
        long l9;
        int n8;
        byte[] byArray;
        block8: {
            int n9;
            int n10;
            block7: {
                int n11;
                long l10;
                block6: {
                    block5: {
                        int n12;
                        long l11;
                        int n13 = 4;
                        byArray = new byte[n13];
                        n8 = string2.length();
                        n10 = 0;
                        if (n8 == 0) return null;
                        n9 = 15;
                        if (n8 > n9) return null;
                        l9 = l11 = 0L;
                        int n14 = 0;
                        boolean bl = true;
                        int n15 = 0;
                        while (true) {
                            int n16;
                            n12 = 3;
                            l8 = 255L;
                            if (n14 >= n8) break;
                            int n17 = string2.charAt(n14);
                            if (n17 == (n16 = 46)) {
                                if (bl || (n17 = (int)(l9 == l11 ? 0 : (l9 < l11 ? -1 : 1))) < 0 || (n17 = (int)(l9 == l8 ? 0 : (l9 < l8 ? -1 : 1))) > 0 || n15 == n12) return null;
                                n17 = n15 + 1;
                                long l12 = l9 & l8;
                                byArray[n15] = n16 = (int)((byte)l12);
                                l9 = l11;
                                n15 = n17;
                                bl = true;
                            } else {
                                n16 = 10;
                                if ((n17 = Character.digit((char)n17, n16)) < 0) {
                                    return null;
                                }
                                long l13 = 10;
                                l9 *= l13;
                                long l14 = n17;
                                l9 += l14;
                                bl = false;
                            }
                            ++n14;
                        }
                        if (bl || (n8 = (int)(l9 == l11 ? 0 : (l9 < l11 ? -1 : 1))) < 0) return null;
                        n8 = 4 - n15;
                        n9 = 8;
                        n8 *= n9;
                        l10 = 1L << n8;
                        long l15 = l9 - l10;
                        if ((n8 = (int)(l15 == 0L ? 0 : (l15 < 0L ? -1 : 1))) >= 0) return null;
                        n8 = 2;
                        if (n15 == 0) break block5;
                        n10 = 1;
                        if (n15 == n10) break block6;
                        if (n15 == n8) break block7;
                        if (n15 != n12) {
                            return byArray;
                        }
                        break block8;
                    }
                    l10 = l9 >> 24 & l8;
                    n10 = (byte)l10;
                    n11 = 0;
                    byArray[0] = n10;
                }
                l10 = l9 >> 16 & l8;
                n10 = (byte)l10;
                n11 = 1;
                byArray[n11] = n10;
            }
            long l16 = l9 >> n9 & l8;
            byArray[n8] = n10 = (int)((byte)l16);
        }
        long l17 = l9 & l8;
        byArray[n12] = n8 = (int)((byte)l17);
        return byArray;
    }
}

