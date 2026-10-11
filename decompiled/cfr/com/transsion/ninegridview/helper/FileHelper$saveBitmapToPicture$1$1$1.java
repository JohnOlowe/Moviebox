/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.helper;

import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class FileHelper$saveBitmapToPicture$1$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ File $imgFile;
    int label;

    FileHelper$saveBitmapToPicture$1$1$1(Function2 function2, File file, Continuation continuation) {
        this.$callback = function2;
        this.$imgFile = file;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$callback;
        File file = this.$imgFile;
        object = new FileHelper$saveBitmapToPicture$1$1$1(function2, file, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FileHelper$saveBitmapToPicture$1$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FileHelper$saveBitmapToPicture$1$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = this.$callback;
            if (object != null) {
                boolean bl2 = true;
                Boolean bl3 = Boxing.a(bl2);
                File file = this.$imgFile;
                object.invoke(bl3, file);
                object = Unit.a;
            } else {
                object = null;
            }
            return object;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

