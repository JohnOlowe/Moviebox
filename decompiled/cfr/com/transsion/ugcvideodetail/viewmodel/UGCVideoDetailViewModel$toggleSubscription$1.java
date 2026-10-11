/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleSubscription$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleSubscription$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleSubscription$1$a;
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

final class UGCVideoDetailViewModel$toggleSubscription$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $subscribe;
    final /* synthetic */ String $targetUID;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$toggleSubscription$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$targetUID = string2;
        this.$subscribe = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$targetUID;
        boolean bl = this.$subscribe;
        UGCVideoDetailViewModel$toggleSubscription$1 uGCVideoDetailViewModel$toggleSubscription$1 = new UGCVideoDetailViewModel$toggleSubscription$1(uGCVideoDetailViewModel, string2, bl, continuation);
        uGCVideoDetailViewModel$toggleSubscription$1.L$0 = object;
        return uGCVideoDetailViewModel$toggleSubscription$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoDetailViewModel$toggleSubscription$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$toggleSubscription$1)object).invokeSuspend(object2);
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
            object = (n0)this.L$0;
            Object object3 = this.this$0;
            Object object4 = this.$targetUID;
            boolean bl = this.$subscribe;
            Object object5 = new UGCVideoDetailViewModel$toggleSubscription$1$1((UGCVideoDetailViewModel)object3, (String)object4, bl, null);
            object5 = d.s((Function2)object5);
            object3 = y0.b();
            object5 = d.u((b)object5, (CoroutineContext)object3);
            object3 = new UGCVideoDetailViewModel$toggleSubscription$1$2(null);
            object5 = d.f((b)object5, (Function3)object3);
            object4 = this.this$0;
            String string2 = this.$targetUID;
            object3 = new UGCVideoDetailViewModel$toggleSubscription$1$a((n0)object, (UGCVideoDetailViewModel)object4, string2);
            this.label = n9;
            object = object5.a((c)object3, this);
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

