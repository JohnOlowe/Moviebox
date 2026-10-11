package com.transsion.moviedetail.fragment;

import com.transsion.edcation.bean.CourseBean;
import com.transsion.moviedetail.fragment.ForYouFragment$initData$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.transsion.moviedetail.fragment.ForYouFragment$initData$1$1$1", f = "ForYouFragment.kt", l = {258}, m = "emit")
/* compiled from: source */
final class ForYouFragment$initData$1$1$1$emit$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ForYouFragment$initData$1.AnonymousClass1.AnonymousClass1 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ForYouFragment$initData$1$1$1$emit$1(ForYouFragment$initData$1.AnonymousClass1.AnonymousClass1 r12, Continuation<? super ForYouFragment$initData$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = r12;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((CourseBean) null, this);
    }
}
