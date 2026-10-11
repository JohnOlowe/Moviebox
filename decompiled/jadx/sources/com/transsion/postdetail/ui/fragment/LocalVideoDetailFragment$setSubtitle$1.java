package com.transsion.postdetail.ui.fragment;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment$setSubtitle$1", f = "LocalVideoDetailFragment.kt", l = {1504, 1510}, m = "invokeSuspend")
/* compiled from: source */
final class LocalVideoDetailFragment$setSubtitle$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LocalVideoDetailFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LocalVideoDetailFragment$setSubtitle$1(LocalVideoDetailFragment localVideoDetailFragment, Continuation<? super LocalVideoDetailFragment$setSubtitle$1> continuation) {
        super(2, continuation);
        this.this$0 = localVideoDetailFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalVideoDetailFragment$setSubtitle$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        LocalVideoDetailFragment localVideoDetailFragment;
        DownloadBean downloadBean;
        Integer num;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            downloadBean = this.this$0.f58411r;
            if (downloadBean != null) {
                localVideoDetailFragment = this.this$0;
                h b11 = h.f2110a.b();
                String subtitleResId = downloadBean.getSubtitleResId();
                this.L$0 = localVideoDetailFragment;
                this.L$1 = downloadBean;
                this.label = 1;
                obj = b11.a(subtitleResId, this);
                if (obj == f11) {
                    return f11;
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            downloadBean = (DownloadBean) this.L$1;
            localVideoDetailFragment = (LocalVideoDetailFragment) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        a.C0299a aVar = a.f27369a;
        String a11 = com.transsion.baselib.report.a.f52567a.a();
        String totalTitleName = downloadBean.getTotalTitleName();
        String subtitleResId2 = downloadBean.getSubtitleResId();
        if (list != null) {
            num = Boxing.d(list.size());
        } else {
            num = null;
        }
        aVar.p(a11, new String[]{"----- setSubtitle, name:" + totalTitleName + ", subtitleResId:" + subtitleResId2 + ", size = " + num}, true);
        a2 c11 = y0.c();
        LocalVideoDetailFragment$setSubtitle$1$1$1 localVideoDetailFragment$setSubtitle$1$1$1 = new LocalVideoDetailFragment$setSubtitle$1$1$1(list, localVideoDetailFragment, downloadBean, (Continuation<? super LocalVideoDetailFragment$setSubtitle$1$1$1>) null);
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (i.g(c11, localVideoDetailFragment$setSubtitle$1$1$1, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LocalVideoDetailFragment$setSubtitle$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
