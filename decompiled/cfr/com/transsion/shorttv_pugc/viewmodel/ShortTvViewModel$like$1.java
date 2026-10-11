/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.bean.InteractiveRespData;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rt.a;
import rt.a$a;

final class ShortTvViewModel$like$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $hasLike;
    final /* synthetic */ String $ugcVideoId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$like$1(ShortTvViewModel shortTvViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$ugcVideoId = string2;
        this.$hasLike = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        boolean bl = this.$hasLike;
        ShortTvViewModel$like$1 shortTvViewModel$like$1 = new ShortTvViewModel$like$1(shortTvViewModel, string2, bl, continuation);
        shortTvViewModel$like$1.L$0 = object;
        return shortTvViewModel$like$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$like$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$like$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block12: {
            block11: {
                object2 = IntrinsicsKt.f();
                int n8 = this.label;
                int n9 = 1;
                if (n8 != 0) {
                    if (n8 != n9) {
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    try {
                        ResultKt.b(object);
                        break block11;
                    }
                    finally {
                        break block12;
                    }
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.this$0;
                String string2 = this.$ugcVideoId;
                int n10 = this.$hasLike;
                try {
                    // empty try
                }
                catch (Throwable throwable2) {}
                a a9 = ShortTvViewModel.i((ShortTvViewModel)object);
                this.label = n9;
                int n11 = 1;
                object = a$a.i(a9, null, string2, n10, this, n11, null);
                if (object != object2) break block11;
                return object2;
            }
            object = (BaseDto)object;
            object = ((BaseDto)object).getData();
            object = (InteractiveRespData)object;
            if (object != null) {
                int n12 = ((InteractiveRespData)object).getLikes();
                object = Boxing.d(n12);
            } else {
                boolean bl = false;
                object = null;
            }
            object = String.valueOf(object);
            return Result.constructor-impl(object);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        boolean bl = Result.isSuccess-impl(object);
        if (bl) {
            object2 = object;
            object2 = (String)object;
        }
        Result.exceptionOrNull-impl(object);
        return Unit.a;
    }
}

