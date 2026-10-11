/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import android.os.SystemClock;
import com.transsion.member.promotion.SkuPromotionRepository$a;
import com.transsion.member.promotion.SkuPromotionRepository$b;
import com.transsion.member.promotion.SkuPromotionRepository$getPromotion$1;
import com.transsion.member.promotion.SkuPromotionRepository$getPromotion$3$promotion$1;
import com.transsion.member.promotion.w;
import com.transsion.member.promotion.x;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.sync.a;
import kotlinx.coroutines.sync.g;
import kotlinx.coroutines.y0;
import zg.c;

public final class SkuPromotionRepository {
    private static final SkuPromotionRepository$b b;
    public static final int c;
    private static final a d;
    private static volatile SkuPromotionRepository$a e;
    private final Lazy a;

    static {
        SkuPromotionRepository$b skuPromotionRepository$b;
        b = skuPromotionRepository$b = new SkuPromotionRepository$b(null);
        c = 8;
        d = g.b(false, 1, null);
    }

    public SkuPromotionRepository() {
        Object object = new w();
        this.a = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ vm.a a() {
        return SkuPromotionRepository.f();
    }

    public static final /* synthetic */ vm.a b(SkuPromotionRepository skuPromotionRepository) {
        return skuPromotionRepository.c();
    }

    private final vm.a c() {
        return (vm.a)this.a.getValue();
    }

    private final SkuPromotionDto e(String string2, long l8) {
        long l9;
        long l10;
        SkuPromotionRepository$a skuPromotionRepository$a = e;
        SkuPromotionDto skuPromotionDto = null;
        if (skuPromotionRepository$a == null) {
            return null;
        }
        long l11 = skuPromotionRepository$a.a();
        l8 -= l11;
        String string3 = skuPromotionRepository$a.b();
        int n8 = Intrinsics.c(string3, string2);
        if (n8 != 0 && (n8 = (l10 = (l11 = 0L) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0 && (n8 = (int)((l9 = l8 - (l11 = 600000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1))) < 0) {
            skuPromotionDto = skuPromotionRepository$a.c();
        }
        return skuPromotionDto;
    }

    private static final vm.a f() {
        return (vm.a)zg.c.e.a().h(vm.a.class);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object d(Continuation var1_1) {
        block18: {
            block19: {
                block20: {
                    block23: {
                        block21: {
                            block22: {
                                var2_5 = var1_1 instanceof SkuPromotionRepository$getPromotion$1;
                                if (!var2_5) ** GOTO lbl-1000
                                var3_6 = var1_1;
                                var3_6 = (SkuPromotionRepository$getPromotion$1)var1_1;
                                var4_7 = var3_6.label;
                                var5_8 = -1 << -1;
                                var6_9 = var4_7 & var5_8;
                                if (var6_9 != 0) {
                                    var3_6.label = var4_7 -= var5_8;
                                } else lbl-1000:
                                // 2 sources

                                {
                                    var3_6 = new SkuPromotionRepository$getPromotion$1(this, (Continuation)var1_1);
                                }
                                var1_1 = var3_6.result;
                                var7_10 = IntrinsicsKt.f();
                                var5_8 = var3_6.label;
                                var6_9 = 2;
                                var8_11 = 1;
                                if (var5_8 == 0) break block21;
                                if (var5_8 == var8_11) break block22;
                                if (var5_8 != var6_9) {
                                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    throw var1_1;
                                }
                                var7_10 = (a)var3_6.L$1;
                                var3_6 = (String)var3_6.L$0;
                                try {
                                    ResultKt.b(var1_1);
                                    ** GOTO lbl-1000
                                }
                                catch (Throwable var1_2) {
                                    break block18;
                                }
                            }
                            var9_12 = (a)var3_6.L$1;
                            var10_13 = (String)var3_6.L$0;
                            ResultKt.b(var1_1);
                            var1_1 = var10_13;
                            break block23;
                        }
                        ResultKt.b(var1_1);
                        var1_1 = vg.a.a.a();
                        var11_14 = SystemClock.elapsedRealtime();
                        var9_12 = this.e((String)var1_1, var11_14);
                        if (var9_12 != null) {
                            return var9_12;
                        }
                        var9_12 = SkuPromotionRepository.d;
                        var3_6.L$0 = var1_1;
                        var3_6.L$1 = var9_12;
                        var3_6.label = var8_11;
                        var10_13 = var9_12.h(null, (Continuation)var3_6);
                        if (var10_13 == var7_10) {
                            return var7_10;
                        }
                    }
                    try {
                        var11_14 = SystemClock.elapsedRealtime();
                        var10_13 = this.e((String)var1_1, var11_14);
                        if (var10_13 != null) break block19;
                        var10_13 = x.a;
                        var13_15 = var10_13.b();
                        if (!var13_15) break block20;
                        var10_13 = var3_6 = var10_13.a();
                        var7_10 = var9_12;
                        ** GOTO lbl77
                    }
                    catch (Throwable var1_3) {
                        var7_10 = var9_12;
                        break block18;
                    }
                }
                var10_13 = y0.b();
                var14_16 = new SkuPromotionRepository$getPromotion$3$promotion$1(this, (String)var1_1, null);
                var3_6.L$0 = var1_1;
                var3_6.L$1 = var9_12;
                var3_6.label = var6_9;
                if ((var3_6 = i.g((CoroutineContext)var10_13, var14_16, (Continuation)var3_6)) == var7_10) {
                    return var7_10;
                }
                var7_10 = var9_12;
                var15_17 = var3_6;
                var3_6 = var1_1;
                var1_1 = var15_17;
lbl-1000:
                // 2 sources

                {
                    var10_13 = (SkuPromotionDto)var1_1;
                    var1_1 = var3_6;
lbl77:
                    // 2 sources

                    if (var10_13 != null) {
                        var3_6 = var10_13.getItems();
                        if ((var3_6 = (Collection)var3_6) != null && !(var2_5 = var3_6.isEmpty())) {
                            var8_11 = 0;
                            var16_18 = null;
                        }
                        if (var8_11 == 0) {
                            var3_6 = var10_13;
                        } else {
                            var2_5 = false;
                            var3_6 = null;
                        }
                        if (var3_6 != null) {
                            var9_12 = var3_6.getItems();
                            if (var9_12 != null) {
                                var9_12 = (Iterable)var9_12;
                                var9_12 = var9_12.iterator();
                                while ((var6_9 = (int)var9_12.hasNext()) != 0) {
                                    var17_19 = var9_12.next();
                                    var17_19 = (SkuPromotionItem)var17_19;
                                    var16_18 = var3_6.getMarketingActivityId();
                                    var17_19.setMarketingActivityId(var16_18);
                                }
                            }
                            var18_20 = SystemClock.elapsedRealtime();
                            var9_12 = new Object((String)var1_1, (SkuPromotionDto)var3_6, var18_20);
                            SkuPromotionRepository.e = var9_12;
                        }
                    }
                    var9_12 = var7_10;
                }
            }
            var9_12.unlock(null);
            return var10_13;
        }
        var7_10.unlock(null);
        throw var1_4;
    }
}

