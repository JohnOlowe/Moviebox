/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import my.d;

final class HistoricalPlayRecordViewModel$delete$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ HistoricalPlayRecordMultipleEntity $section;
    Object L$0;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$delete$2(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Function0 function0, Continuation continuation) {
        this.$section = historicalPlayRecordMultipleEntity;
        this.this$0 = historicalPlayRecordViewModel;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = this.$section;
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.this$0;
        Function0 function0 = this.$callback;
        object = new HistoricalPlayRecordViewModel$delete$2(historicalPlayRecordMultipleEntity, historicalPlayRecordViewModel, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoricalPlayRecordViewModel$delete$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoricalPlayRecordViewModel$delete$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            Object object2;
            Object object3;
            block6: {
                int n8;
                block4: {
                    block5: {
                        object3 = IntrinsicsKt.f();
                        int n9 = this.label;
                        n8 = 1;
                        if (n9 == 0) break block4;
                        if (n9 != n8) break block5;
                        object3 = (Function0)this.L$0;
                        ResultKt.b(object);
                        break block6;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.$section;
                if (object == null || (object = ((HistoricalPlayRecordMultipleEntity)object).getHistorical()) == null) break block7;
                object2 = this.this$0;
                Function0 function0 = this.$callback;
                this.L$0 = function0;
                this.label = n8;
                if ((object = HistoricalPlayRecordViewModel.x((HistoricalPlayRecordViewModel)object2, (HistoricalPlayRecordBean)object, this)) == object3) {
                    return object3;
                }
                object3 = function0;
            }
            object3.invoke();
            object = new d();
            object3 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object2 = d.class.getName();
            String string2 = "getName(...)";
            Intrinsics.g(object2, string2);
            long l8 = 0L;
            ((FlowEventBus)object3).postEvent((String)object2, object, l8);
        }
        return Unit.a;
    }
}

