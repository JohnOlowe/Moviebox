/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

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

final class HistoricalPlayRecordViewModel$deleteAll$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$deleteAll$2(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Function0 function0, Continuation continuation) {
        this.this$0 = historicalPlayRecordViewModel;
        this.$callback = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.this$0;
        Function0 function0 = this.$callback;
        object = new HistoricalPlayRecordViewModel$deleteAll$2(historicalPlayRecordViewModel, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoricalPlayRecordViewModel$deleteAll$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoricalPlayRecordViewModel$deleteAll$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        block7: {
            int n8;
            block8: {
                int n9;
                block9: {
                    int n10;
                    block3: {
                        block4: {
                            block5: {
                                block6: {
                                    object2 = IntrinsicsKt.f();
                                    int n11 = this.label;
                                    n8 = 3;
                                    n9 = 2;
                                    n10 = 1;
                                    if (n11 == 0) break block3;
                                    if (n11 == n10) break block4;
                                    if (n11 == n9) break block5;
                                    if (n11 != n8) break block6;
                                    ResultKt.b(object);
                                    break block7;
                                }
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block8;
                        }
                        ResultKt.b(object);
                        break block9;
                    }
                    ResultKt.b(object);
                    object = HistoricalPlayRecordViewModel.w(this.this$0);
                    this.label = n10;
                    object = object.a(this);
                    if (object == object2) {
                        return object2;
                    }
                }
                object = HistoricalPlayRecordViewModel.t(this.this$0);
                this.label = n9;
                object = object.a(this);
                if (object == object2) {
                    return object2;
                }
            }
            object = HistoricalPlayRecordViewModel.v(this.this$0);
            this.label = n8;
            object = object.a(this);
            if (object == object2) {
                return object2;
            }
        }
        this.$callback.invoke();
        object = new d();
        object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = d.class.getName();
        Intrinsics.g(string2, "getName(...)");
        ((FlowEventBus)object2).postEvent(string2, object, 0L);
        return Unit.a;
    }
}

