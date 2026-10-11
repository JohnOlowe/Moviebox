/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.fragment;

import com.transsion.shorttv_pugc.base.fragment.PageStatusFragment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PageStatusFragment$onConnected$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PageStatusFragment this$0;

    PageStatusFragment$onConnected$1(PageStatusFragment pageStatusFragment, Continuation continuation) {
        this.this$0 = pageStatusFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PageStatusFragment pageStatusFragment = this.this$0;
        object = new PageStatusFragment$onConnected$1(pageStatusFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PageStatusFragment$onConnected$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PageStatusFragment$onConnected$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        this.this$0.showContentView();
        object = this.this$0;
        try {
            // empty try
        }
        catch (Throwable throwable) {
            Object object2 = ResultKt.a(throwable);
            Result.constructor-impl(object2);
            return Unit.a;
        }
        {
            ((PageStatusFragment)object).retryLoadData();
            object = Unit.a;
            Result.constructor-impl(object);
            return Unit.a;
        }
    }
}

