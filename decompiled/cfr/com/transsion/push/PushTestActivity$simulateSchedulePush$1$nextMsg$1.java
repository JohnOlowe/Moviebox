/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import com.transsion.mpush.api.LocalPushMessage;
import com.transsion.mpush.core.db.PushDatabase;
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

final class PushTestActivity$simulateSchedulePush$1$nextMsg$1
extends SuspendLambda
implements Function2 {
    int label;

    PushTestActivity$simulateSchedulePush$1$nextMsg$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new PushTestActivity$simulateSchedulePush$1$nextMsg$1(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$simulateSchedulePush$1$nextMsg$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$simulateSchedulePush$1$nextMsg$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = a.a.d();
            if (object == null) return null;
            if ((object = ((PushDatabase)object).j0()) == null) return null;
            this.label = n9;
            if ((object = object.e(this)) == object2) {
                return object2;
            }
        }
        object = (List)object;
        if (object == null) return null;
        return (LocalPushMessage)CollectionsKt.k0((List)object);
    }
}

