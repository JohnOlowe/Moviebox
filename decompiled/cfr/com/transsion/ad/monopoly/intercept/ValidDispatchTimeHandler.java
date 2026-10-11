/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$a;
import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$b;
import com.transsion.ad.monopoly.intercept.ValidDispatchTimeHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.text.StringsKt;
import ti.p;

public final class ValidDispatchTimeHandler
extends a {
    public static final ValidDispatchTimeHandler$b b;
    private static final ValidDispatchTimeHandler$a c;
    private static final ConcurrentHashMap d;
    private static volatile String e;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(null);
        b = concurrentHashMap;
        concurrentHashMap = new ConcurrentHashMap();
        c = concurrentHashMap;
        d = concurrentHashMap = new ConcurrentHashMap();
        e = "";
    }

    public static final /* synthetic */ String g() {
        return e;
    }

    public static final /* synthetic */ ConcurrentHashMap h() {
        return d;
    }

    public static final /* synthetic */ ValidDispatchTimeHandler$a i() {
        return c;
    }

    public static final /* synthetic */ void j(String string2) {
        e = string2;
    }

    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block38: {
            block37: {
                block29: {
                    block30: {
                        block36: {
                            block34: {
                                block35: {
                                    block27: {
                                        block31: {
                                            block33: {
                                                block32: {
                                                    block28: {
                                                        block23: {
                                                            block24: {
                                                                block25: {
                                                                    block26: {
                                                                        var5_5 = var4_4 instanceof ValidDispatchTimeHandler$doHandle$1;
                                                                        if (!var5_5) ** GOTO lbl-1000
                                                                        var6_6 = var4_4;
                                                                        var6_6 = (ValidDispatchTimeHandler$doHandle$1)var4_4;
                                                                        var7_7 = var6_6.label;
                                                                        var8_8 = -1 << -1;
                                                                        var9_9 = var7_7 & var8_8;
                                                                        if (var9_9 != 0) {
                                                                            var6_6.label = var7_7 -= var8_8;
                                                                        } else lbl-1000:
                                                                        // 2 sources

                                                                        {
                                                                            var6_6 = new ValidDispatchTimeHandler$doHandle$1(this, (Continuation)var4_4);
                                                                        }
                                                                        var4_4 = var6_6.result;
                                                                        var10_10 = IntrinsicsKt.f();
                                                                        var8_8 = var6_6.label;
                                                                        var9_9 = 3;
                                                                        var11_11 = 2;
                                                                        var12_12 = 1;
                                                                        if (var8_8 == 0) break block23;
                                                                        if (var8_8 == var12_12) break block24;
                                                                        if (var8_8 == var11_11) break block25;
                                                                        if (var8_8 != var9_9) break block26;
                                                                        ResultKt.b(var4_4);
                                                                        break block27;
                                                                    }
                                                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                    throw var1_1;
                                                                }
                                                                ResultKt.b(var4_4);
                                                                break block28;
                                                            }
                                                            ResultKt.b(var4_4);
                                                            break block29;
                                                        }
                                                        ResultKt.b(var4_4);
                                                        var13_13 = 0;
                                                        var4_4 = null;
                                                        if (var2_2 != null) {
                                                            var14_14 = var2_2.getDispatchTimeStart();
                                                        } else {
                                                            var8_8 = 0;
                                                            var14_14 = null;
                                                        }
                                                        if (var2_2 != null) {
                                                            var4_4 = var2_2.getDispatchTimeEnd();
                                                        }
                                                        if (var14_14 == null || (var15_15 = StringsKt.q0((CharSequence)var14_14)) || var4_4 == null || (var15_15 = StringsKt.q0((CharSequence)var4_4))) break block30;
                                                        var16_16 = ValidDispatchTimeHandler.b;
                                                        if ((var4_4 = ValidDispatchTimeHandler$b.a(var16_16, (String)var14_14, (String)var4_4)) != null) break block31;
                                                        var4_4 = this.c();
                                                        if (var4_4 != null) {
                                                            var6_6.label = var11_11;
                                                            if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, var3_3, var6_6)) == var10_10) {
                                                                return var10_10;
                                                            } else {
                                                                ** GOTO lbl53
                                                            }
                                                        }
                                                        break block32;
                                                    }
                                                    var4_4 = (AdPlansHitResponse)var4_4;
                                                    if (var4_4 != null) break block33;
                                                }
                                                var4_4 = this.e();
                                            }
                                            return var4_4;
                                        }
                                        var14_14 = (Number)var4_4.getFirst();
                                        var17_17 = var14_14.longValue();
                                        var19_18 = ((Number)var4_4.getSecond()).longValue();
                                        var4_4 = p.a;
                                        var21_19 = var4_4.d();
                                        cfr_temp_0 = var17_17 - var21_19;
                                        var13_13 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                                        if (var13_13 > 0 || (var13_13 = (int)(var21_19 == var19_18 ? 0 : (var21_19 < var19_18 ? -1 : 1))) > 0) break block34;
                                        var4_4 = this.c();
                                        if (var4_4 != null) {
                                            var6_6.label = var9_9;
                                            if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, var3_3, var6_6)) == var10_10) {
                                                return var10_10;
                                            } else {
                                                ** GOTO lbl75
                                            }
                                        }
                                        break block35;
                                    }
                                    var4_4 = (AdPlansHitResponse)var4_4;
                                    if (var4_4 != null) break block36;
                                }
                                var4_4 = this.e();
                                break block36;
                            }
                            var1_1 = null;
                            var2_2 = "\u5f53\u524d\u4e0d\u5728\u5c55\u793a\u65f6\u95f4\u5185--\u65f6\u95f4\u6bb5";
                            var4_4 = new AdPlansHitResponse(false, (String)var2_2);
                        }
                        return var4_4;
                    }
                    var4_4 = this.c();
                    if (var4_4 != null) {
                        var6_6.label = var12_12;
                        if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, var3_3, var6_6)) == var10_10) {
                            return var10_10;
                        } else {
                            ** GOTO lbl95
                        }
                    }
                    break block37;
                }
                var4_4 = (AdPlansHitResponse)var4_4;
                if (var4_4 != null) break block38;
            }
            var4_4 = this.e();
        }
        return var4_4;
    }
}

