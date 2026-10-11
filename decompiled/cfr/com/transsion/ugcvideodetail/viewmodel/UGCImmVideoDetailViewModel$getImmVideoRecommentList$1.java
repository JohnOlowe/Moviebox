/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$a;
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

final class UGCImmVideoDetailViewModel$getImmVideoRecommentList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getImmVideoRecommentList$1(boolean bl, UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        object = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1(bl, uGCImmVideoDetailViewModel, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getImmVideoRecommentList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getImmVideoRecommentList$1)object).invokeSuspend(object2);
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
            n8 = this.$isRefresh ? 1 : 0;
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
            String string2 = this.$ugcVideoId;
            object = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$1(n8 != 0, uGCImmVideoDetailViewModel, string2, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            uGCImmVideoDetailViewModel = this.this$0;
            object3 = new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1$a(uGCImmVideoDetailViewModel);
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

