/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import android.content.Context;
import com.transsion.mpush.core.db.PushDatabase;
import com.transsion.mpush.core.db.PushDatabase$b;
import com.transsion.mpush.core.features.PermanentPushFeature;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PermanentPushFeature$init$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ PermanentPushFeature this$0;

    PermanentPushFeature$init$1(Context context, PermanentPushFeature permanentPushFeature, Continuation continuation) {
        this.$context = context;
        this.this$0 = permanentPushFeature;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Context context = this.$context;
        PermanentPushFeature permanentPushFeature = this.this$0;
        object = new PermanentPushFeature$init$1(context, permanentPushFeature, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PermanentPushFeature$init$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PermanentPushFeature$init$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = PushDatabase.p;
            Object object2 = this.$context;
            object = ((PushDatabase$b)object).b((Context)object2).k0().getAll();
            n8 = object.isEmpty() ? 1 : 0;
            if (n8 == 0) {
                object2 = PermanentPushFeature.e(this.this$0);
                ((CopyOnWriteArrayList)object2).addAll(object);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

