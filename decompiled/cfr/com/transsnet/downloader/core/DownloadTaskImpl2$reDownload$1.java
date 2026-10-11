/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.core;

import com.transsnet.downloader.core.DownloadTaskImpl2;
import com.transsnet.downloader.core.DownloadTaskImpl2$reDownload$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class DownloadTaskImpl2$reDownload$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    DownloadTaskImpl2$reDownload$1(DownloadTaskImpl2 downloadTaskImpl2, Continuation continuation) {
        this.this$0 = downloadTaskImpl2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadTaskImpl2 downloadTaskImpl2 = this.this$0;
        object = new DownloadTaskImpl2$reDownload$1(downloadTaskImpl2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadTaskImpl2$reDownload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadTaskImpl2$reDownload$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            Object object2;
            int n8;
            Object object3;
            block7: {
                int n9;
                block3: {
                    block4: {
                        block5: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n9) break block4;
                            if (n10 != n8) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object = DownloadTaskImpl2.m(this.this$0);
                object2 = DownloadTaskImpl2.i(this.this$0).getResourceId();
                if (object2 == null) {
                    object2 = DownloadTaskImpl2.i(this.this$0).getUrl();
                }
                this.label = n9;
                if ((object = object.b((String)object2, this)) == object3) {
                    return object3;
                }
            }
            DownloadTaskImpl2.i(this.this$0).getDownloadRanges().clear();
            object = y0.c();
            DownloadTaskImpl2 downloadTaskImpl2 = this.this$0;
            object2 = new DownloadTaskImpl2$reDownload$1$1(downloadTaskImpl2, null);
            this.label = n8;
            object = i.g((CoroutineContext)object, (Function2)object2, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

