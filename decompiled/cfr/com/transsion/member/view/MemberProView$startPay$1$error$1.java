/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import android.content.Context;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$string;
import com.transsion.member.dialog.PayFailedDialog;
import com.transsion.member.view.MemberProView;
import com.transsion.member.view.f0;
import com.transsion.member.view.g0;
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

final class MemberProView$startPay$1$error$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Integer $errorCode;
    final /* synthetic */ String $message;
    int label;
    final /* synthetic */ MemberProView this$0;

    MemberProView$startPay$1$error$1(MemberProView memberProView, Integer n8, String string2, Continuation continuation) {
        this.this$0 = memberProView;
        this.$errorCode = n8;
        this.$message = string2;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(MemberProView memberProView) {
        return MemberProView$startPay$1$error$1.g(memberProView);
    }

    public static /* synthetic */ Unit d(MemberProView memberProView) {
        return MemberProView$startPay$1$error$1.h(memberProView);
    }

    private static final Unit g(MemberProView memberProView) {
        Object object = MemberProView.access$getSelectedSkuItem$p(memberProView);
        if (object != null) {
            if ((object = ((MemberPriceItem)object).getSkuId()) == null) {
                object = "";
            }
            int n8 = 2;
            MemberProView.x(memberProView, (String)object, false, n8, null);
        }
        return Unit.a;
    }

    private static final Unit h(MemberProView memberProView) {
        MemberProView.access$jumpToFeedBack(memberProView);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberProView memberProView = this.this$0;
        Integer n8 = this.$errorCode;
        String string2 = this.$message;
        object = new MemberProView$startPay$1$error$1(memberProView, n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberProView$startPay$1$error$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberProView$startPay$1$error$1)object).invokeSuspend(object2);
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
            Function0 function0 = new f0((MemberProView)object2);
            object = ((PayFailedDialog)object).w0(function0);
            object2 = this.this$0;
            function0 = new g0((MemberProView)object2);
            object = ((PayFailedDialog)object).v0(function0);
            object2 = MemberProView.access$getHostActivity$p(this.this$0);
            if (object2 != null) {
                object3 = object2 = ((Reference)object2).get();
                object3 = (Activity)object2;
            }
            object2 = "PayFailedDialog";
            ((BaseDialog)object).k0((Context)object3, (String)object2);
            object = MemberProView.access$getPurchaseListener$p(this.this$0);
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

