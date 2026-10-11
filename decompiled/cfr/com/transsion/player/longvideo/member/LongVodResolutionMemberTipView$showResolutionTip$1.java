/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import com.therouter.TheRouter;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.memberapi.IMemberApi;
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
import ok.c;

final class LongVodResolutionMemberTipView$showResolutionTip$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $curBean;
    final /* synthetic */ boolean $hasAtLeast720P;
    final /* synthetic */ Integer $target;
    int label;
    final /* synthetic */ LongVodResolutionMemberTipView this$0;

    LongVodResolutionMemberTipView$showResolutionTip$1(a a9, LongVodResolutionMemberTipView longVodResolutionMemberTipView, boolean bl, Integer n8, Continuation continuation) {
        this.$curBean = a9;
        this.this$0 = longVodResolutionMemberTipView;
        this.$hasAtLeast720P = bl;
        this.$target = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$curBean;
        LongVodResolutionMemberTipView longVodResolutionMemberTipView = this.this$0;
        boolean bl = this.$hasAtLeast720P;
        Integer n8 = this.$target;
        object = new LongVodResolutionMemberTipView$showResolutionTip$1(a9, longVodResolutionMemberTipView, bl, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodResolutionMemberTipView$showResolutionTip$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodResolutionMemberTipView$showResolutionTip$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
            object = ResolutionMemberManager.a;
            object2 = this.$curBean;
            this.label = n9;
            object = ((ResolutionMemberManager)object).f((a)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        object = (Boolean)object;
        boolean bl = (Boolean)object;
        if (bl) {
            object = c.a;
            object3 = LongVodResolutionMemberTipView.access$getClassTag(this.this$0);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append(" --> showResolutionTip() --> \u5df2\u51fa\u73b0\u8fc7\uff0c\u4e0d\u663e\u793a");
            object3 = ((StringBuilder)object2).toString();
            ((c)object).a((String)object3);
            return Unit.a;
        }
        object3 = null;
        object2 = new Object[0];
        object = (IMemberApi)TheRouter.d(IMemberApi.class, (Object[])object2);
        if (object != null) {
            bl = object.c();
        } else {
            bl = false;
            object = null;
        }
        if (!bl && (n8 = (int)(this.$hasAtLeast720P ? 1 : 0)) != 0) {
            this.this$0.setVisibility(0);
            object3 = this.this$0;
            object2 = this.$curBean;
            LongVodResolutionMemberTipView.access$setCurBean$p((LongVodResolutionMemberTipView)object3, (a)object2);
            object3 = r.a;
            object2 = this.this$0;
            ((r)object3).g((r$a)object2);
            LongVodResolutionMemberTipView.access$startTimer(this.this$0);
            object3 = c.a;
            object2 = LongVodResolutionMemberTipView.access$getClassTag(this.this$0);
            Integer n10 = this.$target;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            object2 = " --> showResolutionTip() --> isMember = ";
            stringBuilder.append((String)object2);
            stringBuilder.append(bl);
            stringBuilder.append(" --> \u53f3\u4e0b\u89d2\u63d0\u793a --> target = ");
            stringBuilder.append(n10);
            object = stringBuilder.toString();
            ((c)object3).a((String)object);
        }
        return Unit.a;
    }
}

