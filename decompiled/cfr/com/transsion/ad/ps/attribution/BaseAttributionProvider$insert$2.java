/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.db.pslink.AttributionPoint;
import com.transsion.ad.db.pslink.AttributionPoint$AttributionType;
import com.transsion.ad.ps.attribution.BaseAttributionProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BaseAttributionProvider$insert$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $psId;
    final /* synthetic */ String $reportUrl;
    final /* synthetic */ AttributionPoint$AttributionType $type;
    int label;
    final /* synthetic */ BaseAttributionProvider this$0;

    BaseAttributionProvider$insert$2(BaseAttributionProvider baseAttributionProvider, String string2, String string3, AttributionPoint$AttributionType attributionPoint$AttributionType, Continuation continuation) {
        this.this$0 = baseAttributionProvider;
        this.$psId = string2;
        this.$reportUrl = string3;
        this.$type = attributionPoint$AttributionType;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        BaseAttributionProvider baseAttributionProvider = this.this$0;
        String string2 = this.$psId;
        String string3 = this.$reportUrl;
        AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
        object = new BaseAttributionProvider$insert$2(baseAttributionProvider, string2, string3, attributionPoint$AttributionType, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseAttributionProvider$insert$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseAttributionProvider$insert$2)object).invokeSuspend(object2);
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
            Object object3 = BaseAttributionProvider.b(this.this$0);
            long l8 = System.currentTimeMillis();
            long l9 = 10000L;
            long l10 = l8 - l9;
            String string2 = this.$psId;
            String string3 = this.$reportUrl;
            AttributionPoint$AttributionType attributionPoint$AttributionType = this.$type;
            int n10 = 5;
            AttributionPoint attributionPoint = new AttributionPoint(0, string2, 0, string3, attributionPoint$AttributionType, l10, n10, null);
            this.label = n9;
            object3 = object3.e(attributionPoint, this);
            if (object3 != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object2 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object2;
    }
}

