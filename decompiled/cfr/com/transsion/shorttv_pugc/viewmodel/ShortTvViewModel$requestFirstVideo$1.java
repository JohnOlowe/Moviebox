/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$2;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import nh.m;

final class ShortTvViewModel$requestFirstVideo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $ugcVideoId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$requestFirstVideo$1(String string2, ShortTvViewModel shortTvViewModel, String string3, String string4, Continuation continuation) {
        this.$ugcVideoId = string2;
        this.this$0 = shortTvViewModel;
        this.$collectionId = string3;
        this.$subjectId = string4;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$ugcVideoId;
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string3 = this.$collectionId;
        String string4 = this.$subjectId;
        object = new ShortTvViewModel$requestFirstVideo$1(string2, shortTvViewModel, string3, string4, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$requestFirstVideo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$requestFirstVideo$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block48: {
            block36: {
                block44: {
                    block45: {
                        block47: {
                            block46: {
                                block37: {
                                    block43: {
                                        block29: {
                                            block42: {
                                                block38: {
                                                    block41: {
                                                        block40: {
                                                            block39: {
                                                                block30: {
                                                                    block31: {
                                                                        block32: {
                                                                            block33: {
                                                                                block34: {
                                                                                    block35: {
                                                                                        var2_2 = this;
                                                                                        var3_3 = IntrinsicsKt.f();
                                                                                        var4_4 = this.label;
                                                                                        var5_5 = 5;
                                                                                        var6_6 = 4;
                                                                                        var7_7 = 3;
                                                                                        var8_8 = 2;
                                                                                        var9_9 = 1;
                                                                                        if (var4_4 == 0) break block30;
                                                                                        if (var4_4 == var9_9) break block31;
                                                                                        if (var4_4 == var8_8) break block32;
                                                                                        if (var4_4 == var7_7) break block33;
                                                                                        if (var4_4 == var6_6) break block34;
                                                                                        if (var4_4 != var5_5) break block35;
                                                                                        var3_3 = (ShorttvModel$UGCVideo)this.L$1;
                                                                                        var10_10 = (Ref$ObjectRef)this.L$0;
                                                                                        ResultKt.b(var1_1);
                                                                                        break block36;
                                                                                    }
                                                                                    var3_3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                                    throw var3_3;
                                                                                }
                                                                                var10_10 = (Ref$ObjectRef)this.L$1;
                                                                                var11_11 = (Ref$ObjectRef)this.L$0;
                                                                                ResultKt.b(var1_1);
                                                                                var12_12 = var11_11;
                                                                                var11_11 = var1_1;
                                                                                break block37;
                                                                            }
                                                                            var10_10 = (Ref$ObjectRef)this.L$1;
                                                                            var13_13 = (Ref$ObjectRef)this.L$0;
                                                                            ResultKt.b(var1_1);
                                                                            var12_12 = var13_13;
                                                                            var13_13 = var1_1;
                                                                            ** GOTO lbl154
                                                                        }
                                                                        var10_10 = (ShortTvViewModel)this.L$2;
                                                                        var12_12 = (String)this.L$1;
                                                                        var12_12 = (Ref$ObjectRef)this.L$0;
                                                                        ResultKt.b(var1_1);
                                                                        var14_14 = var12_12;
                                                                        var12_12 = var1_1;
                                                                        break block38;
                                                                    }
                                                                    var10_10 = (Ref$ObjectRef)this.L$0;
                                                                    ResultKt.b(var1_1);
                                                                    var14_14 = var1_1;
                                                                    break block39;
                                                                }
                                                                ResultKt.b(var1_1);
                                                                var10_10 = new Ref$ObjectRef();
                                                                var10_10.element = var15_15 = this.$ugcVideoId;
                                                                var15_15 = this.this$0.O();
                                                                if (var15_15 != null) {
                                                                    var16_16 = (String)var10_10.element;
                                                                    this.L$0 = var10_10;
                                                                    this.label = var9_9;
                                                                    var14_14 = var15_15.c((String)var16_16, this);
                                                                    if (var14_14 == var3_3) {
                                                                        return var3_3;
                                                                    } else {
                                                                        ** GOTO lbl62
                                                                    }
                                                                }
                                                                break block40;
                                                            }
                                                            var14_14 = (ShortTvInnerPlayBean)var14_14;
                                                            break block41;
                                                        }
                                                        var9_9 = 0;
                                                        var14_14 = null;
                                                    }
                                                    var15_15 = var2_2.this$0;
                                                    var17_17 = var15_15.U();
                                                    if (var17_17) {
                                                        if (var14_14 != null) {
                                                            var15_15 = var14_14.getUgcVideoId();
                                                        } else {
                                                            var17_17 = false;
                                                            var15_15 = null;
                                                        }
                                                        var16_16 = var2_2.$ugcVideoId;
                                                        var17_17 = Intrinsics.c(var15_15, var16_16);
                                                        if (!var17_17) {
                                                            var9_9 = 0;
                                                            var14_14 = null;
                                                        }
                                                    }
                                                    if (var14_14 != null) {
                                                        var10_10.element = var15_15 = var14_14.getUgcVideoId();
                                                        var15_15 = ShortTvViewModel.l(var2_2.this$0);
                                                        var15_15.q(var14_14);
                                                    }
                                                    if ((var15_15 = var2_2.$collectionId) == null) {
                                                        if (var14_14 != null) {
                                                            var15_15 = var14_14.getCollectionId();
                                                        } else {
                                                            var17_17 = false;
                                                            var15_15 = null;
                                                        }
                                                    }
                                                    if (var15_15 == null) break block42;
                                                    var14_14 = var2_2.this$0;
                                                    var16_16 = var14_14.L();
                                                    if (var16_16 == null) ** GOTO lbl114
                                                    var2_2.L$0 = var10_10;
                                                    var2_2.L$1 = var15_15;
                                                    var2_2.L$2 = var14_14;
                                                    var2_2.label = var8_8;
                                                    var12_12 = var16_16.b((String)var15_15, var2_2);
                                                    if (var12_12 == var3_3) {
                                                        return var3_3;
                                                    }
                                                    var18_18 = var14_14;
                                                    var14_14 = var10_10;
                                                    var10_10 = var18_18;
                                                }
                                                var12_12 = (List)var12_12;
                                                if (var12_12 != null) {
                                                    var12_12 = CollectionsKt.U0((Collection)var12_12);
                                                } else {
                                                    var18_18 = var14_14;
                                                    var14_14 = var10_10;
                                                    var10_10 = var18_18;
lbl114:
                                                    // 2 sources

                                                    var8_8 = 0;
                                                    var12_12 = null;
                                                    var18_18 = var14_14;
                                                    var14_14 = var10_10;
                                                    var10_10 = var18_18;
                                                }
                                                var10_10.f0((List)var12_12);
                                                var10_10 = var14_14;
                                            }
                                            var12_12 = new Ref$ObjectRef();
                                            var14_14 = var2_2.this$0.v();
                                            if (var14_14 == null) break block43;
                                            var14_14 = ((Iterable)var14_14).iterator();
                                            while (var17_17 = var14_14.hasNext()) {
                                                var16_16 = var15_15 = var14_14.next();
                                                var16_16 = ((ShorttvModel$UGCVideo)var15_15).getUgcVideoId();
                                                var20_20 = Intrinsics.c(var16_16, var19_19 = var10_10.element);
                                                if (!var20_20) continue;
                                                break block29;
                                            }
                                            var17_17 = false;
                                            var15_15 = null;
                                        }
                                        var15_15 = (ShorttvModel$UGCVideo)var15_15;
                                        if (var15_15 == null) break block43;
                                        var21_21 = var10_10;
                                        var10_10 = var12_12;
                                        var13_13 = var15_15;
                                        break block44;
                                    }
                                    if ((var14_14 = var2_2.this$0.L()) != null) {
                                        var15_15 = (String)var10_10.element;
                                        var2_2.L$0 = var10_10;
                                        var2_2.L$1 = var12_12;
                                        var2_2.L$2 = null;
                                        var2_2.label = var7_7;
                                        var13_13 = var14_14.e((String)var15_15, var2_2);
                                        if (var13_13 == var3_3) {
                                            return var3_3;
                                        }
                                        var18_18 = var12_12;
                                        var12_12 = var10_10;
                                        var10_10 = var18_18;
lbl154:
                                        // 2 sources

                                        var13_13 = (ShorttvModel$UGCVideo)var13_13;
                                    } else {
                                        var7_7 = 0;
                                        var13_13 = null;
                                        var18_18 = var12_12;
                                        var12_12 = var10_10;
                                        var10_10 = var18_18;
                                    }
                                    if (var13_13 != null) break block45;
                                    var13_13 = var2_2.this$0.L();
                                    if (var13_13 != null) {
                                        var14_14 = var2_2.$ugcVideoId;
                                        var2_2.L$0 = var12_12;
                                        var2_2.L$1 = var10_10;
                                        var2_2.L$2 = null;
                                        var2_2.label = var6_6;
                                        var11_11 = var13_13.e((String)var14_14, var2_2);
                                        if (var11_11 == var3_3) {
                                            return var3_3;
                                        } else {
                                            ** GOTO lbl173
                                        }
                                    }
                                    break block46;
                                }
                                var13_13 = (ShorttvModel$UGCVideo)var11_11;
                                var11_11 = var10_10;
                                var10_10 = var12_12;
                                break block47;
                            }
                            var11_11 = var10_10;
                            var10_10 = var12_12;
                            var7_7 = 0;
                            var13_13 = null;
                        }
                        if (var13_13 != null) ** GOTO lbl188
                        var13_13 = var2_2.this$0.v();
                        if (var13_13 != null) {
                            var13_13 = (ShorttvModel$UGCVideo)CollectionsKt.k0((List)var13_13);
lbl188:
                            // 2 sources

                            var21_21 = var10_10;
                            var10_10 = var11_11;
                        } else {
                            var21_21 = var10_10;
                            var10_10 = var11_11;
                            var7_7 = 0;
                            var13_13 = null;
                        }
                        break block44;
                    }
                    var21_21 = var12_12;
                }
                var11_11 = m.a;
                var6_6 = (int)var11_11.e();
                if (var6_6 == 0) break block48;
                var19_19 = var2_2.this$0;
                var22_22 = var2_2.$collectionId;
                var23_23 = var2_2.$subjectId;
                var15_15 = var11_11;
                var16_16 = var10_10;
                var11_11 = new ShortTvViewModel$requestFirstVideo$1$2((Ref$ObjectRef)var10_10, (ShortTvViewModel)var19_19, (Ref$ObjectRef)var21_21, var22_22, var23_23, (ShorttvModel$UGCVideo)var13_13, null);
                var2_2.L$0 = var10_10;
                var2_2.L$1 = var13_13;
                var2_2.L$2 = null;
                var2_2.label = var5_5;
                var24_24 = l2.c((Function2)var11_11, var2_2);
                if (var24_24 == var3_3) {
                    return var3_3;
                }
                var3_3 = var13_13;
            }
            var13_13 = var3_3;
        }
        if ((var3_3 = var10_10.element) == null) {
            if (var13_13 != null && (var3_3 = var2_2.this$0.v()) != null) {
                var3_3 = (Iterable)var3_3;
                var10_10 = new ShortTvViewModel$requestFirstVideo$1$invokeSuspend$$inlined$sortedBy$1();
                if ((var3_3 = CollectionsKt.I0((Iterable)var3_3, (Comparator)var10_10)) != null) {
                    var10_10 = var2_2.this$0.p();
                    var3_3 = (Collection)var3_3;
                    var25_25 = var10_10.addAll(var3_3);
                    Boxing.a(var25_25);
                }
            }
            var3_3 = ShortTvViewModel.k(var2_2.this$0);
            var3_3.n(var13_13);
        }
        return Unit.a;
    }
}

