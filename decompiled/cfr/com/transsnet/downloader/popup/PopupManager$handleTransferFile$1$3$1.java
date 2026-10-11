/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.popup;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.baselib.db.download.DownloadBean;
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

final class PopupManager$handleTransferFile$1$3$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2 $resultCallback;
    int label;
    final /* synthetic */ PopupManager this$0;

    PopupManager$handleTransferFile$1$3$1(PopupManager popupManager, b b9, Function2 function2, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, boolean bl, Continuation continuation) {
        this.this$0 = popupManager;
        this.$info = b9;
        this.$resultCallback = function2;
        this.$loadingDialog = downloadReDetectorSaveDialog;
        this.$checkTransferFailed = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PopupManager popupManager = this.this$0;
        b b9 = this.$info;
        Function2 function2 = this.$resultCallback;
        DownloadReDetectorSaveDialog downloadReDetectorSaveDialog = this.$loadingDialog;
        boolean bl = this.$checkTransferFailed;
        object = new PopupManager$handleTransferFile$1$3$1(popupManager, b9, function2, downloadReDetectorSaveDialog, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PopupManager$handleTransferFile$1$3$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PopupManager$handleTransferFile$1$3$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            boolean bl2;
            ResultKt.b(object);
            object = PopupManager.l(this.this$0);
            Object object2 = this.$info.b();
            ((DownloadBean)object).setRootPath((String)object2);
            object = PopupManager.l(this.this$0);
            object2 = this.$info;
            int n8 = ((b)object2).e();
            ((DownloadBean)object).setRootPathType(n8);
            object = this.$resultCallback;
            if (object != null) {
                boolean bl3 = true;
                object2 = Boxing.a(bl3);
                int n9 = this.$info.e();
                Integer n10 = Boxing.d(n9);
                object.invoke(object2, n10);
            }
            if (bl2 = ((Fragment)(object = this.$loadingDialog)).isAdded()) {
                object = this.$loadingDialog;
                ((DialogFragment)object).dismissAllowingStateLoss();
            }
            object = uh.b.a;
            object2 = this.this$0;
            boolean bl4 = this.$checkTransferFailed;
            object2 = PopupManager.m((PopupManager)object2, bl4);
            ((b$a)object).e((CharSequence)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

