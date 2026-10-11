/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class LongVodMemberNoFreeResolutionView$unlock$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LongVodMemberNoFreeResolutionView this$0;

    LongVodMemberNoFreeResolutionView$unlock$1(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, Continuation continuation) {
        this.this$0 = longVodMemberNoFreeResolutionView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView = this.this$0;
        object = new LongVodMemberNoFreeResolutionView$unlock$1(longVodMemberNoFreeResolutionView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodMemberNoFreeResolutionView$unlock$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodMemberNoFreeResolutionView$unlock$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            int n8;
            Object object2;
            block7: {
                int n9;
                block3: {
                    block4: {
                        block5: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n9) break block4;
                            if (n10 != n8) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object = ResolutionMemberManager.a;
                a a9 = LongVodMemberNoFreeResolutionView.access$getBean$p(this.this$0);
                this.label = n9;
                object = ((ResolutionMemberManager)object).i(a9, this);
                if (object == object2) {
                    return object2;
                }
            }
            this.label = n8;
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = LongVodMemberNoFreeResolutionView.access$getListener$p(this.this$0);
        if (object != null) {
            object.onSuccess();
        }
        return Unit.a;
    }
}

