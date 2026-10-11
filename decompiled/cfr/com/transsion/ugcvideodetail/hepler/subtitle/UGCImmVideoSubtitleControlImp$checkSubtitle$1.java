/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp;
import com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$checkSubtitle$1$1;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

final class UGCImmVideoSubtitleControlImp$checkSubtitle$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    UGCImmVideoSubtitleControlImp$checkSubtitle$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, Continuation continuation) {
        this.this$0 = uGCImmVideoSubtitleControlImp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp = this.this$0;
        object = new UGCImmVideoSubtitleControlImp$checkSubtitle$1(uGCImmVideoSubtitleControlImp, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoSubtitleControlImp$checkSubtitle$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoSubtitleControlImp$checkSubtitle$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block17: {
                block24: {
                    block21: {
                        block22: {
                            block23: {
                                block18: {
                                    block19: {
                                        block20: {
                                            block10: {
                                                block11: {
                                                    block12: {
                                                        block13: {
                                                            block14: {
                                                                block15: {
                                                                    var2_2 = IntrinsicsKt.f();
                                                                    var3_3 = this.label;
                                                                    var4_4 = 5;
                                                                    var5_5 = 4;
                                                                    var6_6 = 3;
                                                                    var7_7 = 2;
                                                                    var8_8 = 1;
                                                                    if (var3_3 == 0) break block10;
                                                                    if (var3_3 == var8_8) break block11;
                                                                    if (var3_3 == var7_7) break block12;
                                                                    if (var3_3 == var6_6) break block13;
                                                                    if (var3_3 == var5_5) break block14;
                                                                    if (var3_3 != var4_4) break block15;
                                                                    ResultKt.b(var1_1);
                                                                    break block16;
                                                                }
                                                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                                                throw var1_1;
                                                            }
                                                            var9_9 = (UGCVideoDetailPlayBean)this.L$0;
                                                            ResultKt.b(var1_1);
                                                            break block17;
                                                        }
                                                        ResultKt.b(var1_1);
                                                        break block18;
                                                    }
                                                    var9_9 = (AppDatabase)this.L$0;
                                                    ResultKt.b(var1_1);
                                                    break block19;
                                                }
                                                var9_9 = (String)this.L$1;
                                                var10_10 = (AppDatabase)this.L$0;
                                                ResultKt.b(var1_1);
                                                var11_11 = var10_10;
                                                var10_10 = var9_9;
                                                var9_9 = var11_11;
                                                break block20;
                                            }
                                            ResultKt.b(var1_1);
                                            var1_1 = AppDatabase.p;
                                            var9_9 = Utils.a();
                                            var10_10 = "getApp(...)";
                                            Intrinsics.g(var9_9, (String)var10_10);
                                            var1_1 = var1_1.b((Context)var9_9);
                                            var9_9 = UGCImmVideoSubtitleControlImp.r(this.this$0);
                                            if (var9_9 == null || (var9_9 = var9_9.getUgcVideo()) == null || (var9_9 = var9_9.getUgcVideoId()) == null) break block21;
                                            var10_10 = var1_1.C1();
                                            this.L$0 = var1_1;
                                            this.L$1 = var9_9;
                                            this.label = var8_8;
                                            if ((var10_10 = var10_10.r((String)var9_9, this)) == var2_2) {
                                                return var2_2;
                                            }
                                            var11_12 = var9_9;
                                            var9_9 = var1_1;
                                            var1_1 = var10_10;
                                            var10_10 = var11_12;
                                        }
                                        var1_1 = (UGCVideoDetailPlayBean)var1_1;
                                        if (var1_1 == null) {
                                            var1_1 = var9_9.B1();
                                            this.L$0 = var9_9;
                                            this.L$1 = null;
                                            this.label = var7_7;
                                            if ((var1_1 = var1_1.c((String)var10_10, this)) == var2_2) {
                                                return var2_2;
                                            } else {
                                                ** GOTO lbl67
                                            }
                                        }
                                        break block22;
                                    }
                                    var1_1 = (String)var1_1;
                                    if (var1_1 != null) {
                                        var9_9 = var9_9.C1();
                                        this.L$0 = null;
                                        this.label = var6_6;
                                        if ((var1_1 = var9_9.c((String)var1_1, this)) == var2_2) {
                                            return var2_2;
                                        } else {
                                            ** GOTO lbl76
                                        }
                                    }
                                    break block23;
                                }
                                var1_1 = (UGCVideoDetailPlayBean)var1_1;
                                break block22;
                            }
                            var1_1 = null;
                        }
                        var9_9 = var1_1;
                        break block24;
                    }
                    var3_3 = 0;
                    var9_9 = null;
                }
                var1_1 = b.a.b();
                var12_13 = this.this$0.u();
                this.L$0 = var9_9;
                this.L$1 = null;
                this.label = var5_5;
                var1_1 = var1_1.a((String)var12_13, this);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
            var13_14 = var1_1 = (List)var1_1;
            var13_14 = (Collection)var1_1;
            if (var13_14 != null && (var5_5 = (int)var13_14.isEmpty()) == 0 && (var13_14 = UGCImmVideoSubtitleControlImp.j(this.this$0)) != null) {
                var12_13 = Boxing.a((boolean)var8_8);
                var13_14.invoke(var12_13);
            }
            var13_14 = a.a;
            var12_13 = this.this$0.u();
            if (var1_1 != null) {
                var8_8 = var1_1.size();
                var14_15 = Boxing.d(var8_8);
            } else {
                var8_8 = 0;
                var14_15 = null;
            }
            var10_10 = new StringBuilder();
            var15_16 = "checkSubtitle subtitleResId:";
            var10_10.append(var15_16);
            var10_10.append((String)var12_13);
            var10_10.append(",, size:");
            var10_10.append(var14_15);
            var12_13 = var10_10.toString();
            var8_8 = 0;
            var14_15 = null;
            a$a.g((a$a)var13_14, (String)var12_13, false, var7_7, null);
            var13_14 = y0.c();
            var16_17 = this.this$0;
            var12_13 = new UGCImmVideoSubtitleControlImp$checkSubtitle$1$1((List)var1_1, var16_17, (UGCVideoDetailPlayBean)var9_9, null);
            this.L$0 = null;
            this.label = var4_4;
            var1_1 = i.g((CoroutineContext)var13_14, (Function2)var12_13, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

