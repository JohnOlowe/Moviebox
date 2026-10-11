/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import androidx.fragment.app.FragmentActivity;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.IMemberApi$a;
import com.transsion.memberapi.MemberSource;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment;
import com.transsion.player.longvideo.member.ResolutionUnlockFragment$typeMember$1$1$2$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ResolutionUnlockFragment$typeMember$1$1$2$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ ResolutionUnlockFragment this$0;

    ResolutionUnlockFragment$typeMember$1$1$2$1(ResolutionUnlockFragment resolutionUnlockFragment, Continuation continuation) {
        this.this$0 = resolutionUnlockFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ResolutionUnlockFragment resolutionUnlockFragment = this.this$0;
        object = new ResolutionUnlockFragment$typeMember$1$1$2$1(resolutionUnlockFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ResolutionUnlockFragment$typeMember$1$1$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ResolutionUnlockFragment$typeMember$1$1$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = new Object[]{};
            Object object2 = object = TheRouter.d(IMemberApi.class, object);
            object2 = (IMemberApi)object;
            if (object2 != null) {
                FragmentActivity fragmentActivity = this.this$0.getActivity();
                MemberSource memberSource = MemberSource.THREE_IN_ONE_POPUP;
                object = this.this$0;
                ResolutionUnlockFragment$typeMember$1$1$2$1$a resolutionUnlockFragment$typeMember$1$1$2$1$a = new ResolutionUnlockFragment$typeMember$1$1$2$1$a((ResolutionUnlockFragment)object);
                int n9 = 24;
                IMemberApi$a.c((IMemberApi)object2, fragmentActivity, memberSource, resolutionUnlockFragment$typeMember$1$1$2$1$a, false, null, n9, null);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

