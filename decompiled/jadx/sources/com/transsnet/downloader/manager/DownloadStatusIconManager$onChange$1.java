package com.transsnet.downloader.manager;

import com.transsnet.downloader.callback.DownloadTaskStat;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import nh.m;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadStatusIconManager$onChange$1", f = "DownloadStatusIconManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadStatusIconManager$onChange$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadTaskStat $downloadTaskStat;
    int label;
    final /* synthetic */ DownloadStatusIconManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadStatusIconManager$onChange$1(DownloadStatusIconManager downloadStatusIconManager, DownloadTaskStat downloadTaskStat, Continuation<? super DownloadStatusIconManager$onChange$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadStatusIconManager;
        this.$downloadTaskStat = downloadTaskStat;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadStatusIconManager$onChange$1(this.this$0, this.$downloadTaskStat, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        int i11;
        int i12;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            this.this$0.f2241e = this.$downloadTaskStat.getLoadingCount();
            this.this$0.f2239c = this.$downloadTaskStat.getErrorCount();
            this.this$0.f2240d = this.$downloadTaskStat.getDoneCount();
            this.this$0.f2242f = this.$downloadTaskStat.getWaitCount();
            if (this.this$0.f2243g) {
                this.this$0.f2240d = 0;
            }
            int g11 = this.this$0.f2241e + this.this$0.f2242f;
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "DownloadStatus", "on download change, errorCount = " + this.this$0.f2239c + ", doneCount = " + this.this$0.f2240d + ", loadingCount = " + this.this$0.f2241e + ",  waitCount = " + this.$downloadTaskStat.getWaitCount(), false, 4, (Object) null);
            int i13 = 4;
            if (!m.f34545a.e()) {
                if (this.this$0.f2242f <= 0 || this.this$0.f2239c != 0) {
                    DownloadStatusIconManager downloadStatusIconManager = this.this$0;
                    if (downloadStatusIconManager.f2239c == 0 && this.this$0.f2240d == 0 && this.this$0.f2241e == 0) {
                        i12 = 0;
                    } else {
                        i12 = 2;
                    }
                    DownloadStatusIconManager.u(downloadStatusIconManager, i12, 0, 2, (Object) null);
                } else {
                    this.this$0.t(4, g11);
                }
                a.C0299a.f(aVar, "DownloadStatus", "no net, show error~", false, 4, (Object) null);
                return Unit.f74408a;
            }
            if (this.this$0.f2239c > 0) {
                DownloadStatusIconManager downloadStatusIconManager2 = this.this$0;
                if (downloadStatusIconManager2.f2241e > 0) {
                    i11 = 3;
                } else {
                    i11 = 2;
                }
                DownloadStatusIconManager.u(downloadStatusIconManager2, i11, 0, 2, (Object) null);
            } else if (g11 > 0) {
                DownloadStatusIconManager downloadStatusIconManager3 = this.this$0;
                if (downloadStatusIconManager3.f2241e > 0) {
                    i13 = 5;
                }
                downloadStatusIconManager3.t(i13, g11);
            } else if (this.this$0.f2240d > 0) {
                DownloadStatusIconManager.u(this.this$0, 1, 0, 2, (Object) null);
            } else if (this.this$0.f2239c == 0 && this.this$0.f2240d == 0 && this.this$0.f2241e == 0) {
                DownloadStatusIconManager.u(this.this$0, 0, 0, 2, (Object) null);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadStatusIconManager$onChange$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
