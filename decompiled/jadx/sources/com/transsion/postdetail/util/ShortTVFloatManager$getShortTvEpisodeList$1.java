package com.transsion.postdetail.util;

import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1", f = "ShortTVFloatManager.kt", l = {124, 129, 136, 145}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVFloatManager$getShortTvEpisodeList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<ShortTvInfoEpisodeList, Unit> $callback;
    final /* synthetic */ int $selectEp;
    final /* synthetic */ String $subjectId;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVFloatManager$getShortTvEpisodeList$1(int i11, String str, Function1<? super ShortTvInfoEpisodeList, Unit> function1, Continuation<? super ShortTVFloatManager$getShortTvEpisodeList$1> continuation) {
        super(2, continuation);
        this.$selectEp = i11;
        this.$subjectId = str;
        this.$callback = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVFloatManager$getShortTvEpisodeList$1(this.$selectEp, this.$subjectId, this.$callback, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e6, code lost:
        r7 = r6.getUrl();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00ea, code lost:
        if (r7 == null) goto L_0x010c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00ec, code lost:
        r8 = com.transsion.postdetail.util.ShortTVFloatManager.f59037b.j();
        r10.L$0 = r4;
        r10.L$1 = r3;
        r10.L$2 = r2;
        r10.L$3 = r0;
        r10.L$4 = r6;
        r10.L$5 = r6;
        r10.I$0 = r1;
        r10.label = 2;
        r0 = r8.a(r4, r5, r7, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0106, code lost:
        if (r0 != r11) goto L_0x0109;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0108, code lost:
        return r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010c, code lost:
        r0 = null;
     */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d0 A[Catch:{ all -> 0x004b }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0133  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x015c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r10 = r19
            r0 = 1
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r12 = 4
            r13 = 3
            r14 = 2
            r15 = 0
            if (r1 == 0) goto L_0x005c
            if (r1 == r0) goto L_0x004e
            if (r1 == r14) goto L_0x002b
            if (r1 == r13) goto L_0x0024
            if (r1 != r12) goto L_0x001c
            kotlin.ResultKt.b(r20)
            goto L_0x017a
        L_0x001c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0024:
            java.lang.Object r0 = r10.L$0
            kotlin.ResultKt.b(r20)
            goto L_0x0154
        L_0x002b:
            int r1 = r10.I$0
            java.lang.Object r0 = r10.L$5
            com.transsion.shorttv.bean.Video r0 = (com.transsion.shorttv.bean.Video) r0
            java.lang.Object r2 = r10.L$4
            com.transsion.shorttv.bean.Video r2 = (com.transsion.shorttv.bean.Video) r2
            java.lang.Object r2 = r10.L$3
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            java.lang.Object r2 = r10.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r3 = r10.L$1
            java.lang.Object r4 = r10.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x004b }
            r6 = r0
            r0 = r20
            goto L_0x0109
        L_0x004b:
            r0 = move-exception
            goto L_0x0121
        L_0x004e:
            int r1 = r10.I$0
            java.lang.Object r0 = r10.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x004b }
            r17 = r0
            r0 = r20
            goto L_0x00b0
        L_0x005c:
            kotlin.ResultKt.b(r20)
            int r1 = r10.$selectEp
            int r1 = r1 - r0
            int r1 = r1 / 20
            int r1 = r1 * 20
            int r9 = r1 + 1
            lg.a$a r2 = lg.a.f27369a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getShortTvEpisodes start："
            r3.append(r4)
            r3.append(r9)
            java.lang.String r4 = "  "
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "VideoFloat"
            r2.c(r4, r3, r0)
            java.lang.String r8 = r10.$subjectId
            kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x011d }
            os.a r2 = com.transsion.postdetail.util.ShortTVFloatManager.f59038c     // Catch:{ all -> 0x011d }
            int r4 = r1 + 20
            r10.L$0 = r8     // Catch:{ all -> 0x011d }
            r10.I$0 = r9     // Catch:{ all -> 0x011d }
            r10.label = r0     // Catch:{ all -> 0x011d }
            r5 = 0
            r6 = 0
            r0 = 24
            r16 = 0
            r1 = r2
            r2 = r8
            r3 = r9
            r7 = r19
            r17 = r8
            r8 = r0
            r18 = r9
            r9 = r16
            java.lang.Object r0 = os.a.C0833a.c(r1, r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0119 }
            if (r0 != r11) goto L_0x00ae
            return r11
        L_0x00ae:
            r1 = r18
        L_0x00b0:
            r2 = r0
            com.tn.lib.net.bean.BaseDto r2 = (com.tn.lib.net.bean.BaseDto) r2     // Catch:{ all -> 0x004b }
            java.lang.Object r2 = r2.getData()     // Catch:{ all -> 0x004b }
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r2 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r2     // Catch:{ all -> 0x004b }
            if (r2 == 0) goto L_0x0112
            java.util.List r2 = r2.getItems()     // Catch:{ all -> 0x004b }
            if (r2 == 0) goto L_0x0112
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x004b }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x004b }
            r3 = r0
            r4 = r17
        L_0x00ca:
            boolean r0 = r2.hasNext()     // Catch:{ all -> 0x004b }
            if (r0 == 0) goto L_0x0111
            java.lang.Object r0 = r2.next()     // Catch:{ all -> 0x004b }
            com.transsion.shorttv.bean.ShortTVItem r0 = (com.transsion.shorttv.bean.ShortTVItem) r0     // Catch:{ all -> 0x004b }
            int r5 = r0.getEp()     // Catch:{ all -> 0x004b }
            com.transsion.shorttv.bean.Media r6 = r0.getVideo()     // Catch:{ all -> 0x004b }
            if (r6 == 0) goto L_0x00ca
            com.transsion.shorttv.bean.Video r6 = r6.getVideoAddress()     // Catch:{ all -> 0x004b }
            if (r6 == 0) goto L_0x00ca
            java.lang.String r7 = r6.getUrl()     // Catch:{ all -> 0x004b }
            if (r7 == 0) goto L_0x010c
            com.transsion.postdetail.util.ShortTVFloatManager r8 = com.transsion.postdetail.util.ShortTVFloatManager.f59037b     // Catch:{ all -> 0x004b }
            com.transsnet.downloader.manager.g r8 = r8.j()     // Catch:{ all -> 0x004b }
            r10.L$0 = r4     // Catch:{ all -> 0x004b }
            r10.L$1 = r3     // Catch:{ all -> 0x004b }
            r10.L$2 = r2     // Catch:{ all -> 0x004b }
            r10.L$3 = r0     // Catch:{ all -> 0x004b }
            r10.L$4 = r6     // Catch:{ all -> 0x004b }
            r10.L$5 = r6     // Catch:{ all -> 0x004b }
            r10.I$0 = r1     // Catch:{ all -> 0x004b }
            r10.label = r14     // Catch:{ all -> 0x004b }
            java.lang.Object r0 = r8.a(r4, r5, r7, r10)     // Catch:{ all -> 0x004b }
            if (r0 != r11) goto L_0x0109
            return r11
        L_0x0109:
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x004b }
            goto L_0x010d
        L_0x010c:
            r0 = r15
        L_0x010d:
            r6.setUrl(r0)     // Catch:{ all -> 0x004b }
            goto L_0x00ca
        L_0x0111:
            r0 = r3
        L_0x0112:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0     // Catch:{ all -> 0x004b }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x004b }
            goto L_0x012b
        L_0x0119:
            r0 = move-exception
        L_0x011a:
            r1 = r18
            goto L_0x0121
        L_0x011d:
            r0 = move-exception
            r18 = r9
            goto L_0x011a
        L_0x0121:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x012b:
            kotlin.jvm.functions.Function1<com.transsion.shorttv.bean.ShortTvInfoEpisodeList, kotlin.Unit> r2 = r10.$callback
            boolean r3 = kotlin.Result.m8isSuccessimpl(r0)
            if (r3 == 0) goto L_0x0154
            r3 = r0
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3
            kotlinx.coroutines.a2 r4 = kotlinx.coroutines.y0.c()
            com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1$2$1 r5 = new com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1$2$1
            r5.<init>(r1, r3, r2, r15)
            r10.L$0 = r0
            r10.L$1 = r15
            r10.L$2 = r15
            r10.L$3 = r15
            r10.L$4 = r15
            r10.L$5 = r15
            r10.label = r13
            java.lang.Object r1 = kotlinx.coroutines.i.g(r4, r5, r10)
            if (r1 != r11) goto L_0x0154
            return r11
        L_0x0154:
            kotlin.jvm.functions.Function1<com.transsion.shorttv.bean.ShortTvInfoEpisodeList, kotlin.Unit> r1 = r10.$callback
            java.lang.Throwable r2 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r2 == 0) goto L_0x017a
            kotlinx.coroutines.a2 r2 = kotlinx.coroutines.y0.c()
            com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1$3$1 r3 = new com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1$3$1
            r3.<init>(r1, r15)
            r10.L$0 = r0
            r10.L$1 = r15
            r10.L$2 = r15
            r10.L$3 = r15
            r10.L$4 = r15
            r10.L$5 = r15
            r10.label = r12
            java.lang.Object r0 = kotlinx.coroutines.i.g(r2, r3, r10)
            if (r0 != r11) goto L_0x017a
            return r11
        L_0x017a:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.ShortTVFloatManager$getShortTvEpisodeList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVFloatManager$getShortTvEpisodeList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
