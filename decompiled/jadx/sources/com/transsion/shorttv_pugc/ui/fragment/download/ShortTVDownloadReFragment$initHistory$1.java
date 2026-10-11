package com.transsion.shorttv_pugc.ui.fragment.download;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1", f = "ShortTVDownloadReFragment.kt", l = {194, 196}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVDownloadReFragment$initHistory$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVDownloadReFragment$initHistory$1(ShortTVDownloadReFragment shortTVDownloadReFragment, Continuation<? super ShortTVDownloadReFragment$initHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTVDownloadReFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVDownloadReFragment$initHistory$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005c A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0023
            if (r1 == r3) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            kotlin.ResultKt.b(r7)
            goto L_0x005d
        L_0x0013:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001b:
            java.lang.Object r1 = r6.L$0
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r1 = (com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment) r1
            kotlin.ResultKt.b(r7)
            goto L_0x0045
        L_0x0023:
            kotlin.ResultKt.b(r7)
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r7 = r6.this$0
            java.lang.String r7 = r7.B
            if (r7 == 0) goto L_0x005d
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment r1 = r6.this$0
            com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel r5 = r1.g0()
            st.f r5 = r5.O()
            if (r5 == 0) goto L_0x0048
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r5.c(r7, r6)
            if (r7 != r0) goto L_0x0045
            return r0
        L_0x0045:
            com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean r7 = (com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean) r7
            goto L_0x0049
        L_0x0048:
            r7 = r4
        L_0x0049:
            kotlinx.coroutines.a2 r3 = kotlinx.coroutines.y0.c()
            com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1$1$1 r5 = new com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1$1$1
            r5.<init>(r1, r7, r4)
            r6.L$0 = r4
            r6.label = r2
            java.lang.Object r7 = kotlinx.coroutines.i.g(r3, r5, r6)
            if (r7 != r0) goto L_0x005d
            return r0
        L_0x005d:
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVDownloadReFragment$initHistory$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
