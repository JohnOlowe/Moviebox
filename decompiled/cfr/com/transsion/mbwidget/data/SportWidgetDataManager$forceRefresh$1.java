/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.data.SportWidgetDataManager$forceRefresh$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class SportWidgetDataManager$forceRefresh$1
extends SuspendLambda
implements Function2 {
    int label;

    SportWidgetDataManager$forceRefresh$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new SportWidgetDataManager$forceRefresh$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SportWidgetDataManager$forceRefresh$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SportWidgetDataManager$forceRefresh$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            int n8;
            int n9;
            Object object2;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object = SportWidgetDataManager.a;
                this.label = n8;
                object = SportWidgetDataManager.c((SportWidgetDataManager)object, this);
                if (object == object2) {
                    return object2;
                }
            }
            object = y0.c();
            n8 = 0;
            SportWidgetDataManager$forceRefresh$1$1 sportWidgetDataManager$forceRefresh$1$1 = new SportWidgetDataManager$forceRefresh$1$1(null);
            this.label = n9;
            object = i.g((CoroutineContext)object, sportWidgetDataManager$forceRefresh$1$1, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

