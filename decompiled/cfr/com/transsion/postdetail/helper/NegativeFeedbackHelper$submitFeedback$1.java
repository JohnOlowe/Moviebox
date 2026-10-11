/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.helper;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.util.m;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.NegativeFeedbackRequest;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import xo.b;
import xo.b$a;

final class NegativeFeedbackHelper$submitFeedback$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $actionType;
    final /* synthetic */ String $authorId;
    final /* synthetic */ Function0 $onSuccess;
    final /* synthetic */ String $postId;
    final /* synthetic */ String $submitToastText;
    private /* synthetic */ Object L$0;
    int label;

    NegativeFeedbackHelper$submitFeedback$1(String string2, String string3, String string4, String string5, Function0 function0, Continuation continuation) {
        this.$postId = string2;
        this.$authorId = string3;
        this.$actionType = string4;
        this.$submitToastText = string5;
        this.$onSuccess = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        String string3 = this.$authorId;
        String string4 = this.$actionType;
        String string5 = this.$submitToastText;
        Function0 function0 = this.$onSuccess;
        NegativeFeedbackHelper$submitFeedback$1 negativeFeedbackHelper$submitFeedback$1 = new NegativeFeedbackHelper$submitFeedback$1(string2, string3, string4, string5, function0, continuation);
        negativeFeedbackHelper$submitFeedback$1.L$0 = object;
        return negativeFeedbackHelper$submitFeedback$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (NegativeFeedbackHelper$submitFeedback$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((NegativeFeedbackHelper$submitFeedback$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block16: {
            block15: {
                var2_3 = IntrinsicsKt.f();
                var3_4 = this.label;
                var4_5 = true;
                if (var3_4) {
                    if (var3_4 != var4_5) {
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    try {
                        ResultKt.b(var1_1);
                        break block15;
                    }
                    finally {
                        break block16;
                    }
                }
                ResultKt.b(var1_1);
                var1_1 = (n0)this.L$0;
                var5_6 = this.$postId;
                var1_1 = this.$authorId;
                var6_7 = this.$actionType;
                try {
                    var7_8 = Result.Companion;
                    var7_8 = NegativeFeedbackHelper.a;
                    var7_8 = NegativeFeedbackHelper.b((NegativeFeedbackHelper)var7_8);
                    var8_9 = false;
                    var9_10 = null;
                    if (var1_1 != null) {
                    }
                    ** GOTO lbl-1000
                }
                catch (Throwable var1_2) {}
                var10_12 = var1_1.length();
                if (var10_12 > 0) {
                    var11_11 = var1_1;
                } else lbl-1000:
                // 2 sources

                {
                    var10_12 = 0;
                    var11_11 = null;
                }
                var12_13 = 120;
                var9_10 = var1_1;
                var1_1 = new NegativeFeedbackRequest(var5_6, (String)var11_11, var6_7, null, null, null, null, var12_13, null);
                this.label = var4_5;
                var12_13 = 1;
                var1_1 = b$a.b((b)var7_8, null, (NegativeFeedbackRequest)var1_1, this, var12_13, null);
                if (var1_1 == var2_3) {
                    return var2_3;
                }
            }
            var1_1 = (BaseDto)var1_1;
            return Result.constructor-impl(var1_1);
        }
        var2_3 = Result.Companion;
        var1_1 = Result.constructor-impl(ResultKt.a(var1_2));
        var2_3 = this.$submitToastText;
        var7_8 = this.$onSuccess;
        var8_9 = Result.isSuccess-impl(var1_1);
        if (var8_9) {
            var9_10 = var1_1;
            var9_10 = (BaseDto)var1_1;
            if (var2_3 != null) {
                m.d((String)var2_3);
            }
            if (var7_8 != null) {
                var7_8.invoke();
            }
            var2_3 = a.a;
            var7_8 = NegativeFeedbackHelper.c();
            var5_6 = var9_10.getCode();
            var9_10 = var9_10.getMsg();
            var11_11 = new StringBuilder();
            var6_7 = "postNegativeFeedback success: code=";
            var11_11.append(var6_7);
            var11_11.append(var5_6);
            var5_6 = ", msg=";
            var11_11.append(var5_6);
            var11_11.append((String)var9_10);
            var9_10 = var11_11.toString();
            var2_3.c((String)var7_8, (String)var9_10, var4_5);
        }
        if ((var1_1 = Result.exceptionOrNull-impl(var1_1)) == null) {
            return Unit.a;
        }
        var2_3 = a.a;
        var7_8 = NegativeFeedbackHelper.c();
        var1_1 = var1_1.getMessage();
        var9_10 = new StringBuilder();
        var5_6 = "postNegativeFeedback error: ";
        var9_10.append(var5_6);
        var9_10.append((String)var1_1);
        var1_1 = var9_10.toString();
        var2_3.i((String)var7_8, (String)var1_1, var4_5);
        var13_14 = R$string.post_feedback_fail;
        m.e(var13_14);
        return Unit.a;
    }
}

