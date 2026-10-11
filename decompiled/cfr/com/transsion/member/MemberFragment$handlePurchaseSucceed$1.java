/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.a;
import com.therouter.TheRouter;
import com.transsion.member.MemberFragment;
import com.transsion.member.MemberFragment$handlePurchaseSucceed$1$a;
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

final class MemberFragment$handlePurchaseSucceed$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $buttonTitle;
    final /* synthetic */ String $title;
    int label;
    final /* synthetic */ MemberFragment this$0;

    MemberFragment$handlePurchaseSucceed$1(MemberFragment memberFragment, String string2, String string3, Continuation continuation) {
        this.this$0 = memberFragment;
        this.$title = string2;
        this.$buttonTitle = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberFragment memberFragment = this.this$0;
        String string2 = this.$title;
        String string3 = this.$buttonTitle;
        object = new MemberFragment$handlePurchaseSucceed$1(memberFragment, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberFragment$handlePurchaseSucceed$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberFragment$handlePurchaseSucceed$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.getActivity();
            Class<IMemberApi> clazz = a.b();
            boolean bl = Intrinsics.c(object, clazz);
            if (bl && (bl = ((Fragment)(object = this.this$0)).isVisible())) {
                bl = false;
                object = new Object[]{};
                clazz = IMemberApi.class;
                if ((object = (IMemberApi)TheRouter.d(clazz, (Object[])object)) != null) {
                    Object object2;
                    clazz = this.this$0.getActivity();
                    String string2 = this.$title;
                    String string3 = "";
                    if (string2 == null) {
                        string2 = string3;
                    }
                    if ((object2 = this.$buttonTitle) != null) {
                        string3 = object2;
                    }
                    MemberFragment memberFragment = this.this$0;
                    object2 = new MemberFragment$handlePurchaseSucceed$1$a(memberFragment);
                    object.y((Activity)((Object)clazz), string2, string3, (k)object2);
                }
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

