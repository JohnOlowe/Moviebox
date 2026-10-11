/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;

final class DownloadNotificationUtils$getLatestDownloadVideo$1$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;

    DownloadNotificationUtils$getLatestDownloadVideo$1$1(Continuation continuation) {
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadNotificationUtils$getLatestDownloadVideo$1$1 downloadNotificationUtils$getLatestDownloadVideo$1$1 = new DownloadNotificationUtils$getLatestDownloadVideo$1$1(continuation);
        downloadNotificationUtils$getLatestDownloadVideo$1$1.L$0 = object;
        return downloadNotificationUtils$getLatestDownloadVideo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (DownloadNotificationUtils$getLatestDownloadVideo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadNotificationUtils$getLatestDownloadVideo$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = DownloadEsHelper.m.a();
                this.L$0 = object2;
                this.label = n8;
                object = ((DownloadEsHelper)object).z(this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (DownloadBean)object;
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

