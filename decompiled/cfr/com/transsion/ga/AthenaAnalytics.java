/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.billingclient.api.o1;
import com.tencent.mmkv.MMKV;
import com.transsion.athena.aidl.AthenaTrackService;
import com.transsion.athena.attribution.ReferrerTask;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.data.TrackDataWrapper;
import com.transsion.athena.enatha.enatha;
import com.transsion.athena.taaneh.aatnhe;
import com.transsion.athena.taaneh.aethna;
import com.transsion.athena.taaneh.anehat;
import com.transsion.athena.taaneh.ehatna;
import com.transsion.ga.AthenaAnalytics$a;
import com.transsion.ga.AthenaAnalytics$aethna;
import com.transsion.ga.AthenaAnalytics$anehat;
import com.transsion.ga.AthenaAnalytics$athena;
import com.transsion.ga.AthenaAnalytics$b;
import com.transsion.ga.athena;
import com.transsion.ga.b;
import com.transsion.ga.c;
import com.transsion.ga.d;
import com.transsion.ga.e;
import com.transsion.ga.f;
import com.transsion.ga.g;
import com.transsion.ga.h;
import com.transsion.ga.i;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

public class AthenaAnalytics {
    private static AthenaAnalytics$b f;
    private static volatile int g;
    private static volatile AthenaAnalytics h;
    private static long i;
    private static volatile int j;
    private static volatile long k;
    private static String l;
    private static Context m;
    private static List n;
    private static athena o;
    public static int p;
    private static boolean q;
    private static boolean r;
    private com.transsion.athena.enatha.athena a;
    ExecutorService b = null;
    private com.transsion.athena.athena c;
    private boolean d;
    private final CopyOnWriteArrayList e;

    static {
        long l8;
        b b9 = new b();
        f = b9;
        g = 1;
        i = l8 = 0L;
        j = -1;
        k = l8;
        l = null;
        m = null;
    }

    private AthenaAnalytics() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        this.e = copyOnWriteArrayList = new CopyOnWriteArrayList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void A(String string2, TrackData trackData, long l8) {
        Exception exception2;
        block5: {
            int n8;
            int n9;
            Object object;
            block4: {
                try {
                    int n10;
                    object = this.c;
                    if (object == null || (n9 = this.d) == 0) break block4;
                    n9 = trackData.c();
                    if (n9 < (n10 = 524288)) {
                        com.transsion.ga.a a9;
                        object = this.b;
                        com.transsion.ga.a a10 = a9;
                        a9 = new com.transsion.ga.a(this, string2, trackData, l8);
                        object.submit(a9);
                        return;
                    }
                }
                catch (Exception exception2) {
                    break block5;
                }
                string2 = "TrackByAidl trackData size is too large, ignored !!";
                aethna.b(string2);
                return;
            }
            n9 = AthenaAnalytics.V();
            if (n9 != 0) {
                AthenaAnalytics.x(string2, trackData, l8);
                return;
            }
            object = this.e;
            n9 = ((CopyOnWriteArrayList)object).size();
            if (n9 >= (n8 = 100)) return;
            object = this.e;
            TrackDataWrapper trackDataWrapper = new TrackDataWrapper(string2, trackData, l8);
            ((CopyOnWriteArrayList)object).add(trackDataWrapper);
            return;
        }
        String string3 = Log.getStackTraceString(exception2);
        aethna.b(string3);
    }

    private static boolean B() {
        Context context = m;
        String string2 = "android.permission.READ_PRIVILEGED_PHONE_STATE";
        int n8 = context.checkCallingOrSelfPermission(string2);
        if (!n8) {
            n8 = 1;
        } else {
            n8 = 0;
            context = null;
        }
        return n8 != 0;
    }

    private com.transsion.athena.enatha.athena C() {
        block1: {
            Object object;
            block4: {
                block2: {
                    block3: {
                        object = this.a;
                        if (object != null || (object = m) == null) break block1;
                        int n8 = g;
                        int n9 = 1;
                        int n10 = 2;
                        if (n8 == n10 && (n8 = (int)(anehat.c((Context)(object = m)) ? 1 : 0)) == 0) {
                            g = n9;
                        }
                        object = m;
                        int n11 = g;
                        if (n11 == n9) break block2;
                        if (n11 == n10) break block3;
                        n9 = 3;
                        if (n11 == n9) break block2;
                        n8 = 0;
                        object = null;
                        break block4;
                    }
                    object = com.transsion.athena.enatha.aethna.a((Context)object);
                    break block4;
                }
                object = enatha.a((Context)object);
            }
            this.a = object;
        }
        return this.a;
    }

    public static void D(boolean bl) {
        ehanat.d(bl);
        Object object = h;
        if (object == null) {
            aethna.a("Init method not called.");
            return;
        }
        int n8 = j;
        if (n8 == 0 && (object = h.C()) != null && !bl) {
            ((com.transsion.athena.enatha.athena)object).a();
        }
    }

    static void E() {
        int n8 = g;
        int n9 = 3;
        if (n8 != n9 && (n8 = (int)(AthenaAnalytics.F() ? 1 : 0)) == 0) {
            return;
        }
        n8 = j;
        if (n8 == 0) {
            com.transsion.athena.hatnea.athena athena2 = com.transsion.athena.hatnea.athena.a();
            athena2.b();
        }
    }

    private static boolean F() {
        boolean bl;
        Object object = m;
        if (object != null && (object = h) != null && (bl = ehanat.r())) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public static String G(Context context) {
        return ehatna.a();
    }

    public static String H(Context context, boolean bl) {
        if (bl) {
            return ehatna.b(context);
        }
        return ehatna.a();
    }

    public static a I() {
        return null;
    }

    public static Context J() {
        return m;
    }

    public static AthenaAnalytics K(int n8) {
        return AthenaAnalytics.L(n8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AthenaAnalytics L(long l8) {
        int n8;
        int n9;
        Object object;
        block10: {
            object = h;
            n9 = 1;
            if (object == null) {
                object = AthenaAnalytics.class;
                synchronized (object) {
                    Throwable throwable2;
                    block9: {
                        block7: {
                            Object object2;
                            block8: {
                                try {
                                    object2 = h;
                                    if (object2 != null) break block7;
                                    object2 = new AthenaAnalytics();
                                    h = object2;
                                    int n10 = j;
                                    if (n10 != 0) break block8;
                                    object2 = h;
                                    object2 = ((AthenaAnalytics)object2).C();
                                    Object object3 = Looper.getMainLooper();
                                    Handler handler = new Handler((Looper)object3);
                                    AthenaAnalytics.w((com.transsion.athena.enatha.athena)object2);
                                    Object var8_11 = null;
                                    object3 = new AthenaAnalytics$aethna((com.transsion.athena.enatha.athena)object2, null);
                                    long l9 = 3000L;
                                    ((com.transsion.athena.enatha.athena)object2).a((Runnable)object3, l9);
                                    AthenaAnalytics.z((com.transsion.athena.enatha.athena)object2);
                                    AthenaAnalytics.m(handler);
                                    object3 = new AthenaAnalytics$anehat(handler, null);
                                    long l10 = 3600000L;
                                    handler.postDelayed((Runnable)object3, l10);
                                    AthenaAnalytics.u((com.transsion.athena.enatha.athena)object2);
                                    break block7;
                                }
                                catch (Throwable throwable2) {
                                    break block9;
                                }
                            }
                            object2 = h;
                            Context context = m;
                            object2.getClass();
                            Object object4 = "AthenaAnalytics bindTrackService";
                            try {
                                aethna.c((String)object4);
                                Object object5 = AthenaTrackService.class;
                                object4 = new Intent(context, (Class<?>)object5);
                                object5 = context.getApplicationInfo();
                                object5 = ((ApplicationInfo)object5).packageName;
                                ((Intent)object4).setPackage((String)object5);
                                object5 = new g((AthenaAnalytics)object2);
                                context.bindService((Intent)object4, (ServiceConnection)object5, n9);
                            }
                            catch (Exception exception) {
                                String string2 = Log.getStackTraceString(exception);
                                aethna.b(string2);
                            }
                        }
                        break block10;
                    }
                    throw throwable2;
                }
            }
        }
        if ((n8 = anehat.b(l8)) == 0) return h;
        int n11 = (int)l8;
        int n12 = j;
        if (n12 == 0 && (n12 = (int)(com.transsion.athena.data.athena.a(n11) ? 1 : 0)) != 0) {
            Message message = new Message();
            message.what = n8 = 400;
            message.arg1 = n11;
            com.transsion.athena.enatha.athena athena2 = h.C();
            long l11 = 0L;
            athena2.a(message, l11);
            return h;
        }
        n12 = j;
        if (n12 != n9) return h;
        n12 = com.transsion.athena.data.athena.a(n11) ? 1 : 0;
        if (n12 == 0) return h;
        StringBuilder stringBuilder = new StringBuilder();
        object = "multi process appid ";
        stringBuilder.append((String)object);
        stringBuilder.append(n11);
        stringBuilder.append(" register successful");
        String string3 = stringBuilder.toString();
        aethna.a(string3);
        return h;
    }

    public static AthenaAnalytics$b M() {
        return f;
    }

    private static /* synthetic */ void N() {
        aatnhe.e(m);
    }

    private static void O() {
        long l8 = k;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            Object object = h;
            object.getClass();
            boolean bl = AthenaAnalytics.F();
            if (!bl) {
                object = "Athena SDK isAthenaEnable = false";
                aethna.a((String)object);
            } else {
                int n8;
                Iterator iterator = com.transsion.athena.data.athena.a().iterator();
                while ((n8 = iterator.hasNext()) != 0) {
                    int n9;
                    Integer n10 = (Integer)iterator.next();
                    int n11 = n10;
                    if (n11 == (n9 = 9999)) continue;
                    n8 = n10;
                    String string2 = "app_launch";
                    n9 = 0;
                    ((AthenaAnalytics)object).g0(string2, null, n8);
                }
            }
        }
    }

    public static void P(Context context, String string2, int n8, boolean bl) {
        AthenaAnalytics.Q(context, string2, n8, bl, false);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void Q(Context var0, String var1_1, int var2_2, boolean var3_3, boolean var4_4) {
        if (var0 != null && var2_2 >= (var5_5 = 1000) && var2_2 <= (var5_5 = 9999)) {
            var6_6 = AthenaAnalytics.m;
            if (var6_6 == null) {
                AthenaAnalytics.m = var6_6 = var0.getApplicationContext();
            }
            ehanat.c(var3_3);
            ehanat.a(var1_1, var4_4);
            var7_7 = false;
            var1_1 = null;
            if (var4_4) {
                com.transsion.athena.data.athena.b(var2_2);
                var8_8 = var2_2;
                AthenaAnalytics.l(var8_8, false);
            }
            var10_9 = AthenaAnalytics.m;
            com.transsion.ga.i.b((Context)var10_9);
            var3_3 = AthenaAnalytics.j;
            var4_4 = -1;
            var11_10 = 1;
            if (var3_3 == var4_4) {
                block19: {
                    var10_9 = AthenaAnalytics.l;
                    var12_11 = var0.getApplicationContext();
                    var12_11 = var12_11.getApplicationInfo();
                    try {
                        var12_11 = var12_11.processName;
                    }
                    catch (Exception var12_12) {
                        ** try [egrp 3[TRYBLOCK] [3 : 137->140)] { 
lbl29:
                        // 1 sources

                        var12_11 = Log.getStackTraceString(var12_12);
                        aethna.b((String)var12_11);
                        var12_11 = "";
                    }
                    var13_13 = TextUtils.isEmpty((CharSequence)var10_9);
                    if (!var13_13) break block19;
                    var10_9 = var12_11;
                }
                var12_11 = com.transsion.athena.taaneh.athena.d((Context)var0);
                var3_3 = TextUtils.equals((CharSequence)var10_9, (CharSequence)var12_11);
lbl-1000:
                // 6 sources

                {
                    catch (Exception v0) {
                        var3_3 = var11_10;
                    }
                }
                AthenaAnalytics.j = var3_3 ^ var11_10;
                var3_3 = AthenaAnalytics.j;
                if (!var3_3 && !(var3_3 = AthenaAnalytics.p) && (var3_3 = ehanat.K)) {
                    var10_9 = new Random();
                    var4_4 = 601;
                    var3_3 = var10_9.nextInt((int)var4_4) + 300;
                    AthenaAnalytics.p = (int)var3_3;
                }
            }
            AthenaAnalytics.K(var5_5);
            AthenaAnalytics.K(var2_2);
            var3_3 = AthenaAnalytics.p;
            ehatna.a((Context)var0, var2_2, (int)var3_3);
            ** try [egrp 9[TRYBLOCK] [9 : 285->288)] { 
lbl62:
            // 1 sources

            var7_7 = var11_10;
lbl64:
            // 2 sources

            while (true) {
                AthenaAnalytics.r = var7_7;
                return;
            }
        }
        var0 = new IllegalArgumentException("The parameter is illegal.");
        throw var0;
lbl69:
        // 1 sources

        catch (ClassNotFoundException v1) {
            ** continue;
        }
    }

    public static boolean R() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        boolean bl = false;
        boolean bl2 = true;
        if (n8 >= n9) {
            n8 = ehanat.J ? 1 : 0;
            if (n8 != 0 && (n8 = (int)(AthenaAnalytics.B() ? 1 : 0)) != 0) {
                bl = bl2;
            }
            return bl;
        }
        n8 = ehanat.F ? 1 : 0;
        if (n8 != 0 && (n8 = (int)(AthenaAnalytics.y() ? 1 : 0)) != 0) {
            bl = bl2;
        }
        return bl;
    }

    public static boolean S() {
        int n8 = g;
        int n9 = 3;
        n8 = n8 == n9 ? 1 : 0;
        return n8 != 0;
    }

    public static boolean T() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        boolean bl = false;
        boolean bl2 = true;
        if (n8 >= n9) {
            n8 = ehanat.G ? 1 : 0;
            if (n8 != 0 && (n8 = (int)(AthenaAnalytics.B() ? 1 : 0)) != 0) {
                bl = bl2;
            }
            return bl;
        }
        n8 = ehanat.C ? 1 : 0;
        if (n8 != 0 && (n8 = (int)(AthenaAnalytics.y() ? 1 : 0)) != 0) {
            bl = bl2;
        }
        return bl;
    }

    public static boolean U() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        boolean bl = false;
        boolean bl2 = true;
        if (n8 >= n9) {
            n8 = ehanat.H ? 1 : 0;
            if (n8 != 0 && (n8 = (int)(AthenaAnalytics.B() ? 1 : 0)) != 0) {
                bl = bl2;
            }
            return bl;
        }
        n8 = ehanat.D ? 1 : 0;
        if (n8 != 0 && (n8 = (int)(AthenaAnalytics.y() ? 1 : 0)) != 0) {
            bl = bl2;
        }
        return bl;
    }

    public static boolean V() {
        boolean bl = q;
        bl = bl && (bl = r);
        return bl;
    }

    /*
     * Loose catch block
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void W() {
        String string2;
        int n8;
        Object object;
        block25: {
            Object object2;
            int n9;
            int n10;
            Object object3;
            String string3;
            Object object4;
            int n11;
            block26: {
                block27: {
                    block22: {
                        block24: {
                            void var0_3;
                            block23: {
                                object = h;
                                object.getClass();
                                boolean bl = AthenaAnalytics.F();
                                if (!bl) {
                                    object = "Athena SDK isAthenaEnable = false";
                                    aethna.a((String)object);
                                    return;
                                }
                                object = new TrackData();
                                n8 = AthenaAnalytics.T();
                                n11 = 1;
                                if (n8 != 0) {
                                    object4 = com.transsion.athena.taaneh.athena.a(m, 0);
                                    object4 = ((TrackData)object).add("iid", (String)object4);
                                    string2 = com.transsion.athena.taaneh.athena.a(m, n11);
                                    string3 = "iid2";
                                    ((TrackData)object4).add(string3, string2);
                                }
                                n8 = AthenaAnalytics.U();
                                string2 = "isd2";
                                string3 = "isd";
                                if (n8 != 0) {
                                    object4 = com.transsion.athena.taaneh.athena.b(m, n11);
                                    object4 = ((TrackData)object).add(string3, (String)object4);
                                    object3 = m;
                                    n10 = 2;
                                    object3 = com.transsion.athena.taaneh.athena.b((Context)object3, n10);
                                    ((TrackData)object4).add(string2, (String)object3);
                                }
                                if ((n8 = AthenaAnalytics.R()) != 0) {
                                    object4 = com.transsion.athena.taaneh.athena.b(m);
                                    object3 = "aid";
                                    ((TrackData)object).add((String)object3, (String)object4);
                                }
                                object4 = new StringBuilder();
                                n9 = 0;
                                object3 = null;
                                String string4 = "proc/rid";
                                Object object5 = new File(string4);
                                object2 = new FileInputStream((File)object5);
                                try {
                                    int n12;
                                    int n13;
                                    object3 = new byte[n11];
                                    while ((n13 = ((FileInputStream)object2).read((byte[])object3)) != (n12 = -1)) {
                                        object5 = com.transsion.athena.config.data.model.anehat.c((byte[])object3);
                                        ((StringBuilder)object4).append((String)object5);
                                    }
                                    break block22;
                                }
                                catch (Throwable throwable) {
                                    object3 = object2;
                                    break block23;
                                }
                                catch (Exception exception) {
                                    object3 = object2;
                                    break block24;
                                }
                                catch (Throwable throwable) {
                                    // empty catch block
                                }
                            }
                            if (object3 == null) throw var0_3;
                            try {
                                ((FileInputStream)object3).close();
                                throw var0_3;
                            }
                            catch (Exception exception) {
                                object4 = exception.getMessage();
                                aethna.b((String)object4);
                            }
                            throw var0_3;
                            catch (Exception exception) {}
                        }
                        if (object3 == null) break block27;
                        object2 = object3;
                    }
                    try {
                        ((FileInputStream)object2).close();
                    }
                    catch (Exception exception) {
                        object3 = exception.getMessage();
                        aethna.b((String)object3);
                    }
                }
                object4 = (n9 = TextUtils.isEmpty((CharSequence)(object4 = ((StringBuilder)object4).toString()))) != 0 ? "" : com.transsion.core.utils.c.a((String)object4);
                object4 = ((TrackData)object).add("chip", (String)object4);
                object3 = com.transsion.athena.taaneh.athena.c();
                object2 = "sn";
                ((TrackData)object4).add((String)object2, (String)object3);
                try {
                    object4 = m;
                    object3 = "telephony_subscription_service";
                    object4 = ((Context)object4).getSystemService((String)object3);
                    object4 = (SubscriptionManager)object4;
                    object4 = ((SubscriptionManager)object4).getActiveSubscriptionInfoList();
                    if (object4 == null || (n9 = object4.size()) <= 0) break block25;
                    object4 = object4.iterator();
                    break block26;
                }
                catch (Exception exception) {}
                String string5 = exception.getMessage();
                aethna.b(string5);
                break block25;
            }
            while ((n9 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                object3 = object4.next();
                n10 = ((SubscriptionInfo)(object3 = (SubscriptionInfo)object3)).getSimSlotIndex();
                if (n10 == 0 && (n10 = (int)(AthenaAnalytics.U() ? 1 : 0)) != 0) {
                    object2 = m;
                    n9 = ((SubscriptionInfo)object3).getSubscriptionId();
                    object3 = com.transsion.athena.taaneh.athena.b((Context)object2, n9);
                    ((TrackData)object).add(string3, (String)object3);
                    continue;
                }
                n10 = ((SubscriptionInfo)object3).getSimSlotIndex();
                if (n10 != n11 || (n10 = (int)(AthenaAnalytics.U() ? 1 : 0)) == 0) continue;
                object2 = m;
                n9 = ((SubscriptionInfo)object3).getSubscriptionId();
                object3 = com.transsion.athena.taaneh.athena.b((Context)object2, n9);
                ((TrackData)object).add(string2, (String)object3);
            }
        }
        n8 = 9999;
        AthenaAnalytics athenaAnalytics = AthenaAnalytics.K(n8);
        string2 = "device";
        athenaAnalytics.g0(string2, (TrackData)object, n8);
    }

    static void X() {
        Object object;
        int n8 = j;
        if (n8 == 0 && (object = h) != null && (object = h.C()) != null) {
            int n9;
            object = Message.obtain();
            ((Message)object).what = n9 = 600;
            com.transsion.athena.enatha.athena athena2 = h.C();
            long l8 = 100;
            athena2.a((Message)object, l8);
        }
    }

    public static void Y(int n8) {
        int n9 = 1;
        int n10 = 2;
        Object object = m;
        if (object != null) {
            object = ReferrerTask.class;
            Object object2 = new Class[n10];
            Object object3 = Context.class;
            object2[0] = object3;
            object3 = Integer.TYPE;
            object2[n9] = object3;
            object = ((Class)object).getConstructor((Class<?>)object2);
            object2 = n8;
            Object[] objectArray = new Object[n10];
            object3 = m;
            objectArray[0] = object3;
            objectArray[n9] = object2;
            Object object4 = ((Constructor)object).newInstance(objectArray);
            object4 = (Runnable)object4;
            Object object5 = AthenaAnalytics.K(n8);
            object5 = ((AthenaAnalytics)object5).C();
            long l8 = 3000L;
            try {
                ((com.transsion.athena.enatha.athena)object5).a((Runnable)object4, l8);
            }
            catch (Exception exception) {
                object4 = aethna.a;
                String string2 = Log.getStackTraceString(exception);
                aethna.b(string2);
            }
            return;
        }
        RuntimeException runtimeException = new RuntimeException("init Athena SDK first!");
        throw runtimeException;
    }

    public static void Z(short s8, String string2) {
        ehanat.a(s8, string2);
    }

    public static /* synthetic */ void a() {
        AthenaAnalytics.O();
    }

    public static void a0(int n8, String objectArray) {
        int n9 = 1000;
        if (n8 >= n9 && n8 <= (n9 = 9999)) {
            n9 = TextUtils.isEmpty((CharSequence)objectArray) ? 1 : 0;
            if (n9 != 0) {
                aethna.b("sdkVersion can not be null or empty");
                return;
            }
            ehanat.a(n8, (String)objectArray);
            return;
        }
        Integer n10 = n8;
        objectArray = new Object[]{n10};
        aethna.b("appId %d is illegal", objectArray);
    }

    public static /* synthetic */ void b(AthenaAnalytics athenaAnalytics, String string2, TrackData trackData, long l8) {
        athenaAnalytics.p(string2, trackData, l8);
    }

    public static void b0(boolean bl) {
        ehanat.c(bl);
        int n8 = j;
        if (n8 == 0) {
            Object object = h;
            if (object == null) {
                aethna.a("Init method not called.");
                return;
            }
            object = h.C();
            if (object != null) {
                AthenaAnalytics$athena athenaAnalytics$athena = new AthenaAnalytics$athena(bl);
                ((com.transsion.athena.enatha.athena)object).a(athenaAnalytics$athena);
            }
        }
    }

    public static /* synthetic */ String c(String string2) {
        return string2;
    }

    public static void c0(int n8) {
        com.transsion.athena.enatha.athena athena2;
        int n9 = j;
        if (n9 == 0 && (athena2 = h.C()) != null) {
            athena2.a(n8);
        }
    }

    public static /* synthetic */ void d(com.transsion.athena.enatha.athena athena2) {
        AthenaAnalytics.n(athena2);
    }

    public static void d0(boolean bl) {
        ehanat.f(bl);
    }

    public static /* synthetic */ void e() {
        AthenaAnalytics.N();
    }

    public static void e0(int n8) {
        g = n8;
    }

    public static /* synthetic */ void f() {
        AthenaAnalytics.W();
    }

    public static void f0() {
        Object object = h;
        if (object != null) {
            com.transsion.athena.enatha.athena athena2;
            object = h;
            object.getClass();
            int n8 = g;
            int n9 = 3;
            if ((n8 == n9 || (n8 = (int)(AthenaAnalytics.F() ? 1 : 0)) != 0) && (n8 = j) == 0 && (athena2 = ((AthenaAnalytics)object).C()) != null) {
                object = ((AthenaAnalytics)object).C();
                ((com.transsion.athena.enatha.athena)object).e();
            }
        }
    }

    static /* synthetic */ Context g() {
        return m;
    }

    static /* synthetic */ com.transsion.athena.athena h(AthenaAnalytics athenaAnalytics, com.transsion.athena.athena athena2) {
        athenaAnalytics.c = athena2;
        return athena2;
    }

    static /* synthetic */ CopyOnWriteArrayList j(AthenaAnalytics athenaAnalytics) {
        return athenaAnalytics.e;
    }

    private static void l(long l8, boolean bl) {
        Object object;
        Context context = m;
        if (context == null) {
            return;
        }
        long l9 = k;
        long l10 = 0L;
        long l11 = l9 - l10;
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 == false || bl) {
            k = l8;
        }
        if ((object = o) == null) {
            object = new athena();
            o = object;
            long l13 = k;
            ((athena)object).d(l13);
            object = (Application)m;
            athena athena2 = o;
            ((Application)object).registerActivityLifecycleCallbacks(athena2);
        } else {
            long l14 = k;
            ((athena)object).d(l14);
        }
    }

    private static void m(Handler handler) {
        c c9 = new c();
        handler.postDelayed(c9, 6000L);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ void n(com.transsion.athena.enatha.athena object) {
        Exception exception2;
        block3: {
            Object object2;
            IntentFilter intentFilter;
            try {
                intentFilter = new IntentFilter();
                object2 = "android.net.conn.CONNECTIVITY_CHANGE";
                intentFilter.addAction((String)object2);
                object2 = "android.location.PROVIDERS_CHANGED";
                intentFilter.addAction((String)object2);
                int n8 = Build.VERSION.SDK_INT;
                int n9 = 33;
                if (n8 >= n9) {
                    object2 = m;
                    h h9 = new h();
                    Handler handler = ((com.transsion.athena.enatha.athena)object).b();
                    int n10 = 4;
                    o1.a((Context)object2, h9, intentFilter, null, handler, n10);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            object2 = m;
            h h10 = new h();
            object = ((com.transsion.athena.enatha.athena)object).b();
            ((Context)object2).registerReceiver(h10, intentFilter, null, (Handler)object);
            return;
        }
        String string2 = Log.getStackTraceString(exception2);
        aethna.b(string2);
    }

    static /* synthetic */ void o(AthenaAnalytics athenaAnalytics, String string2, TrackData trackData, long l8) {
        athenaAnalytics.A(string2, trackData, l8);
    }

    private /* synthetic */ void p(String string2, TrackData object, long l8) {
        Object object2 = this.c;
        object2.a(string2, (TrackData)object, l8);
        object = Locale.getDefault();
        object2 = "TrackByAidl tid : %d, eventName : %s";
        Object object3 = l8;
        int n8 = 2;
        Object[] objectArray = new Object[n8];
        objectArray[0] = object3;
        int n9 = 1;
        objectArray[n9] = string2;
        string2 = String.format((Locale)object, (String)object2, objectArray);
        try {
            aethna.a(string2);
        }
        catch (RemoteException remoteException) {
            object = new StringBuilder();
            object3 = "TrackByAidl ";
            ((StringBuilder)object).append((String)object3);
            String string3 = remoteException.getMessage();
            ((StringBuilder)object).append(string3);
            string3 = ((StringBuilder)object).toString();
            aethna.b(string3);
        }
    }

    static /* synthetic */ boolean q(AthenaAnalytics athenaAnalytics, boolean bl) {
        athenaAnalytics.d = bl;
        return bl;
    }

    static boolean r(Class serializable) {
        boolean bl;
        boolean bl2 = false;
        if (serializable == null) {
            return false;
        }
        List list2 = n;
        if (list2 != null && (bl = list2.contains(serializable = Integer.valueOf(serializable.hashCode())))) {
            bl2 = true;
        }
        return bl2;
    }

    public static void s(String string2, Object object) {
        boolean bl = TextUtils.isEmpty(string2);
        if (!bl && object != null) {
            ehanat.d(string2, object);
        }
    }

    static /* synthetic */ long t() {
        return k;
    }

    private static void u(com.transsion.athena.enatha.athena athena2) {
        f f9 = new f();
        athena2.a(f9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void v(String string2, TrackData trackData, long l8) {
        int n8;
        int n9 = j;
        if (n9 != 0 && (n9 = g) != (n8 = 2)) {
            Exception exception2;
            block5: {
                Object object;
                block4: {
                    object = m;
                    if (object == null) return;
                    object = ehanat.h;
                    object = "";
                    try {
                        n8 = TextUtils.isEmpty((CharSequence)object) ? 1 : 0;
                        if (n8 != 0) break block4;
                        JSONObject jSONObject = trackData.a();
                        String string3 = "scode";
                        jSONObject.put(string3, object);
                    }
                    catch (Exception exception2) {
                        break block5;
                    }
                }
                if ((object = this.b) == null) {
                    this.b = object = Executors.newSingleThreadExecutor();
                }
                this.A(string2, trackData, l8);
                return;
            }
            exception2.printStackTrace();
            return;
        }
        com.transsion.athena.enatha.athena athena2 = this.C();
        athena2.a(string2, trackData, l8);
    }

    private static void w(com.transsion.athena.enatha.athena athena2) {
        d d9 = new d(athena2);
        athena2.a(d9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void x(String string2, TrackData object, long l8) {
        Exception exception2;
        block3: {
            int n8 = 2;
            String string3 = "_";
            try {
                int n9 = ((TrackData)object).c();
                int n10 = 524288;
                if (n9 > n10) {
                    string2 = "TrackData size is too large, ignored !!";
                    aethna.b(string2);
                    return;
                }
            }
            catch (Exception exception2) {
                break block3;
            }
            Object object2 = "AthenaKV";
            object2 = MMKV.J((String)object2, n8);
            Object object3 = new StringBuilder();
            int n11 = Process.myPid();
            ((StringBuilder)object3).append(n11);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(l8);
            ((StringBuilder)object3).append(string3);
            ((StringBuilder)object3).append(string2);
            ((StringBuilder)object3).append(string3);
            long l9 = System.currentTimeMillis();
            ((StringBuilder)object3).append(l9);
            string3 = ((StringBuilder)object3).toString();
            object3 = new TrackDataWrapper(string2, (TrackData)object, l8);
            ((MMKV)object2).u(string3, (Parcelable)object3);
            object = Locale.getDefault();
            string3 = "SaveToMMKV tid : %d, eventName : %s";
            Long l10 = l8;
            Object[] objectArray = new Object[n8];
            n8 = 0;
            objectArray[0] = l10;
            int n12 = 1;
            objectArray[n12] = string2;
            string2 = String.format((Locale)object, string3, objectArray);
            aethna.a(string2);
            return;
        }
        String string4 = Log.getStackTraceString(exception2);
        aethna.b(string4);
    }

    private static boolean y() {
        Context context = m;
        String string2 = "android.permission.READ_PHONE_STATE";
        int n8 = context.checkCallingOrSelfPermission(string2);
        if (!n8) {
            n8 = 1;
        } else {
            n8 = 0;
            context = null;
        }
        return n8 != 0;
    }

    private static void z(com.transsion.athena.enatha.athena athena2) {
        e e9 = new e();
        athena2.a(e9, 6000L);
    }

    public void g0(String string2, TrackData trackData, int n8) {
        long l8 = n8;
        this.h0(string2, trackData, l8);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void h0(String charSequence, TrackData object, long l8) {
        Exception exception2;
        int n8;
        int n9 = anehat.e;
        String string2 = String.valueOf(l8);
        n9 = string2.length();
        if (n9 != (n8 = 8) && n9 != (n8 = 12) && n9 != (n8 = 4) || (n9 = (int)(TextUtils.isEmpty(charSequence) ? 1 : 0)) != 0) {
            object = new StringBuilder();
            ((StringBuilder)object).append("The parameter tid : ");
            ((StringBuilder)object).append(l8);
            ((StringBuilder)object).append(" or event name : ");
            ((StringBuilder)object).append((String)charSequence);
            ((StringBuilder)object).append(" is illegal.");
            aethna.a(((StringBuilder)object).toString());
            return;
        }
        n9 = com.transsion.athena.data.athena.a(l8) ? 1 : 0;
        if (n9 == 0) {
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("The tid ");
            ((StringBuilder)charSequence).append(l8);
            ((StringBuilder)charSequence).append(" is not belong the app");
            aethna.a(((StringBuilder)charSequence).toString());
            return;
        }
        if (object != null) {
            try {
                this.v((String)charSequence, (TrackData)object, l8);
                return;
            }
            catch (Exception exception2) {}
        } else {
            object = new TrackData();
            this.v((String)charSequence, (TrackData)object, l8);
            return;
        }
        String string3 = Log.getStackTraceString(exception2);
        aethna.b(string3);
    }

    void k(int n8, long l8) {
        Object object;
        int n9 = AthenaAnalytics.F();
        if (n9 == 0) {
            return;
        }
        n9 = j;
        if (n9 == 0 && (object = this.C()) != null) {
            object = new Message();
            ((Message)object).what = n8;
            com.transsion.athena.enatha.athena athena2 = this.C();
            athena2.a((Message)object, l8);
        }
    }
}

