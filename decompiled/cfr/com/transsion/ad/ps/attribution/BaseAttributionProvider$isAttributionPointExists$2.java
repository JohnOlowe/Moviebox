/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseAttributionProvider$isAttributionPointExists$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $psId;
    final /* synthetic */ String $reportUrl;
    final /* synthetic */ AttributionPoint$AttributionType $type;
    int label;
    final /* synthetic */ BaseAttributionProvider this$0;

    BaseAttributionProvider$isAttributionPointExists$2(BaseAttributionProvider baseAttributionProvider, String string2, AttributionPoint$AttributionType attributionPoint$AttributionType, String string3, Continuation continuation) {
        this.this$0 = baseAttributionProvider;
        this.$psId = string2;
        this.$type = attributionPoint$AttributionType;
        this.$reportUrl = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseAttributionProvider baseAttributionProvider = this.this$0;
        String string2 = this.$psId;
        AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
        String string3 = this.$reportUrl;
        object = new BaseAttributionProvider$isAttributionPointExists$2(baseAttributionProvider, string2, attributionPoint$AttributionType, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseAttributionProvider$isAttributionPointExists$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseAttributionProvider$isAttributionPointExists$2)object).invokeSuspend(object2);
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
            object = BaseAttributionProvider.b(this.this$0);
            String string2 = this.$psId;
            AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
            String string3 = this.$reportUrl;
            this.label = n9;
            object = object.c(string2, attributionPoint$AttributionType, string3, this);
            if (object != object2) return object;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

