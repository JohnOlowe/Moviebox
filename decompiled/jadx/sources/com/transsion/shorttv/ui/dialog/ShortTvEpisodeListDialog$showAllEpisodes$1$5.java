package com.transsion.shorttv.ui.dialog;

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
@DebugMetadata(c = "com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$showAllEpisodes$1$5", f = "ShortTvEpisodeListDialog.kt", l = {213}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvEpisodeListDialog$showAllEpisodes$1$5 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvEpisodeListDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvEpisodeListDialog$showAllEpisodes$1$5(ShortTvEpisodeListDialog shortTvEpisodeListDialog, String str, int i11, Continuation<? super ShortTvEpisodeListDialog$showAllEpisodes$1$5> continuation) {
        super(2, continuation);
        this.this$0 = shortTvEpisodeListDialog;
        this.$subjectId = str;
        this.$selectEp = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvEpisodeListDialog$showAllEpisodes$1$5(this.this$0, this.$subjectId, this.$selectEp, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0033, code lost:
        if (r8 == null) goto L_0x0035;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L_0x0017
            if (r1 != r2) goto L_0x000f
            kotlin.ResultKt.b(r8)
            goto L_0x0031
        L_0x000f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0017:
            kotlin.ResultKt.b(r8)
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r8 = r8.D0()
            qs.d r8 = r8.s0()
            if (r8 == 0) goto L_0x0035
            java.lang.String r1 = r7.$subjectId
            r7.label = r2
            java.lang.Object r8 = r8.b(r1, r7)
            if (r8 != r0) goto L_0x0031
            return r0
        L_0x0031:
            java.util.List r8 = (java.util.List) r8
            if (r8 != 0) goto L_0x003a
        L_0x0035:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x003a:
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r0 = r7.this$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r0 = r0.D0()
            androidx.lifecycle.LiveData r0 = r0.F0()
            java.lang.Object r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0069
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        L_0x0057:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x006d
            java.lang.Object r3 = r0.next()
            boolean r4 = r3 instanceof js.e
            if (r4 == 0) goto L_0x0057
            r1.add(r3)
            goto L_0x0057
        L_0x0069:
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
        L_0x006d:
            java.util.Iterator r8 = r8.iterator()
        L_0x0071:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x00ab
            java.lang.Object r0 = r8.next()
            com.transsion.shorttv.bean.ShortTVItem r0 = (com.transsion.shorttv.bean.ShortTVItem) r0
            r3 = r1
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x0084:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x009c
            java.lang.Object r4 = r3.next()
            r5 = r4
            js.e r5 = (js.e) r5
            int r5 = r5.c()
            int r6 = r0.getEp()
            if (r5 != r6) goto L_0x0084
            goto L_0x009d
        L_0x009c:
            r4 = 0
        L_0x009d:
            js.e r4 = (js.e) r4
            if (r4 == 0) goto L_0x0071
            com.transsion.shorttv.bean.ShortTVItem r3 = r4.d()
            if (r3 != 0) goto L_0x0071
            r4.h(r0)
            goto L_0x0071
        L_0x00ab:
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            ms.s r8 = r8.f65428b
            if (r8 == 0) goto L_0x00d7
            androidx.recyclerview.widget.RecyclerView r8 = r8.f75921d
            if (r8 == 0) goto L_0x00d7
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r0 = r7.this$0
            com.transsion.shorttv.ui.adapter.r r0 = r0.B0()
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r3 = r7.this$0
            int r4 = r7.$selectEp
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.List r1 = kotlin.collections.CollectionsKt.U0(r1)
            r0.q1(r1)
            p6.d r1 = r3.f65436j
            r0.w1(r1)
            r0.D1(r4)
            r8.setAdapter(r0)
        L_0x00d7:
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            ms.s r8 = r8.f65428b
            if (r8 == 0) goto L_0x00e6
            android.widget.ProgressBar r8 = r8.f75920c
            if (r8 == 0) goto L_0x00e6
            yr.b.b(r8)
        L_0x00e6:
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r8 = r8.D0()
            java.lang.String r0 = r7.$subjectId
            r8.w0(r0, r2)
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            int r8 = r8.F0()
            r0 = 20
            if (r8 <= r0) goto L_0x0108
            com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog r8 = r7.this$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r8 = r8.D0()
            java.lang.String r0 = r7.$subjectId
            r1 = 21
            r8.w0(r0, r1)
        L_0x0108:
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog$showAllEpisodes$1$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvEpisodeListDialog$showAllEpisodes$1$5) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
