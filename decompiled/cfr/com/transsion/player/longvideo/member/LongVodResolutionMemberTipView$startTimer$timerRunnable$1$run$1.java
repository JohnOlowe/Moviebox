/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Continuation continuation) {
        this.this$0 = longVodResolutionMemberTipView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.this$0;
        object = new LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1(longVodResolutionMemberTipView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodResolutionMemberTipView$startTimer$timerRunnable$1$run$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = LongVodResolutionMemberTipView.access$getCurBean$p(this.this$0);
            if (object == null) return Unit.a;
            object = this.this$0;
            ResolutionMemberManager resolutionMemberManager = ResolutionMemberManager.a;
            object = LongVodResolutionMemberTipView.access$getCurBean$p((LongVodResolutionMemberTipView)object);
            this.label = n9;
            if ((object = resolutionMemberManager.j((a)object, this)) != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

