/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import di.a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.n0;

final class STCommonVideoAdHelper$loadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function3 $loadCallback;
    int label;
    final /* synthetic */ STCommonVideoAdHelper this$0;

    STCommonVideoAdHelper$loadAd$1(STCommonVideoAdHelper sTCommonVideoAdHelper, Function3 function3, Continuation continuation) {
        this.this$0 = sTCommonVideoAdHelper;
        this.$loadCallback = function3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        STCommonVideoAdHelper sTCommonVideoAdHelper = this.this$0;
        Function3 function3 = this.$loadCallback;
        object = new STCommonVideoAdHelper$loadAd$1(sTCommonVideoAdHelper, function3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (STCommonVideoAdHelper$loadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((STCommonVideoAdHelper$loadAd$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block11: {
            block13: {
                block10: {
                    block12: {
                        var2_3 = IntrinsicsKt.f();
                        var3_4 = this.label;
                        var4_5 = 1;
                        if (var3_4 != 0) {
                            if (var3_4 != var4_5) {
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            try {
                                ResultKt.b(var1_1);
                                break block10;
                            }
                            finally {
                                break block11;
                            }
                        }
                        ResultKt.b(var1_1);
                        var1_1 = this.this$0;
                        var5_6 = this.$loadCallback;
                        try {
                            var6_7 /* !! */  = Result.Companion;
                            var7_8 = 3;
                            var1_1.p(var7_8);
                            var6_7 /* !! */  = ur.a.a;
                            var8_9 = var1_1.r();
                            var9_10 = "trigger load ad";
                            var10_11 = var1_1.s();
                            var6_7 /* !! */ .b((String)var8_9, var9_10, var10_11);
                            var6_7 /* !! */  = AdLoadState.LOADING;
                            STCommonVideoAdHelper.k((STCommonVideoAdHelper)var1_1, (AdLoadState)var6_7 /* !! */ );
                            var7_8 = 0;
                            var6_7 /* !! */  = null;
                            STCommonVideoAdHelper.m((STCommonVideoAdHelper)var1_1, false);
                            STCommonVideoAdHelper.j((STCommonVideoAdHelper)var1_1, (Function3)var5_6);
                            var5_6 = new BiddingVideoManager();
                            STCommonVideoAdHelper.o((STCommonVideoAdHelper)var1_1, (BiddingVideoManager)var5_6);
                            var5_6 = STCommonVideoAdHelper.g((STCommonVideoAdHelper)var1_1);
                            if (var5_6 == null) break block12;
                        }
                        catch (Throwable var1_2) {}
                        var6_7 /* !! */  = var1_1.s();
                        var5_6.O0((String)var6_7 /* !! */ );
                    }
                    if ((var5_6 = STCommonVideoAdHelper.g((STCommonVideoAdHelper)var1_1)) != null) {
                        var6_7 /* !! */  = STCommonVideoAdHelper.f((STCommonVideoAdHelper)var1_1);
                        var5_6.N0((a)var6_7 /* !! */ );
                    }
                    if ((var5_6 = STCommonVideoAdHelper.g((STCommonVideoAdHelper)var1_1)) != null) {
                        this.label = var4_5;
                        var4_5 = 0;
                        var7_8 = 0;
                        var6_7 /* !! */  = null;
                        var11_12 = 3;
                        var10_11 = null;
                        var8_9 = this;
                        var1_1 = AbsAdBidding.w0((AbsAdBidding)var5_6, 0, false, this, var11_12, null);
                        if (var1_1 == var2_3) {
                            return var2_3;
                        } else {
                            ** GOTO lbl57
                        }
                    }
                    break block13;
                }
                var1_1 = Unit.a;
                return Result.constructor-impl(var1_1);
            }
            var1_1 = null;
            return Result.constructor-impl(var1_1);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = this.this$0;
        var1_1 = Result.exceptionOrNull-impl(var1_1);
        if (var1_1 == null) return Unit.a;
        var1_1 = AdLoadState.IDLE;
        STCommonVideoAdHelper.k((STCommonVideoAdHelper)var2_3, (AdLoadState)var1_1);
        return Unit.a;
    }
}

