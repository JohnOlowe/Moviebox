/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create.adapter;

import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.util.WifiUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class P2PWifiAdapter$retryCreate$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ P2PWifiAdapter this$0;

    P2PWifiAdapter$retryCreate$1(P2PWifiAdapter p2PWifiAdapter, Continuation continuation) {
        this.this$0 = p2PWifiAdapter;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        P2PWifiAdapter p2PWifiAdapter = this.this$0;
        object = new P2PWifiAdapter$retryCreate$1(p2PWifiAdapter, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (P2PWifiAdapter$retryCreate$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((P2PWifiAdapter$retryCreate$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            Object object2;
            block9: {
                int n9;
                int n10;
                block5: {
                    block6: {
                        block7: {
                            object2 = IntrinsicsKt.f();
                            int n11 = this.label;
                            n8 = 3;
                            n10 = 2;
                            n9 = 1;
                            if (n11 == 0) break block5;
                            if (n11 == n9 || n11 == n10) break block6;
                            if (n11 != n8) break block7;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                this.this$0.y();
                object = WifiUtils.a;
                boolean bl = ((WifiUtils)object).s();
                if (bl) {
                    this.label = n9;
                    long l8 = 1000L;
                    object = u0.a(l8, this);
                    if (object == object2) {
                        return object2;
                    }
                } else {
                    this.label = n10;
                    long l9 = 200L;
                    object = u0.a(l9, this);
                    if (object == object2) {
                        return object2;
                    }
                }
            }
            object = this.this$0;
            this.label = n8;
            object = ((P2PWifiAdapter)object).a(this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

