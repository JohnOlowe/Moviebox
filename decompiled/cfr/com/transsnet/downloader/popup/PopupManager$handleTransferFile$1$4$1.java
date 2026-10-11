/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PopupManager$handleTransferFile$1$4$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $fileSize;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ long $progress;
    int label;
    final /* synthetic */ PopupManager this$0;

    PopupManager$handleTransferFile$1$4$1(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, long l8, PopupManager popupManager, long l9, Continuation continuation) {
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.$progress = l8;
        this.this$0 = popupManager;
        this.$fileSize = l9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        long l8 = this.$progress;
        PopupManager popupManager = this.this$0;
        long l9 = this.$fileSize;
        object = new PopupManager$handleTransferFile$1$4$1(downloadReDetectorSaveDialog, l8, popupManager, l9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$4$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$4$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$loadingDialog;
            long l8 = this.$progress;
            float f9 = l8;
            float f10 = 100.0f;
            f9 *= f10;
            Long l9 = PopupManager.l(this.this$0).getSize();
            long l10 = l9 != null ? l9 : this.$fileSize;
            f10 = l10;
            n8 = (int)(f9 / f10);
            ((DownloadReDetectorSaveDialog)object).J0(n8);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

