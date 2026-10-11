package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$onDownload$2", f = "DownloadReDetectorMultiFragment.kt", l = {445}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadReDetectorMultiFragment$onDownload$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<DownloadBean> $downList;
    int label;
    final /* synthetic */ DownloadReDetectorMultiFragment this$0;

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$onDownload$2$2", f = "DownloadReDetectorMultiFragment.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.fragment.DownloadReDetectorMultiFragment$onDownload$2$2  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(downloadReDetectorMultiFragment, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            boolean z10;
            ResourceDetectors resourceDetector;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                Subject S0 = downloadReDetectorMultiFragment.f71025o;
                String str2 = null;
                if (S0 != null) {
                    str = S0.getSubjectId();
                } else {
                    str = null;
                }
                Subject S02 = downloadReDetectorMultiFragment.f71025o;
                if (!(S02 == null || (resourceDetector = S02.getResourceDetector()) == null)) {
                    str2 = resourceDetector.getResourceId();
                }
                Subject S03 = downloadReDetectorMultiFragment.f71025o;
                if (S03 != null) {
                    z10 = S03.isSeries();
                } else {
                    z10 = true;
                }
                DownloadRefreshEvent downloadRefreshEvent = new DownloadRefreshEvent(str, str2, true, z10);
                String name = DownloadRefreshEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, downloadRefreshEvent, 0);
                return Unit.f74408a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadReDetectorMultiFragment$onDownload$2(List<DownloadBean> list, DownloadReDetectorMultiFragment downloadReDetectorMultiFragment, Continuation<? super DownloadReDetectorMultiFragment$onDownload$2> continuation) {
        super(2, continuation);
        this.$downList = list;
        this.this$0 = downloadReDetectorMultiFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadReDetectorMultiFragment$onDownload$2(this.$downList, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            int i12 = 0;
            for (Object next : this.$downList) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                DownloadBean downloadBean = (DownloadBean) next;
                DownloadManagerApi.f2153j.a().T(downloadBean.getSubjectId(), downloadBean.getResourceId(), downloadBean.isSeries(), downloadBean.getTotalEpisode(), downloadBean.isMultiresolution(), downloadBean.isMultiresolution());
                i12 = i13;
            }
            if (Intrinsics.c(this.this$0.f71023m, DownloadPageType.SERIES.getPageName())) {
                a2 c11 = y0.c();
                final DownloadReDetectorMultiFragment downloadReDetectorMultiFragment = this.this$0;
                AnonymousClass2 r12 = new AnonymousClass2((Continuation<? super AnonymousClass2>) null);
                this.label = 1;
                if (i.g(c11, r12, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadReDetectorMultiFragment$onDownload$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
