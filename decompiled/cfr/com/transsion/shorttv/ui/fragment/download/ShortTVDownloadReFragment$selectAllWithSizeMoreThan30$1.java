/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import com.transsion.shorttv.bean.DownloadItem;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3;
import java.util.List;
import java.util.Map;
import js.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

final class ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Ref$ObjectRef $selectMap;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(ShortTVDownloadReFragment shortTVDownloadReFragment, boolean bl, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        this.$isSelected = bl;
        this.$selectMap = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        boolean bl = this.$isSelected;
        Ref$ObjectRef ref$ObjectRef = this.$selectMap;
        object = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1(shortTVDownloadReFragment, bl, ref$ObjectRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block28: {
            block22: {
                block23: {
                    block24: {
                        block25: {
                            block26: {
                                block27: {
                                    var2_2 = this;
                                    var3_3 = IntrinsicsKt.f();
                                    var4_4 = this.label;
                                    var5_5 = 100;
                                    var7_6 = 5;
                                    var8_7 = 4;
                                    var9_8 = 5.6E-45f;
                                    var10_9 = 3;
                                    var11_10 = 2;
                                    var12_11 = 1;
                                    if (var4_4 == 0) break block22;
                                    if (var4_4 == var12_11) break block23;
                                    if (var4_4 == var11_10) break block24;
                                    if (var4_4 == var10_9) break block25;
                                    if (var4_4 == var8_7) break block26;
                                    if (var4_4 != var7_6) break block27;
                                    ResultKt.b(var1_1);
                                    break block28;
                                }
                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var3_3;
                            }
                            var4_4 = this.I$1;
                            var13_12 = this.I$0;
                            var14_13 = this.J$0;
                            var16_14 = (Ref$IntRef)this.L$0;
                            ResultKt.b(var1_1);
                            var17_15 = var8_7;
                            var18_16 = var9_8;
                            ** GOTO lbl119
                        }
                        var4_4 = this.I$1;
                        var13_12 = this.I$0;
                        var14_13 = this.J$0;
                        var16_14 = (Ref$IntRef)this.L$0;
                        ResultKt.b(var1_1);
                        ** GOTO lbl141
                    }
                    var4_4 = this.I$1;
                    var13_12 = this.I$0;
                    var14_13 = this.J$0;
                    var16_14 = (Ref$IntRef)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl116
                }
                var4_4 = this.I$1;
                var13_12 = this.I$0;
                var14_13 = this.J$0;
                var16_14 = (Ref$IntRef)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl107
            }
            ResultKt.b(var1_1);
            var19_17 = new Ref$IntRef();
            var20_18 = ShortTVDownloadReFragment.J0(this.this$0);
            var21_19 = 0;
            if (var20_18 != null && (var20_18 = var20_18.getData()) != null) {
                var13_12 = var20_18.size();
            } else {
                var13_12 = 0;
                var20_18 = null;
            }
            var22_20 = 0L;
            while (true) {
                block21: {
                    block30: {
                        block29: {
                            var24_21 = 0;
                            var25_22 = null;
                            if (var21_19 >= var13_12) break;
                            var26_23 = ShortTVDownloadReFragment.J0(var2_2.this$0);
                            if (var26_23 != null && (var26_23 = var26_23.getData()) != null) {
                                var26_23 = (d)CollectionsKt.l0((List)var26_23, var21_19);
                            } else {
                                var17_15 = 0;
                                var26_23 = null;
                                var18_16 = 0.0f;
                            }
                            if (var26_23 != null && !(var27_24 = var26_23.c())) {
                                var7_6 = (int)var2_2.$isSelected;
                                var26_23.g((boolean)var7_6);
                                var7_6 = (int)var2_2.$isSelected;
                                if (var7_6 != 0) {
                                    var28_25 = ShortTVDownloadReFragment.I0(var2_2.this$0);
                                    var29_26 = Boxing.d(var21_19);
                                    var30_27 = (var28_25 = (DownloadItem)var28_25.get(var29_26)) != null && (var28_25 = var28_25.getSize()) != null ? var28_25.longValue() : 0L;
                                    var22_20 += var30_27;
                                    var28_25 = Boxing.d(var21_19);
                                    var29_26 = (Map)var2_2.$selectMap.element;
                                    var29_26.put(var28_25, var26_23);
                                } else {
                                    var26_23 = (Map)var2_2.$selectMap.element;
                                    var28_25 = Boxing.d(var21_19);
                                    var26_23.remove(var28_25);
                                }
                            }
                            if ((var17_15 = (var21_19 + 1) % 30) != 0) break block29;
                            var26_23 = y0.c();
                            var29_26 = var2_2.this$0;
                            var28_25 = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$1((ShortTVDownloadReFragment)var29_26, (Ref$IntRef)var19_17, null);
                            var2_2.L$0 = var19_17;
                            var2_2.J$0 = var22_20;
                            var2_2.I$0 = var13_12;
                            var2_2.I$1 = var21_19;
                            var2_2.label = var12_11;
                            var25_22 = i.g((CoroutineContext)var26_23, (Function2)var28_25, var2_2);
                            if (var25_22 == var3_3) {
                                return var3_3;
                            }
                            var16_14 = var19_17;
                            var4_4 = var21_19;
                            var14_13 = var22_20;
lbl107:
                            // 2 sources

                            var2_2.L$0 = var16_14;
                            var2_2.J$0 = var14_13;
                            var2_2.I$0 = var13_12;
                            var2_2.I$1 = var4_4;
                            var2_2.label = var11_10;
                            var25_22 = u0.a(var5_5, var2_2);
                            if (var25_22 == var3_3) {
                                return var3_3;
                            }
lbl116:
                            // 3 sources

                            var16_14.element = var24_21 = var4_4 + 1;
                            var17_15 = 4;
                            var18_16 = 5.6E-45f;
lbl119:
                            // 3 sources

                            while (true) {
                                var21_19 = var4_4;
                                var19_17 = var16_14;
                                var22_20 = var14_13;
                                break block21;
                                break;
                            }
                        }
                        var17_15 = var13_12 + -1;
                        if (var21_19 != var17_15) break block30;
                        var26_23 = y0.c();
                        var29_26 = var2_2.this$0;
                        var28_25 = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$2((ShortTVDownloadReFragment)var29_26, (Ref$IntRef)var19_17, var13_12, null);
                        var2_2.L$0 = var19_17;
                        var2_2.J$0 = var22_20;
                        var2_2.I$0 = var13_12;
                        var2_2.I$1 = var21_19;
                        var2_2.label = var10_9;
                        var25_22 = i.g((CoroutineContext)var26_23, (Function2)var28_25, var2_2);
                        if (var25_22 == var3_3) {
                            return var3_3;
                        }
                        var16_14 = var19_17;
                        var4_4 = var21_19;
                        var14_13 = var22_20;
lbl141:
                        // 2 sources

                        var2_2.L$0 = var16_14;
                        var2_2.J$0 = var14_13;
                        var2_2.I$0 = var13_12;
                        var2_2.I$1 = var4_4;
                        var17_15 = 4;
                        var18_16 = 5.6E-45f;
                        var2_2.label = var17_15;
                        if ((var25_22 = u0.a(var5_5, var2_2)) != var3_3) ** continue;
                        return var3_3;
                    }
                    var17_15 = 4;
                    var18_16 = 5.6E-45f;
                }
                var21_19 += var12_11;
                var8_7 = var17_15;
                var9_8 = var18_16;
                var7_6 = 5;
            }
            var19_17 = var2_2.this$0.h0();
            if (var19_17 != null && (var19_17 = var19_17.q()) != null) {
                var32_28 = var2_2.$selectMap.element;
                var19_17.n(var32_28);
            }
            if ((var19_17 = var2_2.this$0.h0()) != null && (var19_17 = var19_17.r()) != null) {
                var32_28 = Boxing.e(var22_20);
                var19_17.n(var32_28);
            }
            var19_17 = y0.c();
            var33_29 = var2_2.this$0;
            var32_28 = new ShortTVDownloadReFragment$selectAllWithSizeMoreThan30$1$3(var33_29, null);
            var2_2.L$0 = null;
            var2_2.label = var34_30 = 5;
            if ((var19_17 = i.g((CoroutineContext)var19_17, (Function2)var32_28, var2_2)) == var3_3) {
                return var3_3;
            }
        }
        return Unit.a;
    }
}

