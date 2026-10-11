package com.transsion.shorttv_pugc.ui.fragment;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1", f = "ShortTvDetailListFragment.kt", l = {670}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $ugcVideoId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ShortTvDetailListFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1(ShortTvDetailListFragment shortTvDetailListFragment, String str, Continuation<? super ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvDetailListFragment;
        this.$ugcVideoId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1(this.this$0, this.$ugcVideoId, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 1
            if (r1 == 0) goto L_0x001f
            if (r1 != r2) goto L_0x0017
            java.lang.Object r0 = r11.L$1
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r0 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r0
            java.lang.Object r1 = r11.L$0
            com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment r1 = (com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment) r1
            kotlin.ResultKt.b(r12)
            goto L_0x0069
        L_0x0017:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x001f:
            kotlin.ResultKt.b(r12)
            com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment r12 = r11.this$0
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r12 = r12.z0()
            java.util.List r12 = r12.z()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.lang.String r1 = r11.$ugcVideoId
            java.util.Iterator r12 = r12.iterator()
        L_0x0034:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto L_0x004c
            java.lang.Object r3 = r12.next()
            r4 = r3
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r4 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r4
            java.lang.String r4 = r4.getUgcVideoId()
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r1)
            if (r4 == 0) goto L_0x0034
            goto L_0x004d
        L_0x004c:
            r3 = 0
        L_0x004d:
            r12 = r3
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r12 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r12
            if (r12 == 0) goto L_0x0097
            com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment r1 = r11.this$0
            java.lang.String r3 = r11.$ugcVideoId
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r4 = r1.z0()
            r11.L$0 = r1
            r11.L$1 = r12
            r11.label = r2
            java.lang.Object r2 = r4.w(r3, r11)
            if (r2 != r0) goto L_0x0067
            return r0
        L_0x0067:
            r0 = r12
            r12 = r2
        L_0x0069:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r12 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r12
            if (r12 == 0) goto L_0x0097
            java.lang.String r12 = r12.getPlayUrl()
            if (r12 == 0) goto L_0x0097
            lo.f r1 = r1.f66380w
            if (r1 == 0) goto L_0x0094
            ao.e r10 = new ao.e
            int r5 = r0.getEp()
            r8 = 24
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            r3 = r12
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r10.t(r12)
            boolean r1 = r1.b(r10)
            kotlin.coroutines.jvm.internal.Boxing.a(r1)
        L_0x0094:
            r0.setPlayUrl(r12)
        L_0x0097:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
