package com.transsnet.downloader.fragment;

import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.DownloadReDetectorShortTVFragment$initHistory$1", f = "DownloadReDetectorShortTVFragment.kt", l = {226, 227}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadReDetectorShortTVFragment$initHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DownloadReDetectorShortTVFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadReDetectorShortTVFragment$initHistory$1(DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment, Continuation<? super DownloadReDetectorShortTVFragment$initHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadReDetectorShortTVFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadReDetectorShortTVFragment$initHistory$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        DownloadReDetectorShortTVFragment downloadReDetectorShortTVFragment;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            String j12 = this.this$0.C;
            if (j12 != null) {
                downloadReDetectorShortTVFragment = this.this$0;
                ShortTVPlayDao h12 = downloadReDetectorShortTVFragment.x1();
                this.L$0 = downloadReDetectorShortTVFragment;
                this.label = 1;
                obj = h12.e(j12, this);
                if (obj == f11) {
                    return f11;
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            downloadReDetectorShortTVFragment = (DownloadReDetectorShortTVFragment) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a2 c11 = y0.c();
        DownloadReDetectorShortTVFragment$initHistory$1$1$1 downloadReDetectorShortTVFragment$initHistory$1$1$1 = new DownloadReDetectorShortTVFragment$initHistory$1$1$1(downloadReDetectorShortTVFragment, (ShortTVPlayBean) obj, (Continuation<? super DownloadReDetectorShortTVFragment$initHistory$1$1$1>) null);
        this.L$0 = null;
        this.label = 2;
        if (i.g(c11, downloadReDetectorShortTVFragment$initHistory$1$1$1, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadReDetectorShortTVFragment$initHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
