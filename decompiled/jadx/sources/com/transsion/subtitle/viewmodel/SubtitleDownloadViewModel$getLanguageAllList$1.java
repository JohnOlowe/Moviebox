package com.transsion.subtitle.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getLanguageAllList$1", f = "SubtitleDownloadViewModel.kt", l = {84}, m = "invokeSuspend")
/* compiled from: source */
final class SubtitleDownloadViewModel$getLanguageAllList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SubtitleDownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SubtitleDownloadViewModel$getLanguageAllList$1(SubtitleDownloadViewModel subtitleDownloadViewModel, Continuation<? super SubtitleDownloadViewModel$getLanguageAllList$1> continuation) {
        super(2, continuation);
        this.this$0 = subtitleDownloadViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubtitleDownloadViewModel$getLanguageAllList$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0043  */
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
            goto L_0x002b
        L_0x000f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0017:
            kotlin.ResultKt.b(r6)
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel r6 = r5.this$0
            lj.d1 r6 = r6.q()
            if (r6 == 0) goto L_0x002e
            r5.label = r2
            java.lang.Object r6 = r6.a(r5)
            if (r6 != r0) goto L_0x002b
            return r0
        L_0x002b:
            java.util.List r6 = (java.util.List) r6
            goto L_0x002f
        L_0x002e:
            r6 = 0
        L_0x002f:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Collection r6 = (java.util.Collection) r6
            if (r6 == 0) goto L_0x0043
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x003f
            goto L_0x0043
        L_0x003f:
            r0.addAll(r6)
            goto L_0x0051
        L_0x0043:
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r6 = new com.transsion.baselib.db.download.SubtitleLanguageMapBean
            java.lang.String r1 = "eng"
            java.lang.String r3 = "English"
            java.lang.String r4 = "en"
            r6.<init>(r4, r1, r3, r2)
            r0.add(r6)
        L_0x0051:
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel r6 = r5.this$0
            androidx.lifecycle.b0 r6 = r6.j()
            r6.n(r0)
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$getLanguageAllList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((SubtitleDownloadViewModel$getLanguageAllList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
