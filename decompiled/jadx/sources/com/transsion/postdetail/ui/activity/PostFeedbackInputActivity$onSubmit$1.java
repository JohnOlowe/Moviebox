package com.transsion.postdetail.ui.activity;

import com.transsion.postdetail.bean.ReportReason;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$onSubmit$1", f = "PostFeedbackInputActivity.kt", l = {174, 195}, m = "invokeSuspend")
/* compiled from: source */
final class PostFeedbackInputActivity$onSubmit$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ReportReason $selectedReason;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PostFeedbackInputActivity this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PostFeedbackInputActivity$onSubmit$1(PostFeedbackInputActivity postFeedbackInputActivity, ReportReason reportReason, Continuation<? super PostFeedbackInputActivity$onSubmit$1> continuation) {
        super(2, continuation);
        this.this$0 = postFeedbackInputActivity;
        this.$selectedReason = reportReason;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PostFeedbackInputActivity$onSubmit$1 postFeedbackInputActivity$onSubmit$1 = new PostFeedbackInputActivity$onSubmit$1(this.this$0, this.$selectedReason, continuation);
        postFeedbackInputActivity$onSubmit$1.L$0 = obj;
        return postFeedbackInputActivity$onSubmit$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d0 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d2 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00eb A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f2 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0102 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0127 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0128 A[Catch:{ all -> 0x001c }] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0145 A[Catch:{ all -> 0x001c }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x015f  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01ae  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            r7 = r20
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r7.label
            java.lang.String r9 = "extra_post_id"
            r1 = 2
            java.lang.String r10 = "PostFeedbackInputActivity"
            r11 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0033
            if (r0 == r11) goto L_0x0027
            if (r0 != r1) goto L_0x001f
            kotlin.ResultKt.b(r21)     // Catch:{ all -> 0x001c }
            r0 = r21
            goto L_0x0146
        L_0x001c:
            r0 = move-exception
            goto L_0x014d
        L_0x001f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0027:
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            kotlin.ResultKt.b(r21)     // Catch:{ all -> 0x0031 }
            r0 = r21
            goto L_0x0060
        L_0x0031:
            r0 = move-exception
            goto L_0x0067
        L_0x0033:
            kotlin.ResultKt.b(r21)
            java.lang.Object r0 = r7.L$0
            kotlinx.coroutines.n0 r0 = (kotlinx.coroutines.n0) r0
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r3 = r7.this$0
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r3 = r3.v0()
            java.lang.String r3 = r3.getImagePath()
            if (r3 == 0) goto L_0x00af
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r3 = r7.this$0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0031 }
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r4 = r3.v0()     // Catch:{ all -> 0x0031 }
            java.lang.String r4 = r4.getImagePath()     // Catch:{ all -> 0x0031 }
            kotlin.jvm.internal.Intrinsics.e(r4)     // Catch:{ all -> 0x0031 }
            r7.L$0 = r0     // Catch:{ all -> 0x0031 }
            r7.label = r11     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r3.H0(r4, r7)     // Catch:{ all -> 0x0031 }
            if (r0 != r8) goto L_0x0060
            return r8
        L_0x0060:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0031 }
            goto L_0x0071
        L_0x0067:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0071:
            boolean r3 = kotlin.Result.m7isFailureimpl(r0)
            if (r3 == 0) goto L_0x00a5
            lg.a$a r1 = lg.a.f27369a
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0083
            java.lang.String r2 = r0.getMessage()
        L_0x0083:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "upload image failed: "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.i(r10, r0, r11)
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r0 = r7.this$0
            so.e r0 = r0.u0()
            androidx.appcompat.widget.AppCompatButton r0 = r0.f63330b
            r0.setEnabled(r11)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00a5:
            boolean r3 = kotlin.Result.m7isFailureimpl(r0)
            if (r3 == 0) goto L_0x00ac
            r0 = r2
        L_0x00ac:
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x00b0
        L_0x00af:
            r0 = r2
        L_0x00b0:
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r3 = r7.this$0
            com.transsion.postdetail.bean.ReportReason r4 = r7.$selectedReason
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch:{ all -> 0x001c }
            android.content.Intent r5 = r3.getIntent()     // Catch:{ all -> 0x001c }
            java.lang.String r13 = r5.getStringExtra(r9)     // Catch:{ all -> 0x001c }
            android.content.Intent r5 = r3.getIntent()     // Catch:{ all -> 0x001c }
            java.lang.String r6 = "extra_author_id"
            java.lang.String r5 = r5.getStringExtra(r6)     // Catch:{ all -> 0x001c }
            if (r5 == 0) goto L_0x00d2
            int r6 = r5.length()     // Catch:{ all -> 0x001c }
            if (r6 <= 0) goto L_0x00d2
            r14 = r5
            goto L_0x00d3
        L_0x00d2:
            r14 = r2
        L_0x00d3:
            android.content.Intent r5 = r3.getIntent()     // Catch:{ all -> 0x001c }
            java.lang.String r6 = "extra_action_type"
            java.lang.String r15 = r5.getStringExtra(r6)     // Catch:{ all -> 0x001c }
            java.lang.String r16 = r4.getReportReasonId()     // Catch:{ all -> 0x001c }
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r4 = r3.v0()     // Catch:{ all -> 0x001c }
            java.lang.String r17 = r4.getContent()     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x00f2
            java.util.List r0 = kotlin.collections.CollectionsKt.e(r0)     // Catch:{ all -> 0x001c }
            r18 = r0
            goto L_0x00f4
        L_0x00f2:
            r18 = r2
        L_0x00f4:
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r0 = r3.v0()     // Catch:{ all -> 0x001c }
            com.transsion.usercenter.setting.labelsfeedback.model.FBContact r0 = r0.getContact()     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r0.getWhole()     // Catch:{ all -> 0x001c }
            if (r0 == 0) goto L_0x0115
            kotlin.text.Regex r4 = new kotlin.text.Regex     // Catch:{ all -> 0x001c }
            java.lang.String r5 = "^[A-Z]+ "
            r4.<init>((java.lang.String) r5)     // Catch:{ all -> 0x001c }
            java.lang.String r5 = ""
            java.lang.String r0 = r4.replace((java.lang.CharSequence) r0, (java.lang.String) r5)     // Catch:{ all -> 0x001c }
            if (r0 != 0) goto L_0x0112
            goto L_0x0115
        L_0x0112:
            r19 = r0
            goto L_0x012a
        L_0x0115:
            com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel r0 = r3.v0()     // Catch:{ all -> 0x001c }
            com.transsion.usercenter.setting.labelsfeedback.model.FBContact r0 = r0.getContact()     // Catch:{ all -> 0x001c }
            java.lang.String r0 = r0.getPhone()     // Catch:{ all -> 0x001c }
            int r4 = r0.length()     // Catch:{ all -> 0x001c }
            if (r4 <= 0) goto L_0x0128
            goto L_0x0112
        L_0x0128:
            r19 = r2
        L_0x012a:
            com.transsion.postdetail.bean.NegativeFeedbackRequest r0 = new com.transsion.postdetail.bean.NegativeFeedbackRequest     // Catch:{ all -> 0x001c }
            r12 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x001c }
            xo.b r3 = r3.y0()     // Catch:{ all -> 0x001c }
            r7.L$0 = r2     // Catch:{ all -> 0x001c }
            r7.label = r1     // Catch:{ all -> 0x001c }
            r2 = 0
            r5 = 1
            r6 = 0
            r1 = r3
            r3 = r0
            r4 = r20
            java.lang.Object r0 = xo.b.a.b(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x001c }
            if (r0 != r8) goto L_0x0146
            return r8
        L_0x0146:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0     // Catch:{ all -> 0x001c }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x001c }
            goto L_0x0157
        L_0x014d:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0157:
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r1 = r7.this$0
            boolean r2 = kotlin.Result.m8isSuccessimpl(r0)
            if (r2 == 0) goto L_0x01a6
            r2 = r0
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2
            lg.a$a r3 = lg.a.f27369a
            java.lang.String r2 = r2.getCode()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "postNegativeFeedback success: code="
            r4.append(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.c(r10, r2, r11)
            android.content.Intent r2 = r1.getIntent()
            java.lang.String r3 = "extra_submit_toast_text"
            java.lang.String r2 = r2.getStringExtra(r3)
            if (r2 == 0) goto L_0x018b
            com.transsion.baseui.util.m.d(r2)
        L_0x018b:
            android.content.Intent r2 = r1.getIntent()
            java.lang.String r2 = r2.getStringExtra(r9)
            if (r2 == 0) goto L_0x019e
            ty.b$a r3 = ty.b.f77254a
            ty.b r3 = r3.a()
            r3.e(r2)
        L_0x019e:
            com.transsion.postdetail.helper.NegativeFeedbackHelper r3 = com.transsion.postdetail.helper.NegativeFeedbackHelper.f57738a
            r3.j(r2)
            r1.finish()
        L_0x01a6:
            com.transsion.postdetail.ui.activity.PostFeedbackInputActivity r1 = r7.this$0
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x01d9
            lg.a$a r2 = lg.a.f27369a
            java.lang.String r0 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "postNegativeFeedback error: "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.i(r10, r0, r11)
            int r0 = com.transsion.postdetail.R$string.post_feedback_fail
            com.transsion.baseui.util.m.e(r0)
            so.e r0 = r1.u0()
            androidx.appcompat.widget.AppCompatButton r0 = r0.f63330b
            r0.setEnabled(r11)
            r1.finish()
        L_0x01d9:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$onSubmit$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PostFeedbackInputActivity$onSubmit$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
