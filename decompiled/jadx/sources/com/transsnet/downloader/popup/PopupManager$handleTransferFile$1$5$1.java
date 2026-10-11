package com.transsnet.downloader.popup;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.DownloadReDetectorSaveDialog;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import my.b;
import uh.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.popup.PopupManager$handleTransferFile$1$5$1", f = "PopupManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class PopupManager$handleTransferFile$1$5$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $checkTransferFailed;
    final /* synthetic */ b $info;
    final /* synthetic */ DownloadReDetectorSaveDialog $loadingDialog;
    final /* synthetic */ Function2<Boolean, Integer, Unit> $resultCallback;
    final /* synthetic */ boolean $success;
    int label;
    final /* synthetic */ PopupManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PopupManager$handleTransferFile$1$5$1(Function2<? super Boolean, ? super Integer, Unit> function2, boolean z10, b bVar, PopupManager popupManager, boolean z11, DownloadReDetectorSaveDialog downloadReDetectorSaveDialog, Continuation<? super PopupManager$handleTransferFile$1$5$1> continuation) {
        super(2, continuation);
        this.$resultCallback = function2;
        this.$success = z10;
        this.$info = bVar;
        this.this$0 = popupManager;
        this.$checkTransferFailed = z11;
        this.$loadingDialog = downloadReDetectorSaveDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PopupManager$handleTransferFile$1$5$1(this.$resultCallback, this.$success, this.$info, this.this$0, this.$checkTransferFailed, this.$loadingDialog, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            Function2<Boolean, Integer, Unit> function2 = this.$resultCallback;
            if (function2 != null) {
                function2.invoke(Boxing.a(this.$success), Boxing.d(this.$info.e()));
            }
            if (this.$success) {
                uh.b.f35468a.e(this.this$0.y(this.$checkTransferFailed));
            } else {
                b.a aVar = uh.b.f35468a;
                Application a11 = Utils.a();
                if (this.$checkTransferFailed) {
                    i11 = R$string.download_move_failed;
                } else {
                    i11 = R$string.download_save_failed;
                }
                aVar.e(a11.getString(i11));
            }
            if (this.$loadingDialog.isAdded()) {
                this.$loadingDialog.dismissAllowingStateLoss();
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PopupManager$handleTransferFile$1$5$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
