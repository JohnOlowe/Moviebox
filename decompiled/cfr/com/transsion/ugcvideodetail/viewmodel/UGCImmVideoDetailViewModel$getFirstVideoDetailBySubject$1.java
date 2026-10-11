/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import rv.a;

final class UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    Object L$0;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$subjectId;
        object = new UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(uGCImmVideoDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block13: {
                var2_4 = IntrinsicsKt.f();
                var3_5 = this.label;
                var4_6 = 3;
                var5_7 = 2;
                var6_8 = 1;
                if (var3_5 == 0) ** GOTO lbl24
                if (var3_5 == var6_8) ** GOTO lbl20
                if (var3_5 != var5_7) {
                    if (var3_5 == var4_6) {
                        ResultKt.b(var1_1);
                        return Unit.a;
                    }
                    var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw var1_1;
                }
                var7_9 = (UGCVideo)this.L$0;
                try {
                    block17: {
                        block18: {
                            block15: {
                                block14: {
                                    ResultKt.b(var1_1);
                                    break block17;
                                    ** finally { 
lbl19:
                                    // 1 sources

                                    break block13;
lbl20:
                                    // 1 sources

                                    try {
                                        ResultKt.b(var1_1);
                                        break block14;
                                    }
                                    catch (Throwable var1_3) {}
lbl24:
                                    // 1 sources

                                    ResultKt.b(var1_1);
                                    var1_1 = this.this$0;
                                    var8_10 = UGCImmVideoDetailViewModel.t0((UGCImmVideoDetailViewModel)var1_1);
                                    var9_11 = this.$subjectId;
                                    this.label = var6_8;
                                    var10_12 = null;
                                    var11_13 = 2;
                                    var1_1 = rv.a$a.e((a)var8_10, var9_11, null, this, var11_13, null);
                                    if (var1_1 != var2_4) break block14;
                                    return var2_4;
                                }
                                var1_1 = (BaseDto)var1_1;
                                var7_9 = var1_1.getCode();
                                var12_14 = "0";
                                var3_5 = (int)Intrinsics.c(var7_9, var12_14);
                                if (var3_5 == 0) {
                                    var1_1 = null;
                                } else {
                                    var1_1 = var1_1.getData();
                                    var1_1 = (UGCVideo)var1_1;
                                }
                                var7_9 = var1_1;
                                break block15;
                                var8_10 = lg.a.a;
                                var7_9 = new StringBuilder();
                                var12_14 = "getVideoDetailBySubject error:";
                                var7_9.append((String)var12_14);
                                var7_9.append(var1_3);
                                var10_12 = var7_9.toString();
                                var11_13 = 4;
                                var9_11 = "UGCImmVideoDetailViewModel";
                                a$a.l((a$a)var8_10, var9_11, var10_12, false, var11_13, null);
                                var3_5 = 0;
                                var7_9 = null;
                            }
                            if (var7_9 == null) ** GOTO lbl66
                            var1_1 = var7_9.getUgcVideoId();
                            break block18;
lbl66:
                            // 1 sources

                            var1_1 = null;
                        }
                        if (var1_1 == null || (var6_8 = var1_1.length()) == 0) break block16;
                        var12_14 = this.this$0;
                        this.L$0 = var7_9;
                        this.label = var5_7;
                        if ((var1_1 = UGCImmVideoDetailViewModel.q0((UGCImmVideoDetailViewModel)var12_14, (String)var1_1, this)) != var2_4) break block17;
                        return var2_4;
                    }
                    var1_1 = (UGCVideoPlayInfo)var1_1;
                    return var1_1;
                }
                catch (Throwable var1_2) {}
            }
            var8_10 = lg.a.a;
            var13_15 = new StringBuilder();
            var12_14 = "getVideoPlayInfoBySubject error:";
            var13_15.append((String)var12_14);
            var13_15.append(var1_2);
            var10_12 = var13_15.toString();
            var11_13 = 4;
            var9_11 = "UGCImmVideoDetailViewModel";
            a$a.l((a$a)var8_10, var9_11, var10_12, false, var11_13, null);
        }
        var1_1 = null;
        var13_15 = this.this$0;
        this.L$0 = null;
        this.label = var4_6;
        if ((var1_1 = UGCImmVideoDetailViewModel.z0((UGCImmVideoDetailViewModel)var13_15, (UGCVideo)var7_9, (UGCVideoPlayInfo)var1_1, this)) != var2_4) return Unit.a;
        return var2_4;
    }
}

