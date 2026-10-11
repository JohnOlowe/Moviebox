/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ Ref$ObjectRef $curUgcVideoId;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1(String string2, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string3, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.$collectionId = string2;
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string3;
        this.$curUgcVideoId = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$collectionId;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string3 = this.$ugcVideoId;
        Ref$ObjectRef ref$ObjectRef = this.$curUgcVideoId;
        UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1 uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1(string2, uGCImmVideoDetailViewModel, string3, ref$ObjectRef, continuation);
        uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1.L$0 = object;
        return uGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block22: {
            block26: {
                block27: {
                    block29: {
                        block23: {
                            block30: {
                                block24: {
                                    block25: {
                                        block28: {
                                            var2_2 = this;
                                            var3_3 = 1;
                                            var4_4 = IntrinsicsKt.f();
                                            var5_5 = this.label;
                                            switch (var5_5) {
                                                default: {
                                                    var6_6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                    throw var6_6;
                                                }
                                                case 4: 
                                                case 5: 
                                                case 9: {
                                                    ResultKt.b(var1_1);
                                                    break block22;
                                                }
                                                case 8: {
                                                    var6_7 = (Ref$ObjectRef)this.L$2;
                                                    var7_10 = (String)this.L$1;
                                                    var8_11 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var9_12 = var1_1;
                                                    break block23;
                                                }
                                                case 7: {
                                                    var6_7 = (Ref$ObjectRef)this.L$2;
                                                    var7_10 = (String)this.L$1;
                                                    var8_11 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var10_13 = var8_11;
                                                    var8_11 = var7_10;
                                                    var7_10 = var6_7;
                                                    var6_7 = var1_1;
                                                    break block24;
                                                }
                                                case 6: {
                                                    var6_7 = (Ref$ObjectRef)this.L$3;
                                                    var7_10 = (Ref$ObjectRef)this.L$2;
                                                    var8_11 = (String)this.L$1;
                                                    var9_12 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var10_13 = var9_12;
                                                    var9_12 = var1_1;
                                                    break block25;
                                                }
                                                case 3: {
                                                    var7_10 = (UGCVideoDetailPlayBean)this.L$2;
                                                    var8_11 = (String)this.L$1;
                                                    var9_12 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var10_14 = var1_1;
                                                    break block26;
                                                }
                                                case 2: {
                                                    var7_10 = (String)this.L$1;
                                                    var8_11 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var9_12 = var1_1;
                                                    var11_15 = var8_11;
                                                    var8_11 = var7_10;
                                                    var7_10 = var11_15;
                                                    break block27;
                                                }
                                                case 1: {
                                                    var7_10 = (c)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    var8_11 = var1_1;
                                                    break;
                                                }
                                                case 0: {
                                                    ResultKt.b(var1_1);
                                                    var7_10 = (c)this.L$0;
                                                    var8_11 = this.$collectionId;
                                                    if (var8_11 == null || (var12_16 = var8_11.length()) == 0) ** GOTO lbl66
                                                    var8_11 = this.$collectionId;
                                                    break block28;
lbl66:
                                                    // 1 sources

                                                    var8_11 = var2_2.this$0.z();
                                                    var9_12 = var2_2.$ugcVideoId;
                                                    var2_2.L$0 = var7_10;
                                                    var2_2.label = var3_3;
                                                    if ((var8_11 = var8_11.c((String)var9_12, var2_2)) != var4_4) break;
                                                    return var4_4;
                                                }
                                            }
                                            var8_11 = (String)var8_11;
                                        }
                                        if (var8_11 == null || (var13_17 = var8_11.length()) == 0) break block29;
                                        var6_7 = new Ref$ObjectRef();
                                        var9_12 = var2_2.this$0.K();
                                        var10_13 = var2_2.$ugcVideoId;
                                        var2_2.L$0 = var7_10;
                                        var2_2.L$1 = var8_11;
                                        var2_2.L$2 = var6_7;
                                        var2_2.L$3 = var6_7;
                                        var2_2.label = var14_18 = 6;
                                        if ((var9_12 = var9_12.r((String)var10_13, var2_2)) == var4_4) {
                                            return var4_4;
                                        }
                                        var10_13 = var7_10;
                                        var7_10 = var6_7;
                                    }
                                    var6_7.element = var9_12;
                                    var6_7 = var7_10.element;
                                    if (var6_7 == null) {
                                        var6_7 = var2_2.this$0.K();
                                        var2_2.L$0 = var10_13;
                                        var2_2.L$1 = var8_11;
                                        var2_2.L$2 = var7_10;
                                        var2_2.L$3 = null;
                                        var2_2.label = var13_17 = 7;
                                        if ((var6_7 = var6_7.c((String)var8_11, var2_2)) == var4_4) {
                                            return var4_4;
                                        } else {
                                            ** GOTO lbl100
                                        }
                                    }
                                    break block30;
                                }
                                var6_7 = (UGCVideoDetailPlayBean)var6_7;
                                if (var6_7 != null) {
                                    var9_12 = var2_2.$curUgcVideoId;
                                    var15_20 = var2_2.$ugcVideoId;
                                    var16_22 = var6_7.getUgcVideoId();
                                    var9_12.element = var16_22;
                                    var7_10.element = var6_7;
                                    var17_24 = a.a;
                                    var6_7 = var9_12.element;
                                    var9_12 = new StringBuilder();
                                    var16_22 = "getLocalDataWithoutNet curId:";
                                    var9_12.append(var16_22);
                                    var9_12.append(var15_20);
                                    var15_20 = ", history:";
                                    var9_12.append(var15_20);
                                    var9_12.append(var6_7);
                                    var18_25 = var9_12.toString();
                                    var19_26 = 4;
                                    var20_27 = "UGCImmVideoDetailViewModel";
                                    a$a.f(var17_24, var20_27, var18_25, false, var19_26, null);
                                }
                            }
                            var6_7 = var7_10;
                            var7_10 = var8_11;
                            var8_11 = var10_13;
                            var9_12 = DownloadEsHelper.m.a();
                            var2_2.L$0 = var10_13;
                            var2_2.L$1 = var7_10;
                            var2_2.L$2 = var6_7;
                            var2_2.L$3 = null;
                            var2_2.label = var21_28 = 8;
                            if ((var9_12 = var9_12.P((String)var7_10, var2_2)) == var4_4) {
                                return var4_4;
                            }
                        }
                        var9_12 = (List)var9_12;
                        var6_7 = var6_7.element;
                        var10_13 = new Triple(var7_10, var6_7, var9_12);
                        var2_2.L$0 = null;
                        var2_2.L$1 = null;
                        var2_2.L$2 = null;
                        var2_2.label = var3_3 = 9;
                        var6_7 = var8_11.emit(var10_13, var2_2);
                        if (var6_7 == var4_4) {
                            return var4_4;
                        }
                        break block22;
                    }
                    var9_12 = var2_2.this$0.K();
                    var10_14 = var2_2.$ugcVideoId;
                    var2_2.L$0 = var7_10;
                    var2_2.L$1 = var8_11;
                    var2_2.label = var14_19 = 2;
                    if ((var9_12 = var9_12.r((String)var10_14, var2_2)) == var4_4) {
                        return var4_4;
                    }
                }
                var9_12 = (UGCVideoDetailPlayBean)var9_12;
                var10_14 = DownloadEsHelper.m.a();
                var15_21 = (String)var2_2.$curUgcVideoId.element;
                var2_2.L$0 = var7_10;
                var2_2.L$1 = var8_11;
                var2_2.L$2 = var9_12;
                var2_2.label = var22_29 = 3;
                var10_14 = var10_14.R((String)var15_21, var2_2);
                if (var10_14 == var4_4) {
                    return var4_4;
                }
                var11_15 = var9_12;
                var9_12 = var7_10;
                var7_10 = var11_15;
            }
            var10_14 = (DownloadBean)var10_14;
            if (var10_14 == null) {
                var2_2.L$0 = null;
                var2_2.L$1 = null;
                var2_2.L$2 = null;
                var2_2.label = var3_3 = 4;
                var6_8 = var9_12.emit(null, var2_2);
                if (var6_8 == var4_4) {
                    return var4_4;
                }
            } else {
                var6_9 /* !! */  = new DownloadBean[var3_3];
                var22_29 = 0;
                var16_23 = null;
                var6_9 /* !! */ [0] = var10_14;
                var6_9 /* !! */  = CollectionsKt.q(var6_9 /* !! */ );
                var15_21 = new Triple(var8_11, var7_10, var6_9 /* !! */ );
                var2_2.L$0 = null;
                var2_2.L$1 = null;
                var2_2.L$2 = null;
                var2_2.label = var3_3 = 5;
                var6_9 /* !! */  = var9_12.emit(var15_21, var2_2);
                if (var6_9 /* !! */  == var4_4) {
                    return var4_4;
                }
            }
        }
        return Unit.a;
    }
}

