/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.commercialization.task.MemberPageVideoTaskDialog;
import di.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MemberPageVideoTaskDialog$onViewCreated$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MemberPageVideoTaskDialog this$0;

    MemberPageVideoTaskDialog$onViewCreated$1(MemberPageVideoTaskDialog memberPageVideoTaskDialog, Continuation continuation) {
        this.this$0 = memberPageVideoTaskDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MemberPageVideoTaskDialog memberPageVideoTaskDialog = this.this$0;
        object = new MemberPageVideoTaskDialog$onViewCreated$1(memberPageVideoTaskDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MemberPageVideoTaskDialog$onViewCreated$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MemberPageVideoTaskDialog$onViewCreated$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        BiddingVideoManager biddingVideoManager;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.this$0;
        Object object3 = new BiddingVideoManager();
        MemberPageVideoTaskDialog.s0((MemberPageVideoTaskDialog)object, (BiddingVideoManager)object3);
        object = MemberPageVideoTaskDialog.q0(this.this$0);
        if (object != null) {
            object3 = "MemberPageVideoTaskScene";
            ((AbsAdBidding)object).O0((String)object3);
        }
        if ((object = MemberPageVideoTaskDialog.q0(this.this$0)) != null) {
            object3 = MemberPageVideoTaskDialog.p0(this.this$0);
            ((AbsAdBidding)object).N0((a)object3);
        }
        if ((biddingVideoManager = MemberPageVideoTaskDialog.q0((MemberPageVideoTaskDialog)(object = this.this$0))) == null) return Unit.a;
        this.label = n9;
        int n10 = 3;
        object = AbsAdBidding.w0(biddingVideoManager, 0, false, this, n10, null);
        if (object != object2) return Unit.a;
        return object2;
    }
}

