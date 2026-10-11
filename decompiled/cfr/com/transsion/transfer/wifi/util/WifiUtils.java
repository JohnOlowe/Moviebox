/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WpsInfo;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pDevice;
import android.os.Build;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.create.adapter.d;
import com.transsion.transfer.wifi.create.adapter.e;
import com.transsion.transfer.wifi.create.adapter.f;
import com.transsion.transfer.wifi.create.adapter.h;
import com.transsion.transfer.wifi.util.WifiUtils$getCorrectP2pAddress$2;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.j;
import com.transsion.transfer.wifi.util.k;
import java.net.InetAddress;
import java.net.NetworkInterface;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import lv.a;

public final class WifiUtils {
    public static final WifiUtils a;
    private static final Lazy b;

    static {
        Object object = new WifiUtils();
        a = object;
        object = new k();
        b = LazyKt.b((Function0)object);
    }

    private WifiUtils() {
    }

    public static /* synthetic */ WifiManager a() {
        return WifiUtils.u();
    }

    public static final /* synthetic */ String b(WifiUtils wifiUtils) {
        return wifiUtils.e();
    }

    public static final /* synthetic */ boolean c(WifiUtils wifiUtils, String string2) {
        return wifiUtils.o(string2);
    }

    private final String e() {
        String string2 = WifiUtils.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final boolean o(String string2) {
        Application application = Utils.a();
        return this.p(application, string2);
    }

    private final boolean p(Context object, String string2) {
        boolean bl;
        block4: {
            block5: {
                int n8 = TextUtils.isEmpty(string2);
                bl = false;
                if (n8 != 0) {
                    return false;
                }
                Object object2 = new Regex("\"");
                String string3 = "";
                string2 = ((Regex)object2).replace((CharSequence)string2, string3);
                if (object == null) break block4;
                n8 = R$string.wifi_ap_prefix;
                object2 = ((Context)object).getString(n8);
                string3 = "getString(...)";
                Intrinsics.g(object2, string3);
                int n9 = 2;
                n8 = StringsKt.W(string2, (String)object2, false, n9, null) ? 1 : 0;
                if (n8 != 0) break block5;
                n8 = R$string.wifi_direct_prefix;
                object2 = ((Context)object).getString(n8);
                Intrinsics.g(object2, string3);
                n8 = StringsKt.W(string2, (String)object2, false, n9, null) ? 1 : 0;
                if (n8 != 0) break block5;
                n8 = R$string.wifi_ap_prefix_old;
                object2 = ((Context)object).getString(n8);
                Intrinsics.g(object2, string3);
                n8 = StringsKt.W(string2, (String)object2, false, n9, null) ? 1 : 0;
                if (n8 != 0) break block5;
                n8 = R$string.wifi_local_ap_prefix;
                object = ((Context)object).getString(n8);
                Intrinsics.g(object, string3);
                boolean bl2 = StringsKt.W(string2, (String)object, false, n9, null);
                if (!bl2) break block4;
            }
            bl = true;
        }
        return bl;
    }

    private static final WifiManager u() {
        Object object = ((Context)Utils.a()).getApplicationContext().getSystemService("wifi");
        Intrinsics.f(object, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        return (WifiManager)object;
    }

    public final String d(String string2) {
        CharSequence charSequence = "ssid";
        Intrinsics.h(string2, (String)charSequence);
        int n8 = TextUtils.isEmpty(string2);
        if (n8 != 0) {
            return "";
        }
        n8 = string2.length() + -1;
        if (n8 >= 0) {
            char c9;
            String string3 = null;
            char c10 = string2.charAt(0);
            if (c10 != (c9 = '\"') || (n8 = (int)string2.charAt(n8)) != c9) {
                charSequence = new StringBuilder();
                string3 = "\"";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append(string2);
                ((StringBuilder)charSequence).append(string3);
                string2 = ((StringBuilder)charSequence).toString();
            }
        }
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final WifiP2pConfig f(a object, WifiP2pDevice object2) {
        Object object3;
        block8: {
            block7: {
                Exception exception2;
                block6: {
                    String string2;
                    Object object4;
                    block5: {
                        int n8 = Build.VERSION.SDK_INT;
                        int n9 = 29;
                        object3 = null;
                        if (n8 < n9) break block7;
                        try {
                            j.a();
                            object2 = d.a();
                            object4 = "";
                            if (object != null && (string2 = ((a)object).p()) != null) break block5;
                        }
                        catch (Exception exception2) {
                            break block6;
                        }
                        string2 = object4;
                    }
                    object2 = e.a((WifiP2pConfig.Builder)object2, string2);
                    if (object != null && (object = ((a)object).o()) != null) {
                        object4 = object;
                    }
                    object = f.a((WifiP2pConfig.Builder)object2, (String)object4);
                    object3 = h.a((WifiP2pConfig.Builder)object);
                    break block8;
                }
                exception2.printStackTrace();
                break block8;
            }
            object = new WifiP2pConfig();
            if (object2 != null) {
                object3 = ((WifiP2pDevice)object2).deviceAddress;
            }
            ((WifiP2pConfig)object).deviceAddress = object3;
            object3 = object;
        }
        if (object3 != null && (object = ((WifiP2pConfig)object3).wps) != null) {
            object2 = null;
            ((WpsInfo)object).setup = 0;
        }
        return object3;
    }

    public final String g(InetAddress object) {
        boolean bl;
        String string2;
        boolean bl2;
        if (object != null && !(bl2 = ((InetAddress)object).isLoopbackAddress()) && (object = ((InetAddress)object).getHostAddress()) != null && (bl2 = StringsKt.W((String)object, string2 = "192.168", false, 2, null)) == (bl = true)) {
            return object;
        }
        return "";
    }

    public final Object h(Continuation continuation) {
        i0 i02 = y0.b();
        WifiUtils$getCorrectP2pAddress$2 wifiUtils$getCorrectP2pAddress$2 = new WifiUtils$getCorrectP2pAddress$2(null);
        return i.g(i02, wifiUtils$getCorrectP2pAddress$2, continuation);
    }

    public final NetworkInfo.DetailedState i() {
        Object object = ((Context)Utils.a()).getApplicationContext().getSystemService("connectivity");
        String string2 = "null cannot be cast to non-null type android.net.ConnectivityManager";
        Intrinsics.f(object, string2);
        object = ((ConnectivityManager)object).getActiveNetworkInfo();
        object = object != null ? ((NetworkInfo)object).getDetailedState() : null;
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String j() {
        synchronized (this) {
            block11: {
                var1_1 = null;
                var2_3 = 2;
                var3_4 = this.m();
                var3_4 = var3_4.getConnectionInfo();
                var3_4 = var3_4.getSSID();
                var4_7 = var3_4.length();
                var5_8 = 3;
                if (var4_7 < var5_8) return "";
                var6_9 = this.m();
                var6_9 = var6_9.getConnectionInfo();
                if ((var6_9 = var6_9.getSupplicantState()) == (var7_10 = SupplicantState.DISCONNECTED)) return "";
                {
                    catch (Exception var3_5) {
                        ** GOTO lbl-1000
                    }
                    try {
                        Intrinsics.e(var3_4);
                        var4_7 = var3_4.length();
                        var5_8 = 1;
                        {
                            var3_4 = var3_4.substring(var5_8, var4_7 -= var5_8);
                            var6_9 = "substring(...)";
                        }
                    }
                    catch (Throwable var1_2) {
                        break block11;
                    }
                    {
                        Intrinsics.g(var3_4, (String)var6_9);
                        var6_9 = "unknown ssid";
                        var4_7 = (int)StringsKt.c0((CharSequence)var3_4, (CharSequence)var6_9, false, var2_3, null);
                        if (var4_7 == 0) return var3_4;
                    }
                    try {
                        var6_9 = Utils.a();
                        var7_10 = "connectivity";
                        var6_9 = var6_9.getSystemService((String)var7_10);
                        var7_10 = "null cannot be cast to non-null type android.net.ConnectivityManager";
                        Intrinsics.f(var6_9, (String)var7_10);
                        var6_9 = (ConnectivityManager)var6_9;
                        var6_9 = var6_9.getActiveNetworkInfo();
                        if (var6_9 == null) return var3_4;
                        var6_9 = var6_9.getExtraInfo();
                        var7_10 = "getExtraInfo(...)";
                        Intrinsics.g(var6_9, (String)var7_10);
                        return var6_9;
                    }
                    catch (Exception v0) {}
                    {
                        var6_9 = g.a;
                        var7_10 = this.e();
                        var8_11 = new StringBuilder();
                        var8_11.append((String)var7_10);
                        var7_10 = " --> getCurrentSSID() --> getCurrentSSID->Current SSID:";
                        var8_11.append((String)var7_10);
                        var8_11.append((String)var3_4);
                        var7_10 = var8_11.toString();
                        g.d((g)var6_9, (String)var7_10, false, var2_3, null);
                    }
                }
                return var3_4;
lbl-1000:
                // 1 sources

                {
                    var6_9 = g.a;
                    var7_10 = this.e();
                    var8_12 = new StringBuilder();
                    var8_12.append((String)var7_10);
                    var7_10 = " --> getCurrentSSID() --> getCurrentSSID Exception = ";
                    var8_12.append((String)var7_10);
                    var8_12.append(var3_5);
                    var3_6 = var8_12.toString();
                    g.d((g)var6_9, var3_6, false, var2_3, null);
                    return "";
                }
            }
            throw var1_2;
        }
    }

    public final long k() {
        int n8;
        long l8 = 0L;
        Object object = this.m();
        object = ((WifiManager)object).getDhcpInfo();
        Object object2 = "getDhcpInfo(...)";
        try {
            Intrinsics.g(object, (String)object2);
            n8 = ((DhcpInfo)object).gateway;
        }
        catch (Exception exception) {
            object2 = g.a;
            String string2 = this.e();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            string2 = " --> getGateway() --> \u83b7\u53d6ip\u5f02\u5e38 it = :";
            stringBuilder.append(string2);
            stringBuilder.append(exception);
            String string3 = stringBuilder.toString();
            int n9 = 2;
            stringBuilder = null;
            g.d((g)object2, string3, false, n9, null);
        }
        long l9 = n8;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 != false) {
            return l9;
        }
        return l8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String l() {
        Object object;
        Object object2;
        Object object3;
        int n8;
        Object object4;
        block6: {
            Throwable throwable2;
            block5: {
                object4 = "";
                String string2 = null;
                n8 = 2;
                try {
                    boolean bl;
                    boolean bl2;
                    object3 = Result.Companion;
                    object3 = NetworkInterface.getNetworkInterfaces();
                    while (object3 != null && (bl2 = object3.hasMoreElements()) == (bl = true)) {
                        boolean bl3;
                        object2 = object3.nextElement();
                        object2 = (NetworkInterface)object2;
                        object2 = ((NetworkInterface)object2).getInetAddresses();
                        while (object2 != null && (bl3 = object2.hasMoreElements()) == bl) {
                            String string3;
                            String string4;
                            object = object2.nextElement();
                            boolean bl4 = ((InetAddress)(object = (InetAddress)object)).isLoopbackAddress();
                            if (bl4 || (string4 = ((InetAddress)object).getHostAddress()) == null || (bl4 = StringsKt.W(string4, string3 = "192.168", false, n8, null)) != bl) continue;
                            string2 = ((InetAddress)object).getHostAddress();
                            if (string2 != null) return string2;
                            return object4;
                        }
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                object3 = Result.constructor-impl(object4);
                break block6;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object3);
        if (object2 == null) {
            object4 = object3;
            return (String)object4;
        }
        object3 = g.a;
        StringBuilder stringBuilder = new StringBuilder();
        object = "WifiUtils --> getLocalIP() --> \u83b7\u53d6IP\u5f02\u5e38 -- it = ";
        stringBuilder.append((String)object);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        g.d((g)object3, (String)object2, false, n8, null);
        return (String)object4;
    }

    public final WifiManager m() {
        return (WifiManager)b.getValue();
    }

    public final boolean n() {
        return this.m().is5GHzBandSupported();
    }

    public final boolean q() {
        return this.m().isP2pSupported();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean r(Context object) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 < n9) return 1 != 0;
        object = ((Context)object).getApplicationInfo();
        int n10 = ((ApplicationInfo)object).targetSdkVersion;
        if (n10 >= n9) return 0 != 0;
        return 1 != 0;
    }

    public final boolean s() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        n8 = n8 < n9 ? 1 : 0;
        return n8 != 0;
    }

    public final String t(long l8) {
        StringBuffer stringBuffer = new StringBuffer();
        long l9 = 255L;
        int c9 = (int)(l8 & l9);
        stringBuffer.append(c9);
        char c10 = '.';
        stringBuffer.append(c10);
        int n8 = (int)(l8 >> 8 & l9);
        stringBuffer.append(n8);
        stringBuffer.append(c10);
        n8 = (int)(l8 >> 16 & l9);
        stringBuffer.append(n8);
        stringBuffer.append(c10);
        int n9 = (int)(l8 >> 24 & l9);
        stringBuffer.append(n9);
        String string2 = stringBuffer.toString();
        Intrinsics.g(string2, "toString(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void v(AppCompatActivity object) {
        StringBuilder stringBuilder;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                try {
                    object3 = Result.Companion;
                    object2 = "android.settings.action.MANAGE_WRITE_SETTINGS";
                    object3 = new Intent((String)object2);
                    object2 = object != null ? ((Context)object).getPackageName() : null;
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                stringBuilder = new StringBuilder();
                String string2 = "package:";
                stringBuilder.append(string2);
                stringBuilder.append((String)object2);
                object2 = stringBuilder.toString();
                object2 = Uri.parse((String)object2);
                ((Intent)object3).setData((Uri)object2);
                if (object != null) {
                    ((Context)object).startActivity((Intent)object3);
                    object = Unit.a;
                } else {
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object3 = g.a;
        object2 = a.e();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> openManageWriteSetting() --> it = ");
        stringBuilder.append(object);
        object = stringBuilder.toString();
        object2 = null;
        int n8 = 2;
        g.d((g)object3, (String)object, false, n8, null);
    }

    public final void w(AppCompatActivity appCompatActivity) {
        String string2 = "android.settings.WIFI_SETTINGS";
        Intent intent = new Intent(string2);
        if (appCompatActivity != null) {
            ((Context)appCompatActivity).startActivity(intent);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void x() {
        CharSequence charSequence;
        Object object;
        Object object2;
        Object object3;
        int n8;
        block9: {
            Throwable throwable2;
            block8: {
                boolean bl;
                n8 = 2;
                try {
                    object3 = Result.Companion;
                    object3 = Utils.a();
                    object3 = ((Context)object3).getApplicationContext();
                    object3 = ((Context)object3).getApplicationContext();
                    object2 = "connectivity";
                    object3 = ((Context)object3).getSystemService((String)object2);
                }
                catch (Throwable throwable2) {
                    break block8;
                }
                int n9 = object3 instanceof ConnectivityManager;
                if (n9 != 0) {
                    object3 = (ConnectivityManager)object3;
                } else {
                    bl = false;
                    object3 = null;
                }
                if (object3 != null && (object3 = ((ConnectivityManager)object3).getActiveNetworkInfo()) != null && (bl = ((NetworkInfo)object3).isAvailable())) {
                    object3 = a;
                    object2 = ((WifiUtils)object3).m();
                    object2 = ((WifiManager)object2).getConnectionInfo();
                    object = "getConnectionInfo(...)";
                    Intrinsics.g(object2, (String)object);
                    object = ((WifiInfo)object2).getSSID();
                    charSequence = "getSSID(...)";
                    Intrinsics.g(object, (String)charSequence);
                    boolean bl2 = super.o((String)object);
                    if (bl2) {
                        object = ((WifiUtils)object3).m();
                        n9 = ((WifiInfo)object2).getNetworkId();
                        ((WifiManager)object).removeNetwork(n9);
                        object2 = g.a;
                        object3 = super.e();
                        object = new StringBuilder();
                        ((StringBuilder)object).append((String)object3);
                        object3 = " --> removeMbNet() --> success";
                        ((StringBuilder)object).append((String)object3);
                        object3 = ((StringBuilder)object).toString();
                        g.b((g)object2, (String)object3, false, n8, null);
                    }
                }
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block9;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) {
            return;
        }
        object2 = g.a;
        object = a.e();
        charSequence = new StringBuilder();
        charSequence.append((String)object);
        object = " --> removeMbNet() --> \u5f02\u5e38 it = ";
        charSequence.append((String)object);
        charSequence.append(object3);
        object3 = charSequence.toString();
        g.b((g)object2, (String)object3, false, n8, null);
    }
}

