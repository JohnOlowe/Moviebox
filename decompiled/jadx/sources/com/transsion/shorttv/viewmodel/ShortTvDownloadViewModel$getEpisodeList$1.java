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
@DebugMetadata(c = "com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getEpisodeList$1", f = "ShortTvDownloadViewModel.kt", l = {112}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTvDownloadViewModel$getEpisodeList$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $endPosition;
    final /* synthetic */ int $startPosition;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvDownloadViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTvDownloadViewModel$getEpisodeList$1(ShortTvDownloadViewModel shortTvDownloadViewModel, String str, int i11, int i12, Continuation<? super ShortTvDownloadViewModel$getEpisodeList$1> continuation) {
        super(2, continuation);
        this.this$0 = shortTvDownloadViewModel;
        this.$subjectId = str;
        this.$startPosition = i11;
        this.$endPosition = i12;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTvDownloadViewModel$getEpisodeList$1(this.this$0, this.$subjectId, this.$startPosition, this.$endPosition, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:105:0x0248  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            r36 = this;
            r9 = r36
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r9.label
            r1 = 1
            r11 = 0
            if (r0 == 0) goto L_0x001c
            if (r0 != r1) goto L_0x0014
            kotlin.ResultKt.b(r37)     // Catch:{ Exception -> 0x0061 }
            r0 = r37
            goto L_0x004c
        L_0x0014:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x001c:
            kotlin.ResultKt.b(r37)
            lg.a$a r2 = lg.a.f27369a
            r6 = 4
            r7 = 0
            java.lang.String r3 = "ShortTvDownload"
            java.lang.String r4 = "getShortTvEpisodeList---start"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r9.this$0     // Catch:{ Exception -> 0x0061 }
            os.a r0 = r0.k()     // Catch:{ Exception -> 0x0061 }
            java.lang.String r2 = r9.$subjectId     // Catch:{ Exception -> 0x0061 }
            int r3 = r9.$startPosition     // Catch:{ Exception -> 0x0061 }
            int r4 = r9.$endPosition     // Catch:{ Exception -> 0x0061 }
            r9.label = r1     // Catch:{ Exception -> 0x0061 }
            r5 = 0
            r6 = 0
            r7 = 24
            r8 = 0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r36
            java.lang.Object r0 = os.a.C0833a.c(r0, r1, r2, r3, r4, r5, r6, r7, r8)     // Catch:{ Exception -> 0x0061 }
            if (r0 != r10) goto L_0x004c
            return r10
        L_0x004c:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0     // Catch:{ Exception -> 0x0061 }
            java.lang.String r1 = r0.getCode()     // Catch:{ Exception -> 0x0061 }
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ Exception -> 0x0061 }
            if (r1 == 0) goto L_0x0061
            java.lang.Object r0 = r0.getData()     // Catch:{ Exception -> 0x0061 }
            com.transsion.shorttv.bean.ShortTvInfoEpisodeList r0 = (com.transsion.shorttv.bean.ShortTvInfoEpisodeList) r0     // Catch:{ Exception -> 0x0061 }
            goto L_0x0062
        L_0x0061:
            r0 = r11
        L_0x0062:
            if (r0 == 0) goto L_0x0069
            int r1 = r9.$startPosition
            r0.setStartPosition(r1)
        L_0x0069:
            if (r0 == 0) goto L_0x0070
            int r1 = r9.$endPosition
            r0.setEndPosition(r1)
        L_0x0070:
            lg.a$a r2 = lg.a.f27369a
            if (r0 == 0) goto L_0x0083
            java.util.List r1 = r0.getItems()
            if (r1 == 0) goto L_0x0083
            int r1 = r1.size()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            goto L_0x0084
        L_0x0083:
            r1 = r11
        L_0x0084:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "getShortTvEpisodeList---end, size= "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = r3.toString()
            r6 = 4
            r7 = 0
            java.lang.String r3 = "ShortTvDownload"
            r5 = 0
            lg.a.C0299a.f(r2, r3, r4, r5, r6, r7)
            if (r0 == 0) goto L_0x0248
            java.util.List r1 = r0.getItems()
            if (r1 != 0) goto L_0x00a7
            goto L_0x0248
        L_0x00a7:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x00b2:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0154
            java.lang.Object r2 = r1.next()
            com.transsion.shorttv.bean.ShortTVItem r2 = (com.transsion.shorttv.bean.ShortTVItem) r2
            com.transsion.shorttv.bean.DownloadItem r3 = new com.transsion.shorttv.bean.DownloadItem
            java.lang.String r15 = r2.getId()
            com.transsion.shorttv.bean.Subject r4 = r0.getInfo()
            if (r4 == 0) goto L_0x00d0
            java.lang.String r4 = r4.getTitle()
            if (r4 != 0) goto L_0x00d2
        L_0x00d0:
            java.lang.String r4 = ""
        L_0x00d2:
            int r5 = r2.getEp()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            java.lang.String r4 = " EP"
            r6.append(r4)
            r6.append(r5)
            java.lang.String r16 = r6.toString()
            com.transsion.shorttv.bean.Media r4 = r2.getVideo()
            if (r4 == 0) goto L_0x00fd
            com.transsion.shorttv.bean.Video r4 = r4.getVideoAddress()
            if (r4 == 0) goto L_0x00fd
            java.lang.String r4 = r4.getUrl()
            r17 = r4
            goto L_0x00ff
        L_0x00fd:
            r17 = r11
        L_0x00ff:
            com.transsion.shorttv.bean.Media r4 = r2.getVideo()
            if (r4 == 0) goto L_0x011d
            com.transsion.shorttv.bean.Video r4 = r4.getVideoAddress()
            if (r4 == 0) goto L_0x011d
            java.lang.Integer r4 = r4.getSize()
            if (r4 == 0) goto L_0x011d
            int r4 = r4.intValue()
            long r4 = (long) r4
            java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.e(r4)
            r19 = r4
            goto L_0x011f
        L_0x011d:
            r19 = r11
        L_0x011f:
            java.lang.String r21 = r2.getId()
            int r4 = r2.getSe()
            java.lang.Integer r22 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            int r23 = r2.getSe()
            int r24 = r2.getEp()
            r4 = 0
            java.lang.Integer r28 = kotlin.coroutines.jvm.internal.Boxing.d(r4)
            r30 = 1024(0x400, float:1.435E-42)
            r31 = 0
            r18 = 2
            java.lang.String r20 = ""
            r25 = 0
            java.lang.String r26 = ""
            r27 = 0
            r29 = 0
            r14 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            r3.setEpisodeItem(r2)
            r13.add(r3)
            goto L_0x00b2
        L_0x0154:
            com.transsion.shorttv.bean.Pager r14 = r0.getPager()
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x0164
            com.transsion.shorttv.bean.Cover r1 = r1.getCover()
            r15 = r1
            goto L_0x0165
        L_0x0164:
            r15 = r11
        L_0x0165:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x0172
            java.lang.String r1 = r1.getSubjectId()
            r16 = r1
            goto L_0x0174
        L_0x0172:
            r16 = r11
        L_0x0174:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x0181
            java.lang.String r1 = r1.getTitle()
            r18 = r1
            goto L_0x0183
        L_0x0181:
            r18 = r11
        L_0x0183:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x0196
            java.lang.Integer r1 = r1.getSubjectType()
            if (r1 == 0) goto L_0x0196
            int r1 = r1.intValue()
        L_0x0193:
            r19 = r1
            goto L_0x0198
        L_0x0196:
            r1 = 7
            goto L_0x0193
        L_0x0198:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x01a5
            java.lang.String r1 = r1.getTitle()
            r20 = r1
            goto L_0x01a7
        L_0x01a5:
            r20 = r11
        L_0x01a7:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x01b4
            java.lang.String r1 = r1.getDescription()
            r24 = r1
            goto L_0x01b6
        L_0x01b4:
            r24 = r11
        L_0x01b6:
            com.transsion.shorttv.bean.Subject r1 = r0.getInfo()
            if (r1 == 0) goto L_0x01c7
            int r1 = r1.getTotalEpisode()
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.d(r1)
            r22 = r1
            goto L_0x01c9
        L_0x01c7:
            r22 = r11
        L_0x01c9:
            com.transsion.shorttv.bean.DownloadListBean r1 = new com.transsion.shorttv.bean.DownloadListBean
            r12 = r1
            int r2 = r9.$startPosition
            java.lang.Integer r21 = kotlin.coroutines.jvm.internal.Boxing.d(r2)
            r34 = 2094080(0x1ff400, float:2.934431E-39)
            r35 = 0
            r17 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            int r2 = r9.$startPosition
            int r3 = r9.$endPosition
            r1.setStartPosition(r2)
            r1.setEndPosition(r3)
            com.transsion.shorttv.bean.Subject r2 = r0.getInfo()
            if (r2 == 0) goto L_0x0205
            java.lang.String r2 = r2.getGenre()
            goto L_0x0206
        L_0x0205:
            r2 = r11
        L_0x0206:
            r1.setGenre(r2)
            com.transsion.shorttv.bean.Subject r2 = r0.getInfo()
            if (r2 == 0) goto L_0x021c
            java.util.List r2 = r2.getTags()
            if (r2 == 0) goto L_0x021c
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.U0(r2)
            goto L_0x021d
        L_0x021c:
            r2 = r11
        L_0x021d:
            r1.setTags(r2)
            com.transsion.shorttv.bean.Subject r2 = r0.getInfo()
            if (r2 == 0) goto L_0x022b
            java.lang.String r2 = r2.getReleaseDate()
            goto L_0x022c
        L_0x022b:
            r2 = r11
        L_0x022c:
            r1.setReleaseDate(r2)
            com.transsion.shorttv.bean.Subject r0 = r0.getInfo()
            if (r0 == 0) goto L_0x0239
            com.transsion.shorttv.bean.ShortTVFavInfo r11 = r0.getShortTVFavInfo()
        L_0x0239:
            r1.setShortTVFavInfo(r11)
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r9.this$0
            androidx.lifecycle.b0 r0 = r0.l()
            r0.n(r1)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x0248:
            com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel r0 = r9.this$0
            androidx.lifecycle.b0 r0 = r0.l()
            r0.n(r11)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel$getEpisodeList$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTvDownloadViewModel$getEpisodeList$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
