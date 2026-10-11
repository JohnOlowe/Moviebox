/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ln.a;

final class PushTestActivity$showLocalPushList$1$list$1
extends SuspendLambda
implements Function2 {
    int label;

    PushTestActivity$showLocalPushList$1$list$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new PushTestActivity$showLocalPushList$1$list$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$showLocalPushList$1$list$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$showLocalPushList$1$list$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block7: {
            block6: {
                block5: {
                    block3: {
                        block4: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = 1;
                            if (var3_3 == 0) break block3;
                            if (var3_3 != var4_4) break block4;
                            ResultKt.b(var1_1);
                            break block5;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = a.a.d();
                    if (var1_1 != null && (var1_1 = var1_1.j0()) != null) {
                        this.label = var4_4;
                        if ((var1_1 = var1_1.d(this)) == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl19
                        }
                    }
                    break block6;
                }
                var1_1 = (List)var1_1;
                break block7;
            }
            var1_1 = null;
        }
        if (var1_1 == null) {
            var1_1 = CollectionsKt.l();
        }
        return var1_1;
    }
}

