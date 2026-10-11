/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$string;
import com.transsion.member.dialog.PayFailedDialog;
import com.transsion.member.view.MemberBasicView;
import com.transsion.member.view.n;
import com.transsion.member.view.o;
import com.transsion.memberapi.MemberPriceItem;
import java.lang.ref.Reference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberBasicView$startPay$1$error$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $errorCode;
    final /* synthetic */ String $message;
    int label;
    final /* synthetic */ MemberBasicView this$0;

    MemberBasicView$startPay$1$error$1(MemberBasicView memberBasicView, Integer n8, String string2, Continuation continuation) {
        this.this$0 = memberBasicView;
        this.$errorCode = n8;
        this.$message = string2;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(MemberBasicView memberBasicView) {
        return MemberBasicView$startPay$1$error$1.h(memberBasicView);
    }

    public static /* synthetic */ Unit d(MemberBasicView memberBasicView) {
        return MemberBasicView$startPay$1$error$1.g(memberBasicView);
    }

    private static final Unit g(MemberBasicView memberBasicView) {
        Object object = MemberBasicView.access$getSelectedSkuItem$p(memberBasicView);
        if (object != null) {
            if ((object = ((MemberPriceItem)object).getSkuId()) == null) {
                object = "";
            }
            int n8 = 2;
            MemberBasicView.v(memberBasicView, (String)object, false, n8, null);
        }
        return Unit.a;
    }

    private static final Unit h(MemberBasicView memberBasicView) {
        MemberBasicView.access$jumpToFeedBack(memberBasicView);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberBasicView memberBasicView = this.this$0;
        Integer n8 = this.$errorCode;
        String string2 = this.$message;
        object = new MemberBasicView$startPay$1$error$1(memberBasicView, n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberBasicView$startPay$1$error$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberBasicView$startPay$1$error$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = PayFailedDialog.k.a();
            Object object2 = this.this$0.getContext();
            Object object3 = null;
            if (object2 != null) {
                n9 = R$string.member_pay_failed;
                object2 = ((Context)object2).getString(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((PayFailedDialog)object).y0((String)object2);
            object2 = this.this$0.getContext();
            if (object2 != null) {
                n9 = R$string.member_pay_failed_dialog_content;
                object2 = ((Context)object2).getString(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((PayFailedDialog)object).u0((String)object2);
            object2 = this.this$0.getContext();
            if (object2 != null) {
                n9 = R$string.member_pay_failed_dialog_retry;
                object2 = ((Context)object2).getString(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((PayFailedDialog)object).x0((String)object2);
            object2 = this.this$0.getContext();
            if (object2 != null) {
                n9 = R$string.member_pay_failed_dialog_feedback;
                object2 = ((Context)object2).getString(n9);
            } else {
                n8 = 0;
                object2 = null;
            }
            object = ((PayFailedDialog)object).t0((String)object2);
            object2 = this.this$0;
            Function0 function0 = new n((MemberBasicView)object2);
            object = ((PayFailedDialog)object).w0(function0);
            object2 = this.this$0;
            function0 = new o((MemberBasicView)object2);
            object = ((PayFailedDialog)object).v0(function0);
            object2 = MemberBasicView.access$getHostActivity$p(this.this$0);
            if (object2 != null) {
                object3 = object2 = ((Reference)object2).get();
                object3 = (Activity)object2;
            }
            object2 = "PayFailedDialog";
            ((BaseDialog)object).k0((Context)object3, (String)object2);
            object = MemberBasicView.access$getPurchaseListener$p(this.this$0);
            if (object != null) {
                object2 = this.$errorCode;
                object3 = this.$message;
                object.a((Integer)object2, (String)object3);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

