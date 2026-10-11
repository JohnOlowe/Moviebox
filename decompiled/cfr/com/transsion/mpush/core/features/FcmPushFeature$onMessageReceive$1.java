/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.features;

import com.transsion.mpush.core.features.FcmPushFeature;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FcmPushFeature$onMessageReceive$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Object $message;
    final /* synthetic */ String $msgId;
    int label;
    final /* synthetic */ FcmPushFeature this$0;

    FcmPushFeature$onMessageReceive$1(FcmPushFeature fcmPushFeature, String string2, Object object, Continuation continuation) {
        this.this$0 = fcmPushFeature;
        this.$msgId = string2;
        this.$message = object;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FcmPushFeature fcmPushFeature = this.this$0;
        String string2 = this.$msgId;
        Object object2 = this.$message;
        object = new FcmPushFeature$onMessageReceive$1(fcmPushFeature, string2, object2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FcmPushFeature$onMessageReceive$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FcmPushFeature$onMessageReceive$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            String string2 = this.$msgId;
            Object object3 = this.$message;
            this.label = n9;
            object = FcmPushFeature.a((FcmPushFeature)object, string2, object3, this);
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

