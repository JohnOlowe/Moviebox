package com.transsnet.downloader.core;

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
@DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl2$reDownload$1", f = "DownloadTaskImpl2.kt", l = {470, 472}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadTaskImpl2$reDownload$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DownloadTaskImpl2 this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.transsnet.downloader.core.DownloadTaskImpl2$reDownload$1$1", f = "DownloadTaskImpl2.kt", l = {473}, m = "invokeSuspend")
    /* renamed from: com.transsnet.downloader.core.DownloadTaskImpl2$reDownload$1$1  reason: invalid class name */
    /* compiled from: source */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
        int label;

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(downloadTaskImpl2, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object f11 = IntrinsicsKt.f();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.b(obj);
                DownloadTaskImpl2 downloadTaskImpl2 = downloadTaskImpl2;
                this.label = 1;
                if (downloadTaskImpl2.z(this) == f11) {
                    return f11;
                }
            } else if (i11 == 1) {
                ResultKt.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f74408a;
        }

        public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadTaskImpl2$reDownload$1(DownloadTaskImpl2 downloadTaskImpl2, Continuation<? super DownloadTaskImpl2$reDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = downloadTaskImpl2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadTaskImpl2$reDownload$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            lj.n0 m11 = this.this$0.t();
            String resourceId = this.this$0.f70681c.getResourceId();
            if (resourceId == null) {
                resourceId = this.this$0.f70681c.getUrl();
            }
            this.label = 1;
            if (m11.b(resourceId, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.this$0.f70681c.getDownloadRanges().clear();
        a2 c11 = y0.c();
        final DownloadTaskImpl2 downloadTaskImpl2 = this.this$0;
        AnonymousClass1 r12 = new AnonymousClass1((Continuation<? super AnonymousClass1>) null);
        this.label = 2;
        if (i.g(c11, r12, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadTaskImpl2$reDownload$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
