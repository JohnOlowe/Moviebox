/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SubjectListFragment$insertLast$1$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$insertLast$1$2(SubjectListFragment subjectListFragment, Continuation continuation) {
        this.this$0 = subjectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubjectListFragment subjectListFragment = this.this$0;
        object = new SubjectListFragment$insertLast$1$2(subjectListFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$insertLast$1$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$insertLast$1$2)object).invokeSuspend(object2);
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
            object = this.this$0;
            BiddingNativeManager biddingNativeManager = SubjectListFragment.access$getNativeManager$p((SubjectListFragment)object);
            if (biddingNativeManager == null) return Unit.a;
            this.label = n9;
            int n10 = 3;
            object = AbsAdBidding.w0(biddingNativeManager, 0, false, this, n10, null);
            if (object != object2) return Unit.a;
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

