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

final class PopupManager$handleTransferFile$1$3$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2 $resultCallback;
    int label;

    PopupManager$handleTransferFile$1$3$2(Function2 function2, b b9, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Continuation continuation) {
        this.$resultCallback = function2;
        this.$info = b9;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.$checkTransferFailed = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function2 function2 = this.$resultCallback;
        b b9 = this.$info;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        boolean bl = this.$checkTransferFailed;
        object = new PopupManager$handleTransferFile$1$3$2(function2, b9, downloadReDetectorSaveDialog, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$3$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$3$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            int n9;
            Object object2;
            ResultKt.b(object);
            object = this.$resultCallback;
            if (object != null) {
                n8 = 0;
                object2 = Boxing.a(false);
                n9 = this.$info.e();
                Integer n10 = Boxing.d(n9);
                object.invoke(object2, n10);
            }
            if (bl = ((Fragment)(object = this.$loadingDialog)).isAdded()) {
                object = this.$loadingDialog;
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
            object = uh.b.a;
            object2 = Utils.a();
            n9 = this.$checkTransferFailed ? 1 : 0;
            n9 = n9 != 0 ? R$string.download_move_failed : R$string.download_save_failed;
            object2 = ((Context)object2).getString(n9);
            ((b$a)object).e((CharSequence)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

