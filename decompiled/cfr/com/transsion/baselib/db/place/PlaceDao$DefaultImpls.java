/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import com.transsion.baselib.db.place.PlaceDao;
import com.transsion.baselib.db.place.PlaceDao$insertList$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

public abstract class PlaceDao$DefaultImpls {
    /*
     * Unable to fully structure code
     */
    public static Object a(PlaceDao var0, List var1_1, Continuation var2_2) {
        block7: {
            block8: {
                block4: {
                    block5: {
                        block6: {
                            var3_3 = var2_2 instanceof PlaceDao$insertList$1;
                            if (!var3_3) ** GOTO lbl-1000
                            var4_4 = var2_2;
                            var4_4 = (PlaceDao$insertList$1)var2_2;
                            var5_5 = var4_4.label;
                            var6_6 = -1 << -1;
                            var7_7 = var5_5 & var6_6;
                            if (var7_7 != 0) {
                                var4_4.label = var5_5 -= var6_6;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var4_4 = new PlaceDao$insertList$1((Continuation)var2_2);
                            }
                            var2_2 = var4_4.result;
                            var8_8 = IntrinsicsKt.f();
                            var6_6 = var4_4.label;
                            var7_7 = 2;
                            var9_9 = 1;
                            if (var6_6 == 0) break block4;
                            if (var6_6 == var9_9) break block5;
                            if (var6_6 != var7_7) break block6;
                            ResultKt.b(var2_2);
                            break block7;
                        }
                        var0 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var0;
                    }
                    var1_1 = var0 = var4_4.L$1;
                    var1_1 = (List)var0;
                    var0 = (PlaceDao)var4_4.L$0;
                    ResultKt.b(var2_2);
                    break block8;
                }
                ResultKt.b(var2_2);
                var4_4.L$0 = var0;
                var4_4.L$1 = var1_1;
                var4_4.label = var9_9;
                var2_2 = var0.a(var4_4);
                if (var2_2 == var8_8) {
                    return var8_8;
                }
            }
            var2_2 = null;
            var4_4.L$0 = null;
            var4_4.L$1 = null;
            var4_4.label = var7_7;
            var0 = var0.b((List)var1_1, var4_4);
            if (var0 == var8_8) {
                return var8_8;
            }
        }
        return Unit.a;
    }
}

