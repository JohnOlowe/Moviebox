/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.manager;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.transsion.ad.monopoly.manager.AdPlansAssetsManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.MbAdPlansDto;
import com.transsion.ad.strategy.f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import oi.b;
import oi.b$a;

final class AdPlansAssetsManager$innerCopy$2
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;

    AdPlansAssetsManager$innerCopy$2(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AdPlansAssetsManager$innerCopy$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdPlansAssetsManager$innerCopy$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdPlansAssetsManager$innerCopy$2)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block17: {
            block20: {
                block19: {
                    block18: {
                        block21: {
                            block22: {
                                var2_3 = IntrinsicsKt.f();
                                var3_4 = this.label;
                                var4_5 = 2;
                                var5_6 = 1;
                                if (var3_4 == 0) break block21;
                                if (var3_4 == var5_6) break block22;
                                if (var3_4 != var4_5) {
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var2_3 = (MbAdPlansDto)this.L$0;
                                try {
                                    ResultKt.b(var1_1);
                                    ** GOTO lbl51
                                }
                                finally {
                                    break block17;
                                }
                            }
                            try {
                                ResultKt.b(var1_1);
                                break block18;
                            }
                            catch (Throwable var1_2) {}
                        }
                        ResultKt.b(var1_1);
                        var1_1 = Result.Companion;
                        var1_1 = AdPlansStorageManager.a;
                        this.label = var5_6;
                        var1_1 = var1_1.j(this);
                        if (var1_1 != var2_3) break block18;
                        return var2_3;
                    }
                    var1_1 = (Number)var1_1;
                    var6_8 = var1_1.intValue();
                    if (var6_8 > 0) break block19;
                    var1_1 = ti.f.a;
                    var7_7 = "local_non_ad_plan.json";
                    var3_4 = (int)TextUtils.isEmpty((CharSequence)(var1_1 = var1_1.b((String)var7_7)));
                    if (var3_4 == 0) {
                        var7_7 = MbAdPlansDto.class;
                        var1_1 = o.d((String)var1_1, (Class)var7_7);
                        var1_1 = (MbAdPlansDto)var1_1;
                        var7_7 = AdPlansAssetsManager.b;
                        Intrinsics.e(var1_1);
                        this.L$0 = var1_1 = AdPlansAssetsManager.c((AdPlansAssetsManager)var7_7, (MbAdPlansDto)var1_1);
                        this.label = var4_5;
                        var7_7 = AdPlansAssetsManager.d((AdPlansAssetsManager)var7_7, (MbAdPlansDto)var1_1, this);
                        if (var7_7 == var2_3) {
                            return var2_3;
                        }
                        var2_3 = var1_1;
lbl51:
                        // 2 sources

                        var1_1 = f.a;
                        var1_1 = var1_1.c();
                        var7_7 = "non_ad_plan_version";
                        var8_9 = var2_3.getData();
                        var5_6 = 0;
                        var9_10 = null;
                        if (var8_9 != null) {
                            var8_9 = var8_9.getVersion();
                        } else {
                            var4_5 = 0;
                            var8_9 = null;
                        }
                        var1_1.putString((String)var7_7, (String)var8_9);
                        var10_11 = AdPlansAssetsManager.b;
                        var1_1 = var2_3.getData();
                        if (var1_1 != null && (var1_1 = var1_1.getAdPlans()) != null) {
                            var6_8 = var1_1.size();
                            var1_1 = Boxing.d(var6_8);
                        } else {
                            var6_8 = 0;
                            var1_1 = null;
                        }
                        var2_3 = var2_3.getData();
                        if (var2_3 != null) {
                            var9_10 = var2_3.getAdPlans();
                        }
                        var2_3 = new StringBuilder();
                        var7_7 = "innerCopy() --> success --> adPlans?.size -- ";
                        var2_3.append((String)var7_7);
                        var2_3.append(var1_1);
                        var1_1 = " --> adPlans = ";
                        var2_3.append((String)var1_1);
                        var2_3.append(var9_10);
                        var11_12 = var2_3.toString();
                        var12_13 = 12;
                        var13_14 = 4;
                        b$a.c(var10_11, var13_14, var11_12, null, false, var12_13, null);
                        break block20;
                    } else {
                        var2_3 = AdPlansAssetsManager.b;
                        var8_9 = "innerCopy() --> assets\u6570\u636e -- \u4fdd\u5b58\u6570\u636e\u5e93\u5931\u8d25 -- fail fail fail -- readAssets = null";
                        var13_14 = 12;
                        var11_12 = null;
                        var3_4 = 6;
                        var5_6 = 0;
                        var9_10 = null;
                        var10_11 = null;
                        b$a.c((b)var2_3, var3_4, (String)var8_9, null, false, var13_14, null);
                    }
                    break block20;
                }
                var2_3 = AdPlansAssetsManager.b;
                var8_9 = "innerCopy() --> \u672c\u5730\u5b58\u5728\u975e\u6807\u5e7f\u544a\u8ba1\u5212\uff0c\u4e0d\u9700\u8981\u4eceassets\u4e0b\u8f7d";
                var13_14 = 12;
                var11_12 = null;
                var3_4 = 4;
                var5_6 = 0;
                var9_10 = null;
                var10_11 = null;
                b$a.c((b)var2_3, var3_4, (String)var8_9, null, false, var13_14, null);
            }
            var1_1 = Unit.a;
            return Result.constructor-impl(var1_1);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) {
            return Unit.a;
        }
        var2_3 = AdPlansAssetsManager.b;
        var7_7 = new StringBuilder();
        var7_7.append("innerCopy() --> \u4fdd\u5b58\u672c\u5730\u6570\u636e\u5f02\u5e38 -- error error error --> it = ");
        var7_7.append(var1_1);
        var8_9 = var7_7.toString();
        var13_14 = 12;
        var11_12 = null;
        var3_4 = 6;
        var5_6 = 0;
        var9_10 = null;
        var10_11 = null;
        b$a.c((b)var2_3, var3_4, (String)var8_9, null, false, var13_14, null);
        return Unit.a;
    }
}

