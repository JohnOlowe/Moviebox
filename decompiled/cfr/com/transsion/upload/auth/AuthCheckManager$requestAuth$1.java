/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.auth;

import com.transsion.upload.auth.AuthCheckManager$requestAuth$1$1$1;
import com.transsion.upload.auth.AuthCheckManager$requestAuth$1$1$2;
import com.transsion.upload.auth.a;
import cw.b;
import cw.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class AuthCheckManager$requestAuth$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $callBack;
    int label;

    AuthCheckManager$requestAuth$1(a a9, Continuation continuation) {
        this.$callBack = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        a a9 = this.$callBack;
        object = new AuthCheckManager$requestAuth$1(a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AuthCheckManager$requestAuth$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AuthCheckManager$requestAuth$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block9: {
            block8: {
                block7: {
                    block6: {
                        object2 = IntrinsicsKt.f();
                        int n8 = this.label;
                        int n9 = 1;
                        if (n8 != 0) {
                            if (n8 != n9) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block6;
                        }
                        ResultKt.b(object);
                        object = this.$callBack;
                        try {
                            Object object3 = Result.Companion;
                            object3 = c.a;
                            object3 = ((c)object3).c();
                            if (object3 == null) break block7;
                            AuthCheckManager$requestAuth$1$1$1 authCheckManager$requestAuth$1$1$1 = new AuthCheckManager$requestAuth$1$1$1((a)object);
                            AuthCheckManager$requestAuth$1$1$2 authCheckManager$requestAuth$1$1$2 = new AuthCheckManager$requestAuth$1$1$2((a)object);
                            this.label = n9;
                            object = ((b)object3).f(authCheckManager$requestAuth$1$1$1, authCheckManager$requestAuth$1$1$2, this);
                            if (object != object2) break block6;
                            return object2;
                        }
                        catch (Throwable throwable2) {
                            break block9;
                        }
                    }
                    object = Unit.a;
                    break block8;
                }
                object = null;
            }
            Result.constructor-impl(object);
            return Unit.a;
        }
        object2 = Result.Companion;
        Object object4 = ResultKt.a(throwable2);
        Result.constructor-impl(object4);
        return Unit.a;
    }
}

