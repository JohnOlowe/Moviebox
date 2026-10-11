/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.MemberFragment;
import com.transsion.member.R$string;
import com.transsion.member.a0;
import com.transsion.member.dialog.PayFailedDialog;
import com.transsion.member.z;
import com.transsion.memberapi.SkuCategory;
import com.transsion.memberapi.SkuItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class MemberFragment$startPay$1$1$error$3
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberFragment this$0;

    MemberFragment$startPay$1$1$error$3(MemberFragment memberFragment, Continuation continuation) {
        this.this$0 = memberFragment;
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(MemberFragment memberFragment) {
        return MemberFragment$startPay$1$1$error$3.h(memberFragment);
    }

    public static /* synthetic */ Unit d(MemberFragment memberFragment) {
        return MemberFragment$startPay$1$1$error$3.g(memberFragment);
    }

    private static final Unit g(MemberFragment memberFragment) {
        Object object = MemberFragment.B0(memberFragment);
        if (object != null) {
            String string2 = ((SkuItem)object).getSkuId();
            object = ((SkuItem)object).getCategory();
            String string3 = SkuCategory.AUTO_RENEW.getValue();
            boolean bl = Intrinsics.c(object, string3);
            MemberFragment.H0(memberFragment, string2, bl);
        }
        return Unit.a;
    }

    private static final Unit h(MemberFragment memberFragment) {
        MemberFragment.C0(memberFragment);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberFragment memberFragment = this.this$0;
        object = new MemberFragment$startPay$1$1$error$3(memberFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberFragment$startPay$1$1$error$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberFragment$startPay$1$1$error$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            int n9;
            ResultKt.b(object);
            object = PayFailedDialog.k.a();
            Object object2 = this.this$0.getContext();
            int n10 = 0;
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
                n10 = R$string.member_pay_failed_dialog_feedback;
                object3 = ((Context)object2).getString(n10);
            }
            object = ((PayFailedDialog)object).t0((String)object3);
            object2 = this.this$0;
            object3 = new z((MemberFragment)object2);
            object = ((PayFailedDialog)object).w0((Function0)object3);
            object2 = this.this$0;
            object3 = new a0((MemberFragment)object2);
            object = ((PayFailedDialog)object).v0((Function0)object3);
            object2 = this.this$0;
            ((BaseDialog)object).l0((Fragment)object2, "PayFailedDialog");
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

