/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;
import rt.a;
import rt.a$a;

final class ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Ref$ObjectRef $ugcVideoIdMutable;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1(ShortTvViewModel shortTvViewModel, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$ugcVideoIdMutable = ref$ObjectRef;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$ugcVideoIdMutable;
        object = new ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1(shortTvViewModel, ref$ObjectRef, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$requestFirstVideo$1$2$1$streamDeferred$1)object).invokeSuspend(object2);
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
            a a9 = ShortTvViewModel.i(this.this$0);
            Object object3 = object = this.$ugcVideoIdMutable.element;
            object3 = (String)object;
            this.label = n9;
            int n10 = 2;
            object = a$a.f(a9, (String)object3, null, this, n10, null);
            if (object != object2) return ((BaseDto)object).getData();
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return ((BaseDto)object).getData();
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

