/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getOperatingList$1$1;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getOperatingList$1$2;
import com.transsion.shorttv.viewmodel.ShortTvViewModel$getOperatingList$1$a;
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

final class ShortTvViewModel$getOperatingList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $tabId;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getOperatingList$1(ShortTvViewModel shortTvViewModel, int n8, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$tabId = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        int n8 = this.$tabId;
        object = new ShortTvViewModel$getOperatingList$1(shortTvViewModel, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$getOperatingList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getOperatingList$1)object).invokeSuspend(object2);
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
            int n10 = this.$tabId;
            object = new ShortTvViewModel$getOperatingList$1$1((ShortTvViewModel)object3, n10, null);
            object = d.s((Function2)object);
            object3 = y0.b();
            object = d.u((b)object, (CoroutineContext)object3);
            object3 = new ShortTvViewModel$getOperatingList$1$2(null);
            object = d.f((b)object, (Function3)object3);
            ShortTvViewModel shortTvViewModel = this.this$0;
            object3 = new ShortTvViewModel$getOperatingList$1$a(shortTvViewModel);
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

