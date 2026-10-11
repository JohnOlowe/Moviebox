/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$updateVideoInfo$1$1;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$updateVideoInfo$1$2;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView$updateVideoInfo$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ShortTvImmVideoItemView$updateVideoInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Subject $item;
    int label;
    final /* synthetic */ ShortTvImmVideoItemView this$0;

    ShortTvImmVideoItemView$updateVideoInfo$1(Subject subject, ShortTvImmVideoItemView shortTvImmVideoItemView, Continuation continuation) {
        this.$item = subject;
        this.this$0 = shortTvImmVideoItemView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Subject subject = this.$item;
        ShortTvImmVideoItemView shortTvImmVideoItemView = this.this$0;
        object = new ShortTvImmVideoItemView$updateVideoInfo$1(subject, shortTvImmVideoItemView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvImmVideoItemView$updateVideoInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvImmVideoItemView$updateVideoInfo$1)object).invokeSuspend(object2);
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
            Object object3 = this.$item;
            ShortTvImmVideoItemView shortTvImmVideoItemView = this.this$0;
            object = new ShortTvImmVideoItemView$updateVideoInfo$1$1((Subject)object3, shortTvImmVideoItemView, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new ShortTvImmVideoItemView$updateVideoInfo$1$2(null);
            object = d.f((b)object, (Function3)object3);
            shortTvImmVideoItemView = this.this$0;
            object3 = new ShortTvImmVideoItemView$updateVideoInfo$1$a(shortTvImmVideoItemView);
            this.label = n9;
            object = object.a((c)object3, this);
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

