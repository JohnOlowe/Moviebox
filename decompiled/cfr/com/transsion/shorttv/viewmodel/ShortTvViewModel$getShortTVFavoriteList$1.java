/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVFavoriteList$1$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVFavoriteList$1$2;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTVFavoriteList$1$a;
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

final class ShortTvViewModel$getShortTVFavoriteList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ String $nextPage;
    final /* synthetic */ String $ops;
    final /* synthetic */ int $perPage;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTVFavoriteList$1(ShortTvViewModel shortTvViewModel, String string2, int n8, boolean bl, String string3, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$nextPage = string2;
        this.$perPage = n8;
        this.$isRefresh = bl;
        this.$ops = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$nextPage;
        int n8 = this.$perPage;
        boolean bl = this.$isRefresh;
        String string3 = this.$ops;
        object = new ShortTvViewModel$getShortTVFavoriteList$1(shortTvViewModel, string2, n8, bl, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getShortTVFavoriteList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTVFavoriteList$1)object).invokeSuspend(object2);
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
            String string2 = this.$nextPage;
            int n10 = this.$perPage;
            object = new ShortTvViewModel$getShortTVFavoriteList$1$1((ShortTvViewModel)object3, string2, n10, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new ShortTvViewModel$getShortTVFavoriteList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            boolean bl = this.$isRefresh;
            ShortTvViewModel shortTvViewModel = this.this$0;
            String string3 = this.$ops;
            object3 = new ShortTvViewModel$getShortTVFavoriteList$1$a(bl, shortTvViewModel, string3);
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

