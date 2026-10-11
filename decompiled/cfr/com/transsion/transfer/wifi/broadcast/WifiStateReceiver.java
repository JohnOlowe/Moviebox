/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.wifi.p2p.WifiP2pDevice;
import com.transsion.transfer.wifi.broadcast.WifiStateReceiver$a;
import com.transsion.transfer.wifi.util.g;
import kotlin.jvm.internal.Intrinsics;

public final class WifiStateReceiver
extends BroadcastReceiver {
    public static final WifiStateReceiver$a a;

    static {
        WifiStateReceiver$a wifiStateReceiver$a;
        a = wifiStateReceiver$a = new WifiStateReceiver$a(null);
    }

    private final String a() {
        String string2 = WifiStateReceiver.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public void onReceive(Context context, Intent object) {
        Object object2;
        if (object != null) {
            object2 = ((Intent)object).getAction();
        } else {
            boolean n8 = false;
            object2 = null;
        }
        if (object2 != null) {
            int n8 = ((String)object2).hashCode();
            int n9 = 1;
            int n10 = 2;
            switch (n8) {
                default: {
                    break;
                }
                case 1695662461: {
                    CharSequence charSequence = "android.net.wifi.p2p.STATE_CHANGED";
                    boolean bl = ((String)object2).equals(charSequence);
                    if (!bl) break;
                    object2 = "wifi_p2p_state";
                    n8 = -1;
                    int n11 = ((Intent)object).getIntExtra((String)object2, n8);
                    if (n11 == n10) {
                        object = g.a;
                        object2 = this.a();
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(" --> onReceive() --> WIFI_P2P_STATE_CHANGED_ACTION --> Wi-Fi P2P \u5df2\u542f\u7528,\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                        object2 = ((StringBuilder)charSequence).toString();
                        g.h((g)object, (String)object2, false, n10, null);
                        break;
                    }
                    object = g.a;
                    object2 = this.a();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append(" --> onReceive() --> WIFI_P2P_STATE_CHANGED_ACTION --> Wi-Fi P2P \u4e0d\u53ef\u7528,\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                    object2 = ((StringBuilder)charSequence).toString();
                    g.h((g)object, (String)object2, false, n10, null);
                    break;
                }
                case -1394739139: {
                    object = "android.net.wifi.p2p.PEERS_CHANGED";
                    boolean bl = ((String)object2).equals(object);
                    if (!bl) break;
                    object = g.a;
                    object2 = this.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object2);
                    stringBuilder.append(" --> onReceive() --> WIFI_P2P_PEERS_CHANGED_ACTION --> \u5f53\u53d1\u73b0\u65b0\u7684 P2P \u8bbe\u5907\u6216\u8bbe\u5907\u79bb\u5f00\u65f6\uff0c\u7cfb\u7edf\u4f1a\u53d1\u51fa\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                    object2 = stringBuilder.toString();
                    g.h((g)object, (String)object2, false, n10, null);
                    break;
                }
                case -1566767901: {
                    String string2 = "android.net.wifi.p2p.THIS_DEVICE_CHANGED";
                    boolean bl = ((String)object2).equals(string2);
                    if (!bl) break;
                    object = (WifiP2pDevice)((Intent)object).getParcelableExtra("wifiP2pDevice");
                    object2 = g.a;
                    string2 = this.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    string2 = " --> onReceive() --> WIFI_P2P_THIS_DEVICE_CHANGED_ACTION --> \u5f53\u672c\u8bbe\u5907\u7684 Wi-Fi P2P \u914d\u7f6e\uff08\u5982\u8bbe\u5907\u540d\u79f0\u3001\u8bbe\u5907\u72b6\u6001\u3001\u652f\u6301\u7684\u670d\u52a1\u7b49\uff09\u53d1\u751f\u53d8\u5316\u65f6\uff0c\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002--> device = ";
                    stringBuilder.append(string2);
                    stringBuilder.append(object);
                    object = stringBuilder.toString();
                    g.h((g)object2, (String)object, false, n10, null);
                    break;
                }
                case -1772632330: {
                    int n12;
                    Object object3 = "android.net.wifi.p2p.CONNECTION_STATE_CHANGE";
                    boolean bl = ((String)object2).equals(object3);
                    if (!bl) break;
                    object2 = "networkInfo";
                    if ((object = (NetworkInfo)((Intent)object).getParcelableExtra((String)object2)) != null && (n12 = ((NetworkInfo)object).isConnected()) == n9) {
                        object = g.a;
                        object2 = this.a();
                        object3 = new StringBuilder();
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append(" --> onReceive() --> WIFI_P2P_CONNECTION_CHANGED_ACTION --> \u5f53 P2P \u8fde\u63a5\u5efa\u7acb\u65f6\uff0c\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                        object2 = ((StringBuilder)object3).toString();
                        g.h((g)object, (String)object2, false, n10, null);
                        break;
                    }
                    if (object != null) {
                        object2 = ((NetworkInfo)object).getState();
                    } else {
                        boolean bl2 = false;
                        object2 = null;
                    }
                    object3 = NetworkInfo.State.DISCONNECTED;
                    if (object2 == object3) {
                        object = g.a;
                        object2 = this.a();
                        object3 = new StringBuilder();
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append(" --> onReceive() --> WIFI_P2P_CONNECTION_CHANGED_ACTION --> \u5f53 P2P \u8fde\u63a5\u65ad\u5f00\u65f6\uff0c\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                        object2 = ((StringBuilder)object3).toString();
                        g.h((g)object, (String)object2, false, n10, null);
                        break;
                    }
                    object2 = g.a;
                    object3 = this.a();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object3);
                    object3 = " --> onReceive() --> WIFI_P2P_CONNECTION_CHANGED_ACTION --> networkInfo = ";
                    stringBuilder.append((String)object3);
                    stringBuilder.append(object);
                    object = stringBuilder.toString();
                    g.h((g)object2, (String)object, false, n10, null);
                    break;
                }
                case -1875733435: {
                    CharSequence charSequence = "android.net.wifi.WIFI_STATE_CHANGED";
                    boolean bl = ((String)object2).equals(charSequence);
                    if (!bl) break;
                    object2 = "wifi_state";
                    n8 = 4;
                    int n13 = ((Intent)object).getIntExtra((String)object2, n8);
                    if (n13 != n9) {
                        int n14 = 3;
                        if (n13 != n14) break;
                        object = g.a;
                        object2 = this.a();
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(" --> onReceive() --> Wi-Fi \u5df2\u542f\u7528\uff0c\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                        object2 = ((StringBuilder)charSequence).toString();
                        g.h((g)object, (String)object2, false, n10, null);
                        break;
                    }
                    object = g.a;
                    object2 = this.a();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append(" --> onReceive() --> Wi-Fi \u5df2\u7981\u7528\uff0c\u7cfb\u7edf\u4f1a\u53d1\u9001\u8fd9\u4e2a\u5e7f\u64ad\u3002");
                    object2 = ((StringBuilder)charSequence).toString();
                    g.h((g)object, (String)object2, false, n10, null);
                }
            }
        }
    }
}

