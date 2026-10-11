package com.transsion.ugcvideodetail.hepler.subtitle;

import com.transsion.subtitle_download.db.SubtitleDownloadTable;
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
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1", f = "UGCImmVideoSubtitleControlImp.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SubtitleDownloadTable $stDownloadTable;
    int label;
    final /* synthetic */ UGCImmVideoSubtitleControlImp this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(UGCImmVideoSubtitleControlImp uGCImmVideoSubtitleControlImp, SubtitleDownloadTable subtitleDownloadTable, Continuation<? super UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1> continuation) {
        super(2, continuation);
        this.this$0 = uGCImmVideoSubtitleControlImp;
        this.$stDownloadTable = subtitleDownloadTable;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1(this.this$0, this.$stDownloadTable, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: eu.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: eu.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v2, resolved type: eu.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: eu.a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r0 = r9.label
            if (r0 != 0) goto L_0x01a0
            kotlin.ResultKt.b(r10)
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            java.lang.String r10 = r10.u()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r9.$stDownloadTable
            java.lang.String r0 = r0.getResourceId()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r0)
            if (r10 != 0) goto L_0x002f
            lg.a$a r0 = lg.a.f27369a
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            java.lang.String r1 = r10.f68513h
            r4 = 4
            r5 = 0
            java.lang.String r2 = " onComplete() --> 字幕下载成功，不是当前视频，不做处理"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        L_0x002f:
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            com.transsion.ugcvideodetail.hepler.subtitle.a r10 = r10.f68510e
            if (r10 == 0) goto L_0x0045
            androidx.lifecycle.b0 r10 = r10.d()
            if (r10 == 0) goto L_0x0045
            java.lang.Object r10 = r10.f()
            java.util.List r10 = (java.util.List) r10
            if (r10 != 0) goto L_0x004a
        L_0x0045:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
        L_0x004a:
            r0 = r10
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r9.$stDownloadTable
            java.util.Iterator r2 = r0.iterator()
        L_0x0053:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L_0x0082
            java.lang.Object r3 = r2.next()
            r5 = r3
            eu.a r5 = (eu.a) r5
            com.transsion.subtitle_download.db.SubtitleDownloadTable r6 = r5.b()
            java.lang.String r6 = r6.getId()
            java.lang.String r7 = r1.getId()
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r6, r7)
            if (r6 == 0) goto L_0x0053
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r5.b()
            int r5 = r5.getResourceStreamType()
            int r6 = r1.getResourceStreamType()
            if (r5 != r6) goto L_0x0053
            goto L_0x0083
        L_0x0082:
            r3 = r4
        L_0x0083:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r9.$stDownloadTable
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r2 = r9.this$0
            eu.a r3 = (eu.a) r3
            if (r3 == 0) goto L_0x008f
            r3.h(r1)
            goto L_0x00b5
        L_0x008f:
            eu.a r3 = new eu.a
            r3.<init>(r1)
            r10.add(r3)
            com.transsion.ugcvideodetail.hepler.subtitle.a r5 = r2.f68510e
            if (r5 == 0) goto L_0x00a6
            androidx.lifecycle.b0 r5 = r5.d()
            if (r5 == 0) goto L_0x00a6
            r5.q(r10)
        L_0x00a6:
            com.avery.subtitle.widget.SimpleSubtitleView r10 = r2.f68509d
            java.lang.String r1 = r1.getPath()
            java.lang.String r2 = com.transsion.subtitle.helper.e.b(r3)
            r10.setSubtitlePath(r1, r2)
        L_0x00b5:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.$stDownloadTable
            java.util.Iterator r1 = r0.iterator()
        L_0x00bb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00db
            java.lang.Object r2 = r1.next()
            r3 = r2
            eu.a r3 = (eu.a) r3
            com.transsion.subtitle_download.db.SubtitleDownloadTable r3 = r3.b()
            java.lang.String r3 = r3.getId()
            java.lang.String r5 = r10.getId()
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r3, r5)
            if (r3 == 0) goto L_0x00bb
            goto L_0x00dc
        L_0x00db:
            r2 = r4
        L_0x00dc:
            eu.a r2 = (eu.a) r2
            if (r2 != 0) goto L_0x00e7
            eu.a r2 = new eu.a
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.$stDownloadTable
            r2.<init>(r10)
        L_0x00e7:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.$stDownloadTable
            boolean r10 = r10.isAutoDownload()
            r1 = 1
            if (r10 == 0) goto L_0x0139
            com.transsion.subtitle_download.utils.d r10 = com.transsion.subtitle_download.utils.d.f67180a
            com.tencent.mmkv.MMKV r10 = r10.b()
            java.lang.String r3 = "k_subtitle_select_lan"
            java.lang.String r10 = r10.getString(r3, r4)
            java.util.Iterator r0 = r0.iterator()
        L_0x0100:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x011c
            java.lang.Object r3 = r0.next()
            r5 = r3
            eu.a r5 = (eu.a) r5
            com.transsion.subtitle_download.db.SubtitleDownloadTable r5 = r5.b()
            java.lang.String r5 = r5.getLan()
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r5, r10)
            if (r5 == 0) goto L_0x0100
            r4 = r3
        L_0x011c:
            eu.a r4 = (eu.a) r4
            if (r4 == 0) goto L_0x0135
            if (r10 == 0) goto L_0x0135
            int r0 = r10.length()
            if (r0 != 0) goto L_0x0129
            goto L_0x0135
        L_0x0129:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r9.$stDownloadTable
            java.lang.String r0 = r0.getLan()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r0)
            if (r10 == 0) goto L_0x013c
        L_0x0135:
            r2.l(r1)
            goto L_0x013c
        L_0x0139:
            r2.l(r1)
        L_0x013c:
            lg.a$a r3 = lg.a.f27369a
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            java.lang.String r4 = r10.f68513h
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.$stDownloadTable
            java.lang.String r10 = r10.getName()
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r9.$stDownloadTable
            java.lang.String r0 = r0.getLanName()
            boolean r1 = r2.f()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = " onComplete() --> 字幕下载成功："
            r5.append(r6)
            r5.append(r10)
            java.lang.String r10 = ","
            r5.append(r10)
            r5.append(r0)
            java.lang.String r10 = ", isSelect:"
            r5.append(r10)
            r5.append(r1)
            java.lang.String r10 = r5.toString()
            java.lang.String[] r5 = new java.lang.String[]{r10}
            r7 = 4
            r8 = 0
            r6 = 0
            lg.a.C0299a.r(r3, r4, r5, r6, r7, r8)
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            com.avery.subtitle.widget.SimpleSubtitleView r10 = r10.f68509d
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r9.$stDownloadTable
            java.lang.String r0 = r0.getPath()
            java.lang.String r1 = com.transsion.subtitle.helper.e.b(r2)
            r10.setSubtitlePath(r0, r1)
            boolean r10 = r2.f()
            if (r10 == 0) goto L_0x019d
            com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp r10 = r9.this$0
            r10.f(r2)
        L_0x019d:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        L_0x01a0:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.hepler.subtitle.UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCImmVideoSubtitleControlImp$downloadListener$1$onComplete$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
