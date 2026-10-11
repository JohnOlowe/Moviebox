/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import android.app.Activity;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateVersionRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UpdateVersionRequest$startCheckUpdate$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ String $fromPage;
    final /* synthetic */ boolean $manual;
    final /* synthetic */ RemoteVersionInfo $remoteVersionInfo;
    int label;
    final /* synthetic */ UpdateVersionRequest this$0;

    UpdateVersionRequest$startCheckUpdate$3(UpdateVersionRequest updateVersionRequest, Activity activity, String string2, RemoteVersionInfo remoteVersionInfo, boolean bl, Continuation continuation) {
        this.this$0 = updateVersionRequest;
        this.$activity = activity;
        this.$fromPage = string2;
        this.$remoteVersionInfo = remoteVersionInfo;
        this.$manual = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UpdateVersionRequest updateVersionRequest = this.this$0;
        Activity activity = this.$activity;
        String string2 = this.$fromPage;
        RemoteVersionInfo remoteVersionInfo = this.$remoteVersionInfo;
        boolean bl = this.$manual;
        object = new UpdateVersionRequest$startCheckUpdate$3(updateVersionRequest, activity, string2, remoteVersionInfo, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UpdateVersionRequest$startCheckUpdate$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UpdateVersionRequest$startCheckUpdate$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            Activity activity = this.$activity;
            String string2 = this.$fromPage;
            RemoteVersionInfo remoteVersionInfo = this.$remoteVersionInfo;
            boolean bl = this.$manual;
            UpdateVersionRequest.e((UpdateVersionRequest)object, activity, string2, remoteVersionInfo, bl);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

