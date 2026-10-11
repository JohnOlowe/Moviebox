package com.transsnet.downloader.manager;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.manager.DownloadManagerImpl$transformDownloadPlayUrl$3", f = "DownloadManagerImpl.kt", l = {1598}, m = "invokeSuspend")
/* compiled from: source */
final class DownloadManagerImpl$transformDownloadPlayUrl$3 extends SuspendLambda implements Function2<n0, Continuation<? super String>, Object> {
    final /* synthetic */ int $ep;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ DownloadManagerImpl this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DownloadManagerImpl$transformDownloadPlayUrl$3(String str, int i11, String str2, DownloadManagerImpl downloadManagerImpl, Continuation<? super DownloadManagerImpl$transformDownloadPlayUrl$3> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.$ep = i11;
        this.$url = str2;
        this.this$0 = downloadManagerImpl;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DownloadManagerImpl$transformDownloadPlayUrl$3(this.$subjectId, this.$ep, this.$url, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0043  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r5.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.b(r6)
            goto L_0x003b
        L_0x000f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0017:
            kotlin.ResultKt.b(r6)
            com.transsnet.downloader.manager.DownloadEsHelper$a r6 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r1 = r6.a()
            java.lang.String r3 = r5.$subjectId
            int r4 = r5.$ep
            com.transsion.baselib.db.download.DownloadBean r1 = r1.x(r3, r4)
            if (r1 != 0) goto L_0x003e
            com.transsnet.downloader.manager.DownloadEsHelper r6 = r6.a()
            java.lang.String r1 = r5.$subjectId
            int r3 = r5.$ep
            r5.label = r2
            java.lang.Object r6 = r6.w(r1, r3, r5)
            if (r6 != r0) goto L_0x003b
            return r0
        L_0x003b:
            r1 = r6
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
        L_0x003e:
            if (r1 != 0) goto L_0x0043
            java.lang.String r6 = r5.$url
            goto L_0x0065
        L_0x0043:
            boolean r6 = r1.isCompleted()
            if (r6 == 0) goto L_0x005e
            java.lang.String r6 = r1.getPath()
            if (r6 == 0) goto L_0x005b
            int r6 = r6.length()
            if (r6 != 0) goto L_0x0056
            goto L_0x005b
        L_0x0056:
            java.lang.String r6 = r1.getPath()
            goto L_0x0065
        L_0x005b:
            java.lang.String r6 = r5.$url
            goto L_0x0065
        L_0x005e:
            com.transsnet.downloader.manager.DownloadManagerImpl r6 = r5.this$0
            r6.k(r1)
            java.lang.String r6 = r5.$url
        L_0x0065:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.manager.DownloadManagerImpl$transformDownloadPlayUrl$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super String> continuation) {
        return ((DownloadManagerImpl$transformDownloadPlayUrl$3) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
