/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.util.LocalVideoAdHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocalVideoAdHelper$updateAdStartLastShowTime$1$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LocalVideoAdHelper this$0;

    LocalVideoAdHelper$updateAdStartLastShowTime$1$1(LocalVideoAdHelper localVideoAdHelper, Continuation continuation) {
        this.this$0 = localVideoAdHelper;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalVideoAdHelper localVideoAdHelper = this.this$0;
        object = new LocalVideoAdHelper$updateAdStartLastShowTime$1$1(localVideoAdHelper, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalVideoAdHelper$updateAdStartLastShowTime$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalVideoAdHelper$updateAdStartLastShowTime$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = LocalVideoAdHelper.i2(this.this$0);
            if (object != null) {
                long l8 = System.currentTimeMillis();
                Long l9 = Boxing.e(l8);
                ((DownloadBean)object).setLastAdStartTimeStamp(l9);
            }
            LocalVideoAdHelper.k2(this.this$0, false);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

