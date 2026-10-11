package com.transsion.shorttv.viewmodel;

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
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$2", f = "ShortTvViewModel.kt", l = {481, 487}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$getShortTvEpisodesInfo$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ int $start;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$getShortTvEpisodesInfo$2(int i11, ShortTvViewModel shortTvViewModel, String str, int i12, Continuation<? super ShortTvViewModel$getShortTvEpisodesInfo$2> continuation) {
        super(2, continuation);
        this.$start = i11;
        this.this$0 = shortTvViewModel;
        this.$subjectId = str;
        this.$selectEp = i12;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$getShortTvEpisodesInfo$2(this.$start, this.this$0, this.$subjectId, this.$selectEp, continuation);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x0146: MOVE  (r7v5 java.util.Collection) = 
          (r5v3 java.util.List<com.transsion.shorttv.bean.ShortTVItem>)
        
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b7 A[Catch:{ all -> 0x0033 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x011b  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01b1  */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r10 = r21
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r11 = 2
            r2 = 1
            r12 = 0
            if (r1 == 0) goto L_0x004d
            if (r1 == r2) goto L_0x003e
            if (r1 != r11) goto L_0x0036
            java.lang.Object r1 = r10.L$6
            com.transsion.shorttv.bean.Video r1 = (com.transsion.shorttv.bean.Video) r1
            java.lang.Object r2 = r10.L$5
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
            java.lang.Object r2 = r10.L$4
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            java.lang.Object r2 = r10.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r10.L$2
            java.lang.Object r4 = r10.L$1
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r10.L$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r5 = (com.transsion.shorttv.viewmodel.ShortTvViewModel) r5
            kotlin.ResultKt.b(r22)     // Catch:{ all -> 0x0033 }
            r7 = r1
            r1 = r22
            goto L_0x00f5
        L_0x0033:
            r0 = move-exception
            goto L_0x0105
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003e:
            java.lang.Object r1 = r10.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r10.L$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = (com.transsion.shorttv.viewmodel.ShortTvViewModel) r2
            kotlin.ResultKt.b(r22)     // Catch:{ all -> 0x0033 }
            r14 = r1
            r1 = r22
            goto L_0x0096
        L_0x004d:
            kotlin.ResultKt.b(r22)
            lg.a$a r3 = lg.a.f27369a
            int r1 = r10.$start
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "getShortTvEpisodes start："
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = "  "
            r4.append(r1)
            java.lang.String r5 = r4.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "ShortTvViewModel"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r13 = r10.this$0
            java.lang.String r14 = r10.$subjectId
            int r3 = r10.$start
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0033 }
            os.a r1 = r13.f65884a     // Catch:{ all -> 0x0033 }
            int r4 = r3 + 19
            r10.L$0 = r13     // Catch:{ all -> 0x0033 }
            r10.L$1 = r14     // Catch:{ all -> 0x0033 }
            r10.label = r2     // Catch:{ all -> 0x0033 }
            r5 = 0
            r6 = 0
            r8 = 24
            r9 = 0
            r2 = r14
            r7 = r21
            java.lang.Object r1 = os.a.C0833a.c(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0033 }
            if (r1 != r0) goto L_0x0095
            return r0
        L_0x0095:
            r2 = r13
        L_0x0096:
            r3 = r1
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3     // Catch:{ all -> 0x0033 }
            java.lang.Object r3 = r3.getData()     // Catch:{ all -> 0x0033 }
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r3 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r3     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x00fe
            java.util.List r3 = r3.getItems()     // Catch:{ all -> 0x0033 }
            if (r3 == 0) goto L_0x00fe
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x0033 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0033 }
            r5 = r2
            r2 = r3
            r4 = r14
            r3 = r1
        L_0x00b1:
            boolean r1 = r2.hasNext()     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x00fd
            java.lang.Object r1 = r2.next()     // Catch:{ all -> 0x0033 }
            com.transsion.shorttv.bean.ShortTVItem r1 = (com.transsion.shorttv.bean.ShortTVItem) r1     // Catch:{ all -> 0x0033 }
            zr.b r6 = zr.b.f77580a     // Catch:{ all -> 0x0033 }
            r6.d(r1)     // Catch:{ all -> 0x0033 }
            int r6 = r1.getEp()     // Catch:{ all -> 0x0033 }
            com.transsion.shorttv.bean.Media r7 = r1.getVideo()     // Catch:{ all -> 0x0033 }
            if (r7 == 0) goto L_0x00b1
            com.transsion.shorttv.bean.Video r7 = r7.getVideoAddress()     // Catch:{ all -> 0x0033 }
            if (r7 == 0) goto L_0x00b1
            java.lang.String r8 = r7.getUrl()     // Catch:{ all -> 0x0033 }
            if (r8 == 0) goto L_0x00f8
            qs.d r9 = r5.s0()     // Catch:{ all -> 0x0033 }
            if (r9 == 0) goto L_0x00f8
            r10.L$0 = r5     // Catch:{ all -> 0x0033 }
            r10.L$1 = r4     // Catch:{ all -> 0x0033 }
            r10.L$2 = r3     // Catch:{ all -> 0x0033 }
            r10.L$3 = r2     // Catch:{ all -> 0x0033 }
            r10.L$4 = r1     // Catch:{ all -> 0x0033 }
            r10.L$5 = r7     // Catch:{ all -> 0x0033 }
            r10.L$6 = r7     // Catch:{ all -> 0x0033 }
            r10.label = r11     // Catch:{ all -> 0x0033 }
            java.lang.Object r1 = r9.a(r4, r6, r8, r10)     // Catch:{ all -> 0x0033 }
            if (r1 != r0) goto L_0x00f5
            return r0
        L_0x00f5:
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0033 }
            goto L_0x00f9
        L_0x00f8:
            r1 = r12
        L_0x00f9:
            r7.setUrl(r1)     // Catch:{ all -> 0x0033 }
            goto L_0x00b1
        L_0x00fd:
            r1 = r3
        L_0x00fe:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0033 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0033 }
            goto L_0x010f
        L_0x0105:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x010f:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r10.this$0
            java.lang.String r2 = r10.$subjectId
            int r3 = r10.$selectEp
            boolean r4 = kotlin.Result.m8isSuccessimpl(r0)
            if (r4 == 0) goto L_0x01a5
            r4 = r0
            com.tn.lib.net.bean.BaseDto r4 = (com.tn.lib.net.bean.BaseDto) r4
            java.lang.Object r5 = r4.getData()
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r5 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r5
            if (r5 == 0) goto L_0x012b
            java.util.List r5 = r5.getItems()
            goto L_0x012c
        L_0x012b:
            r5 = r12
        L_0x012c:
            java.lang.Object r6 = r4.getData()
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r6 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r6
            if (r6 == 0) goto L_0x0139
            com.transsion.shorttv.bean.Subject r6 = r6.getInfo()
            goto L_0x013a
        L_0x0139:
            r6 = r12
        L_0x013a:
            androidx.lifecycle.b0 r7 = r1.j0()
            java.lang.Object r7 = r7.f()
            r8 = 0
            if (r7 != 0) goto L_0x016d
            r7 = r5
            java.util.Collection r7 = (java.util.Collection) r7
            if (r7 == 0) goto L_0x016d
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x0151
            goto L_0x016d
        L_0x0151:
            if (r6 == 0) goto L_0x016d
            java.lang.Object r7 = r5.get(r8)
            com.transsion.shorttv.bean.ShortTVItem r7 = (com.transsion.shorttv.bean.ShortTVItem) r7
            r13 = 0
            r1.b1(r6, r7, r13)
            lg.a$a r15 = lg.a.f27369a
            r19 = 4
            r20 = 0
            java.lang.String r16 = "ShortTvViewModel"
            java.lang.String r17 = "没有历史"
            r18 = 0
            lg.a.C0299a.f(r15, r16, r17, r18, r19, r20)
        L_0x016d:
            boolean r6 = r1.L0(r5)
            if (r6 == 0) goto L_0x017e
            androidx.lifecycle.b0 r6 = r1.f65905s
            java.lang.Object r4 = r4.getData()
            r6.q(r4)
        L_0x017e:
            if (r5 == 0) goto L_0x0187
            java.util.Collection r5 = (java.util.Collection) r5
            java.util.List r4 = kotlin.collections.CollectionsKt.U0(r5)
            goto L_0x0188
        L_0x0187:
            r4 = r12
        L_0x0188:
            r1.X0(r2, r4)
            java.util.HashMap r1 = r1.f65889c0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r8)
            r1.put(r2, r3)
        L_0x01a5:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r10.this$0
            java.lang.String r2 = r10.$subjectId
            int r3 = r10.$selectEp
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x01d3
            androidx.lifecycle.b0 r0 = r1.f65905s
            r0.q(r12)
            java.util.HashMap r0 = r1.f65889c0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r2 = -1
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            r0.put(r1, r2)
        L_0x01d3:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$getShortTvEpisodesInfo$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
