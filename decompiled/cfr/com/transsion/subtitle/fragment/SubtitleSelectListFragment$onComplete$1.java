/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import com.transsion.subtitle.a;
import com.transsion.subtitle.fragment.SubtitleSelectListFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class SubtitleSelectListFragment$onComplete$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubtitleSelectListFragment this$0;

    SubtitleSelectListFragment$onComplete$1(SubtitleSelectListFragment subtitleSelectListFragment, Continuation continuation) {
        this.this$0 = subtitleSelectListFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SubtitleSelectListFragment subtitleSelectListFragment = this.this$0;
        SubtitleSelectListFragment$onComplete$1 subtitleSelectListFragment$onComplete$1 = new SubtitleSelectListFragment$onComplete$1(subtitleSelectListFragment, continuation);
        subtitleSelectListFragment$onComplete$1.L$0 = object;
        return subtitleSelectListFragment$onComplete$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubtitleSelectListFragment$onComplete$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubtitleSelectListFragment$onComplete$1)object).invokeSuspend(object2);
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
            object3 = (n0)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.L$0 = object = (n0)this.L$0;
            this.label = n9;
            long l8 = 500L;
            object2 = u0.a(l8, this);
            if (object2 == object3) {
                return object3;
            }
            object3 = object;
        }
        object = a.a;
        object3 = object3.getClass().getSimpleName();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(" --> onComplete() --> \u5237\u65b0\u5217\u8868 --> \u5237\u65b0\u72b6\u6001");
        object3 = ((StringBuilder)object2).toString();
        ((a)object).a((String)object3);
        this.this$0.onHiddenChanged(false);
        return Unit.a;
    }
}

