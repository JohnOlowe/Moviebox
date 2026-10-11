/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.DownloadTaskImpl2;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class DownloadTaskImpl2$start$2
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    DownloadTaskImpl2$start$2(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        this.this$0 = downloadTaskImpl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl2 downloadTaskImpl2 = this.this$0;
        object = new DownloadTaskImpl2$start$2(downloadTaskImpl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl2$start$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl2$start$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = a.a;
            Object object2 = DownloadTaskImpl2.i(this.this$0).getName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DownloadTask2 has task, name = ");
            stringBuilder.append((String)object2);
            object2 = stringBuilder.toString();
            object2 = new String[]{object2};
            boolean bl = true;
            String string2 = "download";
            ((a$a)object).p(string2, (String[])object2, bl);
            object = DownloadTaskImpl2.k(this.this$0);
            if (object != null) {
                object2 = DownloadTaskImpl2.i(this.this$0);
                bl = false;
                stringBuilder = null;
                object.c((DownloadBean)object2, false);
            }
            DownloadTaskImpl2.o(this.this$0);
            object = DownloadTaskImpl2.j(this.this$0);
            object2 = DownloadTaskImpl2.i(this.this$0);
            object.a((DownloadBean)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

