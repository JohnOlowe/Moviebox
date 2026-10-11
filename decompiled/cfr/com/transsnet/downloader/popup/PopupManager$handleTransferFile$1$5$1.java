/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.Utils;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import com.transsnet.downloader.popup.PopupManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import my.b;
import uh.b$a;

final class PopupManager$handleTransferFile$1$5$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2 $resultCallback;
    final /* synthetic */ boolean $success;
    int label;
    final /* synthetic */ PopupManager this$0;

    PopupManager$handleTransferFile$1$5$1(Function2 function2, boolean bl, b b9, PopupManager popupManager, boolean bl2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, Continuation continuation) {
        this.$resultCallback = function2;
        this.$success = bl;
        this.$info = b9;
        this.this$0 = popupManager;
        this.$checkTransferFailed = bl2;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$resultCallback;
        boolean bl = this.$success;
        b b9 = this.$info;
        PopupManager popupManager = this.this$0;
        boolean bl2 = this.$checkTransferFailed;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        object = new PopupManager$handleTransferFile$1$5$1(function2, bl, b9, popupManager, bl2, downloadReDetectorSaveDialog, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$5$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$5$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            boolean bl2;
            int n8;
            Object object2;
            ResultKt.b(object);
            object = this.$resultCallback;
            if (object != null) {
                boolean bl3 = this.$success;
                object2 = Boxing.a(bl3);
                n8 = this.$info.e();
                Integer n9 = Boxing.d(n8);
                object.invoke(object2, n9);
            }
            if (bl2 = this.$success) {
                object = uh.b.a;
                object2 = this.this$0;
                n8 = this.$checkTransferFailed ? 1 : 0;
                object2 = PopupManager.m((PopupManager)object2, n8 != 0);
                ((b$a)object).e((CharSequence)object2);
            } else {
                object = uh.b.a;
                object2 = Utils.a();
                n8 = this.$checkTransferFailed ? 1 : 0;
                n8 = n8 != 0 ? R$string.download_move_failed : R$string.download_save_failed;
                object2 = ((Context)object2).getString(n8);
                ((b$a)object).e((CharSequence)object2);
            }
            object = this.$loadingDialog;
            bl2 = ((Fragment)object).isAdded();
            if (bl2) {
                object = this.$loadingDialog;
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

