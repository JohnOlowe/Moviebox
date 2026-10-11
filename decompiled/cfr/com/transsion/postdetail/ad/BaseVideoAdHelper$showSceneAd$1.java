/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ad;

import com.transsion.postdetail.ad.BaseVideoAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class BaseVideoAdHelper$showSceneAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $callback;
    final /* synthetic */ Function0 $onFail;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BaseVideoAdHelper this$0;

    BaseVideoAdHelper$showSceneAd$1(String string2, BaseVideoAdHelper baseVideoAdHelper, Function0 function0, Function0 function02, Continuation continuation) {
        this.$sceneId = string2;
        this.this$0 = baseVideoAdHelper;
        this.$callback = function0;
        this.$onFail = function02;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        BaseVideoAdHelper baseVideoAdHelper = this.this$0;
        Function0 function0 = this.$callback;
        Function0 function02 = this.$onFail;
        object = new BaseVideoAdHelper$showSceneAd$1(string2, baseVideoAdHelper, function0, function02, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BaseVideoAdHelper$showSceneAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BaseVideoAdHelper$showSceneAd$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$sceneId;
            String string2 = "LandscapePauseSceneNew";
            boolean bl = Intrinsics.c(object, string2);
            if (bl) {
                object = this.this$0;
                string2 = this.$sceneId;
                Function0 function0 = this.$callback;
                Function0 function02 = this.$onFail;
                ((BaseVideoAdHelper)object).X0(string2, function0, function02);
            } else {
                object = this.this$0;
                string2 = this.$sceneId;
                Function0 function0 = this.$callback;
                Function0 function03 = this.$onFail;
                ((BaseVideoAdHelper)object).Y0(string2, function0, function03);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

