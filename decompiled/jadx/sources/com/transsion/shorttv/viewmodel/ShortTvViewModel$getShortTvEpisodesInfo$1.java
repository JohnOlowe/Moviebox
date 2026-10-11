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
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$1", f = "ShortTvViewModel.kt", l = {451, 456}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvViewModel$getShortTvEpisodesInfo$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ int $start;
    final /* synthetic */ String $subjectId;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvViewModel$getShortTvEpisodesInfo$1(int i11, int i12, ShortTvViewModel shortTvViewModel, String str, Continuation<? super ShortTvViewModel$getShortTvEpisodesInfo$1> continuation) {
        super(2, continuation);
        this.$start = i11;
        this.$selectEp = i12;
        this.this$0 = shortTvViewModel;
        this.$subjectId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvViewModel$getShortTvEpisodesInfo$1(this.$start, this.$selectEp, this.this$0, this.$subjectId, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0138  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            r10 = r15
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r11 = 2
            r2 = 1
            r12 = 0
            if (r1 == 0) goto L_0x003f
            if (r1 == r2) goto L_0x0030
            if (r1 != r11) goto L_0x0028
            java.lang.Object r0 = r10.L$3
            com.transsion.shorttv.bean.Video r0 = (com.transsion.shorttv.bean.Video) r0
            java.lang.Object r1 = r10.L$2
            com.transsion.shorttv.bean.Video r1 = (com.transsion.shorttv.bean.Video) r1
            java.lang.Object r1 = r10.L$1
            com.transsion.shorttv.bean.ShortTVItem r1 = (com.transsion.shorttv.bean.ShortTVItem) r1
            java.lang.Object r1 = r10.L$0
            kotlin.ResultKt.b(r16)     // Catch:{ all -> 0x0025 }
            r2 = r16
            goto L_0x00d2
        L_0x0025:
            r0 = move-exception
            goto L_0x00e1
        L_0x0028:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0030:
            java.lang.Object r1 = r10.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r10.L$0
            com.transsion.shorttv.viewmodel.ShortTvViewModel r2 = (com.transsion.shorttv.viewmodel.ShortTvViewModel) r2
            kotlin.ResultKt.b(r16)     // Catch:{ all -> 0x0025 }
            r14 = r1
            r1 = r16
            goto L_0x008b
        L_0x003f:
            kotlin.ResultKt.b(r16)
            lg.a$a r3 = lg.a.f27369a
            int r1 = r10.$start
            int r4 = r10.$selectEp
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "getShortTvEpisodes start isDataNotComplete："
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = " ,"
            r5.append(r1)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            r7 = 4
            r8 = 0
            java.lang.String r4 = "ShortTvViewModel"
            r6 = 0
            lg.a.C0299a.f(r3, r4, r5, r6, r7, r8)
            com.transsion.shorttv.viewmodel.ShortTvViewModel r13 = r10.this$0
            java.lang.String r14 = r10.$subjectId
            int r4 = r10.$selectEp
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0025 }
            os.a r1 = r13.f65884a     // Catch:{ all -> 0x0025 }
            r10.L$0 = r13     // Catch:{ all -> 0x0025 }
            r10.L$1 = r14     // Catch:{ all -> 0x0025 }
            r10.label = r2     // Catch:{ all -> 0x0025 }
            r5 = 0
            r6 = 0
            r8 = 24
            r9 = 0
            r2 = r14
            r3 = r4
            r7 = r15
            java.lang.Object r1 = os.a.C0833a.c(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0025 }
            if (r1 != r0) goto L_0x008a
            return r0
        L_0x008a:
            r2 = r13
        L_0x008b:
            r3 = r1
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3     // Catch:{ all -> 0x0025 }
            java.lang.Object r3 = r3.getData()     // Catch:{ all -> 0x0025 }
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r3 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r3     // Catch:{ all -> 0x0025 }
            if (r3 == 0) goto L_0x00da
            java.util.List r3 = r3.getItems()     // Catch:{ all -> 0x0025 }
            if (r3 == 0) goto L_0x00da
            java.lang.Object r3 = kotlin.collections.CollectionsKt.k0(r3)     // Catch:{ all -> 0x0025 }
            com.transsion.shorttv.bean.ShortTVItem r3 = (com.transsion.shorttv.bean.ShortTVItem) r3     // Catch:{ all -> 0x0025 }
            if (r3 == 0) goto L_0x00da
            int r4 = r3.getEp()     // Catch:{ all -> 0x0025 }
            com.transsion.shorttv.bean.Media r5 = r3.getVideo()     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x00da
            com.transsion.shorttv.bean.Video r5 = r5.getVideoAddress()     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x00da
            java.lang.String r6 = r5.getUrl()     // Catch:{ all -> 0x0025 }
            if (r6 == 0) goto L_0x00d6
            qs.d r2 = r2.s0()     // Catch:{ all -> 0x0025 }
            if (r2 == 0) goto L_0x00d6
            r10.L$0 = r1     // Catch:{ all -> 0x0025 }
            r10.L$1 = r3     // Catch:{ all -> 0x0025 }
            r10.L$2 = r5     // Catch:{ all -> 0x0025 }
            r10.L$3 = r5     // Catch:{ all -> 0x0025 }
            r10.label = r11     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = r2.a(r14, r4, r6, r15)     // Catch:{ all -> 0x0025 }
            if (r2 != r0) goto L_0x00d1
            return r0
        L_0x00d1:
            r0 = r5
        L_0x00d2:
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0025 }
            r5 = r0
            goto L_0x00d7
        L_0x00d6:
            r2 = r12
        L_0x00d7:
            r5.setUrl(r2)     // Catch:{ all -> 0x0025 }
        L_0x00da:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x0025 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r1)     // Catch:{ all -> 0x0025 }
            goto L_0x00eb
        L_0x00e1:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x00eb:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r10.this$0
            java.lang.String r2 = r10.$subjectId
            boolean r3 = kotlin.Result.m8isSuccessimpl(r0)
            if (r3 == 0) goto L_0x0130
            r3 = r0
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3
            java.lang.Object r4 = r3.getData()
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r4 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r4
            if (r4 == 0) goto L_0x0105
            java.util.List r4 = r4.getItems()
            goto L_0x0106
        L_0x0105:
            r4 = r12
        L_0x0106:
            boolean r4 = r1.L0(r4)
            if (r4 == 0) goto L_0x0117
            androidx.lifecycle.b0 r4 = r1.f65905s
            java.lang.Object r5 = r3.getData()
            r4.q(r5)
        L_0x0117:
            java.lang.Object r3 = r3.getData()
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r3 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r3
            if (r3 == 0) goto L_0x012c
            java.util.List r3 = r3.getItems()
            if (r3 == 0) goto L_0x012c
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.List r3 = kotlin.collections.CollectionsKt.U0(r3)
            goto L_0x012d
        L_0x012c:
            r3 = r12
        L_0x012d:
            r1.X0(r2, r3)
        L_0x0130:
            com.transsion.shorttv.viewmodel.ShortTvViewModel r1 = r10.this$0
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x013f
            androidx.lifecycle.b0 r0 = r1.f65905s
            r0.q(r12)
        L_0x013f:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvViewModel$getShortTvEpisodesInfo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvViewModel$getShortTvEpisodesInfo$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
