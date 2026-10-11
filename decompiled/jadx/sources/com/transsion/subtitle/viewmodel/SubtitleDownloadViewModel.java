package com.transsion.subtitle.viewmodel;

import android.app.Application;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.i;
import com.transsion.web.api.WebConstants;
import iu.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lj.d1;
import zg.c;

/* compiled from: source */
public final class SubtitleDownloadViewModel extends t0 {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f67108a = LazyKt.b(new a());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f67109b = LazyKt.b(new b());

    /* renamed from: c  reason: collision with root package name */
    private final b0 f67110c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f67111d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f67112e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final b0 f67113f = new b0();

    /* renamed from: g  reason: collision with root package name */
    private final b0 f67114g = new b0();

    /* renamed from: h  reason: collision with root package name */
    private final b0 f67115h = new b0();

    /* renamed from: i  reason: collision with root package name */
    private final b0 f67116i = new b0();

    /* renamed from: j  reason: collision with root package name */
    private final b0 f67117j = new b0();

    /* renamed from: k  reason: collision with root package name */
    private final b0 f67118k = new b0();

    private final a p() {
        return (a) this.f67108a.getValue();
    }

    /* access modifiers changed from: private */
    public final d1 q() {
        return (d1) this.f67109b.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00e9  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(com.transsion.subtitle.fragment.i r18, java.lang.String r19, com.transsion.baselib.db.download.DownloadBean r20, java.lang.String r21, int r22, kotlin.coroutines.Continuation r23) {
        /*
            r17 = this;
            r12 = r21
            r0 = r23
            boolean r1 = r0 instanceof com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1
            if (r1 == 0) goto L_0x001a
            r1 = r0
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1 r1 = (com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x001a
            int r2 = r2 - r3
            r1.label = r2
            r13 = r17
        L_0x0018:
            r9 = r1
            goto L_0x0022
        L_0x001a:
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1 r1 = new com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromMovieBox$1
            r13 = r17
            r1.<init>(r13, r0)
            goto L_0x0018
        L_0x0022:
            java.lang.Object r0 = r9.result
            java.lang.Object r14 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r9.label
            java.lang.String r15 = "1"
            r11 = 1
            if (r1 == 0) goto L_0x0044
            if (r1 != r11) goto L_0x003c
            java.lang.Object r1 = r9.L$0
            java.lang.String r1 = (java.lang.String) r1
            kotlin.ResultKt.b(r0)
            r12 = r1
            r13 = r11
            goto L_0x00c3
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            kotlin.ResultKt.b(r0)
            if (r18 == 0) goto L_0x0053
            java.lang.String r0 = r18.b()
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0056
        L_0x0053:
            r13 = r11
            goto L_0x012c
        L_0x0056:
            lg.a$a r1 = lg.a.f27369a
            java.lang.String r0 = r18.b()
            int r2 = r18.a()
            int r3 = r18.c()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "222 searchFromMovieBox name:"
            r4.append(r5)
            r4.append(r0)
            java.lang.String r0 = ",ep:"
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = ",se:"
            r4.append(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r5 = 4
            r6 = 0
            java.lang.String r2 = "ORSubtitle_search"
            r4 = 0
            lg.a.C0299a.v(r1, r2, r3, r4, r5, r6)
            iu.a r0 = r17.p()
            java.lang.String r2 = r18.b()
            if (r20 == 0) goto L_0x00a0
            java.lang.String r1 = r20.getSubjectId()
            if (r1 != 0) goto L_0x009e
            goto L_0x00a0
        L_0x009e:
            r4 = r1
            goto L_0x00a3
        L_0x00a0:
            java.lang.String r1 = ""
            goto L_0x009e
        L_0x00a3:
            int r5 = r18.c()
            int r6 = r18.a()
            r9.L$0 = r12
            r9.label = r11
            r1 = 0
            r10 = 1
            r16 = 0
            r3 = r19
            r7 = r21
            r8 = r22
            r13 = r11
            r11 = r16
            java.lang.Object r0 = iu.a.C0816a.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r14) goto L_0x00c3
            return r14
        L_0x00c3:
            com.tn.lib.net.bean.BaseDto r0 = (com.tn.lib.net.bean.BaseDto) r0
            java.lang.String r1 = r0.getCode()
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 != 0) goto L_0x00e9
            com.transsion.subtitle.bean.SubtitleSearchListBean r0 = new com.transsion.subtitle.bean.SubtitleSearchListBean
            r7 = 12
            r8 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.setSearchType(r13)
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r12, r15)
            r0.setRefresh(r1)
            goto L_0x012b
        L_0x00e9:
            com.transsion.subtitle.helper.d r1 = com.transsion.subtitle.helper.d.f67038a
            java.lang.String r2 = r0.getReason()
            r1.j(r13, r2)
            java.lang.Object r1 = r0.getData()
            com.transsion.subtitle.bean.SubtitleSearchListBean r1 = (com.transsion.subtitle.bean.SubtitleSearchListBean) r1
            if (r1 == 0) goto L_0x0125
            r1.setSearchType(r13)
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r12, r15)
            r1.setRefresh(r2)
            java.util.List r1 = r1.getItems()
            if (r1 == 0) goto L_0x0125
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L_0x0110:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0125
            java.lang.Object r2 = r1.next()
            com.transsion.moviedetailapi.bean.SubtitleItem r2 = (com.transsion.moviedetailapi.bean.SubtitleItem) r2
            r3 = 2
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.d(r3)
            r2.setType(r3)
            goto L_0x0110
        L_0x0125:
            java.lang.Object r0 = r0.getData()
            com.transsion.subtitle.bean.SubtitleSearchListBean r0 = (com.transsion.subtitle.bean.SubtitleSearchListBean) r0
        L_0x012b:
            return r0
        L_0x012c:
            com.transsion.subtitle.bean.SubtitleSearchListBean r0 = new com.transsion.subtitle.bean.SubtitleSearchListBean
            r6 = 12
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.setSearchType(r13)
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r12, r15)
            r0.setRefresh(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel.r(com.transsion.subtitle.fragment.i, java.lang.String, com.transsion.baselib.db.download.DownloadBean, java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object s(com.transsion.baselib.db.download.DownloadBean r10, com.transsion.subtitle.fragment.i r11, java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1
            if (r0 == 0) goto L_0x0014
            r0 = r13
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1 r0 = (com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.label = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1 r0 = new com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel$searchFromOpenSubtitleNewApi$1
            r0.<init>(r9, r13)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r13 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r6.label
            r2 = 2
            r7 = 0
            r8 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 == r8) goto L_0x0038
            if (r1 != r2) goto L_0x0030
            kotlin.ResultKt.b(r13)
            goto L_0x00d8
        L_0x0030:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x0038:
            kotlin.ResultKt.b(r13)
            goto L_0x009f
        L_0x003d:
            kotlin.ResultKt.b(r13)
            lg.a$a r13 = lg.a.f27369a
            com.transsion.baselib.report.a r1 = com.transsion.baselib.report.a.f52567a
            java.lang.String r1 = r1.a()
            java.lang.String r3 = "searchFromOpenSubtitleNewApi -start"
            r13.c(r1, r3, r8)
            java.lang.String r13 = ""
            if (r10 == 0) goto L_0x00a2
            boolean r1 = r10.isSeries()
            if (r1 != r8) goto L_0x00a2
            com.transsion.subtitle.helper.d r1 = com.transsion.subtitle.helper.d.f67038a
            if (r11 == 0) goto L_0x0061
            java.lang.String r2 = r11.b()
            if (r2 != 0) goto L_0x006a
        L_0x0061:
            java.lang.String r10 = r10.getName()
            if (r10 != 0) goto L_0x0069
            r2 = r13
            goto L_0x006a
        L_0x0069:
            r2 = r10
        L_0x006a:
            java.lang.Object r10 = kotlin.collections.CollectionsKt.k0(r12)
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r10 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r10
            if (r10 == 0) goto L_0x007b
            java.lang.String r10 = r10.getLan()
            if (r10 != 0) goto L_0x0079
            goto L_0x007b
        L_0x0079:
            r3 = r10
            goto L_0x007c
        L_0x007b:
            r3 = r13
        L_0x007c:
            if (r11 == 0) goto L_0x0088
            int r10 = r11.c()
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r10)
            r4 = r10
            goto L_0x0089
        L_0x0088:
            r4 = r7
        L_0x0089:
            if (r11 == 0) goto L_0x0095
            int r10 = r11.a()
            java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.d(r10)
            r5 = r10
            goto L_0x0096
        L_0x0095:
            r5 = r7
        L_0x0096:
            r6.label = r8
            java.lang.Object r13 = r1.h(r2, r3, r4, r5, r6)
            if (r13 != r0) goto L_0x009f
            return r0
        L_0x009f:
            java.util.List r13 = (java.util.List) r13
            goto L_0x00da
        L_0x00a2:
            com.transsion.subtitle.helper.d r1 = com.transsion.subtitle.helper.d.f67038a
            if (r11 == 0) goto L_0x00af
            java.lang.String r11 = r11.b()
            if (r11 != 0) goto L_0x00ad
            goto L_0x00af
        L_0x00ad:
            r10 = r11
            goto L_0x00ba
        L_0x00af:
            if (r10 == 0) goto L_0x00b6
            java.lang.String r10 = r10.getName()
            goto L_0x00b7
        L_0x00b6:
            r10 = r7
        L_0x00b7:
            if (r10 != 0) goto L_0x00ba
            r10 = r13
        L_0x00ba:
            java.lang.Object r11 = kotlin.collections.CollectionsKt.k0(r12)
            com.transsion.baselib.db.download.SubtitleLanguageMapBean r11 = (com.transsion.baselib.db.download.SubtitleLanguageMapBean) r11
            if (r11 == 0) goto L_0x00cb
            java.lang.String r11 = r11.getLan()
            if (r11 != 0) goto L_0x00c9
            goto L_0x00cb
        L_0x00c9:
            r3 = r11
            goto L_0x00cc
        L_0x00cb:
            r3 = r13
        L_0x00cc:
            r6.label = r2
            r4 = 0
            r5 = 0
            r2 = r10
            java.lang.Object r13 = r1.h(r2, r3, r4, r5, r6)
            if (r13 != r0) goto L_0x00d8
            return r0
        L_0x00d8:
            java.util.List r13 = (java.util.List) r13
        L_0x00da:
            r10 = r13
            java.util.Collection r10 = (java.util.Collection) r10
            if (r10 == 0) goto L_0x0128
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x00e6
            goto L_0x0128
        L_0x00e6:
            lg.a$a r10 = lg.a.f27369a
            com.transsion.baselib.report.a r11 = com.transsion.baselib.report.a.f52567a
            java.lang.String r11 = r11.a()
            java.lang.String r12 = "searchFromOpenSubtitleNewApi -success"
            r10.c(r11, r12, r8)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.Iterator r10 = r13.iterator()
        L_0x00fe:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x0114
            java.lang.Object r11 = r10.next()
            com.transsion.subtitle.bean.OpenSubtitleData r11 = (com.transsion.subtitle.bean.OpenSubtitleData) r11
            com.transsion.moviedetailapi.bean.SubtitleItem r11 = r11.toSubtitleBean()
            if (r11 == 0) goto L_0x00fe
            r2.add(r11)
            goto L_0x00fe
        L_0x0114:
            com.transsion.subtitle.bean.SubtitleSearchListBean r10 = new com.transsion.subtitle.bean.SubtitleSearchListBean
            r5 = 12
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r0 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11 = 3
            r10.setSearchType(r11)
            r10.setRefresh(r8)
            return r10
        L_0x0128:
            lg.a$a r10 = lg.a.f27369a
            com.transsion.baselib.report.a r11 = com.transsion.baselib.report.a.f52567a
            java.lang.String r11 = r11.a()
            java.lang.String r12 = "searchFromOpenSubtitleNewApi -fail"
            r10.c(r11, r12, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel.s(com.transsion.baselib.db.download.DownloadBean, com.transsion.subtitle.fragment.i, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void u(SubtitleDownloadViewModel subtitleDownloadViewModel, i iVar, String str, List list, DownloadBean downloadBean, String str2, int i11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            str2 = "1";
        }
        String str3 = str2;
        if ((i12 & 32) != 0) {
            i11 = 20;
        }
        subtitleDownloadViewModel.t(iVar, str, list, downloadBean, str3, i11);
    }

    /* access modifiers changed from: private */
    public static final a v() {
        return (a) c.f2522e.a().h(a.class);
    }

    /* access modifiers changed from: private */
    public static final d1 w() {
        Application a11 = Utils.a();
        if (a11 != null) {
            return AppDatabase.f1616p.b(a11).A1();
        }
        return null;
    }

    public final void g(String str) {
        Intrinsics.h(str, "subtitleResId");
        t1 unused = k.d(u0.a(this), (CoroutineContext) null, (CoroutineStart) null, new SubtitleDownloadViewModel$getDownloadedList$1(str, this, (Continuation<? super SubtitleDownloadViewModel$getDownloadedList$1>) null), 3, (Object) null);
    }

    public final b0 h() {
        return this.f67111d;
    }

    public final void i() {
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubtitleDownloadViewModel$getLanguageAllList$1(this, (Continuation<? super SubtitleDownloadViewModel$getLanguageAllList$1>) null), 3, (Object) null);
    }

    public final b0 j() {
        return this.f67113f;
    }

    public final void k(eu.a aVar) {
        Intrinsics.h(aVar, WebConstants.FIELD_ITEM);
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1(aVar, this, (Continuation<? super SubtitleDownloadViewModel$getOpenSubNewApiDownloadInfo$1>) null), 2, (Object) null);
    }

    public final b0 l() {
        return this.f67117j;
    }

    public final b0 m() {
        return this.f67118k;
    }

    public final b0 n() {
        return this.f67112e;
    }

    public final b0 o() {
        return this.f67116i;
    }

    public final void t(i iVar, String str, List list, DownloadBean downloadBean, String str2, int i11) {
        Intrinsics.h(str, "languages");
        Intrinsics.h(list, "languageList");
        String str3 = str2;
        Intrinsics.h(str3, "nextPage");
        n0 a11 = u0.a(this);
        i0 b11 = y0.b();
        DownloadBean downloadBean2 = downloadBean;
        i iVar2 = iVar;
        t1 unused = k.d(a11, b11, (CoroutineStart) null, new SubtitleDownloadViewModel$searchSubtitleList$1(this, downloadBean2, iVar2, list, str, str3, i11, (Continuation<? super SubtitleDownloadViewModel$searchSubtitleList$1>) null), 2, (Object) null);
    }
}
