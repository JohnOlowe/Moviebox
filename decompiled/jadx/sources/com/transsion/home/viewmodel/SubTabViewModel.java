package com.transsion.home.viewmodel;

import ak.g;
import ak.o;
import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.report.h;
import com.transsion.edcation.CourseManager;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.FeedsLayoutType;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.bean.TrendingRespItemType;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ol.e;
import zg.c;

/* compiled from: source */
public final class SubTabViewModel extends b {

    /* renamed from: h  reason: collision with root package name */
    public static final a f54903h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f54904i = 8;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f54905b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f54906c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f54907d = LazyKt.b(new n());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final e f54908e = ((e) c.f2522e.a().h(e.class));
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f54909f = 1;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f54910g = g.f50097a.b();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubTabViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final List l(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TrendingRespItem trendingRespItem = (TrendingRespItem) it.next();
            Integer type = trendingRespItem.getType();
            int value = TrendingRespItemType.SUBJECT.getValue();
            if (!(type == null || type.intValue() != value || trendingRespItem.getSubject() == null)) {
                OperateItem operateItem = new OperateItem((String) null, PostItemType.SUBJECT.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                operateItem.setFeedsSubject(trendingRespItem.getSubject());
                arrayList.add(operateItem);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final List m(List list) {
        UGCVideo uGCVideo;
        String str;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TrendingRespItem trendingRespItem = (TrendingRespItem) it.next();
            UGCContent content = trendingRespItem.getContent();
            UGCVideo uGCVideo2 = null;
            if (content != null) {
                uGCVideo = content.getVideo();
            } else {
                uGCVideo = null;
            }
            if (uGCVideo != null) {
                DisplayMeta displayMeta = trendingRespItem.getDisplayMeta();
                if (displayMeta != null) {
                    str = displayMeta.getLayoutType();
                } else {
                    str = null;
                }
                if (Intrinsics.c(str, FeedsLayoutType.FULL.getValue())) {
                    String value = PostItemType.TRENDING_FEES_BIG.getValue();
                    UGCContent content2 = trendingRespItem.getContent();
                    if (content2 != null) {
                        uGCVideo2 = content2.getVideo();
                    }
                    arrayList.add(new OperateItem((String) null, value, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, uGCVideo2, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2146435069, (DefaultConstructorMarker) null));
                } else {
                    String value2 = PostItemType.TRENDING_FEES_GRID.getValue();
                    UGCContent content3 = trendingRespItem.getContent();
                    if (content3 != null) {
                        uGCVideo2 = content3.getVideo();
                    }
                    arrayList.add(new OperateItem((String) null, value2, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, uGCVideo2, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2146435069, (DefaultConstructorMarker) null));
                }
            }
        }
        return arrayList;
    }

    private final String o(String str, int i11) {
        return str + "_" + i11;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x002f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object r(int r16, java.lang.String r17, kotlin.coroutines.Continuation r18) {
        /*
            r15 = this;
            r0 = r15
            r9 = r16
            r1 = r18
            boolean r2 = r1 instanceof com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1
            if (r2 == 0) goto L_0x0019
            r2 = r1
            com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1 r2 = (com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
        L_0x0017:
            r6 = r2
            goto L_0x001f
        L_0x0019:
            com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1 r2 = new com.transsion.home.viewmodel.SubTabViewModel$getSubOperation$1
            r2.<init>(r15, r1)
            goto L_0x0017
        L_0x001f:
            java.lang.Object r1 = r6.result
            java.lang.Object r10 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r6.label
            java.lang.String r11 = ""
            java.lang.String r12 = "sub_operation_version_prefix"
            r3 = 2
            r13 = 1
            if (r2 == 0) goto L_0x004f
            if (r2 == r13) goto L_0x0045
            if (r2 != r3) goto L_0x003d
            int r2 = r6.I$0
            java.lang.Object r3 = r6.L$0
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.b(r1)
            goto L_0x009a
        L_0x003d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0045:
            int r2 = r6.I$0
            java.lang.Object r3 = r6.L$0
            java.lang.String r3 = (java.lang.String) r3
            kotlin.ResultKt.b(r1)
            goto L_0x007d
        L_0x004f:
            kotlin.ResultKt.b(r1)
            rl.e r1 = rl.e.f63050a
            com.tencent.mmkv.MMKV r1 = r1.b()
            java.lang.String r2 = r15.o(r12, r9)
            java.lang.String r14 = r1.getString(r2, r11)
            boolean r1 = r0.f54910g
            if (r1 == 0) goto L_0x0080
            ol.e r1 = r0.f54908e
            r6.L$0 = r14
            r6.I$0 = r9
            r6.label = r13
            r2 = 0
            r7 = 1
            r8 = 0
            r3 = r16
            r4 = r14
            r5 = r17
            java.lang.Object r1 = ol.e.a.f(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r1 != r10) goto L_0x007b
            return r10
        L_0x007b:
            r2 = r9
            r3 = r14
        L_0x007d:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1
            goto L_0x009c
        L_0x0080:
            ol.e r1 = r0.f54908e
            r6.L$0 = r14
            r6.I$0 = r9
            r6.label = r3
            r2 = 0
            r7 = 1
            r8 = 0
            r3 = r16
            r4 = r14
            r5 = r6
            r6 = r7
            r7 = r8
            java.lang.Object r1 = ol.e.a.d(r1, r2, r3, r4, r5, r6, r7)
            if (r1 != r10) goto L_0x0098
            return r10
        L_0x0098:
            r2 = r9
            r3 = r14
        L_0x009a:
            com.tn.lib.net.bean.BaseDto r1 = (com.tn.lib.net.bean.BaseDto) r1
        L_0x009c:
            java.lang.String r4 = "sub_operation_prefix"
            if (r3 == 0) goto L_0x00e7
            int r3 = r3.length()
            if (r3 != 0) goto L_0x00a7
            goto L_0x00e7
        L_0x00a7:
            java.lang.Object r3 = r1.getData()
            com.transsion.home.bean.SubOperateData r3 = (com.transsion.home.bean.SubOperateData) r3
            if (r3 == 0) goto L_0x00e7
            java.util.List r3 = r3.getItems()
            if (r3 == 0) goto L_0x00e7
            boolean r3 = r3.isEmpty()
            if (r3 != r13) goto L_0x00e7
            java.lang.Object r3 = r1.getData()
            com.transsion.home.bean.SubOperateData r3 = (com.transsion.home.bean.SubOperateData) r3
            if (r3 == 0) goto L_0x00e7
            java.lang.String r3 = r3.getVersion()
            if (r3 == 0) goto L_0x00e7
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x00e7
            rl.e r3 = rl.e.f63050a
            com.tencent.mmkv.MMKV r3 = r3.b()
            java.lang.String r2 = r15.o(r4, r2)
            java.lang.String r2 = r3.getString(r2, r11)
            java.lang.Class<com.transsion.home.bean.SubOperateData> r3 = com.transsion.home.bean.SubOperateData.class
            java.lang.Object r2 = com.blankj.utilcode.util.o.d(r2, r3)
            r1.setData(r2)
            goto L_0x0131
        L_0x00e7:
            java.lang.Object r3 = r1.getData()
            com.transsion.home.bean.SubOperateData r3 = (com.transsion.home.bean.SubOperateData) r3
            if (r3 == 0) goto L_0x0131
            java.util.List r3 = r3.getItems()
            if (r3 == 0) goto L_0x0131
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r3 = r3 ^ r13
            if (r3 != r13) goto L_0x0131
            com.google.gson.Gson r3 = new com.google.gson.Gson
            r3.<init>()
            java.lang.Object r5 = r1.getData()
            java.lang.String r3 = r3.toJson((java.lang.Object) r5)
            rl.e r5 = rl.e.f63050a
            com.tencent.mmkv.MMKV r6 = r5.b()
            java.lang.String r4 = r15.o(r4, r2)
            r6.putString(r4, r3)
            com.tencent.mmkv.MMKV r3 = r5.b()
            java.lang.String r2 = r15.o(r12, r2)
            java.lang.Object r4 = r1.getData()
            com.transsion.home.bean.SubOperateData r4 = (com.transsion.home.bean.SubOperateData) r4
            if (r4 == 0) goto L_0x012d
            java.lang.String r4 = r4.getVersion()
            goto L_0x012e
        L_0x012d:
            r4 = 0
        L_0x012e:
            r3.putString(r2, r4)
        L_0x0131:
            java.lang.Object r1 = r1.getData()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.viewmodel.SubTabViewModel.r(int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final void u(SubOperateData subOperateData) {
        List<OperateItem> items;
        if (subOperateData != null && (items = subOperateData.getItems()) != null) {
            for (OperateItem operateItem : items) {
                if (Intrinsics.c(operateItem.getType(), PostItemType.UGC_SUBJECT_LIST.getValue()) && Intrinsics.c(operateItem.getStyleTemplate(), com.transsion.home.adapter.operateUGC.b.O)) {
                    operateItem.setType(PostItemType.UGC_VERTICAL_OPT_LIST.getValue());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public final void v(int i11, SubOperateData subOperateData) {
        String str;
        List<OperateItem> items;
        List<OperateItem> items2;
        if (HomeTabId.Companion.h(Integer.valueOf(i11), true) && !o.f50104a.i()) {
            CourseManager.s(CourseManager.f53240a, (String) null, (String) null, 3, (Object) null);
            if (!(subOperateData == null || (items2 = subOperateData.getItems()) == null)) {
                OperateItem operateItem = r3;
                OperateItem operateItem2 = new OperateItem((String) null, PostItemType.MY_COURSE.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null);
                items2.add(1, operateItem);
            }
        }
        if (subOperateData != null) {
            str = subOperateData.getTrendingTitle();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0 && subOperateData != null && (items = subOperateData.getItems()) != null) {
            items.add(new OperateItem(subOperateData.getTrendingTitle(), PostItemType.FEEDS_TITLE.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483644, (DefaultConstructorMarker) null));
        }
    }

    /* access modifiers changed from: private */
    public static final b0 x() {
        return new b0();
    }

    public final void n(int i11, boolean z10, String str) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubTabViewModel$fetchOperateData$1(z10, this, objectRef, i11, str, (Continuation<? super SubTabViewModel$fetchOperateData$1>) null), 2, (Object) null);
    }

    public final b0 p() {
        return this.f54905b;
    }

    public final b0 q() {
        return this.f54906c;
    }

    public final b0 s() {
        return (b0) this.f54907d.getValue();
    }

    public final void t(int i11, String str, boolean z10) {
        int i12;
        String str2;
        if (z10) {
            this.f54909f = 1;
        }
        TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
        int i13 = this.f54909f;
        this.f54909f = i13 + 1;
        trendingRequestEntity.setPage(String.valueOf(i13));
        if (this.f54910g) {
            i12 = 14;
        } else {
            i12 = 12;
        }
        trendingRequestEntity.setPerPage(i12);
        trendingRequestEntity.setSessionId(yg.b.f27678a.h());
        Uri c11 = h.f52571a.c();
        if (c11 == null || (str2 = c11.toString()) == null) {
            str2 = "";
        }
        trendingRequestEntity.setDeepLink(str2);
        trendingRequestEntity.setLatest_events(new wj.a(wj.b.f64003a.e()));
        o oVar = o.f50104a;
        if (oVar.i()) {
            trendingRequestEntity.setGrade(oVar.e());
        }
        t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new SubTabViewModel$getTrendingList$1(trendingRequestEntity, this, str, i11, (Continuation<? super SubTabViewModel$getTrendingList$1>) null), 2, (Object) null);
    }

    public final void w(boolean z10) {
        this.f54910g = z10;
    }
}
