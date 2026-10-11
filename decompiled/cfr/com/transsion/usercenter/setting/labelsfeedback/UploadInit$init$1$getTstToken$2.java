/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.upload.bean.TstTokenEntity;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import vg.a;

final class UploadInit$init$1$getTstToken$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $failed;
    final /* synthetic */ Function1 $success;
    int label;

    UploadInit$init$1$getTstToken$2(Function1 function1, Function1 function12, Continuation continuation) {
        this.$success = function1;
        this.$failed = function12;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$success;
        Function1 function12 = this.$failed;
        object = new UploadInit$init$1$getTstToken$2(function1, function12, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UploadInit$init$1$getTstToken$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UploadInit$init$1$getTstToken$2)object).invokeSuspend(object2);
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
            object = UploadInit.d(UploadInit.a);
            String string2 = a.a.a();
            this.label = n9;
            object = object.e(string2, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (BaseDto)object;
        object = object != null ? (TstTokenEntity)((BaseDto)object).getData() : null;
        if (object != null) {
            object2 = this.$success;
            object2.invoke(object);
            return Unit.a;
        }
        object = this.$failed;
        object2 = "tstToken is null";
        object.invoke(object2);
        return Unit.a;
    }
}

