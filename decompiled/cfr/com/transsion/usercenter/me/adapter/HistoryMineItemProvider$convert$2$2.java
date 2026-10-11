/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import com.transsnet.downloader.util.UGCHistoricalPlayRecordOpenHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HistoryMineItemProvider$convert$2$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Object $data;
    int label;

    HistoryMineItemProvider$convert$2$2(Object object, Continuation continuation) {
        this.$data = object;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Object object2 = this.$data;
        object = new HistoryMineItemProvider$convert$2$2(object2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryMineItemProvider$convert$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryMineItemProvider$convert$2$2)object).invokeSuspend(object2);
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
            object = UGCHistoricalPlayRecordOpenHelper.a;
            Object object3 = this.$data;
            this.label = n9;
            String string2 = "HistoryMineItemProvider";
            object = ((UGCHistoricalPlayRecordOpenHelper)object).e(object3, string2, this);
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

