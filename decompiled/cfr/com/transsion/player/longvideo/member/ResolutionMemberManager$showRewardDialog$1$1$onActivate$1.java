/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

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
import zx.e;

final class ResolutionMemberManager$showRewardDialog$1$1$onActivate$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isActivate;
    final /* synthetic */ e $listener;
    final /* synthetic */ a $longVdPlayerBean;
    int label;

    ResolutionMemberManager$showRewardDialog$1$1$onActivate$1(boolean bl, a a9, e e9, Continuation continuation) {
        this.$isActivate = bl;
        this.$longVdPlayerBean = a9;
        this.$listener = e9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isActivate;
        a a9 = this.$longVdPlayerBean;
        e e9 = this.$listener;
        object = new ResolutionMemberManager$showRewardDialog$1$1$onActivate$1(bl, a9, e9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ResolutionMemberManager$showRewardDialog$1$1$onActivate$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ResolutionMemberManager$showRewardDialog$1$1$onActivate$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            int n8;
            Object object2;
            block8: {
                int n9;
                block4: {
                    block5: {
                        block6: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block4;
                            if (n10 == n9) break block5;
                            if (n10 != n8) break block6;
                            ResultKt.b(object);
                            break block7;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block8;
                }
                ResultKt.b(object);
                boolean bl = this.$isActivate;
                if (bl) {
                    object = ResolutionMemberManager.a;
                    a a9 = this.$longVdPlayerBean;
                    this.label = n9;
                    if ((object = ((ResolutionMemberManager)object).i(a9, this)) == object2) {
                        return object2;
                    }
                }
            }
            this.label = n8;
            long l8 = 500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.$listener;
        if (object != null) {
            boolean bl = this.$isActivate;
            object.a(bl);
        }
        return Unit.a;
    }
}

