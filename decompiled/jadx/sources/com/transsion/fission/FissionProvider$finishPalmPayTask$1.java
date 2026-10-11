package com.transsion.fission;

import com.therouter.TheRouter;
import com.transsion.bean.HomePopupEntity;
import com.transsion.commercializationapi.ICommonDialogApi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.fission.FissionProvider$finishPalmPayTask$1", f = "FissionProvider.kt", l = {131}, m = "invokeSuspend")
/* compiled from: source */
final class FissionProvider$finishPalmPayTask$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $subjectType;
    int label;
    final /* synthetic */ FissionProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    FissionProvider$finishPalmPayTask$1(int i11, FissionProvider fissionProvider, Continuation<? super FissionProvider$finishPalmPayTask$1> continuation) {
        super(2, continuation);
        this.$subjectType = i11;
        this.this$0 = fissionProvider;
    }

    /* access modifiers changed from: private */
    public static final void g(HomePopupEntity homePopupEntity) {
        ICommonDialogApi iCommonDialogApi = (ICommonDialogApi) TheRouter.d(ICommonDialogApi.class, new Object[0]);
        if (iCommonDialogApi != null) {
            iCommonDialogApi.b(homePopupEntity, new o());
        }
    }

    /* access modifiers changed from: private */
    public static final Unit h(boolean z10) {
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FissionProvider$finishPalmPayTask$1(this.$subjectType, this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006a A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0081 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x008b A[SYNTHETIC, Splitter:B:31:0x008b] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00b0 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00b6 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b9 A[Catch:{ all -> 0x0015 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00fb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r1.label
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0020
            if (r2 != r4) goto L_0x0018
            kotlin.ResultKt.b(r18)     // Catch:{ all -> 0x0015 }
            r2 = r18
            goto L_0x005f
        L_0x0015:
            r0 = move-exception
            goto L_0x00ea
        L_0x0018:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0020:
            kotlin.ResultKt.b(r18)
            int r2 = r1.$subjectType
            com.transsion.fission.FissionProvider r6 = r1.this$0
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch:{ all -> 0x0015 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x0015 }
            r7.<init>()     // Catch:{ all -> 0x0015 }
            java.lang.String r8 = "subjectType"
            r7.put(r8, r2)     // Catch:{ all -> 0x0015 }
            okhttp3.RequestBody$Companion r2 = okhttp3.RequestBody.Companion     // Catch:{ all -> 0x0015 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x0015 }
            java.lang.String r8 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r7, r8)     // Catch:{ all -> 0x0015 }
            okhttp3.MediaType$Companion r8 = okhttp3.MediaType.Companion     // Catch:{ all -> 0x0015 }
            java.lang.String r9 = "application/json"
            okhttp3.MediaType r8 = r8.parse(r9)     // Catch:{ all -> 0x0015 }
            okhttp3.RequestBody r2 = r2.create((java.lang.String) r7, (okhttp3.MediaType) r8)     // Catch:{ all -> 0x0015 }
            xk.b r6 = r6.l()     // Catch:{ all -> 0x0015 }
            if (r6 == 0) goto L_0x0062
            vg.a$a r7 = vg.a.f27554a     // Catch:{ all -> 0x0015 }
            java.lang.String r7 = r7.a()     // Catch:{ all -> 0x0015 }
            r1.label = r4     // Catch:{ all -> 0x0015 }
            java.lang.Object r2 = r6.a(r7, r2, r1)     // Catch:{ all -> 0x0015 }
            if (r2 != r0) goto L_0x005f
            return r0
        L_0x005f:
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2     // Catch:{ all -> 0x0015 }
            goto L_0x0063
        L_0x0062:
            r2 = r5
        L_0x0063:
            if (r2 == 0) goto L_0x006a
            java.lang.String r0 = r2.getCode()     // Catch:{ all -> 0x0015 }
            goto L_0x006b
        L_0x006a:
            r0 = r5
        L_0x006b:
            java.lang.String r6 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r6)     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x00e3
            java.lang.Object r0 = r2.getData()     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x00e3
            java.lang.Object r0 = r2.getData()     // Catch:{ all -> 0x0015 }
            com.transsion.fission.activity.bean.PalmPayTaskResult r0 = (com.transsion.fission.activity.bean.PalmPayTaskResult) r0     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x0086
            com.transsion.fission.activity.bean.PalmPayTaskInfo r0 = r0.getTaskInfo()     // Catch:{ all -> 0x0015 }
            goto L_0x0087
        L_0x0086:
            r0 = r5
        L_0x0087:
            java.lang.String r6 = "kv_task_is_finished"
            if (r0 == 0) goto L_0x009f
            int r7 = r0.getProgress()     // Catch:{ all -> 0x0015 }
            int r0 = r0.getTotalProgress()     // Catch:{ all -> 0x0015 }
            if (r7 < r0) goto L_0x009f
            c r0 = defpackage.c.f17203a     // Catch:{ all -> 0x0015 }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x0015 }
            r0.putBoolean(r6, r4)     // Catch:{ all -> 0x0015 }
            goto L_0x00a8
        L_0x009f:
            c r0 = defpackage.c.f17203a     // Catch:{ all -> 0x0015 }
            com.tencent.mmkv.MMKV r0 = r0.b()     // Catch:{ all -> 0x0015 }
            r0.putBoolean(r6, r3)     // Catch:{ all -> 0x0015 }
        L_0x00a8:
            java.lang.Object r0 = r2.getData()     // Catch:{ all -> 0x0015 }
            com.transsion.fission.activity.bean.PalmPayTaskResult r0 = (com.transsion.fission.activity.bean.PalmPayTaskResult) r0     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x00b6
            com.transsion.bean.HomePopupInfo r0 = r0.getPopup()     // Catch:{ all -> 0x0015 }
            r7 = r0
            goto L_0x00b7
        L_0x00b6:
            r7 = r5
        L_0x00b7:
            if (r7 == 0) goto L_0x00e3
            com.transsion.bean.HomePopupInfo r0 = new com.transsion.bean.HomePopupInfo     // Catch:{ all -> 0x0015 }
            java.lang.String r11 = ""
            java.lang.String r13 = ""
            java.lang.String r15 = ""
            java.lang.String r16 = ""
            r9 = 0
            r12 = 0
            r14 = 0
            r8 = r0
            r8.<init>(r9, r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x0015 }
            com.transsion.bean.HomePopupEntity r2 = new com.transsion.bean.HomePopupEntity     // Catch:{ all -> 0x0015 }
            r9 = 0
            r10 = 0
            r6 = r2
            r8 = r0
            r6.<init>(r7, r8, r9, r10)     // Catch:{ all -> 0x0015 }
            android.app.Activity r0 = com.blankj.utilcode.util.a.b()     // Catch:{ all -> 0x0015 }
            if (r0 == 0) goto L_0x00e3
            com.transsion.fission.n r4 = new com.transsion.fission.n     // Catch:{ all -> 0x0015 }
            r4.<init>(r2)     // Catch:{ all -> 0x0015 }
            r0.runOnUiThread(r4)     // Catch:{ all -> 0x0015 }
        L_0x00e3:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0015 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0015 }
            goto L_0x00f4
        L_0x00ea:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00f4:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x00fb
            goto L_0x0112
        L_0x00fb:
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "finishPalmPayTask() ---> getOrElse() --> it = "
            r4.append(r6)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 2
            lg.a.C0299a.m(r2, r0, r3, r4, r5)
        L_0x0112:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.fission.FissionProvider$finishPalmPayTask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((FissionProvider$finishPalmPayTask$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
