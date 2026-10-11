package com.transsion.ugcvideodetail.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.y;
import com.transsion.moviedetailapi.bean.Pager;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import zg.c;

/* compiled from: source */
public final class UGCImmVideoDetailViewModel extends UGCVideoDetailViewModel {

    /* renamed from: d0  reason: collision with root package name */
    public static final a f68544d0 = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    public String I;
    private String J;
    private final Lazy K = LazyKt.b(new a());
    /* access modifiers changed from: private */
    public final int L = y.e();
    /* access modifiers changed from: private */
    public String M;
    /* access modifiers changed from: private */
    public int N;
    /* access modifiers changed from: private */
    public int O;
    private String P;
    private boolean Q = true;
    private boolean R = true;
    private float S = 1.0f;
    private final b0 T = new b0();
    private final b0 U = new b0();
    private final b0 V = new b0();
    /* access modifiers changed from: private */
    public final b0 W;

    /* renamed from: X  reason: collision with root package name */
    private final LiveData f68545X;
    /* access modifiers changed from: private */
    public final b0 Y;
    private final LiveData Z;

    /* renamed from: a0  reason: collision with root package name */
    private final b0 f68546a0;
    /* access modifiers changed from: private */

    /* renamed from: b0  reason: collision with root package name */
    public final b0 f68547b0;

    /* renamed from: c0  reason: collision with root package name */
    private final LiveData f68548c0;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public UGCImmVideoDetailViewModel() {
        b0 b0Var = new b0();
        this.W = b0Var;
        this.f68545X = b0Var;
        b0 b0Var2 = new b0();
        this.Y = b0Var2;
        this.Z = b0Var2;
        this.f68546a0 = new b0();
        b0 b0Var3 = new b0();
        this.f68547b0 = b0Var3;
        this.f68548c0 = b0Var3;
    }

    /* access modifiers changed from: private */
    public final rv.a F() {
        return (rv.a) this.K.getValue();
    }

    /* access modifiers changed from: private */
    public final void F0(boolean z10, UGCVideoList uGCVideoList, int i11, boolean z11, Pager pager) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$fetchPlayInfoList$1(this, uGCVideoList, i11, z10, z11, pager, (Continuation<? super UGCImmVideoDetailViewModel$fetchPlayInfoList$1>) null), 3, (Object) null);
    }

    static /* synthetic */ void G0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, boolean z10, UGCVideoList uGCVideoList, int i11, boolean z11, Pager pager, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = -1;
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        boolean z12 = z11;
        if ((i12 & 16) != 0) {
            pager = null;
        }
        uGCImmVideoDetailViewModel.F0(z10, uGCVideoList, i13, z12, pager);
    }

    public static /* synthetic */ void Q0(UGCImmVideoDetailViewModel uGCImmVideoDetailViewModel, String str, int i11, int i12, boolean z10, boolean z11, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z11 = false;
        }
        uGCImmVideoDetailViewModel.P0(str, i11, i12, z10, z11);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a1(com.transsion.ugcvideodetail.api.bean.UGCVideo r11, com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r12, kotlin.coroutines.Continuation r13) {
        /*
            r10 = this;
            r0 = 0
            r1 = 1
            boolean r2 = r13 instanceof com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1
            if (r2 == 0) goto L_0x0015
            r2 = r13
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1 r2 = (com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0015
            int r3 = r3 - r4
            r2.label = r3
            goto L_0x001a
        L_0x0015:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1 r2 = new com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$onFirstVideoDetailSuccess$1
            r2.<init>(r10, r13)
        L_0x001a:
            java.lang.Object r13 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r2.label
            if (r4 == 0) goto L_0x003c
            if (r4 != r1) goto L_0x0034
            int r11 = r2.I$0
            java.lang.Object r12 = r2.L$0
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r12 = (com.transsion.ugcvideodetail.api.bean.UGCImmVideo) r12
            kotlin.ResultKt.b(r13)     // Catch:{ all -> 0x0031 }
            goto L_0x012d
        L_0x0031:
            r13 = move-exception
            goto L_0x0139
        L_0x0034:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L_0x003c:
            kotlin.ResultKt.b(r13)
            lg.a$a r4 = lg.a.f27369a
            r13 = 0
            if (r11 == 0) goto L_0x0049
            java.lang.String r5 = r11.getUgcVideoId()
            goto L_0x004a
        L_0x0049:
            r5 = r13
        L_0x004a:
            if (r11 == 0) goto L_0x0055
            int r6 = r11.videoUGCPosition()
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            goto L_0x0056
        L_0x0055:
            r6 = r13
        L_0x0056:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "onFirstVideoDetailSuccess id:"
            r7.append(r8)
            r7.append(r5)
            java.lang.String r5 = ", position:"
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            java.lang.String[] r6 = new java.lang.String[]{r5}
            r8 = 4
            r9 = 0
            java.lang.String r5 = "UGCImmVideoDetailViewModel"
            r7 = 0
            lg.a.C0299a.r(r4, r5, r6, r7, r8, r9)
            if (r11 == 0) goto L_0x008e
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r4 = r11.getBelongToCollection()
            if (r4 == 0) goto L_0x008e
            java.lang.Integer r4 = r4.getPosition()
            if (r4 == 0) goto L_0x008e
            int r4 = r4.intValue()
            goto L_0x008f
        L_0x008e:
            r4 = -1
        L_0x008f:
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo r5 = new com.transsion.ugcvideodetail.api.bean.UGCImmVideo
            r5.<init>(r11, r12)
            if (r12 == 0) goto L_0x009b
            int r12 = r12.getDownloadStatus()
            goto L_0x009c
        L_0x009b:
            r12 = r0
        L_0x009c:
            r5.setDownloadStatus(r12)
            if (r11 == 0) goto L_0x00ab
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r12 = r11.getBelongToCollection()
            if (r12 == 0) goto L_0x00ab
            java.lang.String r13 = r12.getCollectionId()
        L_0x00ab:
            if (r13 == 0) goto L_0x00b6
            int r12 = r13.length()
            if (r12 != 0) goto L_0x00b4
            goto L_0x00b6
        L_0x00b4:
            r12 = r0
            goto L_0x00b7
        L_0x00b6:
            r12 = r1
        L_0x00b7:
            r12 = r12 ^ r1
            r5.setCollectionList(r12)
            androidx.lifecycle.b0 r12 = r10.f68547b0
            r12.q(r5)
            if (r11 == 0) goto L_0x0147
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r12 = r11.getBelongToCollection()
            if (r12 == 0) goto L_0x0147
            java.lang.String r12 = r12.getCollectionId()
            if (r12 == 0) goto L_0x0147
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r13 = r11.getBelongToCollection()
            if (r13 == 0) goto L_0x00df
            java.lang.Integer r13 = r13.getVideoNum()
            if (r13 == 0) goto L_0x00df
            int r13 = r13.intValue()
            goto L_0x00e0
        L_0x00df:
            r13 = r0
        L_0x00e0:
            if (r13 > r1) goto L_0x0109
            androidx.lifecycle.b0 r13 = r10.W
            com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection r6 = r11.getBelongToCollection()
            if (r6 == 0) goto L_0x00f5
            java.lang.Integer r6 = r6.getVideoNum()
            if (r6 == 0) goto L_0x00f5
            int r6 = r6.intValue()
            goto L_0x00f6
        L_0x00f5:
            r6 = r1
        L_0x00f6:
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.d(r6)
            kotlin.Pair r6 = kotlin.TuplesKt.a(r12, r6)
            kotlin.Pair[] r7 = new kotlin.Pair[r1]
            r7[r0] = r6
            java.util.Map r6 = kotlin.collections.MapsKt.m(r7)
            r13.q(r6)
        L_0x0109:
            kotlin.Result$Companion r13 = kotlin.Result.Companion     // Catch:{ all -> 0x0136 }
            com.transsion.baselib.db.video.UGCCollectionVideoGroupDao r13 = r10.z()     // Catch:{ all -> 0x0136 }
            java.lang.String r11 = r11.getUgcVideoId()     // Catch:{ all -> 0x0136 }
            kotlin.jvm.internal.Intrinsics.e(r11)     // Catch:{ all -> 0x0136 }
            java.lang.String[] r11 = new java.lang.String[]{r11}     // Catch:{ all -> 0x0136 }
            java.util.List r11 = kotlin.collections.CollectionsKt.q(r11)     // Catch:{ all -> 0x0136 }
            r2.L$0 = r5     // Catch:{ all -> 0x0136 }
            r2.I$0 = r4     // Catch:{ all -> 0x0136 }
            r2.label = r1     // Catch:{ all -> 0x0136 }
            java.lang.Object r11 = r13.a(r12, r11, r2)     // Catch:{ all -> 0x0136 }
            if (r11 != r3) goto L_0x012b
            return r3
        L_0x012b:
            r11 = r4
            r12 = r5
        L_0x012d:
            kotlin.Unit r13 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0031 }
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)     // Catch:{ all -> 0x0031 }
        L_0x0133:
            r4 = r11
            r5 = r12
            goto L_0x0144
        L_0x0136:
            r13 = move-exception
            r11 = r4
            r12 = r5
        L_0x0139:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r13 = kotlin.ResultKt.a(r13)
            java.lang.Object r13 = kotlin.Result.m1constructorimpl(r13)
            goto L_0x0133
        L_0x0144:
            kotlin.Result.m0boximpl(r13)
        L_0x0147:
            boolean r11 = r5.isCollectionList()
            if (r11 == 0) goto L_0x015a
            if (r4 <= 0) goto L_0x015a
            com.transsion.ugcvideodetail.api.bean.UGCImmVideo[] r11 = new com.transsion.ugcvideodetail.api.bean.UGCImmVideo[r1]
            r11[r0] = r5
            java.util.List r11 = kotlin.collections.CollectionsKt.q(r11)
            r10.E0(r11, r1)
        L_0x015a:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel.a1(com.transsion.ugcvideodetail.api.bean.UGCVideo, com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final rv.a x() {
        return (rv.a) c.f2522e.a().h(rv.a.class);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0076 A[Catch:{ all -> 0x003b }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0077 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0086 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x009f A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00a0 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0104 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0105 A[Catch:{ all -> 0x003b }] */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object y(java.lang.String r23, kotlin.coroutines.Continuation r24) {
        /*
            r22 = this;
            r0 = r23
            r1 = r24
            boolean r2 = r1 instanceof com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1
            if (r2 == 0) goto L_0x001a
            r2 = r1
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1 r2 = (com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x001a
            int r3 = r3 - r4
            r2.label = r3
            r3 = r22
        L_0x0018:
            r7 = r2
            goto L_0x0022
        L_0x001a:
            com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1 r2 = new com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel$fetchVideoPlayInfoInternal$1
            r3 = r22
            r2.<init>(r3, r1)
            goto L_0x0018
        L_0x0022:
            java.lang.Object r1 = r7.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r4 = r7.label
            r10 = 0
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x004e
            if (r4 == r6) goto L_0x0046
            if (r4 != r5) goto L_0x003e
            java.lang.Object r0 = r7.L$0
            com.transsion.baselib.db.download.DownloadBean r0 = (com.transsion.baselib.db.download.DownloadBean) r0
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x003b }
            goto L_0x007c
        L_0x003b:
            r0 = move-exception
            goto L_0x010d
        L_0x003e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0046:
            java.lang.Object r0 = r7.L$0
            java.lang.String r0 = (java.lang.String) r0
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x003b }
            goto L_0x0062
        L_0x004e:
            kotlin.ResultKt.b(r1)
            com.transsnet.downloader.manager.DownloadEsHelper$a r1 = com.transsnet.downloader.manager.DownloadEsHelper.f2194m     // Catch:{ all -> 0x003b }
            com.transsnet.downloader.manager.DownloadEsHelper r1 = r1.a()     // Catch:{ all -> 0x003b }
            r7.L$0 = r0     // Catch:{ all -> 0x003b }
            r7.label = r6     // Catch:{ all -> 0x003b }
            java.lang.Object r1 = r1.R(r0, r7)     // Catch:{ all -> 0x003b }
            if (r1 != r2) goto L_0x0062
            return r2
        L_0x0062:
            com.transsion.baselib.db.download.DownloadBean r1 = (com.transsion.baselib.db.download.DownloadBean) r1     // Catch:{ all -> 0x003b }
            rv.a r4 = r22.F()     // Catch:{ all -> 0x003b }
            r7.L$0 = r1     // Catch:{ all -> 0x003b }
            r7.label = r5     // Catch:{ all -> 0x003b }
            r6 = 0
            r8 = 2
            r9 = 0
            r5 = r0
            java.lang.Object r0 = rv.a.C0841a.i(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x003b }
            if (r0 != r2) goto L_0x0077
            return r2
        L_0x0077:
            r21 = r1
            r1 = r0
            r0 = r21
        L_0x007c:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1     // Catch:{ all -> 0x003b }
            java.lang.Object r2 = r1.getData()     // Catch:{ all -> 0x003b }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r2 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r2     // Catch:{ all -> 0x003b }
            if (r2 == 0) goto L_0x0091
            if (r0 == 0) goto L_0x008d
            int r4 = r0.getStatus()     // Catch:{ all -> 0x003b }
            goto L_0x008e
        L_0x008d:
            r4 = 0
        L_0x008e:
            r2.setDownloadStatus(r4)     // Catch:{ all -> 0x003b }
        L_0x0091:
            if (r0 == 0) goto L_0x00f8
            java.lang.String r2 = r0.getPath()     // Catch:{ all -> 0x003b }
            if (r2 == 0) goto L_0x00f8
            int r2 = r2.length()     // Catch:{ all -> 0x003b }
            if (r2 != 0) goto L_0x00a0
            goto L_0x00f8
        L_0x00a0:
            int r2 = r0.getStatus()     // Catch:{ all -> 0x003b }
            r4 = 5
            if (r2 != r4) goto L_0x00f8
            java.lang.Object r2 = r1.getData()     // Catch:{ all -> 0x003b }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r2 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r2     // Catch:{ all -> 0x003b }
            if (r2 == 0) goto L_0x00f8
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream r4 = new com.transsion.ugcvideodetail.api.bean.UGCVideoPlayStream     // Catch:{ all -> 0x003b }
            java.lang.String r12 = "Mp4"
            java.lang.String r5 = r0.getResourceId()     // Catch:{ all -> 0x003b }
            java.lang.String r6 = ""
            if (r5 != 0) goto L_0x00bd
            r13 = r6
            goto L_0x00be
        L_0x00bd:
            r13 = r5
        L_0x00be:
            java.lang.String r5 = r0.getPath()     // Catch:{ all -> 0x003b }
            if (r5 != 0) goto L_0x00c6
            r14 = r6
            goto L_0x00c7
        L_0x00c6:
            r14 = r5
        L_0x00c7:
            int r5 = r0.getResolution()     // Catch:{ all -> 0x003b }
            java.lang.String r15 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x003b }
            java.lang.Long r5 = r0.getSize()     // Catch:{ all -> 0x003b }
            java.lang.String r16 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x003b }
            java.lang.Long r5 = r0.getDuration()     // Catch:{ all -> 0x003b }
            java.lang.String r17 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x003b }
            java.lang.String r18 = ""
            java.lang.String r19 = ""
            java.lang.String r0 = r0.getSubtitleIdType()     // Catch:{ all -> 0x003b }
            if (r0 != 0) goto L_0x00eb
            java.lang.String r0 = "ResourceId"
        L_0x00eb:
            r20 = r0
            r11 = r4
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x003b }
            java.util.List r0 = kotlin.collections.CollectionsKt.e(r4)     // Catch:{ all -> 0x003b }
            r2.setResources(r0)     // Catch:{ all -> 0x003b }
        L_0x00f8:
            java.lang.String r0 = r1.getCode()     // Catch:{ all -> 0x003b }
            java.lang.String r2 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r2)     // Catch:{ all -> 0x003b }
            if (r0 != 0) goto L_0x0105
            goto L_0x0128
        L_0x0105:
            java.lang.Object r0 = r1.getData()     // Catch:{ all -> 0x003b }
            com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo r0 = (com.transsion.ugcvideodetail.api.bean.UGCVideoPlayInfo) r0     // Catch:{ all -> 0x003b }
            r10 = r0
            goto L_0x0128
        L_0x010d:
            lg.a$a r4 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "fetchVideoPlayInfoInternal error:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r6 = r1.toString()
            r8 = 4
            r9 = 0
            java.lang.String r5 = "UGCImmVideoDetailViewModel"
            r7 = 0
            lg.a.C0299a.l(r4, r5, r6, r7, r8, r9)
        L_0x0128:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.viewmodel.UGCImmVideoDetailViewModel.y(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E0(List list, boolean z10) {
        String ugcVideoId;
        String ugcVideoId2;
        String ugcVideoId3;
        Collection collection = list;
        if (collection != null && !collection.isEmpty()) {
            Iterable<UGCImmVideo> iterable = (List) this.f68546a0.f();
            if (iterable == null) {
                iterable = new ArrayList<>();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (UGCImmVideo uGCImmVideo : iterable) {
                UGCVideo ugcVideo = uGCImmVideo.getUgcVideo();
                if (!(ugcVideo == null || (ugcVideoId3 = ugcVideo.getUgcVideoId()) == null)) {
                    linkedHashMap.put(ugcVideoId3, uGCImmVideo);
                }
            }
            if (z10) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    UGCImmVideo uGCImmVideo2 = (UGCImmVideo) it.next();
                    UGCVideo ugcVideo2 = uGCImmVideo2.getUgcVideo();
                    if (!(ugcVideo2 == null || (ugcVideoId2 = ugcVideo2.getUgcVideoId()) == null)) {
                        linkedHashMap.put(ugcVideoId2, uGCImmVideo2);
                    }
                }
            } else {
                for (UGCImmVideo uGCImmVideo3 : CollectionsKt.U(list)) {
                    UGCVideo ugcVideo3 = uGCImmVideo3.getUgcVideo();
                    if (!(ugcVideo3 == null || (ugcVideoId = ugcVideo3.getUgcVideoId()) == null || linkedHashMap.containsKey(ugcVideoId))) {
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put(ugcVideoId, uGCImmVideo3);
                        linkedHashMap2.putAll(linkedHashMap);
                        linkedHashMap.clear();
                        linkedHashMap.putAll(linkedHashMap2);
                    }
                }
            }
            b0 b0Var = this.f68546a0;
            Collection values = linkedHashMap.values();
            Intrinsics.g(values, "<get-values>(...)");
            b0Var.q(CollectionsKt.U0(values));
        }
    }

    public final b0 H0() {
        return this.f68546a0;
    }

    public final LiveData I0() {
        return this.f68548c0;
    }

    public final void J0(String str, String str2) {
        Intrinsics.h(str, "ugcVideoId");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "UGCImmVideoDetailViewModel", new String[]{"getFirstVideoDetail--getFirstVideoDetail id:" + str + ",collectionId:" + str2}, false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$getFirstVideoDetail$1(this, str, str2, (Continuation<? super UGCImmVideoDetailViewModel$getFirstVideoDetail$1>) null), 3, (Object) null);
    }

    public final void K0(String str) {
        Intrinsics.h(str, "subjectId");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "UGCImmVideoDetailViewModel", new String[]{"getFirstVideoDetailBySubject id:" + str}, false, 4, (Object) null);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1(this, str, (Continuation<? super UGCImmVideoDetailViewModel$getFirstVideoDetailBySubject$1>) null), 3, (Object) null);
    }

    public final b0 L0() {
        return this.U;
    }

    public final b0 M0() {
        return this.V;
    }

    public final LiveData N0() {
        return this.f68545X;
    }

    public final b0 O0() {
        return this.T;
    }

    public final void P0(String str, int i11, int i12, boolean z10, boolean z11) {
        Intrinsics.h(str, "collectionId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$getImmVideoList$1(this, str, i11, i12, z10, z11, (Continuation<? super UGCImmVideoDetailViewModel$getImmVideoList$1>) null), 3, (Object) null);
    }

    public final LiveData R0() {
        return this.Z;
    }

    public final void S0(boolean z10, String str) {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$getImmVideoRecommentList$1(z10, this, str, (Continuation<? super UGCImmVideoDetailViewModel$getImmVideoRecommentList$1>) null), 3, (Object) null);
    }

    public final void T0(String str, String str2) {
        Intrinsics.h(str, "ugcVideoId");
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "UGCImmVideoDetailViewModel", new String[]{"getLocalDataWithoutNet id:" + str + ",collectionId:" + str2}, false, 4, (Object) null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = str;
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1(str2, this, str, objectRef, (Continuation<? super UGCImmVideoDetailViewModel$getLocalDataWithoutNet$1>) null), 3, (Object) null);
    }

    public final boolean U0() {
        return this.Q;
    }

    public final String V0() {
        return this.J;
    }

    public final String W0() {
        return this.P;
    }

    public final float X0() {
        return this.S;
    }

    public final boolean Y0() {
        return this.R;
    }

    public final void Z0(String str, boolean z10) {
        Intrinsics.h(str, "ugcVideoId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$loadImmHistory$1(this, str, z10, (Continuation<? super UGCImmVideoDetailViewModel$loadImmHistory$1>) null), 3, (Object) null);
    }

    public final void b1(boolean z10) {
        this.R = z10;
    }

    public final void c1(boolean z10) {
        this.Q = z10;
    }

    public final void d1(String str) {
        this.P = str;
    }

    public final void e1(float f11) {
        this.S = f11;
    }

    public final void f1(UGCImmVideo uGCImmVideo, long j11, long j12) {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new UGCImmVideoDetailViewModel$updateHistory$1(uGCImmVideo, j12, j11, this, (Continuation<? super UGCImmVideoDetailViewModel$updateHistory$1>) null), 3, (Object) null);
    }
}
