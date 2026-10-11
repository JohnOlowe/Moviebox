package com.transsnet.downloader;

import android.content.Context;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.g;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.DownloadManagerApi$playNow$1", f = "DownloadManagerApi.kt", l = {912}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerApi$playNow$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $pageFrom;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerApi$playNow$1(String str, DownloadManagerApi downloadManagerApi, Context context, String str2, String str3, Continuation<? super DownloadManagerApi$playNow$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.this$0 = downloadManagerApi;
        this.$context = context;
        this.$pageFrom = str2;
        this.$resourceId = str3;
    }

    /* access modifiers changed from: private */
    public static final Unit d(DownloadManagerApi downloadManagerApi, Context context, String str, DownloadBean downloadBean) {
        downloadManagerApi.f2159e = downloadBean;
        DownloadBean w11 = downloadManagerApi.f2159e;
        if (w11 == null || !w11.isVideo()) {
            downloadManagerApi.v0(context);
        } else {
            downloadManagerApi.u0(context, str);
        }
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerApi$playNow$1(this.$subjectId, this.this$0, this.$context, this.$pageFrom, this.$resourceId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        List list;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            if (this.$subjectId != null) {
                g z10 = this.this$0.n0();
                String str = this.$subjectId;
                this.label = 1;
                obj = z10.f(str, this);
                if (obj == f11) {
                    return f11;
                }
            } else {
                this.this$0.n0().s(this.$resourceId, new t(this.this$0, this.$context, this.$pageFrom));
                return Unit.f74408a;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list2 = (List) obj;
        if (list2 != null) {
            list = CollectionsKt.I0(list2, new DownloadManagerApi$playNow$1$invokeSuspend$$inlined$sortedBy$1());
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            this.this$0.f2159e = (DownloadBean) list.get(0);
            if (this.this$0.f2159e == null) {
                return Unit.f74408a;
            }
            DownloadBean w11 = this.this$0.f2159e;
            if (w11 == null || !w11.isVideo()) {
                this.this$0.v0(this.$context);
            } else {
                this.this$0.u0(this.$context, this.$pageFrom);
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerApi$playNow$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
