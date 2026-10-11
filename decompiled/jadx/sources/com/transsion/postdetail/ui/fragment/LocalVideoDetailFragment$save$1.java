package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.LocalVideoEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;
import my.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$save$1", f = "LocalVideoDetailFragment.kt", l = {1636, 1637}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoDetailFragment$save$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $completed;
    final /* synthetic */ DownloadBean $cvideoBean;
    final /* synthetic */ long $playProgress;
    long J$0;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoDetailFragment$save$1(boolean z10, LocalVideoDetailFragment localVideoDetailFragment, long j11, DownloadBean downloadBean, Continuation<? super LocalVideoDetailFragment$save$1> continuation) {
        super(2, continuation);
        this.$completed = z10;
        this.this$0 = localVideoDetailFragment;
        this.$playProgress = j11;
        this.$cvideoBean = downloadBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoDetailFragment$save$1(this.$completed, this.this$0, this.$playProgress, this.$cvideoBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        long j12;
        long j13;
        Integer num;
        DownloadBean downloadBean;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (!this.$completed || this.this$0.f58417x <= 0) {
                j13 = this.$playProgress;
            } else {
                j13 = this.this$0.f58417x;
            }
            a.C0299a aVar = a.f27369a;
            String e12 = this.this$0.f58384a;
            boolean z10 = this.$completed;
            long S0 = this.this$0.f58417x;
            long j14 = this.$playProgress;
            DownloadBean downloadBean2 = this.$cvideoBean;
            if (downloadBean2 != null) {
                num = Boxing.d(downloadBean2.getEpse());
            } else {
                num = null;
            }
            aVar.u(e12, "save completed = " + z10 + ", duration = " + S0 + ", playProgress= " + j14 + ", cur epse = " + num + " ", true);
            DownloadBean downloadBean3 = this.$cvideoBean;
            if (downloadBean3 != null) {
                downloadBean3.setReadProgress(j13);
            }
            if (this.this$0.f58417x > 0 && (downloadBean = this.$cvideoBean) != null) {
                downloadBean.setDuration(Boxing.e(this.this$0.f58417x));
            }
            if (this.this$0.f58419z > 0 && this.this$0.f58418y > 0) {
                DownloadBean downloadBean4 = this.$cvideoBean;
                if (downloadBean4 != null) {
                    downloadBean4.setVideoWidth(this.this$0.f58418y);
                }
                DownloadBean downloadBean5 = this.$cvideoBean;
                if (downloadBean5 != null) {
                    downloadBean5.setVideoHeight(this.this$0.f58419z);
                }
            }
            DownloadBean downloadBean6 = this.$cvideoBean;
            if (downloadBean6 != null) {
                downloadBean6.setLastPlayTimeStamp(System.currentTimeMillis());
            }
            if (this.$cvideoBean != null) {
                a.C0299a.f(aVar, this.this$0.f58384a, "---------update name = " + this.$cvideoBean.getName() + " , playProgress = " + j13, false, 4, (Object) null);
                DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
                DownloadBean downloadBean7 = this.$cvideoBean;
                this.J$0 = j13;
                this.label = 1;
                if (a11.b0(downloadBean7, this) == f11) {
                    return f11;
                }
            } else {
                j11 = j13;
                DownloadBean downloadBean8 = this.$cvideoBean;
                String str = "";
                LocalVideoEvent localVideoEvent = new LocalVideoEvent(str, j11, this.this$0.f58417x, this.this$0.f58410q, false, 16, (DefaultConstructorMarker) null);
                AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
                Class cls = FlowEventBus.class;
                String name = LocalVideoEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name, localVideoEvent, 0);
                DownloadBean downloadBean9 = this.$cvideoBean;
                boolean z11 = false;
                z11 = true;
                e eVar = new e(true, z11);
                String name2 = e.class.getName();
                Intrinsics.g(name2, "getName(...)");
                ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name2, eVar, 0);
                return Unit.f74408a;
            }
        } else if (i11 == 1) {
            j13 = this.J$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            j12 = this.J$0;
            ResultKt.b(obj);
            j11 = j12;
            DownloadBean downloadBean82 = this.$cvideoBean;
            if (downloadBean82 == null || (str = downloadBean82.getResourceId()) == null) {
                String str2 = "";
            }
            LocalVideoEvent localVideoEvent2 = new LocalVideoEvent(str2, j11, this.this$0.f58417x, this.this$0.f58410q, false, 16, (DefaultConstructorMarker) null);
            AppScopeVMlProvider appScopeVMlProvider2 = AppScopeVMlProvider.INSTANCE;
            Class cls2 = FlowEventBus.class;
            String name3 = LocalVideoEvent.class.getName();
            Intrinsics.g(name3, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider2.getApplicationScopeViewModel(cls2)).postEvent(name3, localVideoEvent2, 0);
            DownloadBean downloadBean92 = this.$cvideoBean;
            boolean z112 = false;
            if (downloadBean92 != null && downloadBean92.isOutside()) {
                z112 = true;
            }
            e eVar2 = new e(true, z112);
            String name22 = e.class.getName();
            Intrinsics.g(name22, "getName(...)");
            ((FlowEventBus) appScopeVMlProvider2.getApplicationScopeViewModel(cls2)).postEvent(name22, eVar2, 0);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LocalVideoDetailFragment localVideoDetailFragment = this.this$0;
        DownloadBean downloadBean10 = this.$cvideoBean;
        this.J$0 = j13;
        this.label = 2;
        if (localVideoDetailFragment.x3(downloadBean10, this) == f11) {
            return f11;
        }
        j12 = j13;
        j11 = j12;
        DownloadBean downloadBean822 = this.$cvideoBean;
        String str22 = "";
        LocalVideoEvent localVideoEvent22 = new LocalVideoEvent(str22, j11, this.this$0.f58417x, this.this$0.f58410q, false, 16, (DefaultConstructorMarker) null);
        AppScopeVMlProvider appScopeVMlProvider22 = AppScopeVMlProvider.INSTANCE;
        Class cls22 = FlowEventBus.class;
        String name32 = LocalVideoEvent.class.getName();
        Intrinsics.g(name32, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider22.getApplicationScopeViewModel(cls22)).postEvent(name32, localVideoEvent22, 0);
        DownloadBean downloadBean922 = this.$cvideoBean;
        boolean z1122 = false;
        z1122 = true;
        e eVar22 = new e(true, z1122);
        String name222 = e.class.getName();
        Intrinsics.g(name222, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider22.getApplicationScopeViewModel(cls22)).postEvent(name222, eVar22, 0);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoDetailFragment$save$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
