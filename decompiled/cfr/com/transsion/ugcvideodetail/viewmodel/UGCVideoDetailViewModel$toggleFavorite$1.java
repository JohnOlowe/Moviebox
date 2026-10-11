/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.viewmodel;

import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleFavorite$1$1;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleFavorite$1$2;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel$toggleFavorite$1$a;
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

final class UGCVideoDetailViewModel$toggleFavorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isFavorite;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ UGCVideoDetailViewModel this$0;

    UGCVideoDetailViewModel$toggleFavorite$1(UGCVideoDetailViewModel uGCVideoDetailViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = uGCVideoDetailViewModel;
        this.$ugcVideoId = string2;
        this.$isFavorite = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UGCVideoDetailViewModel uGCVideoDetailViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        boolean bl = this.$isFavorite;
        object = new UGCVideoDetailViewModel$toggleFavorite$1(uGCVideoDetailViewModel, string2, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCVideoDetailViewModel$toggleFavorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCVideoDetailViewModel$toggleFavorite$1)object).invokeSuspend(object2);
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
            String string2 = this.$ugcVideoId;
            boolean bl = this.$isFavorite;
            object = new UGCVideoDetailViewModel$toggleFavorite$1$1((UGCVideoDetailViewModel)object3, string2, bl, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new UGCVideoDetailViewModel$toggleFavorite$1$2(null);
            object = d.f((b)object, (Function3)object3);
            object3 = UGCVideoDetailViewModel$toggleFavorite$1$a.a;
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

