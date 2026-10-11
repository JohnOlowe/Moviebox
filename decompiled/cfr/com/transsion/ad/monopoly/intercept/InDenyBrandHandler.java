/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.InDenyBrandHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import ih.b;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

public final class InDenyBrandHandler
extends a {
    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block15: {
            block21: {
                block18: {
                    block19: {
                        block20: {
                            block16: {
                                block17: {
                                    var5_5 = var2_2;
                                    var6_6 = var4_4;
                                    var7_7 = var4_4 instanceof InDenyBrandHandler$doHandle$1;
                                    if (!var7_7) ** GOTO lbl-1000
                                    var8_8 = var4_4;
                                    var8_8 = (InDenyBrandHandler$doHandle$1)var4_4;
                                    var9_9 = var8_8.label;
                                    var10_10 = -1 << -1;
                                    var11_11 = var9_9 & var10_10;
                                    if (var11_11 != 0) {
                                        var8_8.label = var9_9 -= var10_10;
                                    } else lbl-1000:
                                    // 2 sources

                                    {
                                        var8_8 = new InDenyBrandHandler$doHandle$1(this, (Continuation)var6_6);
                                    }
                                    var6_6 = var8_8.result;
                                    var12_12 = IntrinsicsKt.f();
                                    var11_11 = var8_8.label;
                                    var13_13 = 1;
                                    if (var11_11 == 0) break block16;
                                    if (var11_11 != var13_13) break block17;
                                    ResultKt.b(var6_6);
                                    break block18;
                                }
                                var5_5 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var5_5;
                            }
                            ResultKt.b(var6_6);
                            var6_6 = null;
                            if (var5_5 != null) {
                                var14_14 = var2_2.getDenyBrand();
                            } else {
                                var11_11 = 0;
                                var14_14 = null;
                            }
                            var15_15 = var14_14;
                            var15_15 = (Collection)var14_14;
                            if (var15_15 == null || (var16_16 = var15_15.isEmpty())) break block19;
                            var15_15 = new Ref$ObjectRef();
                            var17_17 = bh.a.a.c();
                            var18_18 = "";
                            if (var17_17 != null && (var17_17 = var17_17.getString(var19_19 = "phone_brand", (String)var18_18)) != null) {
                                var18_18 = var17_17;
                            }
                            var15_15.element = var18_18;
                            var20_20 = TextUtils.isEmpty((CharSequence)(var18_18 = (CharSequence)var18_18));
                            if (var20_20) {
                                var15_15.element = var17_17 = b.a.d();
                            }
                            if (!(var20_20 = (var14_14 = (Iterable)var14_14) instanceof Collection)) break block20;
                            var17_17 = var14_14;
                            var17_17 = (Collection)var14_14;
                            var20_20 = var17_17.isEmpty();
                            if (var20_20) break block19;
                        }
                        var14_14 = ((Iterable)var14_14).iterator();
                        while (var20_20 = var14_14.hasNext()) {
                            var17_17 = (String)var14_14.next();
                            var18_18 = Locale.ROOT;
                            var19_19 = var17_17.toLowerCase((Locale)var18_18);
                            var21_21 = "toLowerCase(...)";
                            Intrinsics.g(var19_19, var21_21);
                            var22_22 = ((String)var15_15.element).toLowerCase((Locale)var18_18);
                            Intrinsics.g(var22_22, var21_21);
                            var23_23 = 2;
                            var24_24 = StringsKt.c0(var19_19, var22_22, false, var23_23, null);
                            if (!var24_24) {
                                var19_19 = ((String)var15_15.element).toLowerCase((Locale)var18_18);
                                Intrinsics.g(var19_19, var21_21);
                                var17_17 = var17_17.toLowerCase((Locale)var18_18);
                                Intrinsics.g(var17_17, var21_21);
                                var20_20 = StringsKt.c0(var19_19, (CharSequence)var17_17, false, var23_23, null);
                                if (!var20_20) continue;
                            }
                            var6_6 = "\u5f53\u524d\u624b\u673a\u54c1\u724c\u5728\u9ed1\u540d\u5355\u4e2d";
                            var5_5 = new AdPlansHitResponse(false, (String)var6_6);
                            break block15;
                        }
                    }
                    if ((var6_6 = this.c()) != null) {
                        var8_8.label = var13_13;
                        var14_14 = var1_1;
                        if ((var6_6 = var6_6.b(var1_1, (MbAdDbPlans)var5_5, var3_3, var8_8)) == var12_12) {
                            return var12_12;
                        } else {
                            ** GOTO lbl79
                        }
                    }
                    break block21;
                }
                var5_5 = var6_6;
                var5_5 = (AdPlansHitResponse)var6_6;
                if (var5_5 != null) break block15;
            }
            var5_5 = this.e();
        }
        return var5_5;
    }
}

