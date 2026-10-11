/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.notification;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.notification.DownloadNotificationUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadNotificationUtils$createNotification$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;

    DownloadNotificationUtils$createNotification$1(DownloadBean downloadBean, Continuation continuation) {
        this.$downloadInfo = downloadBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadBean downloadBean = this.$downloadInfo;
        object = new DownloadNotificationUtils$createNotification$1(downloadBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadNotificationUtils$createNotification$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadNotificationUtils$createNotification$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = DownloadNotificationUtils.a;
            DownloadBean downloadBean = this.$downloadInfo;
            DownloadNotificationUtils.d((DownloadNotificationUtils)object, downloadBean);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

