/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import uh.b;
import uh.b$a;

final class PopupManager$handleTransferFile$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    int label;
    final /* synthetic */ PopupManager this$0;

    PopupManager$handleTransferFile$1$1(DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, PopupManager popupManager, boolean bl, Continuation continuation) {
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.this$0 = popupManager;
        this.$checkTransferFailed = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        PopupManager popupManager = this.this$0;
        boolean bl = this.$checkTransferFailed;
        object = new PopupManager$handleTransferFile$1$1(downloadReDetectorSaveDialog, popupManager, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = a.a;
            Object object2 = "\u5267\u96c6\u5b58\u50a8\u5168\u4e0d\u7b26\u5408\uff0c\u90fd\u8df3\u8fc7\uff0c\u76f4\u63a5\u6210\u529f";
            boolean bl = true;
            String string2 = "resource_save";
            ((a$a)object).c(string2, (String)object2, bl);
            object = this.$loadingDialog;
            boolean bl2 = ((Fragment)object).isAdded();
            if (bl2) {
                object = this.$loadingDialog;
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
            object = b.a;
            object2 = this.this$0;
            bl = this.$checkTransferFailed;
            object2 = PopupManager.m((PopupManager)object2, bl);
            ((b$a)object).e((CharSequence)object2);
            this.$loadingDialog.J0(100);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

