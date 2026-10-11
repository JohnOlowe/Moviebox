/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import android.view.View;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$closeSceneAd$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    BaseVideoAdHelper$closeSceneAd$1(BaseVideoAdHelper baseVideoAdHelper, Continuation continuation) {
        this.this$0 = baseVideoAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseVideoAdHelper baseVideoAdHelper = this.this$0;
        object = new BaseVideoAdHelper$closeSceneAd$1(baseVideoAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$closeSceneAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$closeSceneAd$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0.f0();
            n8 = 8;
            if (object != null) {
                ((View)object).setVisibility(n8);
            }
            if ((object = this.this$0.g0()) != null) {
                ((View)object).setVisibility(n8);
            }
            object = this.this$0;
            n8 = 0;
            ((BaseVideoAdHelper)object).H(false);
            this.this$0.t1(false);
            this.this$0.p1(false);
            BaseVideoAdHelper.z(this.this$0);
            object = this.this$0;
            boolean bl = ((BaseVideoAdHelper)object).K0();
            if (bl) {
                object = this.this$0;
                BaseVideoAdHelper.A((BaseVideoAdHelper)object);
            }
            this.this$0.i1(false);
            this.this$0.Q();
            this.this$0.R();
            BaseVideoAdHelper.F(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

