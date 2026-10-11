/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$1;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2;
import com.transsnet.downloader.fragment.DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2;
import java.util.Iterator;
import java.util.List;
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
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

final class DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $data;
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ int $size;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ DownloadReDetectorGroupFragment this$0;

    DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(List list2, DownloadReDetectorGroupFragment downloadReDetectorGroupFragment, boolean bl, int n8, Continuation continuation) {
        this.$data = list2;
        this.this$0 = downloadReDetectorGroupFragment;
        this.$isSelected = bl;
        this.$size = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$data;
        DownloadReDetectorGroupFragment downloadReDetectorGroupFragment = this.this$0;
        boolean bl = this.$isSelected;
        int n8 = this.$size;
        object = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1(list2, downloadReDetectorGroupFragment, bl, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block19: {
            block13: {
                block14: {
                    block15: {
                        block16: {
                            block17: {
                                block18: {
                                    var2_2 = this;
                                    var3_3 = IntrinsicsKt.f();
                                    var4_4 = this.label;
                                    var5_5 = 5;
                                    var6_6 = 4;
                                    var7_7 = 5.6E-45f;
                                    var8_8 = 3;
                                    var9_9 = 4.2E-45f;
                                    var10_10 = 2;
                                    var11_11 = 1;
                                    if (var4_4 == 0) break block13;
                                    if (var4_4 == var11_11) break block14;
                                    if (var4_4 == var10_10) break block15;
                                    if (var4_4 == var8_8) break block16;
                                    if (var4_4 == var6_6) break block17;
                                    if (var4_4 != var5_5) break block18;
                                    ResultKt.b(var1_1);
                                    break block19;
                                }
                                var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var3_3;
                            }
                            var4_4 = this.I$1;
                            var12_12 = this.I$0;
                            var13_13 = (int)this.Z$0;
                            var14_14 = (Iterator)this.L$3;
                            var15_15 = (DownloadReDetectorGroupFragment)this.L$2;
                            var16_16 = (Ref$IntRef)this.L$1;
                            var17_17 = (Ref$LongRef)this.L$0;
                            ResultKt.b(var1_1);
                            var18_18 = var6_6;
                            var19_19 = var7_7;
                            var20_20 = var16_16;
                            var21_21 = var8_8;
                            var22_22 = var9_9;
                            var23_23 = 100;
                            ** GOTO lbl203
                        }
                        var4_4 = this.I$1;
                        var12_12 = this.I$0;
                        var13_13 = (int)this.Z$0;
                        var14_14 = (Iterator)this.L$3;
                        var15_15 = (DownloadReDetectorGroupFragment)this.L$2;
                        var16_16 = (Ref$IntRef)this.L$1;
                        var17_17 = (Ref$LongRef)this.L$0;
                        ResultKt.b(var1_1);
                        var20_20 = var16_16;
                        var21_21 = var8_8;
                        var22_22 = var9_9;
                        ** GOTO lbl188
                    }
                    var4_4 = this.I$2;
                    var12_12 = this.I$1;
                    var13_13 = this.I$0;
                    var25_24 = this.Z$0;
                    var15_15 = (Iterator)this.L$3;
                    var16_16 = (DownloadReDetectorGroupFragment)this.L$2;
                    var17_17 = (Ref$IntRef)this.L$1;
                    var20_20 = (Ref$LongRef)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl152
                }
                var4_4 = this.I$2;
                var5_5 = this.I$1;
                var12_12 = this.I$0;
                var13_13 = (int)this.Z$0;
                var14_14 = (Iterator)this.L$3;
                var15_15 = (DownloadReDetectorGroupFragment)this.L$2;
                var16_16 = (Ref$IntRef)this.L$1;
                var17_17 = (Ref$LongRef)this.L$0;
                ResultKt.b(var1_1);
                var26_25 = var12_12;
                var12_12 = var5_5;
                var20_20 = var17_17;
                var17_17 = var16_16;
                var16_16 = var15_15;
                var15_15 = var14_14;
                var25_24 = var13_13;
                var13_13 = var26_25;
                ** GOTO lbl138
            }
            ResultKt.b(var1_1);
            var27_26 = new Ref$LongRef();
            var20_20 = new Ref$IntRef();
            var28_27 = this.$data;
            var13_13 = (int)this.$isSelected;
            var14_14 = this.this$0;
            var29_28 = this.$size;
            var28_27 = var28_27.iterator();
            var21_21 = 0;
            var22_22 = 0.0f;
            var16_16 = null;
            while (true) {
                block21: {
                    block22: {
                        block20: {
                            var30_29 = var28_27.hasNext();
                            var6_6 = 0;
                            var7_7 = 0.0f;
                            var31_30 = null;
                            if (!var30_29) break;
                            var17_17 = var28_27.next();
                            var8_8 = var21_21 + 1;
                            if (var21_21 < 0) {
                                CollectionsKt.u();
                            }
                            var17_17 = (DownloadBean)var17_17;
                            var17_17.setCheck((boolean)var13_13);
                            var32_31 = var14_14.k1();
                            if (var32_31 && !(var32_31 = var17_17.isUnable())) {
                                var33_32 = var27_26.element;
                                var35_33 = var17_17.getSize();
                                var36_34 = var35_33 != null ? var35_33 : 0L;
                                var27_26.element = var33_32 += var36_34;
                                var38_35 = DownloadReDetectorGroupFragment.R0((DownloadReDetectorGroupFragment)var14_14);
                                if (var38_35 != null && (var38_35 = var38_35.F1()) != null) {
                                    var18_18 = (int)var38_35.add(var17_17);
                                    Boxing.a((boolean)var18_18);
                                }
                            }
                            if ((var18_18 = var8_8 % 30) != 0) break block20;
                            var38_35 = y0.c();
                            var39_36 = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$1((DownloadReDetectorGroupFragment)var14_14, (Ref$IntRef)var20_20, null);
                            var2_2.L$0 = var27_26;
                            var2_2.L$1 = var20_20;
                            var2_2.L$2 = var14_14;
                            var2_2.L$3 = var28_27;
                            var2_2.Z$0 = var13_13;
                            var2_2.I$0 = var29_28;
                            var2_2.I$1 = var8_8;
                            var2_2.I$2 = var21_21;
                            var2_2.label = var11_11;
                            if ((var38_35 = i.g((CoroutineContext)var38_35, (Function2)var39_36, var2_2)) == var3_3) {
                                return var3_3;
                            }
                            var17_17 = var20_20;
                            var20_20 = var27_26;
                            var4_4 = var21_21;
                            var16_16 = var14_14;
                            var25_24 = var13_13;
                            var13_13 = var29_28;
                            var15_15 = var28_27;
                            var12_12 = var8_8;
lbl138:
                            // 2 sources

                            var2_2.L$0 = var20_20;
                            var2_2.L$1 = var17_17;
                            var2_2.L$2 = var16_16;
                            var2_2.L$3 = var15_15;
                            var2_2.Z$0 = var25_24;
                            var2_2.I$0 = var13_13;
                            var2_2.I$1 = var12_12;
                            var2_2.I$2 = var4_4;
                            var2_2.label = var10_10;
                            var33_32 = 100;
                            var31_30 = u0.a(var33_32, var2_2);
                            if (var31_30 == var3_3) {
                                return var3_3;
                            }
lbl152:
                            // 3 sources

                            var17_17.element = var4_4 += var11_11;
                            var27_26 = var20_20;
                            var8_8 = var12_12;
                            var28_27 = var15_15;
                            var20_20 = var17_17;
                            var18_18 = 4;
                            var19_19 = 5.6E-45f;
                            var29_28 = var13_13;
                            var13_13 = var25_24;
                            var14_14 = var16_16;
                            var21_21 = 3;
                            var22_22 = 4.2E-45f;
                            break block21;
                        }
                        var18_18 = var29_28 + -1;
                        if (var21_21 != var18_18) break block22;
                        var38_35 = y0.c();
                        var39_36 = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$1$2((DownloadReDetectorGroupFragment)var14_14, (Ref$IntRef)var20_20, var29_28, null);
                        var2_2.L$0 = var27_26;
                        var2_2.L$1 = var20_20;
                        var2_2.L$2 = var14_14;
                        var2_2.L$3 = var28_27;
                        var2_2.Z$0 = var13_13;
                        var2_2.I$0 = var29_28;
                        var2_2.I$1 = var8_8;
                        var21_21 = 3;
                        var22_22 = 4.2E-45f;
                        var2_2.label = var21_21;
                        if ((var38_35 = i.g((CoroutineContext)var38_35, (Function2)var39_36, var2_2)) == var3_3) {
                            return var3_3;
                        }
                        var17_17 = var27_26;
                        var4_4 = var8_8;
                        var40_37 = var14_14;
                        var14_14 = var28_27;
                        var12_12 = var29_28;
                        var15_15 = var40_37;
lbl188:
                        // 2 sources

                        var2_2.L$0 = var17_17;
                        var2_2.L$1 = var20_20;
                        var2_2.L$2 = var15_15;
                        var2_2.L$3 = var14_14;
                        var2_2.Z$0 = var13_13;
                        var2_2.I$0 = var12_12;
                        var2_2.I$1 = var4_4;
                        var18_18 = 4;
                        var19_19 = 5.6E-45f;
                        var2_2.label = var18_18;
                        var23_23 = 100;
                        var39_36 = u0.a(var23_23, var2_2);
                        if (var39_36 == var3_3) {
                            return var3_3;
                        }
lbl203:
                        // 3 sources

                        var8_8 = var4_4;
                        var27_26 = var17_17;
                        var40_37 = var15_15;
                        var29_28 = var12_12;
                        var28_27 = var14_14;
                        var14_14 = var15_15;
                        break block21;
                    }
                    var18_18 = 4;
                    var19_19 = 5.6E-45f;
                    var21_21 = 3;
                    var22_22 = 4.2E-45f;
                }
                var6_6 = var18_18;
                var7_7 = var19_19;
                var26_25 = var21_21;
                var21_21 = var8_8;
                var8_8 = var26_25;
                var9_9 = var22_22;
            }
            var38_35 = var2_2.this$0;
            var41_38 = var27_26.element;
            DownloadReDetectorGroupFragment.W0((DownloadReDetectorGroupFragment)var38_35, var41_38);
            var38_35 = y0.c();
            var20_20 = var2_2.this$0;
            var8_8 = var2_2.$isSelected;
            var39_36 = new DownloadReDetectorGroupFragment$selectAllWithSizeGreaterThan30$1$2((DownloadReDetectorGroupFragment)var20_20, (boolean)var8_8, (Ref$LongRef)var27_26, null);
            var2_2.L$0 = null;
            var2_2.L$1 = null;
            var2_2.L$2 = null;
            var2_2.L$3 = null;
            var2_2.label = var4_4 = 5;
            var27_26 = i.g((CoroutineContext)var38_35, (Function2)var39_36, var2_2);
            if (var27_26 == var3_3) {
                return var3_3;
            }
        }
        return Unit.a;
    }
}

