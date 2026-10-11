/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.transsion.baselib.db.member.MemberResolutionDao;
import com.transsion.player.longvideo.member.ResolutionMemberManager;
import com.transsion.player.longvideo.member.k;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ResolutionMemberManager$unlock$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $curBean;
    int label;

    ResolutionMemberManager$unlock$2(a a9, Continuation continuation) {
        this.$curBean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$curBean;
        object = new ResolutionMemberManager$unlock$2(a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ResolutionMemberManager$unlock$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ResolutionMemberManager$unlock$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        CharSequence charSequence;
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
            MemberResolutionDao memberResolutionDao = ResolutionMemberManager.c(ResolutionMemberManager.a);
            charSequence = this.$curBean.o();
            int n10 = this.$curBean.l();
            int n11 = this.$curBean.e();
            this.label = n9;
            boolean bl = true;
            object = memberResolutionDao.f((String)charSequence, n10, n11, bl, this);
            if (object == object2) {
                return object2;
            }
        }
        object = k.a;
        object2 = ResolutionMemberManager.b(ResolutionMemberManager.a);
        String string2 = this.$curBean.o();
        n9 = this.$curBean.l();
        int n12 = this.$curBean.e();
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append((String)object2);
        ((StringBuilder)charSequence).append(" --> unlock() --> \u89e3\u9501\u9ad8\u6e05\u89c6\u9891\u64ad\u653e\u6743\u9650 --> subjectId = ");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" ep = ");
        ((StringBuilder)charSequence).append(n9);
        ((StringBuilder)charSequence).append(" se = ");
        ((StringBuilder)charSequence).append(n12);
        object2 = ((StringBuilder)charSequence).toString();
        ((k)object).a((String)object2);
        return Unit.a;
    }
}

