/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a;
import com.therouter.TheRouter;
import com.transsion.member.MemberPremiumFragment;
import com.transsion.member.MemberPremiumFragment$handlePurchaseSucceed$1$a;
import com.transsion.memberapi.IMemberApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import zm.k;

final class MemberPremiumFragment$handlePurchaseSucceed$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $buttonTitle;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ MemberPremiumFragment this$0;

    MemberPremiumFragment$handlePurchaseSucceed$1(MemberPremiumFragment memberPremiumFragment, String string2, String string3, Continuation continuation) {
        this.this$0 = memberPremiumFragment;
        this.$title = string2;
        this.$buttonTitle = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberPremiumFragment memberPremiumFragment = this.this$0;
        String string2 = this.$title;
        String string3 = this.$buttonTitle;
        object = new MemberPremiumFragment$handlePurchaseSucceed$1(memberPremiumFragment, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberPremiumFragment$handlePurchaseSucceed$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberPremiumFragment$handlePurchaseSucceed$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.getActivity();
            if (object == null) {
                return Unit.a;
            }
            Object object2 = a.b();
            n8 = Intrinsics.c(object, object2) ? 1 : 0;
            if (n8 != 0 && (n8 = (int)((object2 = this.this$0).isVisible() ? 1 : 0)) != 0) {
                n8 = 0;
                object2 = new Object[]{};
                Class<IMemberApi> clazz = IMemberApi.class;
                if ((object2 = (IMemberApi)TheRouter.d(clazz, object2)) != null) {
                    Object object3;
                    clazz = this.$title;
                    String string2 = "";
                    if (clazz == null) {
                        clazz = string2;
                    }
                    if ((object3 = this.$buttonTitle) != null) {
                        string2 = object3;
                    }
                    object3 = new MemberPremiumFragment$handlePurchaseSucceed$1$a((FragmentActivity)object);
                    object2.y((Activity)object, (String)((Object)clazz), string2, (k)object3);
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

