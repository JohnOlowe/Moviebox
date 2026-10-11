/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upload.log;

import com.google.gson.JsonObject;
import com.transsion.upload.log.UploadLoggerManager$reportUploadLogsResult$1$1;
import cw.a;
import cw.a$a;
import cw.b;
import cw.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class UploadLoggerManager$reportUploadLogsResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $bucket;
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ String $sourcePath;
    final /* synthetic */ a $uploadCallback;
    final /* synthetic */ String $url;
    final /* synthetic */ String $zipFileName;
    int label;

    UploadLoggerManager$reportUploadLogsResult$1(String string2, String string3, a a9, String string4, Function1 function1, String string5, Continuation continuation) {
        this.$url = string2;
        this.$bucket = string3;
        this.$uploadCallback = a9;
        this.$sourcePath = string4;
        this.$callback = function1;
        this.$zipFileName = string5;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$url;
        String string3 = this.$bucket;
        a a9 = this.$uploadCallback;
        String string4 = this.$sourcePath;
        Function1 function1 = this.$callback;
        String string5 = this.$zipFileName;
        object = new UploadLoggerManager$reportUploadLogsResult$1(string2, string3, a9, string4, function1, string5, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UploadLoggerManager$reportUploadLogsResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UploadLoggerManager$reportUploadLogsResult$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            block20: {
                ResultKt.b(object);
                object = new JsonObject();
                Object object2 = "logsZipUrl";
                Object object3 = this.$url;
                ((JsonObject)object).addProperty((String)object2, (String)object3);
                object2 = "tempBucket";
                object3 = this.$bucket;
                ((JsonObject)object).addProperty((String)object2, (String)object3);
                object2 = this.$url;
                object3 = new StringBuilder();
                Object object4 = "reportUploadLogs url=";
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append((String)object2);
                object2 = c.a;
                object2 = ((c)object2).c();
                if (object2 == null) break block20;
                object4 = this.$uploadCallback;
                String string2 = this.$sourcePath;
                Function1 function1 = this.$callback;
                String string3 = this.$zipFileName;
                object3 = new UploadLoggerManager$reportUploadLogsResult$1$1((a)object4, string2, function1, string3);
                try {
                    ((b)object2).h((JsonObject)object, (Function1)object3);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    ((Object)exception).toString();
                    object2 = this.$uploadCallback;
                    if (object2 == null) break block20;
                    exception.printStackTrace();
                    Unit unit = Unit.a;
                    object4 = unit.toString();
                    int n9 = 8;
                    object3 = "";
                    string2 = "";
                    function1 = null;
                    a$a.a((a)object2, (String)object3, (String)object4, string2, null, n9, null);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

