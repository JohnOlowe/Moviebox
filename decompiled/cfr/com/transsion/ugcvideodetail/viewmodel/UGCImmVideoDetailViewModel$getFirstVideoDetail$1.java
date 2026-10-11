/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;

final class UGCImmVideoDetailViewModel$getFirstVideoDetail$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getFirstVideoDetail$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, String string3, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$collectionId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        String string3 = this.$collectionId;
        object = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1(uGCImmVideoDetailViewModel, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getFirstVideoDetail$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getFirstVideoDetail$1)object).invokeSuspend(object2);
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
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            String string2 = this.$ugcVideoId;
            String string3 = this.$collectionId;
            object = new UGCImmVideoDetailViewModel$getFirstVideoDetail$1$1(uGCImmVideoDetailViewModel, string2, string3, null);
            this.label = n9;
            object = o0.e((Function2)object, this);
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

