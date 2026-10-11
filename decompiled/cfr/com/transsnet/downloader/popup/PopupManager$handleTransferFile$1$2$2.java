/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.n0;

final class PopupManager$handleTransferFile$1$2$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Ref$LongRef $savedSize;
    final /* synthetic */ Ref$LongRef $totalAllSize;
    int label;

    PopupManager$handleTransferFile$1$2$2(Ref$LongRef ref$LongRef, Ref$LongRef ref$LongRef2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, Continuation continuation) {
        this.$savedSize = ref$LongRef;
        this.$totalAllSize = ref$LongRef2;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$LongRef ref$LongRef = this.$savedSize;
        Ref$LongRef ref$LongRef2 = this.$totalAllSize;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        object = new PopupManager$handleTransferFile$1$2$2(ref$LongRef, ref$LongRef2, downloadReDetectorSaveDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$savedSize;
            long l8 = ((Ref$LongRef)object).element;
            Ref$LongRef ref$LongRef = this.$totalAllSize;
            long l9 = ref$LongRef.element;
            n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
            if (n8 > 0) {
                ((Ref$LongRef)object).element = l9;
            }
            DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
            float f9 = (float)((Ref$LongRef)object).element * 100.0f;
            float f10 = ref$LongRef.element;
            int n9 = (int)(f9 / f10);
            downloadReDetectorSaveDialog.J0(n9);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

