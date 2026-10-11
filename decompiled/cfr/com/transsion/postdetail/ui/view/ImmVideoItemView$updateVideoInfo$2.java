/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2$1;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2$2;
import com.transsion.postdetail.ui.view.ImmVideoItemView$updateVideoInfo$2$a;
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

final class ImmVideoItemView$updateVideoInfo$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ PostSubjectItem $item;
    int label;
    final /* synthetic */ ImmVideoItemView this$0;

    ImmVideoItemView$updateVideoInfo$2(PostSubjectItem postSubjectItem, ImmVideoItemView immVideoItemView, Continuation continuation) {
        this.$item = postSubjectItem;
        this.this$0 = immVideoItemView;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PostSubjectItem postSubjectItem = this.$item;
        ImmVideoItemView immVideoItemView = this.this$0;
        object = new ImmVideoItemView$updateVideoInfo$2(postSubjectItem, immVideoItemView, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ImmVideoItemView$updateVideoInfo$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ImmVideoItemView$updateVideoInfo$2)object).invokeSuspend(object2);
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
            ImmVideoItemView immVideoItemView = this.this$0;
            object = new ImmVideoItemView$updateVideoInfo$2$1((PostSubjectItem)object3, immVideoItemView, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new ImmVideoItemView$updateVideoInfo$2$2(null);
            object = d.f((b)object, (Function3)object3);
            immVideoItemView = this.this$0;
            object3 = new ImmVideoItemView$updateVideoInfo$2$a(immVideoItemView);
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

