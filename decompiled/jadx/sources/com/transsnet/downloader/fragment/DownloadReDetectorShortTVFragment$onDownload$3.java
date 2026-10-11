package com.transsnet.downloader.fragment;

import com.transsion.moviedetailapi.bean.ResourceDetectors;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadRefreshEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$onDownload$3", f = "DownloadReDetectorShortTVFragment.kt", l = {1117}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadReDetectorShortTVFragment$onDownload$3 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    @SourceDebugExtension
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$onDownload$3$1", f = "DownloadReDetectorShortTVFragment.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$onDownload$3$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(downloadReDetectorShortTVFragment, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String str;
            boolean z10;
            ResourceDetectors resourceDetector;
            IntrinsicsKt.f();
            if (this.label == 0) {
                ResultKt.b(obj);
                Subject i12 = downloadReDetectorShortTVFragment.B;
                String str2 = null;
                if (i12 != null) {
                    str = i12.getSubjectId();
                } else {
                    str = null;
                }
                Subject i13 = downloadReDetectorShortTVFragment.B;
                if (!(i13 == null || (resourceDetector = i13.getResourceDetector()) == null)) {
                    str2 = resourceDetector.getResourceId();
                }
                Subject i14 = downloadReDetectorShortTVFragment.B;
                if (i14 != null) {
                    z10 = i14.isSeries();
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
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadReDetectorShortTVFragment$onDownload$3(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Continuation<? super DownloadReDetectorShortTVFragment$onDownload$3> continuation) {
        super(2, continuation);
        this.this$0 = downloadReDetectorShortTVFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadReDetectorShortTVFragment$onDownload$3(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (Intrinsics.c(this.this$0.f71071z, DownloadPageType.SERIES.getPageName())) {
                a2 c11 = y0.c();
                final DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment = this.this$0;
                AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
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
        return ((DownloadReDetectorShortTVFragment$onDownload$3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
