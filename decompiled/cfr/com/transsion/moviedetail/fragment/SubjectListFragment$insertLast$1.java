/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import androidx.lifecycle.v;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1$2;
import com.transsion.moviedetail.fragment.SubjectListFragment$insertLast$1$a;
import di.a;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class SubjectListFragment$insertLast$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ List $dataList;
    int label;
    final /* synthetic */ SubjectListFragment this$0;

    SubjectListFragment$insertLast$1(SubjectListFragment subjectListFragment, List list2, Continuation continuation) {
        this.this$0 = subjectListFragment;
        this.$dataList = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubjectListFragment subjectListFragment = this.this$0;
        List list2 = this.$dataList;
        object = new SubjectListFragment$insertLast$1(subjectListFragment, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubjectListFragment$insertLast$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubjectListFragment$insertLast$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            Object object2 = new BiddingNativeManager();
            SubjectListFragment.access$setNativeManager$p((SubjectListFragment)object, (BiddingNativeManager)object2);
            object = SubjectListFragment.access$getNativeManager$p(this.this$0);
            if (object != null) {
                object2 = "SubjectDetailRecommendScene";
                ((AbsAdBidding)object).O0((String)object2);
            }
            if ((object = SubjectListFragment.access$getNativeManager$p(this.this$0)) != null) {
                SubjectListFragment subjectListFragment = this.this$0;
                List list2 = this.$dataList;
                object2 = new SubjectListFragment$insertLast$1$a(subjectListFragment, list2);
                ((AbsAdBidding)object).N0((a)object2);
            }
            object2 = v.a(this.this$0);
            object = this.this$0;
            SubjectListFragment$insertLast$1$2 subjectListFragment$insertLast$1$2 = new SubjectListFragment$insertLast$1$2((SubjectListFragment)object, null);
            i.d((n0)object2, null, null, subjectListFragment$insertLast$1$2, 3, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

