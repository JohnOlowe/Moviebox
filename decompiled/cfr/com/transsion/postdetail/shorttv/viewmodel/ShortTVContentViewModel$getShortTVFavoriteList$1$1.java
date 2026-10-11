/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.shorttv.viewmodel.ShortTVContentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import vg.a;

final class ShortTVContentViewModel$getShortTVFavoriteList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $nextPage;
    final /* synthetic */ int $perPage;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTVContentViewModel this$0;

    ShortTVContentViewModel$getShortTVFavoriteList$1$1(ShortTVContentViewModel shortTVContentViewModel, String string2, int n8, Continuation continuation) {
        this.this$0 = shortTVContentViewModel;
        this.$nextPage = string2;
        this.$perPage = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVContentViewModel shortTVContentViewModel = this.this$0;
        String string2 = this.$nextPage;
        int n8 = this.$perPage;
        ShortTVContentViewModel$getShortTVFavoriteList$1$1 shortTVContentViewModel$getShortTVFavoriteList$1$1 = new ShortTVContentViewModel$getShortTVFavoriteList$1$1(shortTVContentViewModel, string2, n8, continuation);
        shortTVContentViewModel$getShortTVFavoriteList$1$1.L$0 = object;
        return shortTVContentViewModel$getShortTVFavoriteList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTVContentViewModel$getShortTVFavoriteList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVContentViewModel$getShortTVFavoriteList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = ShortTVContentViewModel.f(this.this$0);
                String string2 = a.a.a();
                String string3 = this.$nextPage;
                int n11 = this.$perPage;
                this.L$0 = object2;
                this.label = n8;
                object = object.c(string2, string3, n11, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

