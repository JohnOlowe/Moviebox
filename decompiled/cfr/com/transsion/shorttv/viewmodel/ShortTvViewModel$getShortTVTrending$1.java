/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ImmVideoRequestEntity;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVTrending$1$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVTrending$1$2;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVTrending$1$a;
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

final class ShortTvViewModel$getShortTVTrending$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ ImmVideoRequestEntity $requestEntity;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTVTrending$1(ImmVideoRequestEntity immVideoRequestEntity, ShortTvViewModel shortTvViewModel, boolean bl, Continuation continuation) {
        this.$requestEntity = immVideoRequestEntity;
        this.this$0 = shortTvViewModel;
        this.$isRefresh = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ImmVideoRequestEntity immVideoRequestEntity = this.$requestEntity;
        ShortTvViewModel shortTvViewModel = this.this$0;
        boolean bl = this.$isRefresh;
        object = new ShortTvViewModel$getShortTVTrending$1(immVideoRequestEntity, shortTvViewModel, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getShortTVTrending$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTVTrending$1)object).invokeSuspend(object2);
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
            Object object3 = this.$requestEntity;
            ShortTvViewModel shortTvViewModel = this.this$0;
            object = new ShortTvViewModel$getShortTVTrending$1$1((ImmVideoRequestEntity)object3, shortTvViewModel, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new ShortTvViewModel$getShortTVTrending$1$2(null);
            object = d.f((b)object, (Function3)object3);
            shortTvViewModel = this.this$0;
            boolean bl = this.$isRefresh;
            object3 = new ShortTvViewModel$getShortTVTrending$1$a(shortTvViewModel, bl);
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

