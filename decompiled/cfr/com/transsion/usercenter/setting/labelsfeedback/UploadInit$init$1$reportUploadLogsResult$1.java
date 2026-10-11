/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import bh.b;
import bh.b$a;
import com.google.gson.JsonObject;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.setting.labelsfeedback.UploadInit;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import yw.a;

final class UploadInit$init$1$reportUploadLogsResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ JsonObject $json;
    Object L$0;
    int label;

    UploadInit$init$1$reportUploadLogsResult$1(JsonObject jsonObject, Function1 function1, Continuation continuation) {
        this.$json = jsonObject;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        JsonObject jsonObject = this.$json;
        Function1 function1 = this.$callback;
        object = new UploadInit$init$1$reportUploadLogsResult$1(jsonObject, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UploadInit$init$1$reportUploadLogsResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UploadInit$init$1$reportUploadLogsResult$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block7: {
            int n8;
            a a9;
            RequestBody requestBody;
            CharSequence charSequence;
            Object object2;
            Object object3;
            block6: {
                int n9;
                block4: {
                    block5: {
                        object3 = IntrinsicsKt.f();
                        int n10 = this.label;
                        n9 = 1;
                        if (n10 == 0) break block4;
                        if (n10 != n9) break block5;
                        object3 = (Function1)this.L$0;
                        ResultKt.b(object);
                        break block6;
                    }
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = b.a;
                object2 = this.$json.toString();
                charSequence = "toString(...)";
                Intrinsics.g(object2, (String)charSequence);
                requestBody = ((b$a)object).a(object2);
                if (requestBody == null) break block7;
                object = this.$callback;
                a9 = UploadInit.d(UploadInit.a);
                this.L$0 = object;
                this.label = n9;
                n8 = 0;
                int n11 = 1;
                object2 = yw.a$a.b(a9, null, requestBody, this, n11, null);
                if (object2 == object3) {
                    return object3;
                }
                object3 = object;
                object = object2;
            }
            object = (BaseDto)object;
            object2 = lg.a.a;
            String string2 = ((BaseDto)object).getCode();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("reportUploadLogsResult code=");
            ((StringBuilder)charSequence).append(string2);
            charSequence = ((StringBuilder)charSequence).toString();
            n8 = 4;
            requestBody = null;
            string2 = "UploadLoggerManager";
            a9 = null;
            a$a.f((a$a)object2, string2, (String)charSequence, false, n8, null);
            object = ((BaseDto)object).getData();
            object3.invoke(object);
        }
        return Unit.a;
    }
}

