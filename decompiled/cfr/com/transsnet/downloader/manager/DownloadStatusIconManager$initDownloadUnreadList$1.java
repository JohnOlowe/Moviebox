/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.manager;

import com.transsnet.downloader.manager.DownloadStatusIconManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class DownloadStatusIconManager$initDownloadUnreadList$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ DownloadStatusIconManager this$0;

    DownloadStatusIconManager$initDownloadUnreadList$1(DownloadStatusIconManager downloadStatusIconManager, Continuation continuation) {
        this.this$0 = downloadStatusIconManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadStatusIconManager downloadStatusIconManager = this.this$0;
        object = new DownloadStatusIconManager$initDownloadUnreadList$1(downloadStatusIconManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (DownloadStatusIconManager$initDownloadUnreadList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((DownloadStatusIconManager$initDownloadUnreadList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.this$0;
            int n9 = DownloadStatusIconManager.e((DownloadStatusIconManager)object);
            if (n9 <= 0 && (n9 = DownloadStatusIconManager.g((DownloadStatusIconManager)(object = this.this$0))) <= 0 && (n9 = DownloadStatusIconManager.h((DownloadStatusIconManager)(object = this.this$0))) <= 0) {
                object = this.this$0;
                n8 = DownloadStatusIconManager.i((DownloadStatusIconManager)object) ^ 1;
                DownloadStatusIconManager.u((DownloadStatusIconManager)object, n8, 0, 2, null);
                return Unit.a;
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

