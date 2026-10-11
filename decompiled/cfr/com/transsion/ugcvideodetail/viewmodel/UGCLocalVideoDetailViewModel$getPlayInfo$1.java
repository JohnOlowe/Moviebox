/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$getPlayInfo$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$getPlayInfo$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCLocalVideoDetailViewModel$getPlayInfo$1$a;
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

final class UGCLocalVideoDetailViewModel$getPlayInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resourceId;
    int label;
    final /* synthetic */ UGCLocalVideoDetailViewModel this$0;

    UGCLocalVideoDetailViewModel$getPlayInfo$1(String string2, UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel, Continuation continuation) {
        this.$resourceId = string2;
        this.this$0 = uGCLocalVideoDetailViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$resourceId;
        UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel = this.this$0;
        object = new UGCLocalVideoDetailViewModel$getPlayInfo$1(string2, uGCLocalVideoDetailViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCLocalVideoDetailViewModel$getPlayInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCLocalVideoDetailViewModel$getPlayInfo$1)object).invokeSuspend(object2);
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
            Object object3 = this.$resourceId;
            UGCLocalVideoDetailViewModel uGCLocalVideoDetailViewModel = this.this$0;
            object = new UGCLocalVideoDetailViewModel$getPlayInfo$1$1((String)object3, uGCLocalVideoDetailViewModel, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCLocalVideoDetailViewModel$getPlayInfo$1$2(null);
            object = d.f((b)object, (Function3)object3);
            uGCLocalVideoDetailViewModel = this.this$0;
            object3 = new UGCLocalVideoDetailViewModel$getPlayInfo$1$a(uGCLocalVideoDetailViewModel);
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

