/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.view;

import android.app.Activity;
import com.therouter.TheRouter;
import com.transsion.member.view.MemberProView;
import com.transsion.member.view.MemberProView$handlePurchaseSucceed$1$a;
import com.transsion.memberapi.IMemberApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberProView$handlePurchaseSucceed$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $buttonTitle;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ MemberProView this$0;

    MemberProView$handlePurchaseSucceed$1(MemberProView memberProView, String string2, String string3, Continuation continuation) {
        this.this$0 = memberProView;
        this.$title = string2;
        this.$buttonTitle = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberProView memberProView = this.this$0;
        String string2 = this.$title;
        String string3 = this.$buttonTitle;
        object = new MemberProView$handlePurchaseSucceed$1(memberProView, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberProView$handlePurchaseSucceed$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberProView$handlePurchaseSucceed$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = MemberProView.access$safeActivity(this.this$0);
            if (object == null) {
                return Unit.a;
            }
            n8 = 0;
            Object object2 = new Object[]{};
            Class<IMemberApi> clazz = IMemberApi.class;
            if ((object2 = (IMemberApi)TheRouter.d(clazz, (Object[])object2)) != null) {
                clazz = this.$title;
                String string2 = this.$buttonTitle;
                MemberProView memberProView = this.this$0;
                MemberProView$handlePurchaseSucceed$1$a memberProView$handlePurchaseSucceed$1$a = new MemberProView$handlePurchaseSucceed$1$a(memberProView);
                object2.y((Activity)object, (String)((Object)clazz), string2, memberProView$handlePurchaseSucceed$1$a);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

