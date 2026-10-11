package com.transsnet.downloader.core;

import java.util.ArrayList;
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
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl$start$1", f = "DownloadTaskImpl.kt", l = {87}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTaskImpl$start$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ DownloadTaskImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskImpl$start$1(DownloadTaskImpl downloadTaskImpl, Continuation<? super DownloadTaskImpl$start$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadTaskImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTaskImpl$start$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        DownloadTaskImpl downloadTaskImpl;
        Integer num;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            String resourceId = this.this$0.f70662c.getResourceId();
            if (resourceId != null) {
                DownloadTaskImpl downloadTaskImpl2 = this.this$0;
                lj.n0 j11 = downloadTaskImpl2.f70667h;
                this.L$0 = downloadTaskImpl2;
                this.label = 1;
                obj = j11.c(resourceId, this);
                if (obj == f11) {
                    return f11;
                }
                downloadTaskImpl = downloadTaskImpl2;
            }
            this.this$0.E();
            return Unit.f74408a;
        } else if (i11 == 1) {
            downloadTaskImpl = (DownloadTaskImpl) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        a.C0299a aVar = a.f27369a;
        if (list != null) {
            num = Boxing.d(list.size());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, "Download_VideoCache", "ranges size = " + num, false, 4, (Object) null);
        if (list != null) {
            downloadTaskImpl.f70662c.getDownloadRanges().clear();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            downloadTaskImpl.t(arrayList);
            Boxing.a(downloadTaskImpl.f70662c.getDownloadRanges().addAll(arrayList));
        }
        this.this$0.E();
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTaskImpl$start$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
