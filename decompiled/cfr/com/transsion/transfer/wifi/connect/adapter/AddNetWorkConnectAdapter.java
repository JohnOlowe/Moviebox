/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.adapter.AddNetWorkConnectAdapter$doConnect$1;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.a;
import com.transsion.transfer.wifi.util.c;
import com.transsion.transfer.wifi.util.g;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class AddNetWorkConnectAdapter
extends BaseWifiConnectAdapter {
    private int e;
    private boolean f;
    private int g;
    private boolean h;
    private Network i;
    private int j;
    private int k;
    private int l;
    private List m;
    private long n;
    private final Object o;
    private int p;
    private int q;

    public AddNetWorkConnectAdapter() {
        Object object;
        int n8;
        this.e = n8 = -1;
        this.j = 10;
        this.k = n8;
        this.l = n8;
        this.n = 1000L;
        this.o = object = new Object();
        this.p = 5;
        this.q = 15;
    }

    public static final /* synthetic */ Object l(AddNetWorkConnectAdapter addNetWorkConnectAdapter, Continuation continuation) {
        return addNetWorkConnectAdapter.n(continuation);
    }

    private final int m(int n8, String string2, String string3) {
        g g9 = com.transsion.transfer.wifi.util.g.a;
        String string4 = this.e();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string4);
        charSequence.append(" --> blindConnect() --> Connect Step 4 No Need Scan Result,Force Connect ");
        string4 = charSequence.toString();
        charSequence = null;
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.b(g9, string4, false, n9, null);
        int n10 = -1;
        if (n8 == n10) {
            Object object = ((Context)Utils.a()).getApplicationContext();
            int n11 = R$string.wifi_direct_prefix;
            object = ((Context)object).getString(n11);
            Intrinsics.g(object, "getString(...)");
            n8 = StringsKt.W(string2, (String)object, false, n9, null) ? 1 : 0;
            string4 = "WEP";
            charSequence = "EAP";
            String string5 = "PSK";
            if (n8 != 0) {
                n8 = this.v(string2, string3, string5);
                if (n8 == n10) {
                    n8 = this.v(string2, string3, (String)charSequence);
                }
                if (n8 == n10) {
                    n8 = this.v(string2, string3, string4);
                }
            } else {
                n8 = TextUtils.isEmpty(string3) ? 1 : 0;
                if (n8 != 0) {
                    object = "OPEN";
                    n8 = this.v(string2, string3, (String)object);
                } else {
                    n8 = this.v(string2, string3, string5);
                    if (n8 == n10) {
                        n8 = this.v(string2, string3, (String)charSequence);
                    }
                    if (n8 == n10) {
                        n8 = this.v(string2, string3, string4);
                    }
                }
            }
        }
        return n8;
    }

    /*
     * Exception decompiling
     */
    private final Object n(Continuation var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 8[TRYBLOCK] [9 : 238->241)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final int o(String var1_1, String var2_7, String var3_8) {
        var4_9 = false;
        var5_10 = 1;
        var6_11 = -1;
        var7_12 = this.o;
        ** synchronized (var7_12)
        {
            block23: {
                block24: {
                    block21: {
                        catch (Exception var1_2) {}
lbl8:
                        // 1 sources

                        try {
                            var8_13 = WifiUtils.a;
                            var9_14 = var8_13.j();
                            var10_16 = var9_14.equals(var1_1);
                            var11_17 = 2;
                            if (var10_16 == 0) break block21;
                            var1_1 = com.transsion.transfer.wifi.util.g.a;
                            var2_7 = var8_13.j();
                            var3_8 = new StringBuilder();
                            var12_18 = "Current MB SSID had Connected. current SSID = ";
                            var3_8.append(var12_18);
                            var3_8.append((String)var2_7);
                            var2_7 = var3_8.toString();
                            com.transsion.transfer.wifi.util.g.b((g)var1_1, (String)var2_7, false, var11_17, null);
                            return 0;
                        }
                        catch (Throwable var1_3) {
                            ** break block22
                        }
                    }
                    this.l = var13_21 = this.k;
                    var8_13 = new WifiConfiguration();
                    var9_14 = StringCompanionObject.a;
                    var9_14 = "\"%s\"";
                    var14_22 = new Object[var5_10];
                    var14_22[0] = var1_1;
                    var1_1 = Arrays.copyOf(var14_22, var5_10);
                    var1_1 = String.format((String)var9_14, (Object[])var1_1);
                    var9_14 = "format(...)";
                    Intrinsics.g(var1_1, (String)var9_14);
                    var8_13.SSID = var1_1;
                    var8_13.priority = var15_23 = 1000000;
                    var1_1 = a.a;
                    var1_1.f((WifiConfiguration)var8_13, (String)var3_8, (String)var2_7);
                    var15_23 = 0;
                    var1_1 = null;
                    var16_20 = var6_11;
                    ** try [egrp 3[TRYBLOCK] [28 : 218->654)] { 
lbl47:
                    // 1 sources

                    ** GOTO lbl49
                    {
                        break block23;
lbl49:
                        // 3 sources

                        while (var15_23 < (var10_16 = this.p) && (var10_16 = (int)this.h) == 0) {
                            var9_14 = WifiUtils.a;
                            var16_20 = (var9_14 = var9_14.m()).addNetwork((WifiConfiguration)var8_13);
                            if (var16_20 != var6_11) break block24;
                            var15_23 += var5_10;
                            var17_24 = 350L;
                            Thread.sleep(var17_24);
                        }
                        break block24;
                    }
lbl59:
                    // 1 sources

                    catch (Throwable var1_4) {
                        var6_11 = var16_20;
                        ** break block22
                    }
                    catch (InterruptedException var9_15) {
                        var14_22 = com.transsion.transfer.wifi.util.g.a;
                        var19_25 = this.e();
                        var20_26 = new StringBuilder();
                        var20_26.append(var19_25);
                        var19_25 = " --> connectToWifi() --> addNetwork Interrupt = ";
                        var20_26.append(var19_25);
                        var20_26.append(var9_15);
                        var9_14 = var20_26.toString();
                        com.transsion.transfer.wifi.util.g.d((g)var14_22, (String)var9_14, false, var11_17, null);
                    }
                    ** GOTO lbl49
                }
                var1_1 = com.transsion.transfer.wifi.util.g.a;
                var9_14 = this.e();
                var14_22 = new StringBuilder();
                var14_22.append((String)var9_14);
                var9_14 = " --> connectToWifi() --> new network id:";
                var14_22.append((String)var9_14);
                var14_22.append(var16_20);
                var9_14 = var14_22.toString();
                com.transsion.transfer.wifi.util.g.h((g)var1_1, (String)var9_14, false, var11_17, null);
                if (var16_20 == var6_11) {
                    var2_7 = this.e();
                    var12_19 = new StringBuilder();
                    var12_19.append((String)var2_7);
                    var2_7 = " --> connectToWifi() --> add ssid to network failure!";
                    var12_19.append((String)var2_7);
                    var2_7 = var12_19.toString();
                    com.transsion.transfer.wifi.util.g.h((g)var1_1, (String)var2_7, false, var11_17, null);
                    return var16_20;
                }
                var15_23 = (int)TextUtils.isEmpty((CharSequence)var2_7);
                if (var15_23 == 0) {
                    var1_1 = a.a;
                    var2_7 = WifiUtils.a;
                    var2_7 = var2_7.m();
                    var1_1.g((WifiManager)var2_7, (WifiConfiguration)var8_13);
                }
                if ((var2_7 = (var1_1 = WifiUtils.a).m()) != null) {
                    var2_7 = var1_1.m();
                    var2_7.disconnect();
                }
                this.k = var16_20;
                var21_27 = this.l;
                if (var21_27 != var6_11 && var21_27 != var16_20) {
                    var2_7 = var1_1.m();
                    var6_11 = this.l;
                    var2_7.disableNetwork(var6_11);
                }
                if ((var2_7 = var1_1.m()) != null) {
                    var2_7 = var1_1.m();
                    var4_9 = var2_7.enableNetwork(var16_20, (boolean)var5_10);
                }
                if (!var4_9) {
                    var1_1 = var1_1.m();
                    var1_1.reassociate();
                }
                this.x();
                var1_1 = Unit.a;
                try {
                    return var16_20;
                }
                catch (Exception var1_5) {
                    var6_11 = var16_20;
                }
                break block23;
lbl-1000:
                // 2 sources

                {
                    throw var1_1;
                }
            }
            var1_6.printStackTrace();
            return var6_11;
        }
    }

    private final Method p(int n8) {
        boolean bl = true;
        Object object = WifiUtils.a;
        Object[] objectArray = ((WifiUtils)object).m();
        Object[] objectArray2 = null;
        if (objectArray != null) {
            Object[] objectArray3;
            int n9;
            object = ArrayIteratorKt.a(((WifiUtils)object).m().getClass().getDeclaredMethods());
            objectArray = null;
            while ((n9 = object.hasNext()) != 0) {
                int n10;
                String string2 = "connect";
                objectArray3 = (Object[])object.next();
                Object object2 = objectArray3.getName();
                boolean bl2 = StringsKt.H(string2, (String)object2, bl);
                if (!bl2 || (object2 = objectArray3.getParameterTypes()) == null || (n10 = ((Class<?>[])object2).length) <= 0 || !(bl2 = StringsKt.H(string2 = "int", object2 = object2[0].getName(), bl))) continue;
                objectArray = objectArray3;
            }
            if (objectArray != null) {
                try {
                    object = WifiUtils.a;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return null;
                }
                object = ((WifiUtils)object).m();
                Integer n11 = n8;
                n9 = 2;
                objectArray3 = new Object[n9];
                objectArray3[0] = n11;
                objectArray3[bl] = null;
                objectArray.invoke(object, objectArray3);
            }
            objectArray2 = objectArray;
        }
        return objectArray2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q() {
        boolean bl;
        Object object;
        Object object2;
        int n8;
        int n9;
        Object object3;
        int n10;
        Object object4;
        int n11;
        long l8;
        int n12;
        int n13;
        Object object5;
        Object object6;
        int n14;
        block28: {
            block27: {
                StringBuilder stringBuilder;
                int n15;
                Object object7;
                n14 = this.e;
                object6 = this.i();
                Object object8 = "";
                if (object6 == null || (object6 = ((lv.a)object6).p()) == null) {
                    object6 = object8;
                }
                if ((object7 = this.i()) != null && (object7 = ((lv.a)object7).o()) != null) {
                    object8 = object7;
                }
                this.e = n14 = this.m(n14, (String)object6, (String)object8);
                object5 = com.transsion.transfer.wifi.util.g.a;
                object6 = this.e();
                int n16 = this.e;
                object7 = new StringBuilder();
                ((StringBuilder)object7).append((String)object6);
                ((StringBuilder)object7).append(" --> doBlindConnect() --> Connect Step 5 No Need Scan Result,Force Connect Result=");
                ((StringBuilder)object7).append(n16);
                object6 = ((StringBuilder)object7).toString();
                n16 = 0;
                object8 = null;
                n13 = 2;
                com.transsion.transfer.wifi.util.g.b(object5, (String)object6, false, n13, null);
                n12 = this.e;
                l8 = 350L;
                n11 = -1;
                if (n12 == n11) break block27;
                object6 = WifiUtils.a.j();
                object4 = this.i();
                if (object4 != null) {
                    object4 = ((lv.a)object4).p();
                } else {
                    n10 = 0;
                    object4 = null;
                }
                n12 = Intrinsics.c(object6, object4) ? 1 : 0;
                object4 = " -- netId = ";
                if (n12 != 0) {
                    object6 = this.e();
                    object3 = this.i();
                    if (object3 != null) {
                        object3 = ((lv.a)object3).p();
                    } else {
                        n9 = 0;
                        object3 = null;
                    }
                    n15 = this.e;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object6);
                    stringBuilder.append(" --> doBlindConnect() --> Connect Step 6.0 connected wifi = ");
                    stringBuilder.append((String)object3);
                    stringBuilder.append((String)object4);
                    stringBuilder.append(n15);
                    stringBuilder.append("  --  isOkRetryConnect:");
                    object6 = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b(object5, (String)object6, false, n13, null);
                    break block28;
                } else {
                    try {
                        Thread.sleep(l8);
                        object6 = this.e();
                        object3 = this.i();
                        if (object3 != null) {
                            object3 = ((lv.a)object3).p();
                        } else {
                            n9 = 0;
                            object3 = null;
                        }
                        n15 = this.e;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object6);
                    }
                    catch (InterruptedException interruptedException) {
                        interruptedException.printStackTrace();
                        return;
                    }
                    stringBuilder.append(" --> doBlindConnect() --> Connect Step 6.1 didn't connect wifi\uff0creEnableNetWork ssid: ");
                    stringBuilder.append((String)object3);
                    stringBuilder.append((String)object4);
                    stringBuilder.append(n15);
                    stringBuilder.append(" ");
                    object6 = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b(object5, (String)object6, false, n13, null);
                    n14 = this.e;
                    this.w(n14);
                }
                break block28;
            }
            this.m = null;
        }
        object5 = this.r();
        n12 = 1;
        if (object5 != null && object5 != (object4 = NetworkInfo.DetailedState.CONNECTING) && object5 != (object4 = NetworkInfo.DetailedState.AUTHENTICATING)) {
            n14 = 0;
            object5 = null;
        } else {
            n14 = n12;
        }
        object4 = null;
        for (n10 = 0; n14 != 0 && n10 < (n9 = this.q) && (n9 = (int)(this.h ? 1 : 0)) == 0; ++n10) {
            try {
                Thread.sleep(l8);
                object3 = this.r();
                if (object3 == null) continue;
                object5 = NetworkInfo.DetailedState.CONNECTING;
                if (object3 != object5 && object3 != (object5 = NetworkInfo.DetailedState.AUTHENTICATING)) {
                    n14 = 0;
                    object5 = null;
                    continue;
                }
                n14 = n12;
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                break;
            }
        }
        if ((n8 = TextUtils.isEmpty((CharSequence)(object2 = ((WifiUtils)(object5 = WifiUtils.a)).j()))) == 0) {
            object = this.i();
            if (object != null) {
                object = ((lv.a)object).p();
            } else {
                n8 = 0;
                object = null;
            }
            bl = Intrinsics.c(object2, object);
        } else {
            bl = false;
            object2 = null;
        }
        n8 = 2033;
        if (bl) {
            n14 = this.e;
            if (n14 != n11) {
                object5 = com.transsion.transfer.wifi.util.g.a;
                object6 = this.e();
                object2 = new StringBuilder();
                ((StringBuilder)object2).append((String)object6);
                ((StringBuilder)object2).append(" --> doBlindConnect() --> Connect Step 9 addNetSucceed");
                object6 = ((StringBuilder)object2).toString();
                com.transsion.transfer.wifi.util.g.b(object5, (String)object6, false, n13, null);
                object5 = this.h();
                if (object5 == null) return;
                n12 = this.e;
                object5.d(n12);
                return;
            }
            object5 = com.transsion.transfer.wifi.util.g.a;
            object6 = this.e();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object6);
            ((StringBuilder)object2).append(" --> doBlindConnect() --> Connect Step 9 SHOW_RETRY");
            object6 = ((StringBuilder)object2).toString();
            com.transsion.transfer.wifi.util.g.b(object5, (String)object6, false, n13, null);
            object5 = this.h();
            if (object5 == null) return;
            object5.b(n8);
            return;
        }
        object2 = com.transsion.transfer.wifi.util.g.a;
        object4 = this.e();
        n9 = this.g;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> doBlindConnect() --> Connect Step 9.1 blindConnectCounts\uff1a");
        stringBuilder.append(n9);
        object4 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.b((g)object2, (String)object4, false, n13, null);
        n10 = this.g;
        n9 = this.p;
        if (n10 >= n9) {
            object5 = this.e();
            object6 = new StringBuilder();
            ((StringBuilder)object6).append((String)object5);
            ((StringBuilder)object6).append(" --> doBlindConnect() --> Connect Step 9.1 SHOW_RETRY");
            object5 = ((StringBuilder)object6).toString();
            com.transsion.transfer.wifi.util.g.d((g)object2, (String)object5, false, n13, null);
            object5 = this.h();
            if (object5 == null) return;
            object5.b(n8);
            return;
        }
        object5 = ((WifiUtils)object5).m();
        ((WifiManager)object5).startScan();
        try {
            l8 = this.n;
            Thread.sleep(l8);
        }
        catch (InterruptedException interruptedException) {
            object2 = com.transsion.transfer.wifi.util.g.a;
            object = this.e();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object);
            object = " --> doBlindConnect() --> blindConnectCounts InterruptedException: ";
            ((StringBuilder)object4).append((String)object);
            ((StringBuilder)object4).append(interruptedException);
            String string2 = ((StringBuilder)object4).toString();
            com.transsion.transfer.wifi.util.g.b((g)object2, string2, false, n13, null);
        }
        this.e = n11;
        this.f = false;
        this.g = n14 = this.g + n12;
        this.t();
    }

    private final void s() {
        Object object = c.a;
        boolean bl = ((c)object).e();
        if (bl) {
            Object object2 = ((Context)Utils.a()).getApplicationContext();
            CharSequence charSequence = "getApplicationContext(...)";
            Intrinsics.g(object2, (String)charSequence);
            long l8 = ((c)object).d((Context)object2);
            long l9 = 0x200000L;
            long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (l10 < 0) {
                object = com.transsion.transfer.wifi.util.g.a;
                object2 = this.e();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(" --> initParameter() --> Transsion Phone lowMemLimit");
                object2 = ((StringBuilder)charSequence).toString();
                int n8 = 2;
                com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
                this.n = l8 = 1500L;
                this.q = 30;
                this.j = 20;
                l10 = 8;
                this.p = (int)l10;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void t() {
        block21: {
            int n8;
            int n9;
            int n10;
            Object object;
            Object object2;
            StringBuilder stringBuilder;
            Object object3;
            int n11;
            int n12;
            Object object4;
            int n13;
            int n14;
            Iterator iterator;
            int n15;
            Object object5;
            Object object6;
            int n16;
            block18: {
                n16 = 1;
                object6 = com.transsion.transfer.wifi.util.g.a;
                object5 = this.e();
                Object object7 = this.i();
                object7 = object7 != null ? ((lv.a)object7).p() : null;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append((String)object5);
                stringBuilder2.append(" --> processWifiConnect() --> Connect Step 2 CONNECTION_INITIALIZED --> ssid = ");
                stringBuilder2.append((String)object7);
                stringBuilder2.append(" --> startScan()");
                object5 = stringBuilder2.toString();
                object7 = null;
                n15 = 2;
                com.transsion.transfer.wifi.util.g.b((g)object6, (String)object5, false, n15, null);
                object5 = WifiUtils.a;
                ((WifiUtils)object5).m().startScan();
                iterator = ((WifiUtils)object5).m().getConnectionInfo();
                n14 = ((WifiInfo)((Object)iterator)).getNetworkId();
                object5 = ((WifiUtils)object5).m().getConfiguredNetworks();
                Intrinsics.g(object5, "getConfiguredNetworks(...)");
                String string2 = this.e();
                n13 = object5.size();
                object4 = new StringBuilder();
                ((StringBuilder)object4).append(string2);
                ((StringBuilder)object4).append(" --> processWifiConnect() --> Connect Step 2.1  --> currentConnectId = ");
                ((StringBuilder)object4).append(n14);
                ((StringBuilder)object4).append(" --> existingConfigs.size = ");
                ((StringBuilder)object4).append(n13);
                string2 = ((StringBuilder)object4).toString();
                com.transsion.transfer.wifi.util.g.b((g)object6, string2, false, n15, null);
                object6 = object5.iterator();
                while (true) {
                    n12 = object6.hasNext();
                    n11 = -1;
                    if (n12 == 0) break block18;
                    object5 = (WifiConfiguration)object6.next();
                    object3 = ((WifiConfiguration)object5).SSID;
                    Intrinsics.g(object3, "SSID");
                    int n17 = 4;
                    stringBuilder = null;
                    object2 = "";
                    object = null;
                    object3 = StringsKt.Q((String)object3, "\"", (String)object2, false, n17, null);
                    object4 = ((WifiConfiguration)object5).preSharedKey;
                    n10 = TextUtils.isEmpty((CharSequence)object3);
                    if (n10 != 0) continue;
                    object2 = this.i();
                    if (object2 != null) {
                        object2 = ((lv.a)object2).p();
                    } else {
                        n10 = 0;
                        object2 = null;
                    }
                    if ((n10 = StringsKt.I((String)object2, (String)object3, false, n15, null)) != 0) break;
                }
                this.e = n9 = ((WifiConfiguration)object5).networkId;
                object6 = com.transsion.transfer.wifi.util.g.a;
                object5 = this.e();
                n10 = this.e;
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object5);
                ((StringBuilder)object).append(" --> processWifiConnect() --> Connect Step 2.2  currentConnectId = ");
                ((StringBuilder)object).append(n14);
                ((StringBuilder)object).append(" -- netId = ");
                ((StringBuilder)object).append(n10);
                ((StringBuilder)object).append(" -- pwd = ");
                ((StringBuilder)object).append((String)object4);
                object5 = ((StringBuilder)object).toString();
                com.transsion.transfer.wifi.util.g.b((g)object6, (String)object5, false, n15, null);
                object5 = ((Context)Utils.a()).getApplicationContext();
                n10 = R$string.wifi_direct_prefix;
                object5 = ((Context)object5).getString(n10);
                Intrinsics.g(object5, "getString(...)");
                n12 = StringsKt.W((String)object3, (String)object5, false, n15, null) ? 1 : 0;
                object2 = ", netId = ";
                if (n12 != 0 && (n12 = (int)(TextUtils.isEmpty((CharSequence)object4) ? 1 : 0)) != 0) {
                    object5 = this.e();
                    n14 = this.e;
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object5);
                    ((StringBuilder)object4).append(" --> processWifiConnect() --> Connect Step 2.3  error pwd type save WifiConfiguration SSID = ");
                    ((StringBuilder)object4).append((String)object3);
                    ((StringBuilder)object4).append((String)object2);
                    ((StringBuilder)object4).append(n14);
                    object5 = ((StringBuilder)object4).toString();
                    com.transsion.transfer.wifi.util.g.b((g)object6, (String)object5, false, n15, null);
                    this.e = n11;
                    this.f = false;
                } else {
                    object5 = this.e();
                    n8 = this.e;
                    object = new StringBuilder();
                    ((StringBuilder)object).append((String)object5);
                    ((StringBuilder)object).append(" --> processWifiConnect() --> Connect Step 2.4  reEnableNetWork WifiConfiguration SSID = ");
                    ((StringBuilder)object).append((String)object3);
                    ((StringBuilder)object).append((String)object2);
                    ((StringBuilder)object).append(n8);
                    object5 = ((StringBuilder)object).toString();
                    com.transsion.transfer.wifi.util.g.b((g)object6, (String)object5, false, n15, null);
                    this.l = n14;
                    object6 = WifiUtils.a.m();
                    ((WifiManager)object6).disconnect();
                    n9 = this.e;
                    this.w(n9);
                    this.f = n16;
                }
            }
            object6 = com.transsion.transfer.wifi.util.g.a;
            object5 = this.e();
            n14 = this.e;
            n13 = this.f ? 1 : 0;
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(" --> processWifiConnect() --> Connect Step 2.4-1  \u5217\u8868\u904d\u5386\u7ed3\u675f --> netId = ");
            ((StringBuilder)object4).append(n14);
            ((StringBuilder)object4).append(" -- findOldConfig = ");
            ((StringBuilder)object4).append(n13 != 0);
            object5 = ((StringBuilder)object4).toString();
            com.transsion.transfer.wifi.util.g.b((g)object6, (String)object5, false, n15, null);
            n9 = this.f;
            if (n9 != 0) break block21;
            n9 = this.j;
            object5 = null;
            for (n12 = 0; n12 < n9; n12 += n16) {
                block22: {
                    Throwable throwable2;
                    block20: {
                        block19: {
                            iterator = WifiUtils.a.m().getScanResults();
                            this.m = iterator;
                            if (iterator != null) {
                                object3 = com.transsion.transfer.wifi.util.g.a;
                                object4 = this.e();
                                object2 = this.m;
                                if (object2 != null) {
                                    n10 = object2.size();
                                    object2 = n10;
                                } else {
                                    n10 = 0;
                                    object2 = null;
                                }
                                object = new StringBuilder();
                                ((StringBuilder)object).append((String)object4);
                                ((StringBuilder)object).append(" --> processWifiConnect() --> Connect Step 2.5  Start WifiScan Retry counts:+ i +, ScanResultList Size: ");
                                ((StringBuilder)object).append(object2);
                                object4 = ((StringBuilder)object).toString();
                                com.transsion.transfer.wifi.util.g.b((g)object3, (String)object4, false, n15, null);
                                iterator = iterator.iterator();
                                while ((n13 = iterator.hasNext()) != 0) {
                                    object3 = (ScanResult)iterator.next();
                                    object4 = this.i();
                                    if (object4 != null) {
                                        object4 = ((lv.a)object4).p();
                                    } else {
                                        n8 = 0;
                                        object4 = null;
                                    }
                                    if ((n8 = (int)(StringsKt.I((String)object4, (String)(object2 = ((ScanResult)object3).SSID), false, n15, null) ? 1 : 0)) == 0) continue;
                                    object4 = com.transsion.transfer.wifi.util.g.a;
                                    object2 = this.e();
                                    object = ((ScanResult)object3).SSID;
                                    String string3 = ((ScanResult)object3).capabilities;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append((String)object2);
                                    stringBuilder.append(" --> processWifiConnect() --> Connect Step 3 Find XShare HotSpot , Start Connect to Target WIFI , SSID = ");
                                    stringBuilder.append((String)object);
                                    stringBuilder.append(" +  capabilities =  ");
                                    stringBuilder.append(string3);
                                    object2 = stringBuilder.toString();
                                    com.transsion.transfer.wifi.util.g.b((g)object4, (String)object2, false, n15, null);
                                    object2 = this.i();
                                    if (object2 != null) {
                                        object2 = ((lv.a)object2).p();
                                    } else {
                                        n10 = 0;
                                        object2 = null;
                                    }
                                    object = this.i();
                                    object = object != null ? ((lv.a)object).o() : null;
                                    object3 = ((ScanResult)object3).capabilities;
                                    this.e = n13 = this.o((String)object2, (String)object, (String)object3);
                                    object3 = this.e();
                                    n10 = this.e;
                                    object = new StringBuilder();
                                    ((StringBuilder)object).append((String)object3);
                                    ((StringBuilder)object).append(" --> processWifiConnect() --> Connect Step 3.1 Connect to Target WIFI Finished -- netId = ");
                                    ((StringBuilder)object).append(n10);
                                    object3 = ((StringBuilder)object).toString();
                                    com.transsion.transfer.wifi.util.g.d((g)object4, (String)object3, false, n15, null);
                                    n13 = this.e;
                                    if (n13 == n11) continue;
                                }
                            }
                            if ((n14 = this.e) != n11) break;
                            try {
                                iterator = Result.Companion;
                                long l8 = this.n;
                                Thread.sleep(l8);
                                n14 = n12 % 3;
                                if (n14 != 0) break block19;
                                iterator = WifiUtils.a;
                                iterator = ((WifiUtils)((Object)iterator)).m();
                                ((WifiManager)((Object)iterator)).startScan();
                            }
                            catch (Throwable throwable2) {
                                break block20;
                            }
                        }
                        iterator = Unit.a;
                        iterator = Result.constructor-impl(iterator);
                        break block22;
                    }
                    object3 = Result.Companion;
                    iterator = Result.constructor-impl(ResultKt.a(throwable2));
                }
                iterator = Result.exceptionOrNull-impl(iterator);
                if (iterator == null) {
                    continue;
                }
                Object object8 = com.transsion.transfer.wifi.util.g.a;
                object6 = this.e();
                object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object6);
                ((StringBuilder)object5).append(" --> processWifiConnect() --> CONFIGURED_WIFI InterruptedException --> it = ");
                ((StringBuilder)object5).append(iterator);
                object6 = ((StringBuilder)object5).toString();
                com.transsion.transfer.wifi.util.g.d((g)object8, (String)object6, false, n15, null);
                object8 = this.h();
                if (object8 != null) {
                    n9 = 2031;
                    object8.b(n9);
                }
                return;
            }
        }
        this.u();
    }

    private final void u() {
        Object object = com.transsion.transfer.wifi.util.g.a;
        CharSequence charSequence = this.e();
        boolean bl = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        stringBuilder.append(" --> processWifiScanResult() --> Connect Step 4 processWifiScanResult findOldConfig = ");
        stringBuilder.append(bl);
        charSequence = stringBuilder.toString();
        bl = false;
        int n8 = 2;
        com.transsion.transfer.wifi.util.g.b(object, (String)charSequence, false, n8, null);
        int n9 = this.f;
        if (n9 == 0) {
            this.q();
        } else {
            Object object2;
            int n10;
            int n11;
            Object object3;
            object = this.r();
            int n12 = 1;
            if (object != null && object != (object3 = NetworkInfo.DetailedState.CONNECTING) && object != (object3 = NetworkInfo.DetailedState.AUTHENTICATING)) {
                n9 = 0;
                object = null;
            } else {
                n9 = n12;
            }
            object3 = null;
            for (n11 = 0; n9 != 0 && n11 < (n10 = this.q) && (n10 = (int)(this.h ? 1 : 0)) == 0; ++n11) {
                long l8 = 350L;
                try {
                    Thread.sleep(l8);
                    object2 = this.r();
                    if (object2 == null) continue;
                    object = NetworkInfo.DetailedState.CONNECTING;
                    if (object2 != object && object2 != (object = NetworkInfo.DetailedState.AUTHENTICATING)) {
                        n9 = 0;
                        object = null;
                        continue;
                    }
                    n9 = n12;
                    continue;
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                    break;
                }
            }
            if ((n10 = (int)(TextUtils.isEmpty((CharSequence)(object3 = ((WifiUtils)(object = WifiUtils.a)).j())) ? 1 : 0)) == 0) {
                object2 = this.i();
                if (object2 != null) {
                    object2 = ((lv.a)object2).p();
                } else {
                    n10 = 0;
                    object2 = null;
                }
                n11 = Intrinsics.c(object3, object2) ? 1 : 0;
            } else {
                n11 = 0;
                object3 = null;
            }
            n10 = 2032;
            int n13 = -1;
            if (n11 != 0) {
                n9 = this.e;
                if (n9 != n13) {
                    object = com.transsion.transfer.wifi.util.g.a;
                    charSequence = this.e();
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append((String)charSequence);
                    ((StringBuilder)object3).append(" --> processWifiScanResult() --> Connect Step 7 addNetSucceed");
                    charSequence = ((StringBuilder)object3).toString();
                    com.transsion.transfer.wifi.util.g.b(object, (String)charSequence, false, n8, null);
                    object = this.h();
                    if (object != null) {
                        n12 = this.e;
                        object.d(n12);
                    }
                } else {
                    object = com.transsion.transfer.wifi.util.g.a;
                    charSequence = this.e();
                    object3 = new StringBuilder();
                    ((StringBuilder)object3).append((String)charSequence);
                    ((StringBuilder)object3).append(" --> processWifiScanResult() --> Connect Step 7 SHOW_RETRY");
                    charSequence = ((StringBuilder)object3).toString();
                    com.transsion.transfer.wifi.util.g.b(object, (String)charSequence, false, n8, null);
                    object = this.h();
                    if (object != null) {
                        object.b(n10);
                    }
                }
            } else {
                object3 = com.transsion.transfer.wifi.util.g.a;
                CharSequence charSequence2 = this.e();
                int n14 = this.g;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append((String)charSequence2);
                stringBuilder2.append(" --> processWifiScanResult() --> Connect Step 7.1 blindConnectCounts = ");
                stringBuilder2.append(n14);
                charSequence2 = stringBuilder2.toString();
                com.transsion.transfer.wifi.util.g.b((g)object3, (String)charSequence2, false, n8, null);
                int n15 = this.g;
                n14 = this.p;
                if (n15 < n14) {
                    object = ((WifiUtils)object).m();
                    ((WifiManager)object).startScan();
                    long l9 = this.n;
                    try {
                        Thread.sleep(l9);
                    }
                    catch (InterruptedException interruptedException) {
                        object3 = com.transsion.transfer.wifi.util.g.a;
                        object2 = this.e();
                        charSequence2 = new StringBuilder();
                        ((StringBuilder)charSequence2).append((String)object2);
                        object2 = " --> processWifiScanResult() --> blindConnectCounts InterruptedException: ";
                        ((StringBuilder)charSequence2).append((String)object2);
                        ((StringBuilder)charSequence2).append(interruptedException);
                        String string2 = ((StringBuilder)charSequence2).toString();
                        com.transsion.transfer.wifi.util.g.d((g)object3, string2, false, n8, null);
                    }
                    this.e = n13;
                    this.f = false;
                    this.g = n9 = this.g + n12;
                    this.q();
                } else {
                    object = this.e();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object);
                    ((StringBuilder)charSequence).append(" --> processWifiScanResult() --> Connect Step 7.1 SHOW_RETRY");
                    object = ((StringBuilder)charSequence).toString();
                    com.transsion.transfer.wifi.util.g.d((g)object3, (String)object, false, n8, null);
                    object = this.h();
                    if (object != null) {
                        object.b(n10);
                    }
                }
            }
        }
    }

    private final int v(String string2, String object, String string3) {
        Object object2;
        int n8 = 2;
        try {
            object2 = com.transsion.transfer.wifi.util.g.a;
        }
        catch (InterruptedException interruptedException) {
            object = com.transsion.transfer.wifi.util.g.a;
            string3 = this.e();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(" --> reConnect() --> reConnect InterruptedException: ");
            ((StringBuilder)object2).append(interruptedException);
            String string4 = ((StringBuilder)object2).toString();
            com.transsion.transfer.wifi.util.g.d((g)object, string4, false, n8, null);
            return -1;
        }
        String string5 = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string5);
        string5 = " --> reConnect() --> ssid:";
        stringBuilder.append(string5);
        stringBuilder.append(string2);
        string5 = ", pass:";
        stringBuilder.append(string5);
        stringBuilder.append((String)object);
        string5 = ", type:";
        stringBuilder.append(string5);
        stringBuilder.append(string3);
        string5 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.b((g)object2, string5, false, n8, null);
        long l8 = 300L;
        Thread.sleep(l8);
        return this.o(string2, (String)object, string3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void w(int n8) {
        Exception exception2;
        block8: {
            Object object;
            int n9;
            int n10;
            Object object2;
            block7: {
                try {
                    this.k = n8;
                    object2 = new StringBuilder();
                    String string2 = "reEnableNetWork() --> set network id = ";
                    ((StringBuilder)object2).append(string2);
                    ((StringBuilder)object2).append(n8);
                    object2 = ((StringBuilder)object2).toString();
                    this.j((String)object2);
                    n10 = this.l;
                    n9 = -1;
                    if (n10 == n9 || n10 == (n9 = this.k)) break block7;
                    object2 = WifiUtils.a;
                    object2 = ((WifiUtils)object2).m();
                    n9 = this.l;
                    ((WifiManager)object2).disableNetwork(n9);
                }
                catch (Exception exception2) {
                    break block8;
                }
            }
            n10 = Build.VERSION.SDK_INT;
            n9 = 23;
            boolean bl = true;
            if (n10 <= n9) {
                object2 = this.p(n8);
                if (object2 == null) {
                    object2 = WifiUtils.a;
                    object2 = ((WifiUtils)object2).m();
                    n8 = ((WifiManager)object2).enableNetwork(n8, bl) ? 1 : 0;
                } else {
                    n8 = 0;
                    object = null;
                }
            } else {
                object2 = WifiUtils.a;
                object2 = ((WifiUtils)object2).m();
                n8 = ((WifiManager)object2).enableNetwork(n8, bl) ? 1 : 0;
            }
            if (n8 == 0) {
                object = WifiUtils.a;
                object = ((WifiUtils)object).m();
                ((WifiManager)object).reassociate();
            }
            this.x();
            return;
        }
        exception2.printStackTrace();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void x() {
        Object object = this.o;
        synchronized (object) {
            Throwable throwable2;
            block8: {
                Object object2;
                block7: {
                    try {
                        int n8;
                        int n9 = this.l;
                        boolean bl = this.k;
                        Object object3 = new StringBuilder();
                        String string2 = "removeOldNetwork() --> removeOldNetwork mLastNetworkId = ";
                        ((StringBuilder)object3).append(string2);
                        ((StringBuilder)object3).append(n9);
                        object2 = " --> mCurrentNetworkId = ";
                        ((StringBuilder)object3).append((String)object2);
                        ((StringBuilder)object3).append(bl ? 1 : 0);
                        object2 = ((StringBuilder)object3).toString();
                        this.j((String)object2);
                        n9 = this.l;
                        bl = -1 != 0;
                        if (n9 == bl || n9 == (bl = this.k)) break block7;
                        StringBuilder stringBuilder = new StringBuilder();
                        object3 = "removeOldNetwork() --> remove network id:";
                        stringBuilder.append((String)object3);
                        stringBuilder.append(n9);
                        object2 = stringBuilder.toString();
                        this.j((String)object2);
                        object2 = null;
                        bl = false;
                        stringBuilder = null;
                        for (n9 = 0; n9 < (n8 = 10) && !bl; ++n9) {
                            try {
                                object3 = WifiUtils.a;
                                object3 = ((WifiUtils)object3).m();
                                int n10 = this.l;
                                bl = ((WifiManager)object3).removeNetwork(n10);
                                object3 = new StringBuilder();
                                string2 = "removeOldNetwork() --> removeNetwork Result = ";
                                ((StringBuilder)object3).append(string2);
                                ((StringBuilder)object3).append(bl);
                                object3 = ((StringBuilder)object3).toString();
                                this.j((String)object3);
                                continue;
                            }
                            catch (Exception exception) {}
                        }
                        object2 = WifiUtils.a;
                        object2 = ((WifiUtils)object2).m();
                        ((WifiManager)object2).saveConfiguration();
                    }
                    catch (Throwable throwable2) {
                        break block8;
                    }
                }
                object2 = Unit.a;
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        CharSequence charSequence;
        Object object;
        Object object2;
        int n8;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    n8 = 2;
                    try {
                        object2 = Result.Companion;
                        object2 = this.i;
                        if (object2 == null) break block3;
                        this.i = null;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object2 = Utils.a();
                object2 = ((Context)object2).getApplicationContext();
                object = "connectivity";
                object2 = ((Context)object2).getSystemService((String)object);
                object = "null cannot be cast to non-null type android.net.ConnectivityManager";
                Intrinsics.f(object2, (String)object);
                object2 = (ConnectivityManager)object2;
                ((ConnectivityManager)object2).bindProcessToNetwork(null);
                object2 = com.transsion.transfer.wifi.util.g.a;
                object = this.e();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object);
                object = " --> releaseDefaultNetwork() --> end";
                ((StringBuilder)charSequence).append((String)object);
                object = ((StringBuilder)charSequence).toString();
                com.transsion.transfer.wifi.util.g.b((g)object2, (String)object, false, n8, null);
                object2 = Unit.a;
                object2 = Result.constructor-impl(object2);
                break block5;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object2);
        if (object2 == null) {
            return;
        }
        object = com.transsion.transfer.wifi.util.g.a;
        charSequence = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        charSequence = " --> releaseDefaultNetwork() --> it = ";
        stringBuilder.append((String)charSequence);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.d((g)object, (String)object2, false, n8, null);
    }

    public void d() {
        this.g = 0;
        this.h = false;
        g g9 = com.transsion.transfer.wifi.util.g.a;
        String string2 = this.e();
        lv.a a9 = this.i();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> connect() --> \u7cfb\u7edf\u7ea7\u63a5\u5165\u65b9\u5f00\u59cb\u6dfb\u52a0\u7f51\u7edc = ");
        stringBuilder.append(a9);
        string2 = stringBuilder.toString();
        int n8 = 2;
        stringBuilder = null;
        com.transsion.transfer.wifi.util.g.b(g9, string2, false, n8, null);
        n0 n02 = this.g();
        if (n02 != null) {
            AddNetWorkConnectAdapter$doConnect$1 addNetWorkConnectAdapter$doConnect$1 = new AddNetWorkConnectAdapter$doConnect$1(this, null);
            int n9 = 3;
            kotlinx.coroutines.i.d(n02, null, null, addNetWorkConnectAdapter$doConnect$1, n9, null);
        }
    }

    public final NetworkInfo.DetailedState r() {
        Object object = ((Context)Utils.a()).getApplicationContext().getSystemService("connectivity");
        String string2 = "null cannot be cast to non-null type android.net.ConnectivityManager";
        Intrinsics.f(object, string2);
        object = ((ConnectivityManager)object).getActiveNetworkInfo();
        object = object != null ? ((NetworkInfo)object).getDetailedState() : null;
        return object;
    }
}

