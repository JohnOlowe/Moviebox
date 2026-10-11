/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u0;

final class ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1 shortTvPlayerOverlayAdManager$startAutoDestroyTimer$1 = new ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1(continuation);
        shortTvPlayerOverlayAdManager$startAutoDestroyTimer$1.L$0 = object;
        return shortTvPlayerOverlayAdManager$startAutoDestroyTimer$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvPlayerOverlayAdManager$startAutoDestroyTimer$1)object).invokeSuspend(object2);
    }

    /*
     * Handled impossible loop by duplicating code
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object2 = (n0)this.L$0;
            ResultKt.b(object);
            object = ShortTvPlayerOverlayAdManager.a;
            ShortTvPlayerOverlayAdManager.a((ShortTvPlayerOverlayAdManager)object);
        } else {
            ResultKt.b(object);
            object2 = object = (n0)this.L$0;
        }
        boolean bl;
        while (bl = o0.g((n0)object2)) {
            this.L$0 = object2;
            this.label = n9;
            long l8 = 5000L;
            object = u0.a(l8, this);
            if (object == object3) {
                return object3;
            }
            object = ShortTvPlayerOverlayAdManager.a;
            ShortTvPlayerOverlayAdManager.a((ShortTvPlayerOverlayAdManager)object);
        }
        return Unit.a;
    }
}

