package com.transsion.videodetail.music.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.music.MusicLikedDbBean;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.music.bean.LikeListActionEnum;
import com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oj.a;
import zg.c;

/* compiled from: source */
public final class MusicLikedFragmentViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private String f69832a = "0";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final List f69833b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69834c = LazyKt.b(new b());

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69835d = LazyKt.b(new c());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f69836e = LazyKt.b(new d());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final b0 f69837f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f69838g = new b0();

    /* access modifiers changed from: private */
    public final a A() {
        return (a) this.f69834c.getValue();
    }

    /* access modifiers changed from: private */
    public final Object D(MusicLikedRemoteItemBean musicLikedRemoteItemBean, Continuation continuation) {
        Object f11;
        if (musicLikedRemoteItemBean == null || (f11 = A().f(q(musicLikedRemoteItemBean), continuation)) != IntrinsicsKt.f()) {
            return Unit.f74408a;
        }
        return f11;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: java.util.ArrayList} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.transsion.baselib.db.music.MusicLikedDbBean} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object H(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1
            if (r0 == 0) goto L_0x0013
            r0 = r13
            com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1 r0 = (com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1 r0 = new com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadLocalData$1
            r0.<init>(r12, r13)
        L_0x0018:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004b
            if (r2 == r4) goto L_0x0047
            if (r2 != r3) goto L_0x003f
            java.lang.Object r2 = r0.L$3
            com.transsion.baselib.db.music.MusicLikedDbBean r2 = (com.transsion.baselib.db.music.MusicLikedDbBean) r2
            java.lang.Object r4 = r0.L$2
            com.transsion.baselib.db.music.MusicLikedDbBean r4 = (com.transsion.baselib.db.music.MusicLikedDbBean) r4
            java.lang.Object r5 = r0.L$1
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.b(r13)
            r10 = r5
            r11 = r6
            r5 = r4
            goto L_0x0093
        L_0x003f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0047:
            kotlin.ResultKt.b(r13)
            goto L_0x005b
        L_0x004b:
            kotlin.ResultKt.b(r13)
            oj.a r13 = r12.A()
            r0.label = r4
            java.lang.Object r13 = r13.c(r0)
            if (r13 != r1) goto L_0x005b
            return r1
        L_0x005b:
            java.util.List r13 = (java.util.List) r13
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r13 = r13.iterator()
            r5 = r13
            r6 = r2
        L_0x006a:
            boolean r13 = r5.hasNext()
            if (r13 == 0) goto L_0x00b0
            java.lang.Object r13 = r5.next()
            r2 = r13
            com.transsion.baselib.db.music.MusicLikedDbBean r2 = (com.transsion.baselib.db.music.MusicLikedDbBean) r2
            lj.c r13 = r12.u()
            java.lang.String r4 = r2.getSubjectId()
            r0.L$0 = r6
            r0.L$1 = r5
            r0.L$2 = r2
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r13 = r13.E(r4, r0)
            if (r13 != r1) goto L_0x0090
            return r1
        L_0x0090:
            r10 = r5
            r11 = r6
            r5 = r2
        L_0x0093:
            com.transsion.baselib.db.download.DownloadBean r13 = (com.transsion.baselib.db.download.DownloadBean) r13
            if (r13 == 0) goto L_0x009c
            java.lang.String r13 = r13.getPath()
            goto L_0x009d
        L_0x009c:
            r13 = 0
        L_0x009d:
            r2.setPath(r13)
            com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity r13 = new com.transsion.videodetail.music.bean.MusicLikedMultiItemEntity
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r11.add(r13)
            r5 = r10
            r6 = r11
            goto L_0x006a
        L_0x00b0:
            androidx.lifecycle.b0 r13 = r12.f69838g
            r13.n(r6)
            kotlin.Unit r13 = kotlin.Unit.f74408a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.data.MusicLikedFragmentViewModel.H(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ad A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00ba A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bd A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e0 A[Catch:{ all -> 0x0034 }] */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0147 A[Catch:{ all -> 0x0034 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x017f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object I(kotlin.coroutines.Continuation r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1 r0 = (com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1 r0 = new com.transsion.videodetail.music.data.MusicLikedFragmentViewModel$loadNetData$1
            r0.<init>(r14, r15)
        L_0x0018:
            java.lang.Object r15 = r0.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r0.label
            r9 = 4
            r10 = 3
            r11 = 2
            r12 = 1
            r13 = 0
            if (r1 == 0) goto L_0x004c
            if (r1 == r12) goto L_0x0048
            if (r1 == r11) goto L_0x002f
            if (r1 == r10) goto L_0x003f
            if (r1 != r9) goto L_0x0037
        L_0x002f:
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x0034 }
            goto L_0x0167
        L_0x0034:
            r15 = move-exception
            goto L_0x016e
        L_0x0037:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L_0x003f:
            java.lang.Object r1 = r0.L$0
            java.util.List r1 = (java.util.List) r1
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x0034 }
            goto L_0x011c
        L_0x0048:
            kotlin.ResultKt.b(r15)     // Catch:{ all -> 0x0034 }
            goto L_0x0084
        L_0x004c:
            kotlin.ResultKt.b(r15)
            kotlin.Result$Companion r15 = kotlin.Result.Companion     // Catch:{ all -> 0x0034 }
            kx.a r15 = kx.a.f75619a     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = r14.t()     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r14.f69832a     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r3.<init>()     // Catch:{ all -> 0x0034 }
            r3.append(r1)     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = " --> loadNetData() --> 获取服务端的数据 --> page = "
            r3.append(r1)     // Catch:{ all -> 0x0034 }
            r3.append(r2)     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0034 }
            r15.a(r1)     // Catch:{ all -> 0x0034 }
            com.transsion.videodetail.music.data.a r1 = r14.z()     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r14.f69832a     // Catch:{ all -> 0x0034 }
            r0.label = r12     // Catch:{ all -> 0x0034 }
            r3 = 0
            r4 = 0
            r6 = 6
            r7 = 0
            r5 = r0
            java.lang.Object r15 = com.transsion.videodetail.music.data.a.C0770a.a(r1, r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0034 }
            if (r15 != r8) goto L_0x0084
            return r8
        L_0x0084:
            com.tn.lib.net.bean.BaseDto r15 = (com.tn.lib.net.bean.BaseDto) r15     // Catch:{ all -> 0x0034 }
            java.lang.Object r1 = r15.getData()     // Catch:{ all -> 0x0034 }
            com.transsion.videodetail.music.bean.MusicLikedRemoteBean r1 = (com.transsion.videodetail.music.bean.MusicLikedRemoteBean) r1     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x009f
            java.util.List r1 = r1.getItems()     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x009f
            java.util.List r2 = r14.f69833b     // Catch:{ all -> 0x0034 }
            java.util.Collection r1 = (java.util.Collection) r1     // Catch:{ all -> 0x0034 }
            boolean r1 = r2.addAll(r1)     // Catch:{ all -> 0x0034 }
            kotlin.coroutines.jvm.internal.Boxing.a(r1)     // Catch:{ all -> 0x0034 }
        L_0x009f:
            java.lang.Object r1 = r15.getData()     // Catch:{ all -> 0x0034 }
            com.transsion.videodetail.music.bean.MusicLikedRemoteBean r1 = (com.transsion.videodetail.music.bean.MusicLikedRemoteBean) r1     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x00ba
            com.transsion.moviedetailapi.bean.Pager r1 = r1.getPager()     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x00ba
            java.lang.Boolean r1 = r1.getHasMore()     // Catch:{ all -> 0x0034 }
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.a(r12)     // Catch:{ all -> 0x0034 }
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x0034 }
            goto L_0x00bb
        L_0x00ba:
            r1 = 0
        L_0x00bb:
            if (r1 == 0) goto L_0x00e0
            java.lang.Object r15 = r15.getData()     // Catch:{ all -> 0x0034 }
            com.transsion.videodetail.music.bean.MusicLikedRemoteBean r15 = (com.transsion.videodetail.music.bean.MusicLikedRemoteBean) r15     // Catch:{ all -> 0x0034 }
            if (r15 == 0) goto L_0x00d0
            com.transsion.moviedetailapi.bean.Pager r15 = r15.getPager()     // Catch:{ all -> 0x0034 }
            if (r15 == 0) goto L_0x00d0
            java.lang.String r15 = r15.getNextPage()     // Catch:{ all -> 0x0034 }
            goto L_0x00d1
        L_0x00d0:
            r15 = r13
        L_0x00d1:
            java.lang.String r15 = java.lang.String.valueOf(r15)     // Catch:{ all -> 0x0034 }
            r14.f69832a = r15     // Catch:{ all -> 0x0034 }
            r0.label = r11     // Catch:{ all -> 0x0034 }
            java.lang.Object r15 = r14.I(r0)     // Catch:{ all -> 0x0034 }
            if (r15 != r8) goto L_0x0167
            return r8
        L_0x00e0:
            java.util.List r15 = r14.f69833b     // Catch:{ all -> 0x0034 }
            java.lang.Iterable r15 = (java.lang.Iterable) r15     // Catch:{ all -> 0x0034 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x0034 }
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.v(r15, r2)     // Catch:{ all -> 0x0034 }
            r1.<init>(r2)     // Catch:{ all -> 0x0034 }
            java.util.Iterator r15 = r15.iterator()     // Catch:{ all -> 0x0034 }
        L_0x00f3:
            boolean r2 = r15.hasNext()     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0107
            java.lang.Object r2 = r15.next()     // Catch:{ all -> 0x0034 }
            com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean r2 = (com.transsion.videodetail.music.bean.MusicLikedRemoteItemBean) r2     // Catch:{ all -> 0x0034 }
            com.transsion.baselib.db.music.MusicLikedDbBean r2 = r14.q(r2)     // Catch:{ all -> 0x0034 }
            r1.add(r2)     // Catch:{ all -> 0x0034 }
            goto L_0x00f3
        L_0x0107:
            boolean r15 = r1.isEmpty()     // Catch:{ all -> 0x0034 }
            if (r15 != 0) goto L_0x0148
            oj.a r15 = r14.A()     // Catch:{ all -> 0x0034 }
            r0.L$0 = r1     // Catch:{ all -> 0x0034 }
            r0.label = r10     // Catch:{ all -> 0x0034 }
            java.lang.Object r15 = r15.b(r1, r0)     // Catch:{ all -> 0x0034 }
            if (r15 != r8) goto L_0x011c
            return r8
        L_0x011c:
            kx.a r15 = kx.a.f75619a     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = r14.t()     // Catch:{ all -> 0x0034 }
            int r1 = r1.size()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r3.<init>()     // Catch:{ all -> 0x0034 }
            r3.append(r2)     // Catch:{ all -> 0x0034 }
            java.lang.String r2 = " --> loadNetData() --> 数据库写入成功 --> size = "
            r3.append(r2)     // Catch:{ all -> 0x0034 }
            r3.append(r1)     // Catch:{ all -> 0x0034 }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x0034 }
            r15.a(r1)     // Catch:{ all -> 0x0034 }
            r0.L$0 = r13     // Catch:{ all -> 0x0034 }
            r0.label = r9     // Catch:{ all -> 0x0034 }
            java.lang.Object r15 = r14.H(r0)     // Catch:{ all -> 0x0034 }
            if (r15 != r8) goto L_0x0167
            return r8
        L_0x0148:
            kx.a r15 = kx.a.f75619a     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = r14.t()     // Catch:{ all -> 0x0034 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0034 }
            r1.<init>()     // Catch:{ all -> 0x0034 }
            r1.append(r0)     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = " --> loadNetData() --> 本地和服务端都没数据"
            r1.append(r0)     // Catch:{ all -> 0x0034 }
            java.lang.String r0 = r1.toString()     // Catch:{ all -> 0x0034 }
            r15.c(r0)     // Catch:{ all -> 0x0034 }
            androidx.lifecycle.b0 r15 = r14.f69838g     // Catch:{ all -> 0x0034 }
            r15.n(r13)     // Catch:{ all -> 0x0034 }
        L_0x0167:
            kotlin.Unit r15 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0034 }
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)     // Catch:{ all -> 0x0034 }
            goto L_0x0178
        L_0x016e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r15 = kotlin.ResultKt.a(r15)
            java.lang.Object r15 = kotlin.Result.m1constructorimpl(r15)
        L_0x0178:
            java.lang.Throwable r15 = kotlin.Result.m4exceptionOrNullimpl(r15)
            if (r15 != 0) goto L_0x017f
            goto L_0x01a5
        L_0x017f:
            kx.a r0 = kx.a.f75619a
            java.lang.String r1 = r14.t()
            java.lang.String r15 = r15.getMessage()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> loadNetData() --> 网络请求异常 --> "
            r2.append(r1)
            r2.append(r15)
            java.lang.String r15 = r2.toString()
            r0.b(r15)
            androidx.lifecycle.b0 r15 = r14.f69838g
            r15.n(r13)
        L_0x01a5:
            kotlin.Unit r15 = kotlin.Unit.f74408a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.videodetail.music.data.MusicLikedFragmentViewModel.I(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final a J() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public static final a K() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).t1();
    }

    private final MusicLikedDbBean q(MusicLikedRemoteItemBean musicLikedRemoteItemBean) {
        String str;
        int i11;
        long currentTimeMillis;
        String subjectId = musicLikedRemoteItemBean.getSubjectId();
        if (subjectId == null) {
            subjectId = "";
        }
        String str2 = subjectId;
        String title = musicLikedRemoteItemBean.getTitle();
        Cover cover = musicLikedRemoteItemBean.getCover();
        if (cover != null) {
            str = cover.getUrl();
        } else {
            str = null;
        }
        String str3 = str;
        String countryName = musicLikedRemoteItemBean.getCountryName();
        String genre = musicLikedRemoteItemBean.getGenre();
        String releaseDate = musicLikedRemoteItemBean.getReleaseDate();
        Integer durationSeconds = musicLikedRemoteItemBean.getDurationSeconds();
        if (durationSeconds != null) {
            i11 = durationSeconds.intValue();
        } else {
            i11 = 0;
        }
        int i12 = i11;
        String singerName = musicLikedRemoteItemBean.getSingerName();
        String singerAvatar = musicLikedRemoteItemBean.getSingerAvatar();
        Long likeTime = musicLikedRemoteItemBean.getLikeTime();
        if (likeTime != null) {
            currentTimeMillis = likeTime.longValue();
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return new MusicLikedDbBean(str2, title, str3, countryName, genre, releaseDate, i12, singerName, singerAvatar, "", currentTimeMillis);
    }

    /* access modifiers changed from: private */
    public final Object r(MusicLikedRemoteItemBean musicLikedRemoteItemBean, Continuation continuation) {
        if (musicLikedRemoteItemBean != null) {
            a A = A();
            String subjectId = musicLikedRemoteItemBean.getSubjectId();
            if (subjectId == null) {
                subjectId = "";
            }
            Object d11 = A.d(subjectId, continuation);
            if (d11 == IntrinsicsKt.f()) {
                return d11;
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final lj.c s() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).p1();
    }

    /* access modifiers changed from: private */
    public final String t() {
        String simpleName = MusicLikedFragmentViewModel.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    /* access modifiers changed from: private */
    public final lj.c u() {
        return (lj.c) this.f69835d.getValue();
    }

    /* access modifiers changed from: private */
    public final void x() {
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$getLocalMusicLiked$1(this, (Continuation<? super MusicLikedFragmentViewModel$getLocalMusicLiked$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final a z() {
        return (a) this.f69836e.getValue();
    }

    public final void B(String str, Function1 function1) {
        Intrinsics.h(function1, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$getMusicLikedEntity$1(this, str, function1, (Continuation<? super MusicLikedFragmentViewModel$getMusicLikedEntity$1>) null), 3, (Object) null);
    }

    public final LiveData C() {
        return this.f69838g;
    }

    public final void E(String str, Function1 function1) {
        Intrinsics.h(function1, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$isDownload$1(this, str, function1, (Continuation<? super MusicLikedFragmentViewModel$isDownload$1>) null), 3, (Object) null);
    }

    public final void F(String str, Function1 function1) {
        Intrinsics.h(function1, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$isLiked$1(this, str, function1, (Continuation<? super MusicLikedFragmentViewModel$isLiked$1>) null), 3, (Object) null);
    }

    public final void G(String str, LikeListActionEnum likeListActionEnum) {
        Intrinsics.h(likeListActionEnum, EventConstants.KEY_ACTION);
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$likedMusic$1(str, likeListActionEnum, this, (Continuation<? super MusicLikedFragmentViewModel$likedMusic$1>) null), 3, (Object) null);
    }

    public final void p(Subject subject) {
        Intrinsics.h(subject, "subject");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$clickLikedMusic$1(subject, this, (Continuation<? super MusicLikedFragmentViewModel$clickLikedMusic$1>) null), 3, (Object) null);
    }

    public final void v(String str, Function1 function1) {
        Intrinsics.h(function1, "callback");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$getDownloadEntity$1(this, str, function1, (Continuation<? super MusicLikedFragmentViewModel$getDownloadEntity$1>) null), 3, (Object) null);
    }

    public final LiveData w() {
        return this.f69837f;
    }

    public final void y(String str) {
        Intrinsics.h(str, "from");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new MusicLikedFragmentViewModel$getMusicLiked$1(this, str, (Continuation<? super MusicLikedFragmentViewModel$getMusicLiked$1>) null), 3, (Object) null);
    }
}
