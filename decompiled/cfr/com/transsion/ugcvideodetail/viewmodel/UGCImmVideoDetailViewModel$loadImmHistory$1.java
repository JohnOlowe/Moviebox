/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$loadImmHistory$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$loadImmHistory$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$loadImmHistory$1$a;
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

final class UGCImmVideoDetailViewModel$loadImmHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $shouldRequestDetail;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCImmVideoDetailViewModel this$0;

    UGCImmVideoDetailViewModel$loadImmHistory$1(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = uGCImmVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$shouldRequestDetail = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        boolean bl = this.$shouldRequestDetail;
        object = new UGCImmVideoDetailViewModel$loadImmHistory$1(uGCImmVideoDetailViewModel, string2, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCImmVideoDetailViewModel$loadImmHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCImmVideoDetailViewModel$loadImmHistory$1)object).invokeSuspend(object2);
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
            Object object3 = this.this$0;
            Object object4 = this.$ugcVideoId;
            object = new UGCImmVideoDetailViewModel$loadImmHistory$1$1((UGCImmVideoDetailViewModel)object3, (String)object4, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCImmVideoDetailViewModel$loadImmHistory$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object4 = this.this$0;
            boolean bl = this.$shouldRequestDetail;
            object3 = new UGCImmVideoDetailViewModel$loadImmHistory$1$a((UGCImmVideoDetailViewModel)object4, bl);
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

