/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$1;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2;
import com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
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
import my.c;

final class DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ Ref$ObjectRef $selectMap;
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, boolean bl, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.this$0 = downloadReDetectorShortTVFragment;
        this.$isSelected = bl;
        this.$selectMap = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
        boolean bl = this.$isSelected;
        Ref$ObjectRef ref$ObjectRef = this.$selectMap;
        object = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1(downloadReDetectorShortTVFragment, bl, ref$ObjectRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block27: {
            block21: {
                block22: {
                    block23: {
                        block24: {
                            block25: {
                                block26: {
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
                                    if (var4_4 == 0) break block21;
                                    if (var4_4 == var12_11) break block22;
                                    if (var4_4 == var11_10) break block23;
                                    if (var4_4 == var10_9) break block24;
                                    if (var4_4 == var8_7) break block25;
                                    if (var4_4 != var7_6) break block26;
                                    ResultKt.b(var1_1);
                                    break block27;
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
                            ** GOTO lbl166
                        }
                        var4_4 = this.I$1;
                        var19_17 = this.I$0;
                        var20_18 = this.J$0;
                        var22_19 = (Ref$IntRef)this.L$0;
                        ResultKt.b(var1_1);
                        var13_12 = var19_17;
                        var16_14 = var22_19;
                        var14_13 = var20_18;
                        ** GOTO lbl155
                    }
                    var4_4 = this.I$1;
                    var19_17 = this.I$0;
                    var20_18 = this.J$0;
                    var22_19 = (Ref$IntRef)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl128
                }
                var4_4 = this.I$1;
                var19_17 = this.I$0;
                var20_18 = this.J$0;
                var22_19 = (Ref$IntRef)this.L$0;
                ResultKt.b(var1_1);
                ** GOTO lbl119
            }
            ResultKt.b(var1_1);
            var23_20 = new Ref$IntRef();
            var16_14 = this.this$0;
            var19_17 = DownloadReDetectorShortTVFragment.e1((DownloadReDetectorShortTVFragment)var16_14);
            var13_12 = 0;
            var14_13 = 0L;
            while (true) {
                block29: {
                    block30: {
                        block28: {
                            var24_21 = 0;
                            var25_22 = null;
                            if (var13_12 >= var19_17) break;
                            var26_23 = DownloadReDetectorShortTVFragment.g1(var2_2.this$0);
                            if (var26_23 != null && (var26_23 = var26_23.getData()) != null) {
                                var17_15 = var26_23.size();
                            } else {
                                var17_15 = 0;
                                var18_16 = 0.0f;
                                var26_23 = null;
                            }
                            if (var13_12 < var17_15) {
                                var26_23 = DownloadReDetectorShortTVFragment.g1(var2_2.this$0);
                                if (var26_23 != null && (var26_23 = var26_23.getData()) != null) {
                                    var26_23 = (c)var26_23.get(var13_12);
                                } else {
                                    var17_15 = 0;
                                    var26_23 = null;
                                    var18_16 = 0.0f;
                                }
                                var27_24 = DownloadReDetectorShortTVFragment.k1(var2_2.this$0);
                                var28_25 = Boxing.d(var13_12);
                                var7_6 = (int)var27_24.containsKey(var28_25);
                                if (var7_6 != 0) {
                                    var27_24 = DownloadReDetectorShortTVFragment.k1(var2_2.this$0);
                                    var28_25 = Boxing.d(var13_12);
                                    if (((var27_24 = (DownloadBean)var27_24.get(var28_25)) == null || (var8_7 = (int)var27_24.isUnable()) != var12_11) && var26_23 != null) {
                                        var8_7 = (int)var2_2.$isSelected;
                                        var26_23.g((boolean)var8_7);
                                        var8_7 = (int)var2_2.$isSelected;
                                        if (var8_7 != 0) {
                                            var29_26 = var27_24 != null && (var27_24 = var27_24.getSize()) != null ? var27_24.longValue() : 0L;
                                            var14_13 += var29_26;
                                            var27_24 = Boxing.d(var13_12);
                                            var28_25 = (Map)var2_2.$selectMap.element;
                                            var28_25.put(var27_24, var26_23);
                                        } else {
                                            var26_23 = (Map)var2_2.$selectMap.element;
                                            var27_24 = Boxing.d(var13_12);
                                            var26_23.remove(var27_24);
                                        }
                                    }
                                }
                            }
                            if ((var17_15 = (var13_12 + 1) % 30) != 0) break block28;
                            var26_23 = y0.c();
                            var28_25 = var2_2.this$0;
                            var27_24 = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$1((DownloadReDetectorShortTVFragment)var28_25, (Ref$IntRef)var23_20, null);
                            var2_2.L$0 = var23_20;
                            var2_2.J$0 = var14_13;
                            var2_2.I$0 = var13_12;
                            var2_2.I$1 = var19_17;
                            var2_2.label = var12_11;
                            var25_22 = i.g((CoroutineContext)var26_23, (Function2)var27_24, var2_2);
                            if (var25_22 == var3_3) {
                                return var3_3;
                            }
                            var22_19 = var23_20;
                            var4_4 = var19_17;
                            var19_17 = var13_12;
                            var20_18 = var14_13;
lbl119:
                            // 2 sources

                            var2_2.L$0 = var22_19;
                            var2_2.J$0 = var20_18;
                            var2_2.I$0 = var19_17;
                            var2_2.I$1 = var4_4;
                            var2_2.label = var11_10;
                            var25_22 = u0.a(var5_5, var2_2);
                            if (var25_22 == var3_3) {
                                return var3_3;
                            }
lbl128:
                            // 3 sources

                            var22_19.element = var24_21 = var19_17 + 1;
                            var17_15 = 4;
                            var18_16 = 5.6E-45f;
                            var31_27 = var19_17;
                            var19_17 = var4_4;
                            var23_20 = var22_19;
                            var14_13 = var20_18;
                            var13_12 = var31_27;
                            break block29;
                        }
                        var26_23 = var2_2.this$0;
                        var17_15 = DownloadReDetectorShortTVFragment.e1((DownloadReDetectorShortTVFragment)var26_23) - var12_11;
                        if (var13_12 != var17_15) break block30;
                        var26_23 = y0.c();
                        var28_25 = var2_2.this$0;
                        var27_24 = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$2((DownloadReDetectorShortTVFragment)var28_25, (Ref$IntRef)var23_20, null);
                        var2_2.L$0 = var23_20;
                        var2_2.J$0 = var14_13;
                        var2_2.I$0 = var13_12;
                        var2_2.I$1 = var19_17;
                        var2_2.label = var10_9;
                        var25_22 = i.g((CoroutineContext)var26_23, (Function2)var27_24, var2_2);
                        if (var25_22 == var3_3) {
                            return var3_3;
                        }
                        var31_27 = var19_17;
                        var16_14 = var23_20;
                        var4_4 = var19_17;
lbl155:
                        // 2 sources

                        var2_2.L$0 = var16_14;
                        var2_2.J$0 = var14_13;
                        var2_2.I$0 = var13_12;
                        var2_2.I$1 = var4_4;
                        var17_15 = 4;
                        var18_16 = 5.6E-45f;
                        var2_2.label = var17_15;
                        var25_22 = u0.a(var5_5, var2_2);
                        if (var25_22 == var3_3) {
                            return var3_3;
                        }
lbl166:
                        // 3 sources

                        var19_17 = var4_4;
                        var23_20 = var16_14;
                        break block29;
                    }
                    var17_15 = 4;
                    var18_16 = 5.6E-45f;
                }
                var13_12 += var12_11;
                var8_7 = var17_15;
                var9_8 = var18_16;
                var7_6 = 5;
            }
            var23_20 = var2_2.this$0.s0();
            if (var23_20 != null && (var23_20 = var23_20.F()) != null) {
                var32_28 = var2_2.$selectMap.element;
                var23_20.n(var32_28);
            }
            if ((var23_20 = var2_2.this$0.s0()) != null && (var23_20 = var23_20.G()) != null) {
                var32_28 = Boxing.e(var14_13);
                var23_20.n(var32_28);
            }
            var23_20 = y0.c();
            var33_29 = var2_2.this$0;
            var32_28 = new DownloadReDetectorShortTVFragment$selectAllWithSizeMoreThan30$1$3(var33_29, null);
            var2_2.L$0 = null;
            var2_2.label = var34_30 = 5;
            if ((var23_20 = i.g((CoroutineContext)var23_20, (Function2)var32_28, var2_2)) == var3_3) {
                return var3_3;
            }
        }
        return Unit.a;
    }
}

