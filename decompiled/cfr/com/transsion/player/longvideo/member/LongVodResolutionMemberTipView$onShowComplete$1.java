/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.os.Handler;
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

final class LongVodResolutionMemberTipView$onShowComplete$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    LongVodResolutionMemberTipView$onShowComplete$1(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Continuation continuation) {
        this.this$0 = longVodResolutionMemberTipView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.this$0;
        object = new LongVodResolutionMemberTipView$onShowComplete$1(longVodResolutionMemberTipView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodResolutionMemberTipView$onShowComplete$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodResolutionMemberTipView$onShowComplete$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            block6: {
                int n8;
                block4: {
                    block5: {
                        object2 = IntrinsicsKt.f();
                        int n9 = this.label;
                        n8 = 1;
                        if (n9 == 0) break block4;
                        if (n9 != n8) break block5;
                        object2 = (LongVodResolutionMemberTipView)this.L$0;
                        ResultKt.b(object);
                        break block6;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = LongVodResolutionMemberTipView.access$getCurBean$p(this.this$0);
                if (object == null) break block7;
                object = this.this$0;
                Object object3 = ResolutionMemberManager.a;
                a a9 = LongVodResolutionMemberTipView.access$getCurBean$p((LongVodResolutionMemberTipView)object);
                this.L$0 = object;
                this.label = n8;
                if ((object3 = ((ResolutionMemberManager)object3).j(a9, this)) == object2) {
                    return object2;
                }
                object2 = object;
            }
            object = LongVodResolutionMemberTipView.access$getHandler$p((LongVodResolutionMemberTipView)object2);
            object2 = null;
            ((Handler)object).removeCallbacksAndMessages(null);
        }
        return Unit.a;
    }
}

