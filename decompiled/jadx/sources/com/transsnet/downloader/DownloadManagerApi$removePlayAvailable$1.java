package com.transsnet.downloader;

import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import java.util.List;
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
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.DownloadManagerApi$removePlayAvailable$1", f = "DownloadManagerApi.kt", l = {868}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerApi$removePlayAvailable$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSeries;
    final /* synthetic */ boolean $needNotify;
    final /* synthetic */ String $resourceId;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    boolean Z$0;
    boolean Z$1;
    int label;
    final /* synthetic */ DownloadManagerApi this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerApi$removePlayAvailable$1(String str, DownloadManagerApi downloadManagerApi, boolean z10, String str2, boolean z11, Continuation<? super DownloadManagerApi$removePlayAvailable$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.this$0 = downloadManagerApi;
        this.$needNotify = z10;
        this.$resourceId = str2;
        this.$isSeries = z11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerApi$removePlayAvailable$1(this.$subjectId, this.this$0, this.$needNotify, this.$resourceId, this.$isSeries, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        DownloadManagerApi downloadManagerApi;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        int i11;
        Object f11 = IntrinsicsKt.f();
        int i12 = this.label;
        if (i12 == 0) {
            ResultKt.b(obj);
            str = this.$subjectId;
            if (str == null) {
                return null;
            }
            downloadManagerApi = this.this$0;
            z10 = this.$needNotify;
            String str3 = this.$resourceId;
            boolean z12 = this.$isSeries;
            DownloadEsHelper a11 = DownloadEsHelper.f2194m.a();
            this.L$0 = downloadManagerApi;
            this.L$1 = str;
            this.L$2 = str3;
            this.Z$0 = z10;
            this.Z$1 = z12;
            this.label = 1;
            Object o11 = a11.o(str, this);
            if (o11 == f11) {
                return f11;
            }
            z11 = z12;
            Object obj2 = o11;
            str2 = str3;
            obj = obj2;
        } else if (i12 == 1) {
            z11 = this.Z$1;
            z10 = this.Z$0;
            str2 = (String) this.L$2;
            str = (String) this.L$1;
            downloadManagerApi = (DownloadManagerApi) this.L$0;
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        if (list != null) {
            i11 = list.size();
        } else {
            i11 = -1;
        }
        if (i11 <= 0) {
            downloadManagerApi.f2157c.remove(str);
            if (z10) {
                AddToDownloadEvent addToDownloadEvent = new AddToDownloadEvent(str, str2, false, z11);
                String name = AddToDownloadEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, addToDownloadEvent, 0);
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((DownloadManagerApi$removePlayAvailable$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
