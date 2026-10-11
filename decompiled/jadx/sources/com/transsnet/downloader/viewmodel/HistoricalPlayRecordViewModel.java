package com.transsnet.downloader.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.ShortTVPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.room.api.IAudioApi;
import com.transsion.room.api.IFloatingApi;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.j1;
import kotlinx.coroutines.flow.y0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class HistoricalPlayRecordViewModel extends a {

    /* renamed from: b  reason: collision with root package name */
    private final b0 f72023b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f72024c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f72025d = LazyKt.b(new b0());

    /* renamed from: e  reason: collision with root package name */
    private final b0 f72026e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f72027f = LazyKt.b(new c0());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f72028g = LazyKt.b(new d0());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f72029h = LazyKt.b(new e0());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f72030i = LazyKt.b(new f0());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f72031j = LazyKt.b(new g0());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f72032k = LazyKt.b(new h0());

    /* renamed from: l  reason: collision with root package name */
    private final Lazy f72033l = LazyKt.b(new i0());

    /* renamed from: m  reason: collision with root package name */
    private String f72034m = "lastFormatTime";

    /* renamed from: n  reason: collision with root package name */
    private int f72035n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public int f72036o = 10;

    static /* synthetic */ List A(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, List list, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        return historicalPlayRecordViewModel.z(list, z10);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object D(com.transsion.baselib.db.audio.AudioBean r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteAudioRecord$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.L$0
            com.transsion.baselib.db.audio.AudioBean r5 = (com.transsion.baselib.db.audio.AudioBean) r5
            kotlin.ResultKt.b(r6)
            goto L_0x0049
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.ResultKt.b(r6)
            jj.a r6 = r4.H()
            if (r6 == 0) goto L_0x0049
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.b(r5, r0)
            if (r6 != r1) goto L_0x0049
            return r1
        L_0x0049:
            com.transsnet.downloader.viewmodel.a0 r6 = com.transsnet.downloader.viewmodel.a0.f72043a
            java.lang.String r5 = r5.getTitle()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "delete --- "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " ---audio recording"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.t(r5)
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.D(com.transsion.baselib.db.audio.AudioBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object E(com.transsion.baselib.db.video.VideoDetailPlayBean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteShortTVRecord$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            kotlin.ResultKt.b(r7)
            goto L_0x005d
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0034:
            kotlin.ResultKt.b(r7)
            goto L_0x004c
        L_0x0038:
            kotlin.ResultKt.b(r7)
            com.transsion.baselib.db.video.ShortTVPlayDao r7 = r5.Q()
            java.lang.String r6 = r6.getSubjectId()
            r0.label = r4
            java.lang.Object r7 = r7.e(r6, r0)
            if (r7 != r1) goto L_0x004c
            return r1
        L_0x004c:
            com.transsion.baselib.db.video.ShortTVPlayBean r7 = (com.transsion.baselib.db.video.ShortTVPlayBean) r7
            if (r7 == 0) goto L_0x005d
            com.transsion.baselib.db.video.ShortTVPlayDao r6 = r5.Q()
            r0.label = r3
            java.lang.Object r6 = r6.j(r7, r0)
            if (r6 != r1) goto L_0x005d
            return r1
        L_0x005d:
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.E(com.transsion.baselib.db.video.VideoDetailPlayBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object F(com.transsion.baselib.db.video.VideoDetailPlayBean r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteStreamRecord$1
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0044
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r6 = r0.L$1
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r2 = r0.L$0
            com.transsion.baselib.db.video.VideoDetailPlayBean r2 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r2
            kotlin.ResultKt.b(r7)
            goto L_0x0069
        L_0x0034:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003c:
            java.lang.Object r6 = r0.L$0
            com.transsion.baselib.db.video.VideoDetailPlayBean r6 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r6
            kotlin.ResultKt.b(r7)
            goto L_0x005a
        L_0x0044:
            kotlin.ResultKt.b(r7)
            com.transsion.baselib.db.video.VideoDetailPlayDao r7 = r5.V()
            java.lang.String r2 = r6.getSubjectId()
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.j(r2, r0)
            if (r7 != r1) goto L_0x005a
            return r1
        L_0x005a:
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L_0x0063
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
        L_0x0063:
            java.util.Iterator r7 = r7.iterator()
            r2 = r6
            r6 = r7
        L_0x0069:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x0086
            java.lang.Object r7 = r6.next()
            com.transsion.baselib.db.video.VideoDetailPlayBean r7 = (com.transsion.baselib.db.video.VideoDetailPlayBean) r7
            com.transsion.baselib.db.video.VideoDetailPlayDao r4 = r5.V()
            r0.L$0 = r2
            r0.L$1 = r6
            r0.label = r3
            java.lang.Object r7 = r4.h(r7, r0)
            if (r7 != r1) goto L_0x0069
            return r1
        L_0x0086:
            com.transsnet.downloader.viewmodel.a0 r6 = com.transsnet.downloader.viewmodel.a0.f72043a
            java.lang.String r7 = r2.getSubjectId()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "delete --- "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = " --- video recording --> success"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.t(r7)
            kotlin.Unit r6 = kotlin.Unit.f74408a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.F(com.transsion.baselib.db.video.VideoDetailPlayBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object G(com.transsion.baselib.db.download.DownloadBean r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$deleteVideoRecord$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r7 = r0.L$0
            com.transsion.baselib.db.download.DownloadBean r7 = (com.transsion.baselib.db.download.DownloadBean) r7
            kotlin.ResultKt.b(r8)
            goto L_0x0054
        L_0x002d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0035:
            kotlin.ResultKt.b(r8)
            r7.setRead(r3)
            r4 = 0
            r7.setLastPlayTimeStamp(r4)
            r7.setReadProgress(r4)
            com.transsnet.downloader.manager.DownloadEsHelper$a r8 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r8 = r8.a()
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r8 = r8.b0(r7, r0)
            if (r8 != r1) goto L_0x0054
            return r1
        L_0x0054:
            com.transsnet.downloader.viewmodel.a0 r8 = com.transsnet.downloader.viewmodel.a0.f72043a
            java.lang.String r7 = r7.getName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "delete --- "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = " --- video recording --> success"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r8.t(r7)
            kotlin.Unit r7 = kotlin.Unit.f74408a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.G(com.transsion.baselib.db.download.DownloadBean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final a H() {
        return (a) this.f72028g.getValue();
    }

    private final IAudioApi K() {
        return (IAudioApi) this.f72032k.getValue();
    }

    private final IFloatingApi L() {
        return (IFloatingApi) this.f72033l.getValue();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: com.transsnet.downloader.viewmodel.j0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.util.ArrayList} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00f2  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x011a A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object O(java.util.List r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideVideoDownloadList$1
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x005a
            if (r2 == r4) goto L_0x0045
            if (r2 != r3) goto L_0x003d
            java.lang.Object r14 = r0.L$3
            com.transsion.baselib.db.download.DownloadBean r14 = (com.transsion.baselib.db.download.DownloadBean) r14
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.b(r15)
            goto L_0x011b
        L_0x003d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0045:
            java.lang.Object r14 = r0.L$3
            com.transsnet.downloader.viewmodel.j0 r14 = (com.transsnet.downloader.viewmodel.j0) r14
            java.lang.Object r2 = r0.L$2
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$1
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.b(r15)
            goto L_0x00e3
        L_0x005a:
            kotlin.ResultKt.b(r15)
            com.transsnet.downloader.viewmodel.a0 r15 = com.transsnet.downloader.viewmodel.a0.f72043a
            boolean r2 = r15.a()
            if (r2 != 0) goto L_0x0068
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        L_0x0068:
            java.util.concurrent.CopyOnWriteArrayList r2 = r13.d()
            r2.clear()
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = "开始获取站外视频 "
            r15.t(r2)
            java.util.List r2 = r15.n()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r8 = r2.size()
            long r9 = java.lang.System.currentTimeMillis()
            long r9 = r9 - r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "getOutsideVideoDownloadList --> videos = "
            r5.append(r6)
            r5.append(r8)
            java.lang.String r6 = " --- consume = "
            r5.append(r6)
            r5.append(r9)
            java.lang.String r5 = r5.toString()
            r15.t(r5)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r15 = r2.iterator()
            r2 = r7
        L_0x00ad:
            boolean r5 = r15.hasNext()
            if (r5 == 0) goto L_0x0126
            java.lang.Object r5 = r15.next()
            r11 = r5
            com.transsnet.downloader.viewmodel.j0 r11 = (com.transsnet.downloader.viewmodel.j0) r11
            com.transsnet.downloader.manager.DownloadEsHelper$a r5 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r5 = r5.a()
            java.lang.String r6 = r11.e()
            if (r6 != 0) goto L_0x00c8
            java.lang.String r6 = ""
        L_0x00c8:
            r0.L$0 = r14
            r0.L$1 = r2
            r0.L$2 = r15
            r0.L$3 = r11
            r0.label = r4
            r7 = 0
            r9 = 2
            r10 = 0
            r8 = r0
            java.lang.Object r5 = com.transsnet.downloader.manager.DownloadEsHelper.F(r5, r6, r7, r8, r9, r10)
            if (r5 != r1) goto L_0x00dd
            return r1
        L_0x00dd:
            r6 = r14
            r14 = r11
            r12 = r2
            r2 = r15
            r15 = r5
            r5 = r12
        L_0x00e3:
            com.transsion.baselib.db.download.DownloadBean r15 = (com.transsion.baselib.db.download.DownloadBean) r15
            if (r15 == 0) goto L_0x0100
            java.lang.String r7 = r15.getCover()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x00f2
            goto L_0x0100
        L_0x00f2:
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r14 = r13.c(r15)
            r6.add(r14)
            r5.add(r14)
        L_0x00fc:
            r15 = r2
            r2 = r5
            r14 = r6
            goto L_0x00ad
        L_0x0100:
            com.transsion.baselib.db.download.DownloadBean r14 = r13.b(r14)
            com.transsnet.downloader.manager.DownloadEsHelper$a r15 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r15 = r15.a()
            r0.L$0 = r6
            r0.L$1 = r5
            r0.L$2 = r2
            r0.L$3 = r14
            r0.label = r3
            java.lang.Object r15 = r15.T(r14, r0)
            if (r15 != r1) goto L_0x011b
            return r1
        L_0x011b:
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r14 = r13.c(r14)
            r6.add(r14)
            r5.add(r14)
            goto L_0x00fc
        L_0x0126:
            com.transsnet.downloader.viewmodel.a0 r14 = com.transsnet.downloader.viewmodel.a0.f72043a
            java.util.concurrent.CopyOnWriteArrayList r15 = r13.d()
            int r15 = r15.size()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "需要加载的封面 coverVideoList = "
            r0.append(r1)
            r0.append(r15)
            java.lang.String r15 = r0.toString()
            r14.t(r15)
            kotlin.Unit r14 = kotlin.Unit.f74408a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.O(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final ShortTVPlayDao Q() {
        return (ShortTVPlayDao) this.f72029h.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R(java.util.List r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2 r0 = (com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2 r0 = new com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$2
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L_0x003f
            if (r2 != r5) goto L_0x0037
            java.lang.Object r8 = r0.L$1
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.b(r9)
            r6 = r9
            r9 = r8
            r8 = r0
            r0 = r6
            goto L_0x005a
        L_0x0037:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003f:
            kotlin.ResultKt.b(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            com.transsnet.downloader.manager.DownloadEsHelper$a r2 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m
            com.transsnet.downloader.manager.DownloadEsHelper r2 = r2.a()
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r5
            java.lang.Object r0 = com.transsnet.downloader.manager.DownloadEsHelper.O(r2, r4, r0, r5, r3)
            if (r0 != r1) goto L_0x005a
            return r1
        L_0x005a:
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L_0x0076
            java.util.Iterator r0 = r0.iterator()
        L_0x0062:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0076
            java.lang.Object r1 = r0.next()
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1
            com.transsnet.downloader.bean.HistoricalPlayRecordBean r1 = r7.c(r1)
            r9.add(r1)
            goto L_0x0062
        L_0x0076:
            if (r8 == 0) goto L_0x0082
            r0 = r9
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r8 = r8.addAll(r0)
            kotlin.coroutines.jvm.internal.Boxing.a(r8)
        L_0x0082:
            r8 = 2
            java.util.List r8 = A(r7, r9, r4, r8, r3)
            androidx.lifecycle.b0 r9 = r7.T()
            r9.n(r8)
            kotlin.Unit r8 = kotlin.Unit.f74408a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.R(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final UGCVideoDetailPlayDao U() {
        return (UGCVideoDetailPlayDao) this.f72031j.getValue();
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao V() {
        return (VideoDetailPlayDao) this.f72030i.getValue();
    }

    public static /* synthetic */ void X(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = true;
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        historicalPlayRecordViewModel.W(z10, z11);
    }

    /* access modifiers changed from: private */
    public final Object Z(HistoricalPlayRecordBean historicalPlayRecordBean, Continuation continuation) {
        Object D;
        Object F;
        Object E;
        Object G;
        if (historicalPlayRecordBean.getUgcVideo() != null) {
            UGCVideoDetailPlayDao U = U();
            UGCVideoDetailPlayBean ugcVideo = historicalPlayRecordBean.getUgcVideo();
            Intrinsics.e(ugcVideo);
            Object j11 = U.j(ugcVideo.getUgcVideoId(), continuation);
            if (j11 == IntrinsicsKt.f()) {
                return j11;
            }
            return Unit.f74408a;
        }
        int type = historicalPlayRecordBean.getType();
        if (type == 1) {
            AudioBean audio = historicalPlayRecordBean.getAudio();
            if (audio != null && (D = D(audio, continuation)) == IntrinsicsKt.f()) {
                return D;
            }
        } else if (type == 7) {
            VideoDetailPlayBean streamVideo = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo != null && (F = F(streamVideo, continuation)) == IntrinsicsKt.f()) {
                return F;
            }
        } else if (type != 8) {
            DownloadBean video = historicalPlayRecordBean.getVideo();
            if (video != null && (G = G(video, continuation)) == IntrinsicsKt.f()) {
                return G;
            }
        } else {
            VideoDetailPlayBean streamVideo2 = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo2 != null && (E = E(streamVideo2, continuation)) == IntrinsicsKt.f()) {
                return E;
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final IAudioApi a0() {
        return (IAudioApi) TheRouter.d(IAudioApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final IFloatingApi b0() {
        return (IFloatingApi) TheRouter.d(IFloatingApi.class, new Object[0]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0020, code lost:
        if (r0.f() == true) goto L_0x0024;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void d0(com.transsnet.downloader.bean.HistoricalPlayRecordBean r5, androidx.fragment.app.FragmentActivity r6) {
        /*
            r4 = this;
            com.transsion.baselib.db.audio.AudioBean r5 = r5.getAudio()
            if (r5 == 0) goto L_0x0049
            com.transsion.room.api.IAudioApi r0 = r4.K()
            r1 = 0
            if (r0 == 0) goto L_0x0012
            boolean r0 = r0.b(r5)
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            if (r0 == 0) goto L_0x0030
            com.transsion.room.api.IAudioApi r0 = r4.K()
            if (r0 == 0) goto L_0x0023
            boolean r0 = r0.f()
            r2 = 1
            if (r0 != r2) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r2 = r1
        L_0x0024:
            if (r2 == 0) goto L_0x0030
            com.transsion.room.api.IAudioApi r5 = r4.K()
            if (r5 == 0) goto L_0x002f
            r5.stop()
        L_0x002f:
            return
        L_0x0030:
            com.transsion.room.api.IAudioApi r0 = r4.K()
            if (r0 == 0) goto L_0x003b
            r2 = 2
            r3 = 0
            com.transsion.room.api.IAudioApi.a.a(r0, r5, r1, r2, r3)
        L_0x003b:
            com.transsion.room.api.IFloatingApi r0 = r4.L()
            if (r0 == 0) goto L_0x0049
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r6)
            r0.a(r1, r5)
        L_0x0049:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel.d0(com.transsnet.downloader.bean.HistoricalPlayRecordBean, androidx.fragment.app.FragmentActivity):void");
    }

    private final void e0(VideoDetailPlayBean videoDetailPlayBean, FragmentActivity fragmentActivity, String str) {
        String str2;
        int i11;
        String str3;
        Integer subjectType;
        if (videoDetailPlayBean != null) {
            str2 = videoDetailPlayBean.getDownloadFilePath();
        } else {
            str2 = null;
        }
        boolean o11 = a0.f72043a.o(str2);
        if (str2 == null || str2.length() == 0 || !o11) {
            if (fragmentActivity != null) {
                Navigator c11 = TheRouter.c("/movie/detail");
                if (videoDetailPlayBean == null || (subjectType = videoDetailPlayBean.getSubjectType()) == null) {
                    i11 = SubjectType.MOVIE.getValue();
                } else {
                    i11 = subjectType.intValue();
                }
                Navigator F = c11.F("subject_type", i11);
                if (videoDetailPlayBean != null) {
                    str3 = videoDetailPlayBean.getSubjectId();
                } else {
                    str3 = null;
                }
                Navigator.x(F.K("id", str3).K("module_name", HistoricalPlayRecordViewModel.class.getSimpleName()), fragmentActivity, (c) null, 2, (Object) null);
            }
        } else if (fragmentActivity != null) {
            DownloadManagerApi.f2153j.a().t0(fragmentActivity, videoDetailPlayBean.getId(), str);
        }
    }

    private final void f0(HistoricalPlayRecordBean historicalPlayRecordBean, FragmentActivity fragmentActivity, String str) {
        String str2;
        if (fragmentActivity != null) {
            Navigator F = TheRouter.c("/movie/detail").F("subject_type", SubjectType.MUSIC.getValue());
            VideoDetailPlayBean streamVideo = historicalPlayRecordBean.getStreamVideo();
            if (streamVideo == null || (str2 = streamVideo.getSubjectId()) == null) {
                DownloadBean video = historicalPlayRecordBean.getVideo();
                if (video != null) {
                    str2 = video.getSubjectId();
                } else {
                    str2 = null;
                }
            }
            Navigator.x(F.K("id", str2), fragmentActivity, (c) null, 2, (Object) null);
        }
    }

    private final void g0(HistoricalPlayRecordBean historicalPlayRecordBean, FragmentActivity fragmentActivity, String str) {
        DownloadBean video = historicalPlayRecordBean.getVideo();
        if (video != null && fragmentActivity != null) {
            if (video.isShotTV()) {
                Navigator.x(TheRouter.c(ls.a.f75642a.b()).K("id", video.getSubjectId()).F("ep", video.getEp()).K("ops", video.getOps()).G("ms", video.getReadProgress()), fragmentActivity, (c) null, 2, (Object) null);
            } else {
                DownloadManagerApi.f2153j.a().s0(fragmentActivity, video, str);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final y0 h0() {
        return j1.a(-1);
    }

    /* access modifiers changed from: private */
    public static final ShortTVPlayDao j0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).x1();
    }

    /* access modifiers changed from: private */
    public static final b0 k0() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final UGCVideoDetailPlayDao l0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).C1();
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao m0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    /* access modifiers changed from: private */
    public static final a y() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).o1();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final List z(List list, boolean z10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(16, 0.75f, true);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HistoricalPlayRecordBean historicalPlayRecordBean = (HistoricalPlayRecordBean) it.next();
            if (linkedHashMap.containsKey(historicalPlayRecordBean.getOriginalFormatTime())) {
                List list2 = (List) linkedHashMap.get(historicalPlayRecordBean.getOriginalFormatTime());
                if (list2 != null) {
                    list2.add(historicalPlayRecordBean);
                }
            } else {
                String originalFormatTime = historicalPlayRecordBean.getOriginalFormatTime();
                if (originalFormatTime == null) {
                    originalFormatTime = "";
                }
                linkedHashMap.put(originalFormatTime, CollectionsKt.q(historicalPlayRecordBean));
            }
        }
        ArrayList arrayList = new ArrayList();
        String str = "lastFormatTime";
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (z10 && !TextUtils.equals(((HistoricalPlayRecordBean) ((List) entry.getValue()).get(0)).getFormatTime(), str)) {
                str = ((HistoricalPlayRecordBean) ((List) entry.getValue()).get(0)).getFormatTime();
                arrayList.add(new HistoricalPlayRecordMultipleEntity(1, (HistoricalPlayRecordBean) null, ((HistoricalPlayRecordBean) ((List) entry.getValue()).get(0)).getFormatTime(), (BiddingNativeManager) null));
            }
            ArrayList arrayList2 = new ArrayList();
            for (HistoricalPlayRecordBean historicalPlayRecordMultipleEntity : (Iterable) entry.getValue()) {
                arrayList2.add(new HistoricalPlayRecordMultipleEntity(2, historicalPlayRecordMultipleEntity, ((HistoricalPlayRecordBean) ((List) entry.getValue()).get(0)).getFormatTime(), (BiddingNativeManager) null));
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public final void B(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, Function0 function0) {
        Intrinsics.h(function0, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HistoricalPlayRecordViewModel$delete$2(historicalPlayRecordMultipleEntity, this, function0, (Continuation<? super HistoricalPlayRecordViewModel$delete$2>) null), 3, (Object) null);
    }

    public final void C(Function0 function0) {
        Intrinsics.h(function0, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new HistoricalPlayRecordViewModel$deleteAll$2(this, function0, (Continuation<? super HistoricalPlayRecordViewModel$deleteAll$2>) null), 3, (Object) null);
    }

    public final b0 I() {
        return this.f72023b;
    }

    public final b0 J() {
        return this.f72024c;
    }

    public final int M() {
        return this.f72035n;
    }

    public final void N() {
        t1 unused = k.d(u0.a(this), kotlinx.coroutines.y0.b(), (CoroutineStart) null, new HistoricalPlayRecordViewModel$getOutsideLocalFileList$1(this, (Continuation<? super HistoricalPlayRecordViewModel$getOutsideLocalFileList$1>) null), 2, (Object) null);
    }

    public final y0 P() {
        return (y0) this.f72027f.getValue();
    }

    public final void S() {
        t1 unused = k.d(u0.a(this), kotlinx.coroutines.y0.b(), (CoroutineStart) null, new HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1(this, (Continuation<? super HistoricalPlayRecordViewModel$getTransferReceivedVideoDataList$1>) null), 2, (Object) null);
    }

    public final b0 T() {
        return (b0) this.f72025d.getValue();
    }

    public final void W(boolean z10, boolean z11) {
        t1 unused = k.d(u0.a(this), kotlinx.coroutines.y0.b(), (CoroutineStart) null, new HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1(z11, this, z10, (Continuation<? super HistoricalPlayRecordViewModel$getVideoPlayHistoricalList$1>) null), 2, (Object) null);
    }

    public final void Y() {
        t1 unused = k.d(u0.a(this), kotlinx.coroutines.y0.b(), (CoroutineStart) null, new HistoricalPlayRecordViewModel$loadVideoCover$1(this, (Continuation<? super HistoricalPlayRecordViewModel$loadVideoCover$1>) null), 2, (Object) null);
    }

    public final void c0(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, FragmentActivity fragmentActivity, String str) {
        HistoricalPlayRecordBean historical;
        if (historicalPlayRecordMultipleEntity != null && historicalPlayRecordMultipleEntity.getType() != 1 && (historical = historicalPlayRecordMultipleEntity.getHistorical()) != null) {
            int type = historical.getType();
            if (type == 1) {
                d0(historical, fragmentActivity);
            } else if (type == 2 || type == 3 || type == 5) {
                g0(historical, fragmentActivity, str);
            } else if (type == 6) {
                f0(historical, fragmentActivity, str);
            } else if (type == 7) {
                e0(historical.getStreamVideo(), fragmentActivity, str);
            }
        }
    }

    public final void i0(int i11) {
        this.f72035n = i11;
    }
}
