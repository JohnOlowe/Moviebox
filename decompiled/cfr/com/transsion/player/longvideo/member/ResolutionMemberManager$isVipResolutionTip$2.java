/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ResolutionMemberManager$isVipResolutionTip$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $curBean;
    int label;

    ResolutionMemberManager$isVipResolutionTip$2(a a9, Continuation continuation) {
        this.$curBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$curBean;
        object = new ResolutionMemberManager$isVipResolutionTip$2(a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ResolutionMemberManager$isVipResolutionTip$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ResolutionMemberManager$isVipResolutionTip$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = ResolutionMemberManager.c(ResolutionMemberManager.a);
            String string2 = this.$curBean.o();
            a a9 = this.$curBean;
            int n10 = a9.l();
            a a10 = this.$curBean;
            int n11 = a10.e();
            this.label = n9;
            object = object.b(string2, n10, n11, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (MemberResolutionBean)object;
        if (object != null && (object = ((MemberResolutionBean)object).getVipResolutionTip()) != null) {
            bl = (Boolean)object;
            return Boxing.a(bl);
        }
        bl = false;
        return Boxing.a(bl);
    }
}

