/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.b;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ Ref$ObjectRef $curUgcVideoId;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1(String string2, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string3, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.$collectionId = string2;
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string3;
        this.$curUgcVideoId = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$collectionId;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string3 = this.$ugcVideoId;
        Ref$ObjectRef ref$ObjectRef = this.$curUgcVideoId;
        object = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1(string2, uGCImmVideoDetailViewModel, string3, ref$ObjectRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1)object).invokeSuspend(object2);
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
            Object object3 = this.$collectionId;
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            String string2 = this.$ugcVideoId;
            Ref$ObjectRef ref$ObjectRef = this.$curUgcVideoId;
            Object object4 = object;
            object = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$1((String)object3, uGCImmVideoDetailViewModel, string2, ref$ObjectRef, null);
            object = d.s((Function2)object);
            Object object5 = y0.b();
            object = d.u((b)object, (CoroutineContext)object5);
            object5 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$2(null);
            object = d.f((b)object, (Function3)object5);
            object4 = this.this$0;
            object3 = this.$curUgcVideoId;
            object5 = new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1$3((UGCImmVideoDetailViewModel)object4, (Ref$ObjectRef)object3);
            this.label = n9;
            object = object.a((c)object5, this);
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

