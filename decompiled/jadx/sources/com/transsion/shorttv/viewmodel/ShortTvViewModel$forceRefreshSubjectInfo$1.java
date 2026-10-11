package com.transsion.shorttv.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1", f = "ShortTvViewModel.kt", l = {875, 888, 895}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$forceRefreshSubjectInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$forceRefreshSubjectInfo$1(ShortTvViewModel shortTvViewModel, String str, Continuation<? super ShortTvViewModel$forceRefreshSubjectInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvViewModel;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShortTvViewModel$forceRefreshSubjectInfo$1 shortTvViewModel$forceRefreshSubjectInfo$1 = new ShortTvViewModel$forceRefreshSubjectInfo$1(this.this$0, this.$subjectId, continuation);
        shortTvViewModel$forceRefreshSubjectInfo$1.L$0 = obj;
        return shortTvViewModel$forceRefreshSubjectInfo$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x00d9 A[Catch:{ all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x012b A[RETURN] */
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
            if (r1 == 0) goto L_0x0035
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
            goto L_0x00c6
        L_0x0028:
            r13 = move-exception
            goto L_0x00eb
        L_0x002b:
            java.lang.Object r1 = r12.L$0
            kotlinx.coroutines.n0 r1 = (kotlinx.coroutines.n0) r1
            kotlin.ResultKt.b(r13)     // Catch:{ Exception -> 0x0033 }
            goto L_0x0053
        L_0x0033:
            r13 = move-exception
            goto L_0x008e
        L_0x0035:
            kotlin.ResultKt.b(r13)
            java.lang.Object r13 = r12.L$0
            kotlinx.coroutines.n0 r13 = (kotlinx.coroutines.n0) r13
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r12.this$0     // Catch:{ Exception -> 0x0033 }
            os.a r6 = r1.f65884a     // Catch:{ Exception -> 0x0033 }
            java.lang.String r7 = r12.$subjectId     // Catch:{ Exception -> 0x0033 }
            r12.L$0 = r13     // Catch:{ Exception -> 0x0033 }
            r12.label = r4     // Catch:{ Exception -> 0x0033 }
            r8 = 0
            r10 = 2
            r11 = 0
            r9 = r12
            java.lang.Object r13 = os.a.C0833a.d(r6, r7, r8, r9, r10, r11)     // Catch:{ Exception -> 0x0033 }
            if (r13 != r0) goto L_0x0053
            return r0
        L_0x0053:
            com.tn.lib.net.bean.BaseDto r13 = (com.tn.lib.net.bean.BaseDto) r13     // Catch:{ Exception -> 0x0033 }
            if (r13 == 0) goto L_0x005e
            java.lang.Object r13 = r13.getData()     // Catch:{ Exception -> 0x0033 }
            com.transsion.shorttv.bean.Subject r13 = (com.transsion.shorttv.bean.Subject) r13     // Catch:{ Exception -> 0x0033 }
            goto L_0x005f
        L_0x005e:
            r13 = r5
        L_0x005f:
            zr.b r1 = zr.b.f77580a     // Catch:{ Exception -> 0x0033 }
            r1.e(r13)     // Catch:{ Exception -> 0x0033 }
            if (r13 == 0) goto L_0x007d
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r12.this$0     // Catch:{ Exception -> 0x0033 }
            androidx.lifecycle.b0 r1 = r1.f65893g     // Catch:{ Exception -> 0x0033 }
            java.lang.Object r1 = r1.f()     // Catch:{ Exception -> 0x0033 }
            com.transsion.shorttv.bean.Subject r1 = (com.transsion.shorttv.bean.Subject) r1     // Catch:{ Exception -> 0x0033 }
            if (r1 == 0) goto L_0x0079
            java.lang.String r1 = r1.getOps()     // Catch:{ Exception -> 0x0033 }
            goto L_0x007a
        L_0x0079:
            r1 = r5
        L_0x007a:
            r13.setOps(r1)     // Catch:{ Exception -> 0x0033 }
        L_0x007d:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r12.this$0     // Catch:{ Exception -> 0x0033 }
            java.lang.String r4 = r12.$subjectId     // Catch:{ Exception -> 0x0033 }
            if (r13 == 0) goto L_0x0088
            com.transsion.shorttv.bean.ShortTVFavInfo r6 = r13.getShortTVFavInfo()     // Catch:{ Exception -> 0x0033 }
            goto L_0x0089
        L_0x0088:
            r6 = r5
        L_0x0089:
            r1.r1(r4, r6)     // Catch:{ Exception -> 0x0033 }
            r1 = r13
            goto L_0x00aa
        L_0x008e:
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r4 = "forceRefreshSubjectInfo error: "
            r1.append(r4)
            r1.append(r13)
            java.lang.String r8 = r1.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "ShortTvViewModel"
            r9 = 0
            lg.a.C0299a.l(r6, r7, r8, r9, r10, r11)
            r1 = r5
        L_0x00aa:
            if (r1 != 0) goto L_0x00af
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        L_0x00af:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r13 = r12.this$0
            java.lang.String r4 = r12.$subjectId
            kotlin.Result$Companion r6 = kotlin.Result.Companion     // Catch:{ all -> 0x0028 }
            com.transsion.shorttv.db.ShortTvAdUnlockDao r13 = r13.U()     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00e5
            r12.L$0 = r1     // Catch:{ all -> 0x0028 }
            r12.label = r3     // Catch:{ all -> 0x0028 }
            java.lang.Object r13 = r13.a(r4, r12)     // Catch:{ all -> 0x0028 }
            if (r13 != r0) goto L_0x00c6
            return r0
        L_0x00c6:
            com.transsion.shorttv.db.e r13 = (com.transsion.shorttv.db.e) r13     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00e5
            java.util.Set r13 = r13.c()     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00e5
            r3 = r13
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ all -> 0x0028 }
            boolean r3 = r3.isEmpty()     // Catch:{ all -> 0x0028 }
            if (r3 != 0) goto L_0x00e2
            java.util.Set r3 = r1.getAdUnlockedEps()     // Catch:{ all -> 0x0028 }
            java.util.Collection r13 = (java.util.Collection) r13     // Catch:{ all -> 0x0028 }
            r3.addAll(r13)     // Catch:{ all -> 0x0028 }
        L_0x00e2:
            kotlin.Unit r13 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0028 }
            goto L_0x00e6
        L_0x00e5:
            r13 = r5
        L_0x00e6:
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x00f5
        L_0x00eb:
            kotlin.Result$Companion r3 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)
        L_0x00f5:
            java.lang.Throwable r13 = kotlin.Result.m4exceptionOrNullimpl(r13)
            if (r13 == 0) goto L_0x0116
            lg.a$a r6 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "forceRefreshSubjectInfo loadAdUnlockedEps error: "
            r3.append(r4)
            r3.append(r13)
            java.lang.String r8 = r3.toString()
            r10 = 4
            r11 = 0
            java.lang.String r7 = "ShortTvViewModel"
            r9 = 0
            lg.a.C0299a.l(r6, r7, r8, r9, r10, r11)
        L_0x0116:
            kotlinx.coroutines.a2 r13 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1$3 r3 = new com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1$3
            com.transsion.shorttv.viewmodel.ShortTvViewModel r4 = r12.this$0
            r3.<init>(r4, r1, r5)
            r12.L$0 = r5
            r12.label = r2
            java.lang.Object r13 = kotlinx.coroutines.i.g(r13, r3, r12)
            if (r13 != r0) goto L_0x012c
            return r0
        L_0x012c:
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel$forceRefreshSubjectInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$forceRefreshSubjectInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
