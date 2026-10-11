/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import android.content.Context;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.postdetail.shorttv.ShortTvPlayListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvPlayListViewModel$updateFavorite$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTvFavoriteState $shortTvFavoriteState;
    int label;
    final /* synthetic */ ShortTvPlayListViewModel this$0;

    ShortTvPlayListViewModel$updateFavorite$1$1(ShortTvPlayListViewModel shortTvPlayListViewModel, ShortTvFavoriteState shortTvFavoriteState, Continuation continuation) {
        this.this$0 = shortTvPlayListViewModel;
        this.$shortTvFavoriteState = shortTvFavoriteState;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.this$0;
        ShortTvFavoriteState shortTvFavoriteState = this.$shortTvFavoriteState;
        object = new ShortTvPlayListViewModel$updateFavorite$1$1(shortTvPlayListViewModel, shortTvFavoriteState, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvPlayListViewModel$updateFavorite$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvPlayListViewModel$updateFavorite$1$1)object).invokeSuspend(object2);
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
            object = AppDatabase.p;
            Object object3 = this.this$0.b();
            object = ((AppDatabase$g1)object).b((Context)object3).y1();
            object3 = this.$shortTvFavoriteState;
            this.label = n9;
            object = object.d((ShortTvFavoriteState)object3, this);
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

