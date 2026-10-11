/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.baseui.util.m;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.NegativeFeedbackRequest;
import com.transsion.postdetail.bean.ReportReason;
import com.transsion.postdetail.helper.NegativeFeedbackHelper;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.n0;
import lg.a;
import ty.b;
import xo.b$a;

final class PostFeedbackInputActivity$onSubmit$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ReportReason $selectedReason;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PostFeedbackInputActivity this$0;

    PostFeedbackInputActivity$onSubmit$1(PostFeedbackInputActivity postFeedbackInputActivity, ReportReason reportReason, Continuation continuation) {
        this.this$0 = postFeedbackInputActivity;
        this.$selectedReason = reportReason;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostFeedbackInputActivity postFeedbackInputActivity = this.this$0;
        ReportReason reportReason = this.$selectedReason;
        PostFeedbackInputActivity$onSubmit$1 postFeedbackInputActivity$onSubmit$1 = new PostFeedbackInputActivity$onSubmit$1(postFeedbackInputActivity, reportReason, continuation);
        postFeedbackInputActivity$onSubmit$1.L$0 = object;
        return postFeedbackInputActivity$onSubmit$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PostFeedbackInputActivity$onSubmit$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PostFeedbackInputActivity$onSubmit$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object var1_1) {
        block22: {
            block19: {
                block26: {
                    block25: {
                        block21: {
                            block20: {
                                block23: {
                                    block24: {
                                        var2_2 = this;
                                        var3_3 = IntrinsicsKt.f();
                                        var4_4 = this.label;
                                        var5_5 = "extra_post_id";
                                        var6_6 = 2;
                                        var7_7 = "PostFeedbackInputActivity";
                                        var8_8 = 1;
                                        var9_9 = false;
                                        var10_10 = null;
                                        if (var4_4 == 0) break block23;
                                        if (var4_4 == var8_8) break block24;
                                        if (var4_4 != var6_6) {
                                            var11_13 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            throw var11_13;
                                        }
                                        try {
                                            ResultKt.b(var1_1);
                                            var11_11 = var1_1;
                                            ** GOTO lbl-1000
                                        }
                                        catch (Throwable var11_12) {
                                            break block19;
                                        }
                                    }
                                    var11_11 = (n0)this.L$0;
                                    try {
                                        ResultKt.b(var1_1);
                                        var11_11 = var1_1;
                                        ** GOTO lbl-1000
                                    }
                                    catch (Throwable var11_14) {
                                        break block20;
                                    }
                                }
                                ResultKt.b(var1_1);
                                var11_11 = (n0)this.L$0;
                                var12_15 = PostFeedbackInputActivity.o0(this.this$0).getImagePath();
                                if (var12_15 == null) break block25;
                                var12_15 = this.this$0;
                                {
                                    var13_16 = Result.Companion;
                                    var13_16 = PostFeedbackInputActivity.o0((PostFeedbackInputActivity)var12_15);
                                    var13_16 = var13_16.getImagePath();
                                    Intrinsics.e(var13_16);
                                    this.L$0 = var11_11;
                                    this.label = var8_8;
                                    var11_11 = PostFeedbackInputActivity.q0((PostFeedbackInputActivity)var12_15, (String)var13_16, this);
                                    if (var11_11 != var3_3) ** GOTO lbl-1000
                                    return var3_3;
                                }
lbl-1000:
                                // 2 sources

                                {
                                    var11_11 = (String)var11_11;
                                    var11_11 = Result.constructor-impl(var11_11);
                                    break block21;
                                }
                            }
                            var12_15 = Result.Companion;
                            var11_11 = Result.constructor-impl(ResultKt.a(var11_14));
                        }
                        var14_20 = Result.isFailure-impl(var11_11);
                        if (var14_20) {
                            var15_18 = a.a;
                            if ((var11_11 = Result.exceptionOrNull-impl(var11_11)) != null) {
                                var10_10 = var11_11.getMessage();
                            }
                            var11_11 = new StringBuilder();
                            var11_11.append("upload image failed: ");
                            var11_11.append((String)var10_10);
                            var11_11 = var11_11.toString();
                            var15_18.i(var7_7, (String)var11_11, (boolean)var8_8);
                            PostFeedbackInputActivity.n0((PostFeedbackInputActivity)var2_2.this$0).b.setEnabled((boolean)var8_8);
                            return Unit.a;
                        }
                        var14_20 = Result.isFailure-impl(var11_11);
                        if (var14_20) {
                            var4_4 = 0;
                            var11_11 = null;
                        }
                        var11_11 = (String)var11_11;
                        break block26;
                    }
                    var4_4 = 0;
                    var11_11 = null;
                }
                var12_15 = var2_2.this$0;
                var13_16 = var2_2.$selectedReason;
                {
                    var16_19 = Result.Companion;
                    var16_19 = var12_15.getIntent();
                    var17_21 = var16_19.getStringExtra(var5_5);
                    var16_19 = var12_15.getIntent();
                    var18_22 = "extra_author_id";
                    var16_19 = var16_19.getStringExtra(var18_22);
                    var20_24 = var16_19 != null && (var19_23 = var16_19.length()) > 0 ? var16_19 : null;
                    var16_19 = var12_15.getIntent();
                    var18_22 = "extra_action_type";
                    var21_25 = var16_19.getStringExtra(var18_22);
                    var22_26 = var13_16.getReportReasonId();
                    var13_16 = PostFeedbackInputActivity.o0((PostFeedbackInputActivity)var12_15);
                    var23_27 = var13_16.getContent();
                    var24_28 = var11_11 != null ? (var11_11 = CollectionsKt.e(var11_11)) : null;
                    var11_11 = PostFeedbackInputActivity.o0((PostFeedbackInputActivity)var12_15);
                    var11_11 = var11_11.getContact();
                    var11_11 = var11_11.getWhole();
                    if (var11_11 == null) ** GOTO lbl-1000
                    var16_19 = "^[A-Z]+ ";
                    var13_16 = new Regex((String)var16_19);
                    if ((var11_11 = var13_16.replace((CharSequence)var11_11, (String)(var16_19 = ""))) != null) {
                        while (true) {
                            var25_29 = var11_11;
                            break;
                        }
                    } else lbl-1000:
                    // 2 sources

                    {
                        var11_11 = PostFeedbackInputActivity.o0((PostFeedbackInputActivity)var12_15);
                        var11_11 = var11_11.getContact();
                        if ((var26_30 = (var11_11 = var11_11.getPhone()).length()) > 0) ** continue;
                        var25_29 = null;
                    }
                    var11_11 = new NegativeFeedbackRequest(var17_21, (String)var20_24, var21_25, var22_26, var23_27, (List)var24_28, (String)var25_29);
                    var12_15 = PostFeedbackInputActivity.p0((PostFeedbackInputActivity)var12_15);
                    var2_2.L$0 = null;
                    var2_2.label = var6_6;
                    var9_9 = false;
                    var10_10 = null;
                    var27_31 = 1;
                    var19_23 = 0;
                    var18_22 = null;
                    var15_17 = var12_15;
                    var12_15 = var11_11;
                    var13_16 = this;
                    var11_11 = b$a.b((xo.b)var15_17, null, (NegativeFeedbackRequest)var11_11, this, var27_31, null);
                    if (var11_11 != var3_3) ** GOTO lbl-1000
                    return var3_3;
                }
lbl-1000:
                // 2 sources

                {
                    var11_11 = (BaseDto)var11_11;
                    var11_11 = Result.constructor-impl(var11_11);
                    break block22;
                }
            }
            var15_17 = Result.Companion;
            var11_11 = Result.constructor-impl(ResultKt.a(var11_12));
        }
        var15_17 = var2_2.this$0;
        var9_9 = Result.isSuccess-impl(var11_11);
        if (var9_9) {
            var10_10 = var11_11;
            var10_10 = (BaseDto)var11_11;
            var12_15 = a.a;
            var10_10 = var10_10.getCode();
            var13_16 = new StringBuilder();
            var16_19 = "postNegativeFeedback success: code=";
            var13_16.append((String)var16_19);
            var13_16.append((String)var10_10);
            var10_10 = var13_16.toString();
            var12_15.c(var7_7, (String)var10_10, (boolean)var8_8);
            var10_10 = var15_17.getIntent();
            var12_15 = "extra_submit_toast_text";
            var10_10 = var10_10.getStringExtra((String)var12_15);
            if (var10_10 != null) {
                m.d((String)var10_10);
            }
            if ((var10_10 = var15_17.getIntent().getStringExtra(var5_5)) != null) {
                var12_15 = b.a.a();
                var12_15.e((String)var10_10);
            }
            var12_15 = NegativeFeedbackHelper.a;
            var12_15.j((String)var10_10);
            var15_17.finish();
        }
        var15_17 = var2_2.this$0;
        if ((var11_11 = Result.exceptionOrNull-impl(var11_11)) != null) {
            var10_10 = a.a;
            var11_11 = var11_11.getMessage();
            var12_15 = new StringBuilder();
            var13_16 = "postNegativeFeedback error: ";
            var12_15.append((String)var13_16);
            var12_15.append((String)var11_11);
            var11_11 = var12_15.toString();
            var10_10.i(var7_7, (String)var11_11, (boolean)var8_8);
            var4_4 = R$string.post_feedback_fail;
            m.e(var4_4);
            var11_11 = PostFeedbackInputActivity.n0((PostFeedbackInputActivity)var15_17).b;
            var11_11.setEnabled((boolean)var8_8);
            var15_17.finish();
        }
        return Unit.a;
    }
}

