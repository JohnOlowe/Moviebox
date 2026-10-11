/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.attribution;

import com.transsion.ad.ps.attribution.AttributionConsumeManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import oi.a;

final class AttributionConsumeManager$consume$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    AttributionConsumeManager$consume$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AttributionConsumeManager$consume$1 attributionConsumeManager$consume$1 = new AttributionConsumeManager$consume$1(continuation);
        attributionConsumeManager$consume$1.L$0 = object;
        return attributionConsumeManager$consume$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AttributionConsumeManager$consume$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AttributionConsumeManager$consume$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        block13: {
            Throwable throwable2;
            int n8;
            Object object2;
            block11: {
                block10: {
                    int n9;
                    block12: {
                        object2 = IntrinsicsKt.f();
                        int n10 = this.label;
                        n8 = 2;
                        n9 = 1;
                        if (n10 == 0) break block12;
                        if (n10 != n9) {
                            if (n10 != n8) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block13;
                        } else {
                            try {
                                ResultKt.b(object);
                                break block10;
                            }
                            finally {
                                break block11;
                            }
                        }
                    }
                    ResultKt.b(object);
                    object = (n0)this.L$0;
                    try {
                        object = Result.Companion;
                        object = AttributionConsumeManager.c;
                        this.label = n9;
                        object = AttributionConsumeManager.m((AttributionConsumeManager)object, this);
                        if (object != object2) break block10;
                        return object2;
                    }
                    catch (Throwable throwable2) {}
                }
                object = Unit.a;
                return Result.constructor-impl(object);
            }
            Object object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
            object = Result.exceptionOrNull-impl(object);
            if (object == null) {
                return Unit.a;
            }
            a a9 = a.a;
            object3 = AttributionConsumeManager.c.e();
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object3);
            object3 = " --> consume() --> it = ";
            charSequence.append((String)object3);
            charSequence.append(object);
            charSequence = charSequence.toString();
            int n11 = 4;
            int n12 = 6;
            a.k(a9, (String)charSequence, n12, false, n11, null);
            this.label = n8;
            long l8 = 10000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = AttributionConsumeManager.c;
        AttributionConsumeManager.l((AttributionConsumeManager)object);
        return Unit.a;
    }
}

