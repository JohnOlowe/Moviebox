/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseAttributionProvider$update$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AttributionPoint $attributionPoint;
    int label;
    final /* synthetic */ BaseAttributionProvider this$0;

    BaseAttributionProvider$update$2(AttributionPoint attributionPoint, BaseAttributionProvider baseAttributionProvider, Continuation continuation) {
        this.$attributionPoint = attributionPoint;
        this.this$0 = baseAttributionProvider;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AttributionPoint attributionPoint = this.$attributionPoint;
        BaseAttributionProvider baseAttributionProvider = this.this$0;
        object = new BaseAttributionProvider$update$2(attributionPoint, baseAttributionProvider, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseAttributionProvider$update$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseAttributionProvider$update$2)object).invokeSuspend(object2);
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
            object = this.$attributionPoint;
            long l8 = System.currentTimeMillis();
            ((AttributionPoint)object).setUpdateTimestamp(l8);
            object = BaseAttributionProvider.b(this.this$0);
            AttributionPoint attributionPoint = this.$attributionPoint;
            this.label = n9;
            object = object.b(attributionPoint, this);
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

