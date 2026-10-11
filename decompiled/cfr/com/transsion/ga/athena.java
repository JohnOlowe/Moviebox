/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.TrackData;
import com.transsion.athena.taaneh.aethna;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.ga.athena$a;
import java.util.LinkedList;
import java.util.UUID;

public class athena
implements Application.ActivityLifecycleCallbacks {
    private final Handler a;
    private int b;
    private boolean c;
    private Runnable d;
    private long e;
    private int f;
    private String g;
    private long h;
    private int i;
    private final LinkedList j;
    private long k;

    public athena() {
        Looper looper = Looper.getMainLooper();
        LinkedList linkedList = new LinkedList(looper);
        this.a = linkedList;
        this.c = true;
        this.e = 0L;
        this.f = 0;
        this.g = null;
        this.i = 0;
        this.j = linkedList = new LinkedList();
    }

    static /* synthetic */ int a(athena athena2, int n8) {
        athena2.i = n8;
        return n8;
    }

    static /* synthetic */ long b(athena athena2, long l8) {
        athena2.e = l8;
        return l8;
    }

    static /* synthetic */ LinkedList c(athena athena2) {
        return athena2.j;
    }

    private boolean e(Activity object) {
        int n8 = 0;
        if (object == null) {
            return false;
        }
        Class<?> clazz = object.getClass();
        int n9 = AthenaAnalytics.r(clazz);
        if (n9 != 0) {
            return false;
        }
        if ((object = ((Activity)object).getWindow()) != null) {
            int n10;
            object = ((Window)object).getAttributes();
            n9 = ((WindowManager.LayoutParams)object).width;
            int n11 = 1;
            if (n9 != n11 || (n10 = ((WindowManager.LayoutParams)object).height) != n11) {
                n8 = n11;
            }
        }
        return n8 != 0;
    }

    static /* synthetic */ boolean f(athena athena2, boolean bl) {
        athena2.c = bl;
        return bl;
    }

    void d(long l8) {
        this.k = l8;
    }

    public void onActivityCreated(Activity activity, Bundle bundle) {
        com.transsion.athena.taaneh.athena.b(activity);
    }

    public void onActivityDestroyed(Activity activity) {
        com.transsion.athena.taaneh.athena.a();
    }

    public void onActivityPaused(Activity activity) {
    }

    public void onActivityResumed(Activity activity) {
    }

    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onActivityStarted(Activity var1_1) {
        block15: {
            block16: {
                var2_5 = this.e((Activity)var1_1);
                if (var2_5 == false) return;
                var3_6 = var1_1.getClass();
                var3_6 = var3_6.getSimpleName();
                var4_7 = ehanat.s();
                var5_8 = 1;
                if (var4_7 != 0) {
                    this.i = var4_7 = this.i + var5_8;
                    var6_9 = this.j;
                    var8_11 = SystemClock.elapsedRealtime();
                    var7_10 = new athena$a(var4_7, (String)var3_6, var8_11);
                    var6_9.addLast(var7_10);
                }
                ** GOTO lbl18
                {
                    catch (Exception var1_2) {
                        break block15;
                    }
lbl18:
                    // 2 sources

                    this.b = var4_7 = this.b + var5_8;
                    var6_9 = null;
                    if (var4_7 > var5_8) ** GOTO lbl79
                    this.h = var10_12 = SystemClock.elapsedRealtime();
                    var4_7 = (int)this.c;
                    if (var4_7 == 0) ** GOTO lbl79
                    try {
                        var12_13 = UUID.randomUUID();
                        var12_13 = var12_13.toString();
                        ** GOTO lbl31
                    }
                    catch (Exception v0) {}
                    {
                        var10_12 = System.currentTimeMillis();
                        var12_13 = String.valueOf(var10_12);
lbl31:
                        // 2 sources

                        ehanat.d((String)var12_13);
                        this.e = var10_12 = System.currentTimeMillis();
                    }
                }
                try {
                    var12_13 = var1_1.getReferrer();
                    if (var12_13 == null) break block16;
                    this.g = var12_13 = var12_13.getAuthority();
                }
                catch (Exception var1_3) {
                    ** GOTO lbl-1000
                }
            }
            var12_13 = var1_1.getIntent();
            var7_10 = this.g;
            if (var12_13 == null) ** GOTO lbl55
            {
                var13_14 = var12_13.getCategories();
                var14_15 = "android.intent.action.MAIN";
                var4_7 = (int)var14_15.equals(var12_13 = var12_13.getAction());
                if (var4_7 == 0 || var13_14 == null || (var4_7 = (int)var13_14.contains(var12_13 = "android.intent.category.LAUNCHER")) == 0) {
                    var4_7 = (int)TextUtils.isEmpty((CharSequence)var7_10);
                    if (var4_7 != 0) {
                        var5_8 = 0;
                        var15_16 = null;
                    } else {
                        var5_8 = 2;
                    }
                }
lbl55:
                // 5 sources

                this.f = var5_8;
                var12_13 = this.g;
                var1_1 = var1_1.getPackageName();
                var16_17 = TextUtils.equals((CharSequence)var12_13, (CharSequence)var1_1);
                if (var16_17 != 0) {
                    this.f = var16_17 = 3;
                }
                ** GOTO lbl64
            }
lbl-1000:
            // 1 sources

            {
                var1_1 = Log.getStackTraceString(var1_3);
                aethna.b((String)var1_1);
lbl64:
                // 2 sources

                var1_1 = com.transsion.athena.data.athena.a();
                var1_1 = var1_1.iterator();
                while ((var4_7 = (int)var1_1.hasNext()) != 0) {
                    var12_13 = var1_1.next();
                    var5_8 = (var12_13 = (Integer)var12_13).intValue();
                    if (var5_8 == (var17_18 = 9999)) continue;
                    var15_16 = new TrackData();
                    var7_10 = "purl";
                    var15_16 = var15_16.add((String)var7_10, (String)var3_6);
                    var17_18 = var12_13.intValue();
                    var7_10 = AthenaAnalytics.K(var17_18);
                    var13_14 = "page_enter";
                    var4_7 = var12_13.intValue();
                    var7_10.g0((String)var13_14, var15_16, var4_7);
                }
lbl79:
                // 3 sources

                this.c = false;
                var1_1 = this.d;
                if (var1_1 == null) return;
                var3_6 = this.a;
                var3_6.removeCallbacks((Runnable)var1_1);
                var16_17 = 0;
                var1_1 = null;
                this.d = null;
                return;
            }
        }
        var1_4 = Log.getStackTraceString(var1_2);
        aethna.b(var1_4);
    }

    /*
     * Exception decompiling
     */
    public void onActivityStopped(Activity var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 27[TRYBLOCK] [28 : 311->315)] java.lang.Exception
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
}

