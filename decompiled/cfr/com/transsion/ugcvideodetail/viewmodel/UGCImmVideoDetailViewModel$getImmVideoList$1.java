/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoList$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoList$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$getImmVideoList$1$a;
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

final class UGCImmVideoDetailViewModel$getImmVideoList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ int $endPosition;
    final /* synthetic */ boolean $isLoadDown;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ boolean $withoutPlayInfo;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$getImmVideoList$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, int n8, int n9, boolean bl, boolean bl2, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$collectionId = string2;
        this.$startPosition = n8;
        this.$endPosition = n9;
        this.$isLoadDown = bl;
        this.$withoutPlayInfo = bl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$collectionId;
        int n8 = this.$startPosition;
        int n9 = this.$endPosition;
        boolean bl = this.$isLoadDown;
        boolean bl2 = this.$withoutPlayInfo;
        object = new UGCImmVideoDetailViewModel$getImmVideoList$1(uGCImmVideoDetailViewModel, string2, n8, n9, bl, bl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$getImmVideoList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$getImmVideoList$1)object).invokeSuspend(object2);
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
            String string2 = this.$collectionId;
            int n10 = this.$startPosition;
            int n11 = this.$endPosition;
            object = new UGCImmVideoDetailViewModel$getImmVideoList$1$1(uGCImmVideoDetailViewModel, string2, n10, n11, null);
            object = d.s((Function2)object);
            Object object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCImmVideoDetailViewModel$getImmVideoList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            boolean bl = this.$isLoadDown;
            int n12 = this.$startPosition;
            UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel2 = this.this$0;
            String string3 = this.$collectionId;
            int n13 = this.$endPosition;
            boolean bl2 = this.$withoutPlayInfo;
            object3 = new UGCImmVideoDetailViewModel$getImmVideoList$1$a(bl, n12, uGCImmVideoDetailViewModel2, string3, n13, bl2);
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

