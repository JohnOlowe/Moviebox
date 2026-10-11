package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadBottomAnalyzeFragment$initData$2$1", f = "DownloadBottomAnalyzeFragment.kt", l = {194}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadBottomAnalyzeFragment$initData$2$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DownloadBean> $it;
    int label;
    final /* synthetic */ DownloadBottomAnalyzeFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadBottomAnalyzeFragment$initData$2$1(List<? extends DownloadBean> list, DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment, Continuation<? super DownloadBottomAnalyzeFragment$initData$2$1> continuation) {
        super(2, continuation);
        this.$it = list;
        this.this$0 = downloadBottomAnalyzeFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadBottomAnalyzeFragment$initData$2$1(this.$it, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            Collection collection = this.$it;
            if (collection == null || collection.isEmpty()) {
                return Unit.f74408a;
            }
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            String resourceId = this.$it.get(0).getResourceId();
            if (resourceId == null) {
                resourceId = this.$it.get(0).getUrl();
            }
            this.label = 1;
            obj = a11.p(resourceId, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DownloadBean downloadBean = (DownloadBean) obj;
        if (downloadBean != null) {
            a.C0299a.f(a.f27369a, "downloadAna", "single， get download bean from database", false, 4, (Object) null);
            this.this$0.f70866n = downloadBean;
        } else {
            a.C0299a.f(a.f27369a, "downloadAna", "single， create download bean from subject", false, 4, (Object) null);
            if (!this.$it.isEmpty()) {
                this.this$0.f70866n = this.$it.get(0);
            }
        }
        DownloadBean u02 = this.this$0.f70866n;
        if (u02 != null) {
            DownloadBottomAnalyzeFragment downloadBottomAnalyzeFragment = this.this$0;
            a.C0299a aVar = a.f27369a;
            a.C0299a.f(aVar, "downloadAna", "single， add download task， " + u02, false, 4, (Object) null);
            downloadBottomAnalyzeFragment.U0(u02);
            u02.setCreateAt(System.currentTimeMillis());
            u02.setUpdateTimeStamp(Boxing.e(System.currentTimeMillis()));
            u02.setPageFrom(downloadBottomAnalyzeFragment.f70856d);
            u02.setLastPageFrom(downloadBottomAnalyzeFragment.f70857e);
            u02.setOps(downloadBottomAnalyzeFragment.f70863k);
            String uuid = UUID.randomUUID().toString();
            Intrinsics.g(uuid, "toString(...)");
            u02.setTaskId(uuid);
            downloadBottomAnalyzeFragment.J0(downloadBottomAnalyzeFragment.f70856d, downloadBottomAnalyzeFragment.f70857e, u02.getSubjectId(), u02.getPostId(), downloadBottomAnalyzeFragment.f70863k, u02.getResourceId(), uuid);
            downloadBottomAnalyzeFragment.K0().p(u02);
            downloadBottomAnalyzeFragment.L0().f(CollectionsKt.h(u02));
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadBottomAnalyzeFragment$initData$2$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
