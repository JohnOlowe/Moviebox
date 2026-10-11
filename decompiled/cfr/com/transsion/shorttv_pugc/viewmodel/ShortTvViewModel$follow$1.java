/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import rt.a;
import rt.a$a;

final class ShortTvViewModel$follow$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $hasSubscribe;
    final /* synthetic */ String $userId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$follow$1(ShortTvViewModel shortTvViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$userId = string2;
        this.$hasSubscribe = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$userId;
        boolean bl = this.$hasSubscribe;
        ShortTvViewModel$follow$1 shortTvViewModel$follow$1 = new ShortTvViewModel$follow$1(shortTvViewModel, string2, bl, continuation);
        shortTvViewModel$follow$1.L$0 = object;
        return shortTvViewModel$follow$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$follow$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$follow$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block10: {
            block9: {
                boolean bl;
                Object object3;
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
                        break block9;
                    }
                    finally {
                        break block10;
                    }
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.this$0;
                String string2 = this.$userId;
                n8 = this.$hasSubscribe ? 1 : 0;
                try {
                    object3 = Result.Companion;
                    object3 = ShortTvViewModel.i((ShortTvViewModel)object);
                    bl = n8 ^ 1;
                }
                catch (Throwable throwable2) {}
                this.label = n9;
                int n10 = 1;
                object = a$a.g((a)object3, null, string2, bl, this, n10, null);
                if (object != object2) break block9;
                return object2;
            }
            object = (BaseDto)object;
            return Result.constructor-impl(object);
        }
        object2 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        boolean bl = Result.isSuccess-impl(object);
        if (bl) {
            object2 = object;
            object2 = (BaseDto)object;
        }
        Result.exceptionOrNull-impl(object);
        return Unit.a;
    }
}

