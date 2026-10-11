/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$a;
import com.transsion.ad.monopoly.intercept.BaseAdSceneCtxExprHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.intercept.c;
import com.transsion.ad.monopoly.intercept.h;
import com.transsion.ad.monopoly.intercept.i;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg.a$a;
import org.mvel2.d;

public abstract class BaseAdSceneCtxExprHandler
extends a {
    public static final BaseAdSceneCtxExprHandler$a b;
    private static final Regex c;
    private static final ConcurrentHashMap d;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(null);
        b = concurrentHashMap;
        concurrentHashMap = new ConcurrentHashMap("\\b([a-zA-Z_][a-zA-Z0-9_]*)\\b");
        c = concurrentHashMap;
        d = concurrentHashMap = new ConcurrentHashMap();
    }

    public static /* synthetic */ Serializable g(String string2) {
        return BaseAdSceneCtxExprHandler.o(string2);
    }

    public static /* synthetic */ Serializable h(Function1 function1, Object object) {
        return BaseAdSceneCtxExprHandler.p(function1, object);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    static /* synthetic */ Object i(BaseAdSceneCtxExprHandler var0, String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block41: {
            block39: {
                block40: {
                    block30: {
                        block36: {
                            block38: {
                                block37: {
                                    block31: {
                                        block33: {
                                            block35: {
                                                block34: {
                                                    block32: {
                                                        block26: {
                                                            block27: {
                                                                block28: {
                                                                    block29: {
                                                                        var5_5 = var0;
                                                                        var6_6 = var1_1;
                                                                        var7_7 = var2_2;
                                                                        var8_8 = var3_3;
                                                                        var9_9 = var4_4;
                                                                        var10_10 = var4_4 instanceof BaseAdSceneCtxExprHandler$doHandle$1;
                                                                        if (!var10_10) ** GOTO lbl-1000
                                                                        var11_11 = var4_4;
                                                                        var11_11 = (BaseAdSceneCtxExprHandler$doHandle$1)var4_4;
                                                                        var12_12 = var11_11.label;
                                                                        var13_13 = -1 << -1;
                                                                        var14_14 = var12_12 & var13_13;
                                                                        if (var14_14 != 0) {
                                                                            var11_11.label = var12_12 -= var13_13;
                                                                        } else lbl-1000:
                                                                        // 2 sources

                                                                        {
                                                                            var11_11 = new BaseAdSceneCtxExprHandler$doHandle$1((BaseAdSceneCtxExprHandler)var5_5, (Continuation)var9_9);
                                                                        }
                                                                        var9_9 = var11_11.result;
                                                                        var15_15 = IntrinsicsKt.f();
                                                                        var13_13 = var11_11.label;
                                                                        var14_14 = 3;
                                                                        var16_16 = 2;
                                                                        var17_17 = 1;
                                                                        if (var13_13 == 0) break block26;
                                                                        if (var13_13 == var17_17) break block27;
                                                                        if (var13_13 == var16_16) break block28;
                                                                        if (var13_13 != var14_14) break block29;
                                                                        var5_5 = (BaseAdSceneCtxExprHandler)var11_11.L$0;
                                                                        ResultKt.b(var9_9);
                                                                        break block30;
                                                                    }
                                                                    var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                    throw var5_5;
                                                                }
                                                                var5_5 = (BaseAdSceneCtxExprHandler)var11_11.L$0;
                                                                ResultKt.b(var9_9);
                                                                break block31;
                                                            }
                                                            var5_5 = (BaseAdSceneCtxExprHandler)var11_11.L$0;
                                                            ResultKt.b(var9_9);
                                                            break block32;
                                                        }
                                                        ResultKt.b(var9_9);
                                                        var18_18 = var3_3.isEmpty();
                                                        if (!var18_18) break block33;
                                                        var9_9 = var0.c();
                                                        if (var9_9 != null) {
                                                            var11_11.L$0 = var5_5;
                                                            var11_11.label = var17_17;
                                                            if ((var9_9 = var9_9.b((String)var6_6, var7_7, var8_8, var11_11)) == var15_15) {
                                                                return var15_15;
                                                            } else {
                                                                ** GOTO lbl52
                                                            }
                                                        }
                                                        break block34;
                                                    }
                                                    var9_9 = (AdPlansHitResponse)var9_9;
                                                    if (var9_9 != null) break block35;
                                                }
                                                var9_9 = var5_5.e();
                                            }
                                            return var9_9;
                                        }
                                        var9_9 = var0.j(var1_1, var2_2, var3_3);
                                        if (var9_9 == null) {
                                            var9_9 = "";
                                        }
                                        if ((var13_13 = (int)TextUtils.isEmpty((CharSequence)var9_9)) == 0) break block36;
                                        var9_9 = var0.c();
                                        if (var9_9 != null) {
                                            var11_11.L$0 = var5_5;
                                            var11_11.label = var16_16;
                                            if ((var9_9 = var9_9.b((String)var6_6, var7_7, var8_8, var11_11)) == var15_15) {
                                                return var15_15;
                                            } else {
                                                ** GOTO lbl71
                                            }
                                        }
                                        break block37;
                                    }
                                    var9_9 = (AdPlansHitResponse)var9_9;
                                    if (var9_9 != null) break block38;
                                }
                                var9_9 = var5_5.e();
                            }
                            return var9_9;
                        }
                        var19_19 = "genre";
                        var20_20 /* !! */  = var8_8.get(var19_19);
                        var21_21 = var20_20 /* !! */  instanceof String;
                        var22_22 = null;
                        if (var21_21) {
                            var20_20 /* !! */  = (String)var20_20 /* !! */ ;
                            var23_23 = (String)var20_20 /* !! */ ;
                        } else {
                            var24_24 = false;
                            var23_23 = null;
                        }
                        var25_25 = TextUtils.isEmpty(var23_23);
                        var21_21 = false;
                        if (var25_25) ** GOTO lbl-1000
                        var20_20 /* !! */  = ",";
                        if (var23_23 != null && (var27_27 = StringsKt.c0(var23_23, var26_26 = ", ", false, var16_16, null)) == var17_17 || var23_23 != null && (var16_16 = (int)StringsKt.c0(var23_23, var20_20 /* !! */ , false, var16_16, null)) == var17_17) {
                            var28_28 = 4;
                            var26_26 = " ";
                            var29_29 = "";
                            var30_30 = StringsKt.Q(var23_23, var26_26, var29_29, false, var28_28, null);
                            var31_31 = new String[]{var20_20 /* !! */ };
                            var32_32 = 6;
                            var33_33 = StringsKt.S0(var30_30, var31_31, false, 0, var32_32, null);
                            var20_20 /* !! */  = new V();
                            var22_22 = new LinkedHashMap<String, String>();
                            var33_33 = ((Iterable)var33_33).iterator();
                            while (var24_24 = var33_33.hasNext()) {
                                var23_23 = (String)var33_33.next();
                                var22_22.putAll(var8_8);
                                var22_22.put(var19_19, var23_23);
                                var24_24 = super.n((String)var9_9, var22_22);
                                if (!var24_24) continue;
                                var20_20 /* !! */ .element = var17_17;
                            }
                            var18_18 = var20_20 /* !! */ .element;
                        } else lbl-1000:
                        // 2 sources

                        {
                            var18_18 = super.n((String)var9_9, var8_8);
                        }
                        var13_13 = (int)var5_5.m(var18_18);
                        if (var13_13 == 0) break block39;
                        var9_9 = var0.c();
                        if (var9_9 != null) {
                            var11_11.L$0 = var5_5;
                            var11_11.label = var14_14;
                            if ((var9_9 = var9_9.b((String)var6_6, var7_7, var8_8, var11_11)) == var15_15) {
                                return var15_15;
                            } else {
                                ** GOTO lbl125
                            }
                        }
                        break block40;
                    }
                    var9_9 = (AdPlansHitResponse)var9_9;
                    if (var9_9 != null) break block41;
                }
                var9_9 = var5_5.e();
                break block41;
            }
            var5_5 = var18_18 != false ? var0.k() : var0.l();
            var9_9 = var6_6 = new AdPlansHitResponse(false, (String)var5_5);
        }
        return var9_9;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean n(String string2, Map object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        int n8;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl = TextUtils.isEmpty(string2);
                n8 = 1;
                if (bl) {
                    return n8 != 0;
                }
                try {
                    object5 = Result.Companion;
                    object5 = d;
                    object4 = new h();
                    object3 = new i((Function1)object4);
                    object5 = com.transsion.ad.monopoly.intercept.c.a((ConcurrentHashMap)object5, string2, (Function)object3);
                    object4 = "computeIfAbsent(...)";
                    Intrinsics.g(object5, (String)object4);
                    object5 = (Serializable)object5;
                    object4 = new HashMap(object);
                    object3 = c;
                    boolean bl2 = false;
                    object2 = null;
                    int n9 = 2;
                    object3 = Regex.findAll$default((Regex)object3, string2, 0, n9, null);
                    object3 = object3.iterator();
                    while (bl2 = object3.hasNext()) {
                        object2 = object3.next();
                        object2 = (MatchResult)object2;
                        object2 = object2.a();
                        object2 = object2.get(n8);
                        n9 = ((HashMap)object4).containsKey(object2 = (String)object2) ? 1 : 0;
                        if (n9 != 0) continue;
                        object4.put(object2, null);
                    }
                }
                catch (Throwable throwable2) {
                    break block5;
                }
                object5 = org.mvel2.d.v(object5, (Map)object4);
                object4 = "null cannot be cast to non-null type kotlin.Boolean";
                Intrinsics.f(object5, (String)object4);
                object5 = (Boolean)object5;
                ((Boolean)object5).booleanValue();
                object5 = Result.constructor-impl(object5);
                break block6;
            }
            object4 = Result.Companion;
            object5 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object4 = Result.exceptionOrNull-impl(object5);
        if (object4 == null) {
            return (Boolean)object5;
        }
        object5 = lg.a.a;
        object3 = new StringBuilder();
        object2 = "Eval --> safeEval() --> it = ";
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(object4);
        object4 = " --> rule = ";
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(" --> safeVars = ");
        ((StringBuilder)object3).append(object);
        string2 = ((StringBuilder)object3).toString();
        object = "sampler";
        ((a$a)object5).i((String)object, string2, n8 != 0);
        object5 = Boolean.FALSE;
        return (Boolean)object5;
    }

    private static final Serializable o(String string2) {
        Intrinsics.h(string2, "it");
        return org.mvel2.d.d(string2);
    }

    private static final Serializable p(Function1 function1, Object object) {
        return (Serializable)function1.invoke(object);
    }

    public Object b(String string2, MbAdDbPlans mbAdDbPlans, Map map2, Continuation continuation) {
        return BaseAdSceneCtxExprHandler.i(this, string2, mbAdDbPlans, map2, continuation);
    }

    public abstract String j(String var1, MbAdDbPlans var2, Map var3);

    public abstract String k();

    public abstract String l();

    public abstract boolean m(boolean var1);
}

