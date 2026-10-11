/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.intercept;

import android.text.TextUtils;
import com.transsion.ad.db.mcc.LocalMcc;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$doHandle$1;
import com.transsion.ad.monopoly.intercept.CountryInWhitelistHandler$isCountryInWhitelist$1;
import com.transsion.ad.monopoly.intercept.a;
import com.transsion.ad.monopoly.model.AdPlansHitResponse;
import com.transsion.ad.strategy.NationalInformationManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

public final class CountryInWhitelistHandler
extends a {
    public static final /* synthetic */ Object g(CountryInWhitelistHandler countryInWhitelistHandler, List list2, String string2, Continuation continuation) {
        return countryInWhitelistHandler.h(list2, string2, continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object h(List var1_1, String var2_2, Continuation var3_3) {
        block15: {
            block14: {
                var4_4 = var3_3 instanceof CountryInWhitelistHandler$isCountryInWhitelist$1;
                if (!var4_4) ** GOTO lbl-1000
                var5_5 = var3_3;
                var5_5 = (CountryInWhitelistHandler$isCountryInWhitelist$1)var3_3;
                var6_6 = var5_5.label;
                var7_7 = -1 << -1;
                var8_8 = var6_6 & var7_7;
                if (var8_8) {
                    var5_5.label = var6_6 -= var7_7;
                } else lbl-1000:
                // 2 sources

                {
                    var5_5 = new CountryInWhitelistHandler$isCountryInWhitelist$1(this, (Continuation)var3_3);
                }
                var3_3 = var5_5.result;
                var9_9 = IntrinsicsKt.f();
                var7_7 = var5_5.label;
                var8_8 = 1;
                if (var7_7 != 0) {
                    if (var7_7 == var8_8) {
                        var1_1 = (Iterator)var5_5.L$2;
                        var2_2 = (List)var5_5.L$1;
                        var10_10 = (String)var5_5.L$0;
                        ResultKt.b(var3_3);
                        var11_11 = var5_5;
                        var5_5 = var2_2;
                        var2_2 = var10_10;
lbl25:
                        // 2 sources

                        while (true) {
                            var10_10 = var11_11;
                            break block14;
                            break;
                        }
                    }
                    var1_1 = new Iterator<E>("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                ResultKt.b(var3_3);
                var3_3 = new ArrayList();
                var1_1 = ((Iterable)var1_1).iterator();
lbl33:
                // 2 sources

                while ((var7_7 = (int)var1_1.hasNext()) != 0) {
                    var10_10 = (String)var1_1.next();
                    var12_12 = NationalInformationManager.a;
                    var13_13 = Locale.ROOT;
                    var10_10 = var10_10.toLowerCase((Locale)var13_13);
                    var13_13 = "toLowerCase(...)";
                    Intrinsics.g(var10_10, (String)var13_13);
                    var5_5.L$0 = var2_2;
                    var5_5.L$1 = var3_3;
                    var5_5.L$2 = var1_1;
                    var5_5.label = var8_8;
                    var10_10 = var12_12.g((String)var10_10, (Continuation)var5_5);
                    if (var10_10 == var9_9) {
                        return var9_9;
                    }
                    var11_11 = var5_5;
                    var5_5 = var3_3;
                    var3_3 = var10_10;
                    ** continue;
lbl51:
                    // 1 sources

                    ** GOTO lbl25
                }
                break block15;
            }
            var3_3 = (List)var3_3;
            if (var3_3 != null) {
                var3_3 = (Collection)var3_3;
                var5_5.addAll(var3_3);
            }
            var3_3 = var5_5;
            var5_5 = var10_10;
            ** GOTO lbl33
        }
        var1_1 = NationalInformationManager.a.e();
        var4_4 = TextUtils.isEmpty((CharSequence)var1_1);
        var9_9 = "toUpperCase(...)";
        if (var4_4) {
            var3_3 = (Iterable)var3_3;
            var1_1 = var3_3.iterator();
            while (var14_14 = var1_1.hasNext()) {
                var3_3 = ((LocalMcc)var1_1.next()).getIso();
                var5_5 = Locale.ROOT;
                var3_3 = var3_3.toUpperCase((Locale)var5_5);
                Intrinsics.g(var3_3, (String)var9_9);
                if (var2_2 != null) {
                    var5_5 = var2_2.toUpperCase((Locale)var5_5);
                    Intrinsics.g(var5_5, (String)var9_9);
                } else {
                    var4_4 = false;
                    var5_5 = null;
                }
                if (!(var14_14 = TextUtils.equals((CharSequence)var3_3, (CharSequence)var5_5))) continue;
                return Boxing.a((boolean)var8_8);
            }
        } else {
            var3_3 = (Iterable)var3_3;
            var2_2 = var3_3.iterator();
            while (var14_15 = var2_2.hasNext()) {
                var3_3 = ((LocalMcc)var2_2.next()).getMcc();
                var5_5 = Locale.ROOT;
                var3_3 = var3_3.toUpperCase((Locale)var5_5);
                Intrinsics.g(var3_3, (String)var9_9);
                var5_5 = var1_1.toUpperCase((Locale)var5_5);
                Intrinsics.g(var5_5, (String)var9_9);
                var14_15 = TextUtils.equals((CharSequence)var3_3, (CharSequence)var5_5);
                if (!var14_15) continue;
                return Boxing.a((boolean)var8_8);
            }
        }
        return Boxing.a(false);
    }

    /*
     * Unable to fully structure code
     */
    public Object b(String var1_1, MbAdDbPlans var2_2, Map var3_3, Continuation var4_4) {
        block16: {
            block14: {
                block15: {
                    block11: {
                        block13: {
                            block12: {
                                block8: {
                                    block9: {
                                        block10: {
                                            var5_5 = var4_4 instanceof CountryInWhitelistHandler$doHandle$1;
                                            if (!var5_5) ** GOTO lbl-1000
                                            var6_6 = var4_4;
                                            var6_6 = (CountryInWhitelistHandler$doHandle$1)var4_4;
                                            var7_7 = var6_6.label;
                                            var8_8 = -1 << -1;
                                            var9_9 = var7_7 & var8_8;
                                            if (var9_9 != 0) {
                                                var6_6.label = var7_7 -= var8_8;
                                            } else lbl-1000:
                                            // 2 sources

                                            {
                                                var6_6 = new CountryInWhitelistHandler$doHandle$1(this, (Continuation)var4_4);
                                            }
                                            var4_4 = var6_6.result;
                                            var10_10 = IntrinsicsKt.f();
                                            var8_8 = var6_6.label;
                                            var9_9 = 2;
                                            var11_11 = 1;
                                            if (var8_8 == 0) break block8;
                                            if (var8_8 == var11_11) break block9;
                                            if (var8_8 != var9_9) break block10;
                                            ResultKt.b(var4_4);
                                            break block11;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    var3_3 = var1_1 = var6_6.L$2;
                                    var3_3 = (Map)var1_1;
                                    var2_2 = var1_1 = var6_6.L$1;
                                    var2_2 = (MbAdDbPlans)var1_1;
                                    var1_1 = (String)var6_6.L$0;
                                    ResultKt.b(var4_4);
                                    break block12;
                                }
                                ResultKt.b(var4_4);
                                var4_4 = var2_2 != null ? var2_2.getCountry() : null;
                                var12_12 = var4_4;
                                var12_12 = (Collection)var4_4;
                                if (var12_12 != null && (var8_8 = (int)var12_12.isEmpty()) == 0) {
                                    var12_12 = var2_2.getCountryCode();
                                    var6_6.L$0 = var1_1;
                                    var6_6.L$1 = var2_2;
                                    var6_6.L$2 = var3_3;
                                    var6_6.label = var11_11;
                                    if ((var4_4 = this.h((List)var4_4, (String)var12_12, var6_6)) == var10_10) {
                                        return var10_10;
                                    } else {
                                        ** GOTO lbl47
                                    }
                                }
                                break block13;
                            }
                            var4_4 = (Boolean)var4_4;
                            var11_11 = (int)var4_4.booleanValue();
                        }
                        if (var11_11 == 0) break block14;
                        var4_4 = this.c();
                        if (var4_4 != null) {
                            var6_6.L$0 = null;
                            var6_6.L$1 = null;
                            var6_6.L$2 = null;
                            var6_6.label = var9_9;
                            if ((var4_4 = var4_4.b((String)var1_1, (MbAdDbPlans)var2_2, (Map)var3_3, var6_6)) == var10_10) {
                                return var10_10;
                            } else {
                                ** GOTO lbl61
                            }
                        }
                        break block15;
                    }
                    var4_4 = (AdPlansHitResponse)var4_4;
                    if (var4_4 != null) break block16;
                }
                var4_4 = this.e();
                break block16;
            }
            var1_1 = null;
            var2_2 = "\u5f53\u524d\u56fd\u5bb6\u4e0d\u5728\u767d\u540d\u5355\u4e2d";
            var4_4 = new AdPlansHitResponse(false, (String)var2_2);
        }
        return var4_4;
    }
}

