package com.transsion.videodetail.music.ui;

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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import my.e;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.videodetail.music.ui.MusicDetailFragment$saveDownloadHistory$1", f = "MusicDetailFragment.kt", l = {1821}, m = "invokeSuspend")
/* compiled from: source */
final class MusicDetailFragment$saveDownloadHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $progress;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MusicDetailFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MusicDetailFragment$saveDownloadHistory$1(MusicDetailFragment musicDetailFragment, long j11, Continuation<? super MusicDetailFragment$saveDownloadHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = musicDetailFragment;
        this.$progress = j11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicDetailFragment$saveDownloadHistory$1(this.this$0, this.$progress, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        String str;
        MusicDetailFragment musicDetailFragment;
        long j12;
        Long duration;
        String resourceId;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            DownloadBean P0 = this.this$0.D;
            if (!(P0 == null || (resourceId = P0.getResourceId()) == null)) {
                long j13 = this.$progress;
                MusicDetailFragment musicDetailFragment2 = this.this$0;
                DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
                this.L$0 = musicDetailFragment2;
                this.L$1 = resourceId;
                this.J$0 = j13;
                this.label = 1;
                if (a11.e0(resourceId, j13, this) == f11) {
                    return f11;
                }
                str = resourceId;
                j11 = j13;
                musicDetailFragment = musicDetailFragment2;
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            long j14 = this.J$0;
            musicDetailFragment = (MusicDetailFragment) this.L$0;
            ResultKt.b(obj);
            j11 = j14;
            str = (String) this.L$1;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        DownloadBean P02 = musicDetailFragment.D;
        if (P02 == null || (duration = P02.getDuration()) == null) {
            j12 = 0;
        } else {
            j12 = duration.longValue();
        }
        LocalVideoEvent localVideoEvent = new LocalVideoEvent(str, j11, j12, false, false, 16, (DefaultConstructorMarker) null);
        AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
        Class cls = FlowEventBus.class;
        String name = LocalVideoEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name, localVideoEvent, 0);
        DownloadBean P03 = musicDetailFragment.D;
        boolean z10 = false;
        if (P03 != null && P03.isOutside()) {
            z10 = true;
        }
        e eVar = new e(true, z10);
        String name2 = e.class.getName();
        Intrinsics.g(name2, "getName(...)");
        ((FlowEventBus) appScopeVMlProvider.getApplicationScopeViewModel(cls)).postEvent(name2, eVar, 0);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MusicDetailFragment$saveDownloadHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
