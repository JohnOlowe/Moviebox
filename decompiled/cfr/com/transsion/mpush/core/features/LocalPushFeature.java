/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.content.Context;
import com.blankj.utilcode.util.NetworkUtils;
import com.transsion.mpush.api.INotificationRenderer;
import com.transsion.mpush.api.IPushFeature;
import com.transsion.mpush.api.IPushFeature$DefaultImpls;
import com.transsion.mpush.api.IPushImageLoader;
import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.config.PushConfig;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.features.LocalPushFeature$a;
import com.transsion.mpush.core.features.LocalPushFeature$b;
import com.transsion.mpush.core.features.LocalPushFeature$loadPresetData$1;
import com.transsion.mpush.core.features.LocalPushFeature$onTrigger$1;
import com.transsion.mpush.core.features.LocalPushFeature$processTrigger$1;
import com.transsion.mpush.core.features.a;
import com.transsion.mpush.core.interceptor.LocalFrequencyController;
import com.transsion.mpush.core.net.PushNetworkApi;
import com.transsion.mpush.core.renderer.s;
import com.transsion.mpush.core.utils.PushPreference;
import com.transsion.mpush.core.utils.b;
import com.transsion.mpush.core.utils.b$d;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import zg.c;

public final class LocalPushFeature
implements IPushFeature {
    public static final LocalPushFeature$a g;
    private Context a;
    private final n0 b;
    private INotificationRenderer c;
    private final Lazy d;
    private volatile List e;
    private volatile boolean f;

    static {
        LocalPushFeature$a localPushFeature$a;
        g = localPushFeature$a = new LocalPushFeature$a(null);
    }

    public LocalPushFeature() {
        int n8 = 1;
        Object object = l2.b(null, n8, null);
        i0 i02 = y0.b();
        this.b = object = o0.a(object.plus(i02));
        this.c = object = new s();
        object = new a();
        this.d = object = LazyKt.b((Function0)object);
        this.f = n8;
    }

    public static /* synthetic */ PushNetworkApi a() {
        return LocalPushFeature.i();
    }

    public static final /* synthetic */ Object b(LocalPushFeature localPushFeature, int n8, Continuation continuation) {
        return localPushFeature.g(n8, continuation);
    }

    public static final /* synthetic */ Object c(LocalPushFeature localPushFeature, int n8, Continuation continuation) {
        return localPushFeature.m(n8, continuation);
    }

    public static final /* synthetic */ Object d(LocalPushFeature localPushFeature, int n8, Continuation continuation) {
        return localPushFeature.n(n8, continuation);
    }

    private final PushNetworkApi e() {
        return (PushNetworkApi)this.d.getValue();
    }

    private final boolean f() {
        Object object = Result.Companion;
        boolean bl = NetworkUtils.n();
        object = bl;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        boolean bl2 = Result.isFailure-impl(object);
        if (bl2) {
            bl = false;
            object = null;
        }
        bl = (object = (Boolean)object) != null ? (Boolean)object : true;
        return bl;
    }

    /*
     * Unable to fully structure code
     */
    private final Object g(int var1_1, Continuation var2_2) {
        block13: {
            block14: {
                block10: {
                    block11: {
                        block12: {
                            var3_3 = var2_2 instanceof LocalPushFeature$loadPresetData$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (LocalPushFeature$loadPresetData$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new LocalPushFeature$loadPresetData$1(this, (Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var9_9 = "context";
                            var10_10 = 2;
                            var11_11 = 1;
                            var12_12 = null;
                            if (var6_6 == 0) break block10;
                            if (var6_6 == var11_11) break block11;
                            if (var6_6 != var10_10) break block12;
                            var1_1 = var4_4.I$0;
                            var4_4 = (List)var4_4.L$0;
                            ResultKt.b(var2_2);
                            break block13;
                        }
                        var13_13 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var13_13;
                    }
                    var1_1 = var4_4.I$0;
                    var14_14 = (mn.a)var4_4.L$1;
                    var15_15 = (List)var4_4.L$0;
                    ResultKt.b(var2_2);
                    var2_2 = var14_14;
                    var14_14 = var15_15;
                    break block14;
                }
                ResultKt.b(var2_2);
                var2_2 = ln.a.a.i().getPresetAssetPath();
                var6_6 = var2_2.length();
                if (var6_6 == 0) {
                    a$a.f(lg.a.a, "M_PUSH_SDK", "\u3010\u672c\u5730\u63a8\u9001\u3011\u672a\u8bbe\u7f6e\u9884\u7f6e\u6570\u636e\u8def\u5f84\uff0c\u8df3\u8fc7\u9884\u7f6e\u6570\u636e\u52a0\u8f7d", false, 4, null);
                    return Unit.a;
                }
                var14_14 = this.e;
                if (var14_14 == null) {
                    this.e = var14_14 = this.j((String)var2_2);
                }
                if ((var16_17 = var14_14.isEmpty()) != 0) {
                    a$a.f(lg.a.a, "M_PUSH_SDK", "\u3010\u672c\u5730\u63a8\u9001\u3011\u9884\u7f6e\u6570\u636e\u4e3a\u7a7a\uff0c\u8df3\u8fc7\u5c55\u793a", false, 4, null);
                    return Unit.a;
                }
                var2_2 = PushDatabase.p;
                var17_18 = this.a;
                if (var17_18 == null) {
                    Intrinsics.z(var9_9);
                    var17_18 = null;
                }
                var2_2 = var2_2.b((Context)var17_18).j0();
                var4_4.L$0 = var14_14;
                var4_4.L$1 = var2_2;
                var4_4.I$0 = var1_1;
                var4_4.label = var11_11;
                var15_16 = var2_2.a((Continuation)var4_4);
                if (var15_16 == var8_8) {
                    return var8_8;
                }
            }
            var4_4.L$0 = var14_14;
            var4_4.L$1 = null;
            var4_4.I$0 = var1_1;
            var4_4.label = var10_10;
            var2_2 = var2_2.b((List)var14_14, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
            var4_4 = var14_14;
        }
        var2_2 = PushPreference.a;
        var8_8 = this.a;
        if (var8_8 == null) {
            Intrinsics.z(var9_9);
        } else {
            var12_12 = var8_8;
        }
        var18_19 = System.currentTimeMillis();
        var2_2.x((Context)var12_12, var18_19);
        var17_18 = lg.a.a;
        var16_17 = var4_4.size();
        var8_8 = new StringBuilder();
        var8_8.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u4f7f\u7528\u9884\u7f6e\u6570\u636e\uff0c\u5171 ");
        var8_8.append(var16_17);
        var8_8.append(" \u6761");
        var2_2 = var8_8.toString();
        var20_20 = new String[]{var2_2};
        a$a.r((a$a)var17_18, "M_PUSH_SDK", var20_20, false, 4, null);
        this.l((List)var4_4, var1_1);
        return Unit.a;
    }

    private final void h(PushConfig object) {
        Object object2;
        String string2 = null;
        if (object == null) {
            object = PushPreference.a;
            object2 = this.a;
            if (object2 == null) {
                Intrinsics.z("context");
                object2 = null;
            }
            object = ((PushPreference)object).a((Context)object2);
        }
        object2 = lg.a.a;
        String string3 = object != null ? ((PushConfig)object).getStartTime() : null;
        String[] stringArray = object != null ? ((PushConfig)object).getEndTime() : null;
        if (object != null) {
            string2 = ((PushConfig)object).getPushGap();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("\u3010\u672c\u5730\u63a8\u9001\u3011\u7f51\u7edc\u62c9\u53d6\u6210\u529f\uff0c\u5f53\u524d\u914d\u7f6e\u65f6\u95f4\uff1astartTime=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append("\uff0cendTime=");
        ((StringBuilder)object).append((String)stringArray);
        ((StringBuilder)object).append("\uff0cpushGap=");
        ((StringBuilder)object).append(string2);
        object = ((StringBuilder)object).toString();
        stringArray = new String[]{object};
        a$a.r((a$a)object2, "M_PUSH_SDK", stringArray, false, 4, null);
    }

    private static final PushNetworkApi i() {
        return (PushNetworkApi)zg.c.e.a().h(PushNetworkApi.class);
    }

    /*
     * Exception decompiling
     */
    private final List j(String var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 2[TRYBLOCK] [2 : 28->32)] java.lang.Exception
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

    private final void k(List object) {
        boolean bl;
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            Object object2 = (LocalPushMessage)object.next();
            boolean bl2 = ((LocalPushMessage)object2).getBuiltIn();
            if (bl2 || (object2 = (String)CollectionsKt.k0(((LocalPushMessage)object2).getImageArray())) == null) continue;
            IPushImageLoader iPushImageLoader = ln.a.a.f();
            Context context = this.a;
            if (context == null) {
                Intrinsics.z("context");
                context = null;
            }
            LocalPushFeature$b localPushFeature$b = new LocalPushFeature$b((String)object2);
            iPushImageLoader.loadImage(context, (String)object2, null, localPushFeature$b);
        }
    }

    private final void l(List object, int n8) {
        LocalFrequencyController localFrequencyController = LocalFrequencyController.a;
        Context context = this.a;
        Context context2 = null;
        String string2 = "context";
        if (context == null) {
            Intrinsics.z(string2);
            context = null;
        }
        if ((object = localFrequencyController.h(context, (List)object)) == null) {
            return;
        }
        context = this.a;
        if (context == null) {
            Intrinsics.z(string2);
        } else {
            context2 = context;
        }
        n8 = localFrequencyController.i(context2, (LocalPushMessage)object, n8) ? 1 : 0;
        if (n8 != 0) {
            this.p((LocalPushMessage)object);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final Object m(int var1_1, Continuation var2_2) {
        block17: {
            block21: {
                block20: {
                    block16: {
                        block19: {
                            block18: {
                                block12: {
                                    block13: {
                                        block14: {
                                            block15: {
                                                var3_3 = this;
                                                var4_4 = var1_1;
                                                var5_5 = var2_2;
                                                var6_6 = var2_2 instanceof LocalPushFeature$processTrigger$1;
                                                if (!var6_6) ** GOTO lbl-1000
                                                var7_7 = var2_2;
                                                var7_7 = (LocalPushFeature$processTrigger$1)var2_2;
                                                var8_8 = var7_7.label;
                                                var9_9 = -1 << -1;
                                                var10_10 = var8_8 & var9_9;
                                                if (var10_10 != 0) {
                                                    var7_7.label = var8_8 -= var9_9;
                                                } else lbl-1000:
                                                // 2 sources

                                                {
                                                    var7_7 = new LocalPushFeature$processTrigger$1(var3_3, (Continuation)var5_5);
                                                }
                                                var5_5 = var7_7.result;
                                                var11_11 = IntrinsicsKt.f();
                                                var9_9 = var7_7.label;
                                                var10_10 = 2;
                                                var12_12 = false;
                                                var13_13 = null;
                                                var14_14 = "context";
                                                var15_15 = 3;
                                                var16_16 = 1;
                                                if (var9_9 == 0) break block12;
                                                if (var9_9 == var16_16) break block13;
                                                if (var9_9 == var10_10) break block14;
                                                if (var9_9 != var15_15) break block15;
                                                ResultKt.b(var5_5);
                                                break block16;
                                            }
                                            var17_17 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var17_17;
                                        }
                                        ResultKt.b(var5_5);
                                        break block17;
                                    }
                                    var4_4 = var7_7.I$0;
                                    ResultKt.b(var5_5);
                                    break block18;
                                }
                                ResultKt.b(var5_5);
                                var18_20 = lg.a.a;
                                var5_5 = new StringBuilder();
                                var5_5.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u5f00\u59cb\u5904\u7406\u89e6\u53d1\uff0c\u89e6\u53d1\u6e90\uff1a");
                                var5_5.append(var4_4);
                                var5_5 = var5_5.toString();
                                var19_21 = new String[]{var5_5};
                                var20_22 = 4;
                                var21_23 = "M_PUSH_SDK";
                                a$a.r((a$a)var18_20, (String)var21_23, var19_21, false, var20_22, null);
                                var5_5 = PushDatabase.p;
                                var22_24 = var3_3.a;
                                if (var22_24 == null) {
                                    Intrinsics.z((String)var14_14);
                                    var9_9 = 0;
                                    var22_24 = null;
                                }
                                var5_5 = var5_5.b((Context)var22_24).j0();
                                var7_7.I$0 = var4_4;
                                var7_7.label = var16_16;
                                if ((var5_5 = var5_5.d((Continuation)var7_7)) == var11_11) {
                                    return var11_11;
                                }
                            }
                            var5_5 = (List)var5_5;
                            var22_24 = lg.a.a;
                            var23_25 = var5_5.size();
                            var21_23 = new StringBuilder();
                            var21_23.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u4ece\u672c\u5730\u6570\u636e\u5e93\u67e5\u8be2\u5230 ");
                            var21_23.append(var23_25);
                            var21_23.append(" \u6761\u6d88\u606f");
                            var18_20 = var21_23.toString();
                            var19_21 = new String[]{var18_20};
                            var20_22 = 4;
                            var21_23 = "M_PUSH_SDK";
                            var18_20 = var22_24;
                            a$a.r((a$a)var22_24, (String)var21_23, var19_21, false, var20_22, null);
                            var18_20 = var5_5;
                            var18_20 = (Collection)var5_5;
                            var23_25 = (int)var18_20.isEmpty();
                            if (var23_25 == 0) {
                                var3_3.l((List)var5_5, var4_4);
                            } else {
                                var20_22 = 4;
                                var21_23 = "M_PUSH_SDK";
                                var19_21 = "\u3010\u672c\u5730\u63a8\u9001\u3011\u672c\u5730\u6570\u636e\u5e93\u65e0\u6d88\u606f\uff0c\u51c6\u5907\u7f51\u7edc\u62c9\u53d6";
                                var18_20 = var22_24;
                                a$a.f((a$a)var22_24, (String)var21_23, (String)var19_21, false, var20_22, null);
                            }
                            if (var4_4 == 0 || var4_4 == var16_16 || var4_4 == var15_15 || var4_4 == (var16_16 = 4)) break block19;
                            var5_5 = new StringBuilder();
                            var7_7 = "\u3010\u672c\u5730\u63a8\u9001\u3011\u89e6\u53d1\u6e90\u4e0d\u9700\u8981\u7f51\u7edc\u62c9\u53d6\uff0c\u89e6\u53d1\u6e90\uff1a";
                            var5_5.append((String)var7_7);
                            var5_5.append(var4_4);
                            var19_21 = var5_5.toString();
                            var20_22 = 4;
                            var21_23 = "M_PUSH_SDK";
                            var18_20 = var22_24;
                            a$a.f((a$a)var22_24, (String)var21_23, (String)var19_21, false, var20_22, null);
                            break block20;
                        }
                        var16_16 = (int)var5_5.isEmpty();
                        if (var16_16 != 0) break block21;
                        var24_26 = PushPreference.a;
                        var18_20 = var3_3.a;
                        if (var18_20 == null) {
                            Intrinsics.z((String)var14_14);
                            var23_25 = 0;
                            var18_20 = null;
                        }
                        if ((var16_16 = (int)var24_26.n((Context)var18_20)) == 0) break block21;
                        var25_27 = (var5_5 = (LocalPushMessage)CollectionsKt.i0((List)var5_5)).getBuiltIn();
                        if (var25_27 && (var25_27 = this.f())) {
                            var7_7.label = var15_15;
                            var17_18 = var3_3.n(var4_4, (Continuation)var7_7);
                            if (var17_18 == var11_11) {
                                return var11_11;
                            } else {
                                ** GOTO lbl122
                            }
                        }
                        break block20;
                    }
                    var22_24 = lg.a.a;
                    var15_15 = 4;
                    var16_16 = 0;
                    var24_26 = null;
                    var26_29 = "M_PUSH_SDK";
                    var13_13 = "\u3010\u672c\u5730\u63a8\u9001\u3011\u9884\u7f6e\u6570\u636e\uff0c\u7f51\u7edc\u5df2\u7ecf\u6062\u590d\uff0c\u91cd\u65b0\u83b7\u53d6\u6570\u636e";
                    var14_14 = null;
                    a$a.f((a$a)var22_24, var26_29, (String)var13_13, false, var15_15, null);
                }
                return Unit.a;
            }
            var25_28 = var5_5.size();
            var27_30 = PushPreference.a;
            var24_26 = var3_3.a;
            if (var24_26 == null) {
                Intrinsics.z((String)var14_14);
            } else {
                var13_13 = var24_26;
            }
            var12_12 = var27_30.n((Context)var13_13);
            var14_14 = new StringBuilder();
            var27_30 = "\u3010\u672c\u5730\u63a8\u9001\u3011\u89e6\u53d1\u7f51\u7edc\u62c9\u53d6\uff0c\u672c\u5730\u6d88\u606f\u6570\uff1a";
            var14_14.append((String)var27_30);
            var14_14.append(var25_28);
            var14_14.append("\uff0c\u4eca\u65e5\u5df2\u62c9\u53d6\uff1a");
            var14_14.append(var12_12);
            var5_5 = var14_14.toString();
            var19_21 = new String[]{var5_5};
            var20_22 = 4;
            var21_23 = "M_PUSH_SDK";
            var18_20 = var22_24;
            a$a.r((a$a)var22_24, (String)var21_23, var19_21, false, var20_22, null);
            var7_7.label = var10_10;
            var17_19 = var3_3.n(var4_4, (Continuation)var7_7);
            if (var17_19 == var11_11) {
                return var11_11;
            }
        }
        return Unit.a;
    }

    /*
     * Exception decompiling
     */
    private final Object n(int var1_1, Continuation var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [1 : 221->226)] java.lang.Exception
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

    private final boolean o() {
        int n8;
        Object object;
        int n9;
        b b9 = com.transsion.mpush.core.utils.b.a;
        Object object2 = this.a;
        Object object3 = "context";
        int n10 = 0;
        Object object4 = null;
        if (object2 == null) {
            Intrinsics.z((String)object3);
            n9 = 0;
            object = null;
        } else {
            object = object2;
        }
        object2 = PushPreference.a;
        Object object5 = this.a;
        if (object5 == null) {
            Intrinsics.z((String)object3);
            n8 = 0;
            object5 = null;
        }
        if ((object2 = ((PushPreference)object2).a((Context)object5)) != null) {
            object4 = object2 = ((PushConfig)object2).getStartTime();
        }
        n8 = 60;
        int n11 = 30;
        int n12 = 480;
        object2 = b9;
        object3 = object;
        n9 = n12;
        object2 = b9.d((Context)object, (String)object4, n12, n8, n11);
        boolean bl = ((b$d)object2).d();
        if (bl) {
            return false;
        }
        object3 = lg.a.a;
        n10 = ((b$d)object2).b();
        object4 = b9.g(n10);
        n9 = ((b$d)object2).c();
        n8 = ((b$d)object2).a();
        object5 = b9.g(n8);
        int n13 = ((b$d)object2).e();
        object2 = b9.u(n13);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u672a\u5230\u8fbe\u8bf7\u6c42\u65f6\u95f4\uff0c\u8df3\u8fc7\u7f51\u7edc\u62c9\u53d6\uff0c\u5f53\u524d\uff1a");
        stringBuilder.append((String)object4);
        stringBuilder.append("\uff0c\u6563\u5217\u504f\u79fb\uff1a");
        stringBuilder.append(n9);
        stringBuilder.append("s\uff08\u7a97\u53e3\uff1a-3600s~+1800s\uff09\uff0c\u5b9e\u9645\u8bf7\u6c42\u65f6\u95f4\uff1a");
        stringBuilder.append((String)object5);
        stringBuilder.append("\uff0cseed\u6765\u6e90\uff1a");
        stringBuilder.append((String)object2);
        object = stringBuilder.toString();
        a$a.f((a$a)object3, "M_PUSH_SDK", (String)object, false, 4, null);
        return true;
    }

    private final void p(LocalPushMessage object) {
        boolean bl = this.f;
        if (!bl) {
            a$a a$a = lg.a.a;
            object = ((LocalPushMessage)object).getMessageId();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u53d1\u9001\u5904\u7406\u5f00\u5173\u5173\u95ed\uff0c\u8df3\u8fc7\u5c55\u793a\uff0cmsgId=");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            String[] stringArray = new String[]{object};
            a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
            return;
        }
        INotificationRenderer iNotificationRenderer = this.c;
        Context context = this.a;
        if (context == null) {
            Intrinsics.z("context");
            context = null;
        }
        iNotificationRenderer.show(context, (LocalPushMessage)object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q() {
        Object object;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        object3 = this.c;
                        boolean bl = object3 instanceof com.transsion.mpush.core.renderer.i;
                        object2 = null;
                        if (!bl) return;
                        object3 = (com.transsion.mpush.core.renderer.i)object3;
                        if (object3 == null) {
                            return;
                        }
                        try {
                            object = Result.Companion;
                            object = this.a;
                            if (object != null) break block3;
                            object = "context";
                            Intrinsics.z((String)object);
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object2 = object;
                }
                ((com.transsion.mpush.core.renderer.i)object3).l((Context)object2);
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block6;
            }
            object = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) return;
        object = lg.a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u3010\u672c\u5730\u63a8\u9001\u3011\u9884\u521b\u5efa\u901a\u77e5\u6e20\u9053\u5931\u8d25\uff1a");
        ((StringBuilder)object2).append(object3);
        String string2 = ((StringBuilder)object2).toString();
        int n8 = 4;
        object2 = "M_PUSH_SDK";
        a$a.l((a$a)object, (String)object2, string2, false, n8, null);
    }

    public void destroy() {
        o0.d(this.b, null, 1, null);
    }

    public void init(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
        this.q();
    }

    public void onMessageReceive(String string2, Object object) {
        IPushFeature$DefaultImpls.onMessageReceive(this, string2, object);
    }

    public void onTrigger(int n8) {
        boolean bl = this.f;
        if (!bl) {
            a$a a$a = lg.a.a;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("\u3010\u672c\u5730\u63a8\u9001\u3011\u53d1\u9001\u5904\u7406\u5f00\u5173\u5173\u95ed\uff0c\u5ffd\u7565\u89e6\u53d1\uff0c\u89e6\u53d1\u6e90\uff1a");
            stringBuilder.append(n8);
            String string2 = stringBuilder.toString();
            String[] stringArray = new String[]{string2};
            a$a.r(a$a, "M_PUSH_SDK", stringArray, false, 4, null);
            return;
        }
        a$a a$a = lg.a.a;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("\u3010\u672c\u5730\u63a8\u9001\u3011\u6536\u5230\u89e6\u53d1\u4e8b\u4ef6\uff0c\u89e6\u53d1\u6e90\uff1a");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append("\uff0c\u5f00\u59cb\u5904\u7406");
        String string3 = ((StringBuilder)object).toString();
        a$a.l(a$a, "M_PUSH_SDK", string3, false, 4, null);
        object = this.b;
        LocalPushFeature$onTrigger$1 localPushFeature$onTrigger$1 = new LocalPushFeature$onTrigger$1(this, n8, null);
        i.d((n0)object, null, null, localPushFeature$onTrigger$1, 3, null);
    }

    public boolean refreshMessage(Object object) {
        String string2;
        String string3 = "message";
        Intrinsics.h(object, string3);
        boolean bl = this.f;
        if (!bl) {
            a$a.f(lg.a.a, "M_PUSH_SDK", "\u3010\u672c\u5730\u63a8\u9001\u3011\u53d1\u9001\u5904\u7406\u5f00\u5173\u5173\u95ed\uff0c\u5ffd\u7565\u5237\u65b0\u6d88\u606f", false, 4, null);
            return false;
        }
        bl = object instanceof LocalPushMessage;
        if (bl && !(bl = Intrinsics.c(string3 = ((LocalPushMessage)(object = (LocalPushMessage)object)).getSource(), string2 = "2"))) {
            this.p((LocalPushMessage)object);
            return true;
        }
        return false;
    }
}

