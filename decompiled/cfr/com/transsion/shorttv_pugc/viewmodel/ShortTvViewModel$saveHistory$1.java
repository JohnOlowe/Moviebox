/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvViewModel$saveHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $progress;
    final /* synthetic */ ShorttvModel$UGCVideo $ugcVideo;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$saveHistory$1(ShortTvViewModel shortTvViewModel, ShorttvModel$UGCVideo shorttvModel$UGCVideo, long l8, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$ugcVideo = shorttvModel$UGCVideo;
        this.$progress = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        ShorttvModel$UGCVideo shorttvModel$UGCVideo = this.$ugcVideo;
        long l8 = this.$progress;
        object = new ShortTvViewModel$saveHistory$1(shortTvViewModel, shorttvModel$UGCVideo, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$saveHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$saveHistory$1)object).invokeSuspend(object2);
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
            object = this.this$0.O();
            if (object == null) return Unit.a;
            ShorttvModel$UGCVideo shorttvModel$UGCVideo = this.$ugcVideo;
            long l8 = this.$progress;
            this.label = n9;
            if ((object = object.b(shorttvModel$UGCVideo, l8, this)) != object2) return Unit.a;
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

