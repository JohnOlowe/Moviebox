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

final class ShortTvViewModel$favorite$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $favorite;
    final /* synthetic */ String $ugcVideoId;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$favorite$1(ShortTvViewModel shortTvViewModel, String string2, boolean bl, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$ugcVideoId = string2;
        this.$favorite = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$ugcVideoId;
        boolean bl = this.$favorite;
        object = new ShortTvViewModel$favorite$1(shortTvViewModel, string2, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$favorite$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$favorite$1)object).invokeSuspend(object2);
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
                Object object3;
                String string2;
                int n8;
                block12: {
                    block11: {
                        object2 = IntrinsicsKt.f();
                        int n9 = this.label;
                        n8 = 1;
                        if (n9 != 0) {
                            if (n9 != n8) {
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
                        object = this.this$0;
                        string2 = this.$ugcVideoId;
                        n9 = this.$favorite ? 1 : 0;
                        try {
                            object3 = Result.Companion;
                            object3 = ShortTvViewModel.i((ShortTvViewModel)object);
                            if (n9 == 0) break block11;
                        }
                        catch (Throwable throwable2) {}
                        object = "0";
                        break block12;
                    }
                    object = "1";
                }
                this.label = n8;
                int n10 = 1;
                object = a$a.h((a)object3, null, string2, (String)object, this, n10, null);
                if (object == object2) {
                    return object2;
                }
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

