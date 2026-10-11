/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.PermanentPushFeature;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PermanentPushFeature$checkRequest$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    PermanentPushFeature$checkRequest$1(PermanentPushFeature permanentPushFeature, Continuation continuation) {
        this.this$0 = permanentPushFeature;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PermanentPushFeature permanentPushFeature = this.this$0;
        object = new PermanentPushFeature$checkRequest$1(permanentPushFeature, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PermanentPushFeature$checkRequest$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PermanentPushFeature$checkRequest$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            this.label = n9;
            object = PermanentPushFeature.b((PermanentPushFeature)object, this);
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

