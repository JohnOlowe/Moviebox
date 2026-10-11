package com.transsnet.downloader.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.core.c;
import java.util.concurrent.ConcurrentHashMap;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$onPreDownloadSuccess$1", f = "DownloadManagerImpl.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerImpl$onPreDownloadSuccess$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ DownloadBean $downloadInfo;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$onPreDownloadSuccess$1(DownloadManagerImpl downloadManagerImpl, DownloadBean downloadBean, Continuation<? super DownloadManagerImpl$onPreDownloadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadManagerImpl;
        this.$downloadInfo = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$onPreDownloadSuccess$1(this.this$0, this.$downloadInfo, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String c02 = this.this$0.f2210a;
            String totalTitleName = this.$downloadInfo.getTotalTitleName();
            long progress = this.$downloadInfo.getProgress();
            int status = this.$downloadInfo.getStatus();
            aVar.u(c02, "preDownload success, change to wait, name = " + totalTitleName + "， progress = " + progress + " ,status:" + status, true);
            if (this.$downloadInfo.getStatus() == 4) {
                aVar.x(this.this$0.f2210a, "preDownload success, but pause~， break-----", true);
                return Unit.f74408a;
            }
            this.$downloadInfo.setStatus(3);
            this.$downloadInfo.setPreDownload(false);
            c U = this.this$0.f2213d;
            if (U != null) {
                U.a(this.$downloadInfo);
            }
            ConcurrentHashMap T = this.this$0.f2217h;
            String resourceId = this.$downloadInfo.getResourceId();
            if (resourceId == null) {
                resourceId = this.$downloadInfo.getUrl();
            }
            T.remove(resourceId);
            ConcurrentHashMap Y = this.this$0.f2218i;
            String resourceId2 = this.$downloadInfo.getResourceId();
            if (resourceId2 == null) {
                resourceId2 = this.$downloadInfo.getUrl();
            }
            Y.remove(resourceId2);
            this.this$0.C0();
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerImpl$onPreDownloadSuccess$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
