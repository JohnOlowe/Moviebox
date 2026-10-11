/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$a;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$a$a;
import com.transsion.ad.monopoly.intercept.ShowOnNetworkStateHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

public final class ShowOnNetworkStateHandler
extends a {
    public static final ShowOnNetworkStateHandler$a b;
    private static volatile ShowOnNetworkStateHandler$a$a c;

    static {
        ShowOnNetworkStateHandler$a showOnNetworkStateHandler$a;
        b = showOnNetworkStateHandler$a = new ShowOnNetworkStateHandler$a(null);
    }

    public static final /* synthetic */ ShowOnNetworkStateHandler$a$a g() {
        return c;
    }

    public static final /* synthetic */ void h(ShowOnNetworkStateHandler$a$a showOnNetworkStateHandler$a$a) {
        c = showOnNetworkStateHandler$a$a;
    }

    private final Boolean i(MbAdDbPlans object) {
        if (object != null && (object = ((MbAdDbPlans)object).getExtraConfig()) != null) {
            Object object2;
            try {
                object2 = new JSONObject((String)object);
                object = "network";
            }
            catch (Exception exception) {}
            object = ((JSONObject)object2).getString((String)object);
            Intrinsics.e(object);
            object2 = Locale.ROOT;
            object = ((String)object).toLowerCase((Locale)object2);
            object2 = "toLowerCase(...)";
            Intrinsics.g(object, (String)object2);
            object2 = "on";
            boolean bl = Intrinsics.c(object, object2);
            return bl;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block15: {
            block16: {
                block12: {
                    block14: {
                        block13: {
                            block9: {
                                block10: {
                                    block11: {
                                        var5_5 = var4_4 instanceof ShowOnNetworkStateHandler$doHandle$1;
                                        if (!var5_5) ** GOTO lbl-1000
                                        var6_6 = var4_4;
                                        var6_6 = (ShowOnNetworkStateHandler$doHandle$1)var4_4;
                                        var7_7 = var6_6.label;
                                        var8_8 = -1 << -1;
                                        var9_9 = var7_7 & var8_8;
                                        if (var9_9 != 0) {
                                            var6_6.label = var7_7 -= var8_8;
                                        } else lbl-1000:
                                        // 2 sources

                                        {
                                            var6_6 = new ShowOnNetworkStateHandler$doHandle$1(this, (Continuation)var4_4);
                                        }
                                        var4_4 = var6_6.result;
                                        var10_10 = IntrinsicsKt.f();
                                        var8_8 = var6_6.label;
                                        var9_9 = 2;
                                        var11_11 = 1;
                                        if (var8_8 == 0) break block9;
                                        if (var8_8 == var11_11) break block10;
                                        if (var8_8 != var9_9) break block11;
                                        ResultKt.b(var4_4);
                                        break block12;
                                    }
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var1_1 = (Boolean)var6_6.L$3;
                                var3_3 = var2_2 = var6_6.L$2;
                                var3_3 = (Map)var2_2;
                                var2_2 = (MbAdDbPlans)var6_6.L$1;
                                var12_12 = (String)var6_6.L$0;
                                ResultKt.b(var4_4);
                                break block13;
                            }
                            ResultKt.b(var4_4);
                            var4_4 = this.i((MbAdDbPlans)var2_2);
                            var12_12 = ShowOnNetworkStateHandler.b;
                            var6_6.L$0 = var1_1;
                            var6_6.L$1 = var2_2;
                            var6_6.L$2 = var3_3;
                            var6_6.L$3 = var4_4;
                            var6_6.label = var11_11;
                            var12_12 = ShowOnNetworkStateHandler$a.a((ShowOnNetworkStateHandler$a)var12_12, (Continuation)var6_6);
                            if (var12_12 == var10_10) {
                                return var10_10;
                            }
                            var13_13 = var12_12;
                            var12_12 = var1_1;
                            var1_1 = var4_4;
                            var4_4 = var13_13;
                        }
                        var4_4 = (Boolean)var4_4;
                        var14_14 = var4_4.booleanValue();
                        if (var14_14 != false ? var1_1 == null || (var11_11 = Intrinsics.c(var1_1, var15_15 = Boxing.a((boolean)var11_11))) != 0 : var1_1 == null || (var11_11 = Intrinsics.c(var1_1, var15_16 = Boxing.a(false))) != 0) break block14;
                        var3_3 = new StringBuilder();
                        var6_6 = "\u5f53\u524d\u7f51\u7edc\u72b6\u6001 = ";
                        var3_3.append((String)var6_6);
                        var3_3.append(var14_14);
                        var4_4 = " -- isShowOnNetwork = ";
                        var3_3.append((String)var4_4);
                        var3_3.append(var1_1);
                        var1_1 = var3_3.toString();
                        var2_2 = new AdPlansHitResponse(false, (String)var1_1);
                        break block15;
                    }
                    var1_1 = this.c();
                    if (var1_1 != null) {
                        var14_14 = false;
                        var6_6.L$0 = null;
                        var6_6.L$1 = null;
                        var6_6.L$2 = null;
                        var6_6.L$3 = null;
                        var6_6.label = var9_9;
                        var4_4 = var1_1.b((String)var12_12, (MbAdDbPlans)var2_2, (Map)var3_3, (Continuation)var6_6);
                        if (var4_4 == var10_10) {
                            return var10_10;
                        } else {
                            ** GOTO lbl80
                        }
                    }
                    break block16;
                }
                var2_2 = var4_4;
                var2_2 = (AdPlansHitResponse)var4_4;
                if (var2_2 != null) break block15;
            }
            var2_2 = this.e();
        }
        return var2_2;
    }
}

