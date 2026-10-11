package com.transsion.lib_web.download_render;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(c = "com.transsion.lib_web.download_render.FileDownloadTaskManager$startDownloadExecution$1", f = "FileDownloadTaskManager.kt", l = {256}, m = "invokeSuspend")
/* compiled from: source */
final class FileDownloadTaskManager$startDownloadExecution$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    FileDownloadTaskManager$startDownloadExecution$1(Continuation<? super FileDownloadTaskManager$startDownloadExecution$1> continuation) {
        super(2, continuation);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileDownloadTaskManager$startDownloadExecution$1(continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0053 A[Catch:{ all -> 0x0062, all -> 0x0019, all -> 0x00a6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0081 A[SYNTHETIC, Splitter:B:27:0x0081] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r8.label
            r2 = 1
            r3 = 0
            java.lang.String r4 = "<startDownloadExecution> 设置下载状态为false"
            java.lang.String r5 = "DR_FileDownloadTaskManager"
            r6 = 0
            if (r1 == 0) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.sync.a r1 = (kotlinx.coroutines.sync.a) r1
            kotlin.ResultKt.b(r9)     // Catch:{ all -> 0x0019 }
            goto L_0x003c
        L_0x0019:
            r9 = move-exception
            goto L_0x0089
        L_0x001b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0023:
            kotlin.ResultKt.b(r9)
            gm.i r9 = gm.i.f61582a     // Catch:{ all -> 0x0019 }
            java.lang.String r1 = "<startDownloadExecution> 执行下载任务"
            r9.a(r5, r1)     // Catch:{ all -> 0x0019 }
        L_0x002d:
            kotlinx.coroutines.sync.a r1 = com.transsion.lib_web.download_render.FileDownloadTaskManager.f55107d     // Catch:{ all -> 0x0019 }
            r8.L$0 = r1     // Catch:{ all -> 0x0019 }
            r8.label = r2     // Catch:{ all -> 0x0019 }
            java.lang.Object r9 = r1.h(r6, r8)     // Catch:{ all -> 0x0019 }
            if (r9 != r0) goto L_0x003c
            return r0
        L_0x003c:
            java.util.LinkedHashMap r9 = com.transsion.lib_web.download_render.FileDownloadTaskManager.f55110g     // Catch:{ all -> 0x0062 }
            java.util.Set r9 = r9.entrySet()     // Catch:{ all -> 0x0062 }
            java.lang.String r7 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.g(r9, r7)     // Catch:{ all -> 0x0062 }
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch:{ all -> 0x0062 }
            java.lang.Object r9 = kotlin.collections.CollectionsKt.j0(r9)     // Catch:{ all -> 0x0062 }
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9     // Catch:{ all -> 0x0062 }
            if (r9 == 0) goto L_0x0064
            java.util.LinkedHashMap r7 = com.transsion.lib_web.download_render.FileDownloadTaskManager.f55110g     // Catch:{ all -> 0x0062 }
            java.lang.Object r9 = r9.getKey()     // Catch:{ all -> 0x0062 }
            java.lang.Object r9 = r7.remove(r9)     // Catch:{ all -> 0x0062 }
            jm.a r9 = (jm.a) r9     // Catch:{ all -> 0x0062 }
            goto L_0x0065
        L_0x0062:
            r9 = move-exception
            goto L_0x0085
        L_0x0064:
            r9 = r6
        L_0x0065:
            r1.unlock(r6)     // Catch:{ all -> 0x0019 }
            if (r9 != 0) goto L_0x0081
            gm.i r9 = gm.i.f61582a     // Catch:{ all -> 0x0019 }
            java.lang.String r0 = "<startDownloadExecution> get fileDownloadTask is null, finish all downlaodTask"
            r9.f(r5, r0)     // Catch:{ all -> 0x0019 }
            r9.a(r5, r4)
        L_0x0074:
            java.util.concurrent.atomic.AtomicBoolean r9 = com.transsion.lib_web.download_render.FileDownloadTaskManager.f55111h
            r9.set(r3)
            com.transsion.lib_web.download_render.utils.a r9 = com.transsion.lib_web.download_render.utils.a.f55142a
            r9.b()
            goto L_0x00a3
        L_0x0081:
            r9.c()     // Catch:{ all -> 0x0019 }
            goto L_0x002d
        L_0x0085:
            r1.unlock(r6)     // Catch:{ all -> 0x0019 }
            throw r9     // Catch:{ all -> 0x0019 }
        L_0x0089:
            gm.i r0 = gm.i.f61582a     // Catch:{ all -> 0x00a6 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00a6 }
            r1.<init>()     // Catch:{ all -> 0x00a6 }
            java.lang.String r2 = "<startDownloadExecution> fail: "
            r1.append(r2)     // Catch:{ all -> 0x00a6 }
            r1.append(r9)     // Catch:{ all -> 0x00a6 }
            java.lang.String r9 = r1.toString()     // Catch:{ all -> 0x00a6 }
            r0.b(r5, r9)     // Catch:{ all -> 0x00a6 }
            r0.a(r5, r4)
            goto L_0x0074
        L_0x00a3:
            kotlin.Unit r9 = kotlin.Unit.f74408a
            return r9
        L_0x00a6:
            r9 = move-exception
            gm.i r0 = gm.i.f61582a
            r0.a(r5, r4)
            java.util.concurrent.atomic.AtomicBoolean r0 = com.transsion.lib_web.download_render.FileDownloadTaskManager.f55111h
            r0.set(r3)
            com.transsion.lib_web.download_render.utils.a r0 = com.transsion.lib_web.download_render.utils.a.f55142a
            r0.b()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.download_render.FileDownloadTaskManager$startDownloadExecution$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FileDownloadTaskManager$startDownloadExecution$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
