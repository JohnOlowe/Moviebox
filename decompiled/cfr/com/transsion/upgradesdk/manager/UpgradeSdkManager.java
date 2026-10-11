/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.manager;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import bw.g;
import bw.i;
import bw.l;
import bw.n;
import com.transsion.ga.AthenaAnalytics;
import com.transsion.upgradesdk.manager.UpgradeDialogCallback;
import com.transsion.upgradesdk.manager.UpgradeInfoCallback;
import com.transsion.upgradesdk.manager.UpgradeSdkManager$DialogParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import xv.a;
import yv.c;
import yv.e;
import yv.f;

public class UpgradeSdkManager {
    private static UpgradeSdkManager INSTANCE;

    private UpgradeSdkManager() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static UpgradeSdkManager getInstance() {
        Class<UpgradeSdkManager> clazz = UpgradeSdkManager.class;
        synchronized (clazz) {
            try {
                UpgradeSdkManager upgradeSdkManager = INSTANCE;
                if (upgradeSdkManager != null) return INSTANCE;
                INSTANCE = upgradeSdkManager = new UpgradeSdkManager();
                return INSTANCE;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void checkUpgradeTask(UpgradeInfoCallback upgradeInfoCallback) {
        Exception exception2;
        String string2;
        block8: {
            Error error22;
            block7: {
                int n8;
                Object object;
                block5: {
                    block6: {
                        string2 = "check error";
                        object = f.o.a();
                        try {
                            ((f)object).f = upgradeInfoCallback;
                            n8 = ((f)object).h;
                            if (n8 != 0) break block5;
                            if (upgradeInfoCallback == null) break block6;
                            object = "Not Install Palm Store";
                            upgradeInfoCallback.onRequestFail((String)object);
                        }
                        catch (Error error22) {
                            break block7;
                        }
                        catch (Exception exception2) {
                            break block8;
                        }
                    }
                    int n9 = 28;
                    n8 = 0;
                    Object var6_8 = null;
                    int n10 = 2;
                    int n11 = 7;
                    l.a(n10, n11, null, null, n9);
                    return;
                }
                String string3 = "3";
                int n12 = 116;
                n8 = 2;
                int n13 = 1;
                boolean bl = false;
                l.c(n8, n13, null, string3, null, null, null, n12);
                List list2 = ((f)object).f();
                n13 = 1;
                if (list2 == null) {
                    ((f)object).b(n13);
                } else {
                    ((f)object).l = n13;
                    ((f)object).c(list2);
                }
                object = zv.f.f;
                object = object.getValue();
                object = (zv.f)object;
                ((zv.f)object).a();
                return;
            }
            error22.printStackTrace();
            if (upgradeInfoCallback == null) return;
            upgradeInfoCallback.onRequestFail(string2);
            return;
        }
        exception2.printStackTrace();
        if (upgradeInfoCallback == null) return;
        upgradeInfoCallback.onRequestFail(string2);
    }

    public void dismissUpgradeDialog() {
        f.o.a().d();
    }

    public UpgradeDialogCallback getUpgradeSdkCallback(boolean bl) {
        f f9 = f.o.a();
        e e9 = new e(f9, bl);
        return e9;
    }

    /*
     * Unable to fully structure code
     */
    public void init(Application var1_1, String var2_2, boolean var3_3) {
        block43: {
            block50: {
                block49: {
                    block48: {
                        block47: {
                            block46: {
                                block45: {
                                    block44: {
                                        var4_4 = "key";
                                        var5_5 = "<set-?>";
                                        var6_6 = f.o;
                                        var7_7 = var6_6.a();
                                        var8_8 = "init Finish: ";
                                        var9_9 = "updatesdk";
                                        var10_10 = 1044;
                                        var11_11 = false;
                                        AthenaAnalytics.Q((Context)var1_1, (String)var9_9, var10_10, false, false);
                                        var12_12 = 24;
                                        var10_10 = 2;
                                        var13_13 = 1;
                                        var14_14 = null;
                                        if (var1_1 == null) break block43;
                                        var15_15 = TextUtils.isEmpty(var2_2);
                                        if (var15_15) break block43;
                                        Intrinsics.h(var1_1, var5_5);
                                        a.a = var1_1;
                                        var7_7.d = var3_3;
                                        var16_16 = n.f((Context)var1_1);
                                        Intrinsics.h(var16_16, var5_5);
                                        var7_7.a = var16_16;
                                        var16_16 = var7_7.e();
                                        var16_16 = var16_16.a;
                                        var3_3 = TextUtils.isEmpty((CharSequence)var16_16);
                                        if (!var3_3) ** GOTO lbl39
                                        var1_1 = "2";
                                        l.a(var13_13, var10_10, (String)var1_1, null, var12_12);
                                        ** GOTO lbl153
lbl39:
                                        // 1 sources

                                        var3_3 = n.d();
                                        if (var3_3) ** GOTO lbl47
                                        var7_7.h = false;
                                        var1_1 = "3";
                                        l.a(var13_13, var10_10, (String)var1_1, null, var12_12);
                                        ** GOTO lbl153
lbl47:
                                        // 1 sources

                                        var16_16 = i.b;
                                        var9_9 = a.a;
                                        var17_17 = "application";
                                        if (var9_9 != null) break block44;
                                        Intrinsics.z(var17_17);
                                        var12_12 = 0;
                                        var9_9 = null;
                                    }
                                    var9_9 = var16_16.a((Context)var9_9);
                                    var18_18 = "KV_UPGRADE_LAST_POP";
                                    Intrinsics.h(var18_18, var4_4);
                                    var9_9 = var9_9.a;
                                    if (var9_9 == null) break block45;
                                    var12_12 = (int)var9_9.d(var18_18, false);
                                    break block46;
                                }
                                var12_12 = 0;
                                var9_9 = null;
                            }
                            var7_7.c = var12_12;
                            var9_9 = c.d;
                            var9_9 = var9_9.a();
                            var9_9.b((Context)var1_1);
                            var1_1 = a.a;
                            if (var1_1 == null) break block47;
                            var14_14 = var1_1;
                            break block48;
                        }
                        Intrinsics.z(var17_17);
                    }
                    var1_1 = var16_16.a((Context)var14_14);
                    var16_16 = "KV_UPGRADE_IS_FORCE";
                    Intrinsics.h(var16_16, var4_4);
                    var1_1 = var1_1.a;
                    if (var1_1 == null) break block49;
                    var11_11 = var1_1.d((String)var16_16, false);
                }
                var7_7.e = var11_11;
                var1_1 = var7_7.e();
                Intrinsics.e(var2_2);
                var1_1.getClass();
                Intrinsics.h(var2_2, var5_5);
                var1_1.g = var2_2;
                var1_1 = "UpgradeSdkManager";
                var2_2 = new StringBuilder(var8_8);
                var16_16 = var7_7.e();
                var2_2.append(var16_16);
                var2_2 = var2_2.toString();
                var16_16 = "tag";
                Intrinsics.h(var1_1, (String)var16_16);
                var1_1 = "msg";
                Intrinsics.h(var2_2, (String)var1_1);
                var19_19 = System.currentTimeMillis();
                var3_3 = g.a;
                if (var3_3) break block50;
                var21_20 = g.b;
                var21_20 = var19_19 - var21_20;
                var23_21 = 5000L;
                var25_22 = var21_20 == var23_21 ? 0 : (var21_20 < var23_21 ? -1 : 1);
                if (var25_22 < 0) break block50;
                g.b = var19_19;
                var1_1 = "upgradeSdkLog";
                var26_23 = 3;
                var27_24 = Log.isLoggable((String)var1_1, var26_23);
                if (!var27_24) ** GOTO lbl140
                g.a = var13_13;
lbl140:
                // 2 sources

                var3_3 = g.a;
            }
            var1_1 = var6_6.a();
            var27_24 = var1_1.d;
            var7_7.a();
            ** GOTO lbl153
        }
        var1_1 = "1";
        try {
            l.a(var13_13, var10_10, (String)var1_1, null, var12_12);
lbl153:
            // 5 sources

            return;
        }
        catch (Error | Exception v0) {
            ** continue;
        }
    }

    /*
     * Exception decompiling
     */
    public void showUpgradeDialog(UpgradeSdkManager$DialogParams var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [6, 7 : 164->169)] java.lang.Exception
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

