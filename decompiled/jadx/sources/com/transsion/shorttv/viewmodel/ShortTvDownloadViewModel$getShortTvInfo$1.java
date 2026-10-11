package com.transsion.shorttv.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1", f = "ShortTvDownloadViewModel.kt", l = {78, 86, 97}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDownloadViewModel$getShortTvInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $forLoginRefresh;
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDownloadViewModel$getShortTvInfo$1(String str, ShortTvDownloadViewModel shortTvDownloadViewModel, boolean z10, Continuation<? super ShortTvDownloadViewModel$getShortTvInfo$1> continuation) {
        super(2, continuation);
        this.$subjectId = str;
        this.this$0 = shortTvDownloadViewModel;
        this.$forLoginRefresh = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvDownloadViewModel$getShortTvInfo$1 shortTvDownloadViewModel$getShortTvInfo$1 = new ShortTvDownloadViewModel$getShortTvInfo$1(this.$subjectId, this.this$0, this.$forLoginRefresh, continuation);
        shortTvDownloadViewModel$getShortTvInfo$1.L$0 = obj;
        return shortTvDownloadViewModel$getShortTvInfo$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:41:0x00d2 A[Catch:{ all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x012b A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0033
            if (r1 == r4) goto L_0x002b
            if (r1 == r3) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            kotlin.ResultKt.b(r13)
            goto L_0x012c
        L_0x0017:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001f:
            java.lang.Object r1 = r12.L$0
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x00a0
        L_0x0028:
            r13 = move-exception
            goto L_0x00e4
        L_0x002b:
            java.lang.Object r1 = r12.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r13)     // Catch:{ Exception -> 0x0086 }
            goto L_0x006e
        L_0x0033:
            kotlin.ResultKt.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.n0 r13 = (kotlinx.coroutines.n0) r13
            lg.a$a r6 = lg.a.f27369a
            java.lang.String r1 = r12.$subjectId
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "getShortTvInfo, subjectId = "
            r7.append(r8)
            r7.append(r1)
            java.lang.String r8 = r7.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "ShortTvDownload"
            r9 = 0
            lg.a.C0299a.f(r6, r7, r8, r9, r10, r11)
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r1 = r12.this$0     // Catch:{ Exception -> 0x0086 }
            os.a r6 = r1.k()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = r12.$subjectId     // Catch:{ Exception -> 0x0086 }
            r12.L$0 = r13     // Catch:{ Exception -> 0x0086 }
            r12.label = r4     // Catch:{ Exception -> 0x0086 }
            r8 = 0
            r10 = 2
            r11 = 0
            r9 = r12
            java.lang.Object r13 = os.a.C0833a.d(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0086 }
            if (r13 != r0) goto L_0x006e
            return r0
        L_0x006e:
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ Exception -> 0x0086 }
            java.lang.String r1 = r13.getCode()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r4 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r4)     // Catch:{ Exception -> 0x0086 }
            if (r1 == 0) goto L_0x0083
            java.lang.Object r13 = r13.getData()     // Catch:{ Exception -> 0x0086 }
            com.transsion.shorttv.bean.Subject r13 = (com.transsion.shorttv.bean.Subject) r13     // Catch:{ Exception -> 0x0086 }
            goto L_0x0084
        L_0x0083:
            r13 = r5
        L_0x0084:
            r1 = r13
            goto L_0x0087
        L_0x0086:
            r1 = r5
        L_0x0087:
            if (r1 == 0) goto L_0x010f
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r13 = r12.this$0
            java.lang.String r4 = r12.$subjectId
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch:{ all -> 0x0028 }
            com.transsion.shorttv.db.ShortTvAdUnlockDao r13 = r13.h()     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00de
            r12.L$0 = r1     // Catch:{ all -> 0x0028 }
            r12.label = r3     // Catch:{ all -> 0x0028 }
            java.lang.Object r13 = r13.a(r4, r12)     // Catch:{ all -> 0x0028 }
            if (r13 != r0) goto L_0x00a0
            return r0
        L_0x00a0:
            com.transsion.shorttv.db.e r13 = (com.transsion.shorttv.db.e) r13     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00de
            java.util.Set r13 = r13.c()     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00de
            lg.a$a r6 = lg.a.f27369a     // Catch:{ all -> 0x0028 }
            java.lang.String r7 = "ShortTvDownload"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0028 }
            r3.<init>()     // Catch:{ all -> 0x0028 }
            java.lang.String r4 = "loadAdUnlockedEps result="
            r3.append(r4)     // Catch:{ all -> 0x0028 }
            r3.append(r13)     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0028 }
            java.lang.String[] r8 = new java.lang.String[]{r3}     // Catch:{ all -> 0x0028 }
            r10 = 4
            r11 = 0
            r9 = 0
            lg.a.C0299a.r(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x0028 }
            r3 = r13
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ all -> 0x0028 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0028 }
            if (r3 != 0) goto L_0x00db
            java.util.Set r3 = r1.getAdUnlockedEps()     // Catch:{ all -> 0x0028 }
            java.util.Collection r13 = (java.util.Collection) r13     // Catch:{ all -> 0x0028 }
            r3.addAll(r13)     // Catch:{ all -> 0x0028 }
        L_0x00db:
            kotlin.Unit r13 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0028 }
            goto L_0x00df
        L_0x00de:
            r13 = r5
        L_0x00df:
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x00ee
        L_0x00e4:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)
        L_0x00ee:
            java.lang.Throwable r13 = kotlin.Result.m4exceptionOrNullimpl(r13)
            if (r13 == 0) goto L_0x010f
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "loadAdUnlockedEps error: "
            r3.append(r4)
            r3.append(r13)
            java.lang.String r8 = r3.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "ShortTvDownload"
            r9 = 0
            lg.a.C0299a.l(r6, r7, r8, r9, r10, r11)
        L_0x010f:
            zr.b r13 = zr.b.f77580a
            r13.e(r1)
            kotlinx.coroutines.a2 r13 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1$3 r3 = new com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1$3
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r4 = r12.this$0
            boolean r6 = r12.$forLoginRefresh
            r3.<init>(r4, r1, r6, r5)
            r12.L$0 = r5
            r12.label = r2
            java.lang.Object r13 = kotlinx.coroutines.i.g(r13, r3, r12)
            if (r13 != r0) goto L_0x012c
            return r0
        L_0x012c:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getShortTvInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDownloadViewModel$getShortTvInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
