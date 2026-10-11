/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.DownloadResponseImpl;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oy.c;
import ry.e;
import ry.e$a;

final class DownloadResponseImpl$report$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;
    final /* synthetic */ DownloadResponseImpl this$0;

    DownloadResponseImpl$report$1(DownloadBean downloadBean, DownloadResponseImpl downloadResponseImpl, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        this.this$0 = downloadResponseImpl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        DownloadResponseImpl downloadResponseImpl = this.this$0;
        object = new DownloadResponseImpl$report$1(downloadBean, downloadResponseImpl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadResponseImpl$report$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadResponseImpl$report$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Object object2;
        block6: {
            object2 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block6;
            }
            ResultKt.b(object);
            object = this.$downloadInfo;
            Object object3 = this.this$0;
            try {
                Object object4 = Result.Companion;
                object4 = e.c;
                object4 = ((e$a)object4).a();
                object3 = DownloadResponseImpl.d((DownloadResponseImpl)object3);
                this.label = n9;
                object = ((e)object4).j((DownloadBean)object, (c)object3, this);
                if (object != object2) break block6;
                return object2;
            }
            catch (Throwable throwable2) {}
        }
        object = Unit.a;
        Result.constructor-impl(object);
        return Unit.a;
        object2 = Result.Companion;
        Object object5 = ResultKt.a(throwable2);
        Result.constructor-impl(object5);
        return Unit.a;
    }
}

