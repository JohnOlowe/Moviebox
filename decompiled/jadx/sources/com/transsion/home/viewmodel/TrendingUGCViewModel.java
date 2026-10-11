package com.transsion.home.viewmodel;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.b;
import androidx.lifecycle.b0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import aq.h;
import com.blankj.utilcode.util.o;
import com.google.gson.Gson;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.net.LaunchWithErrorHandlerKt;
import com.transsion.home.adapter.trending.adapter.SportLiveAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.DisplayMeta;
import com.transsion.home.bean.FeedsLayoutType;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.LiveListItem;
import com.transsion.home.bean.MainOperateData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.viewmodel.preload.PreloadTrendingBuiltInHelper;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import nh.m;
import ol.e;
import zg.c;

/* compiled from: source */
public final class TrendingUGCViewModel extends b {

    /* renamed from: l  reason: collision with root package name */
    public static final a f54911l = new a((DefaultConstructorMarker) null);

    /* renamed from: m  reason: collision with root package name */
    public static final int f54912m = 8;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static TrendingUGCViewModel f54913n;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f54914b = "1";
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f54915c = 14;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f54916d;

    /* renamed from: e  reason: collision with root package name */
    private List f54917e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f54918f = LazyKt.b(new o());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f54919g = LazyKt.b(new p());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f54920h = LazyKt.b(new q());

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f54921i = LazyKt.b(new r());

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f54922j = LazyKt.b(new s());

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f54923k = LazyKt.b(new t());

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TrendingUGCViewModel a(Application application) {
            Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
            if (TrendingUGCViewModel.f54913n == null) {
                TrendingUGCViewModel.f54913n = (TrendingUGCViewModel) v0.a.f11015e.a(application).create(TrendingUGCViewModel.class);
            }
            return TrendingUGCViewModel.f54913n;
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TrendingUGCViewModel(Application application) {
        super(application);
        Intrinsics.h(application, MimeTypes.BASE_TYPE_APPLICATION);
    }

    /* access modifiers changed from: private */
    public final e C() {
        return (e) this.f54921i.getValue();
    }

    /* access modifiers changed from: private */
    public final void F(MainOperateData mainOperateData) {
        List<OperateItem> items;
        List list;
        int i11;
        int i12;
        boolean z10;
        boolean z11;
        boolean z12;
        int i13;
        int i14;
        List<BannerData> banners;
        int i15;
        List<BannerData> banners2;
        int i16;
        ArrayList arrayList;
        List I0;
        MainOperateData mainOperateData2 = mainOperateData;
        if (mainOperateData2 == null || (items = mainOperateData.getItems()) == null) {
            return;
        }
        List<OperateItem> items2 = mainOperateData.getItems();
        if (items2 == null || (I0 = CollectionsKt.I0(items2, new TrendingUGCViewModel$handlerOperateData$$inlined$sortedBy$1())) == null) {
            list = null;
        } else {
            list = CollectionsKt.U0(I0);
        }
        mainOperateData2.setItems(list);
        ArrayList<OperateItem> arrayList2 = new ArrayList<>();
        for (OperateItem operateItem : items) {
            if (Intrinsics.c(operateItem.getType(), PostItemType.SPORT_LIVE.getValue())) {
                List<LiveListItem> liveList = operateItem.getLiveList();
                if (liveList != null) {
                    arrayList = new ArrayList();
                    for (Object next : liveList) {
                        if (!Intrinsics.c(((LiveListItem) next).getStatus(), SportLiveAdapter.P)) {
                            arrayList.add(next);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                    }
                }
            } else if (Intrinsics.c(operateItem.getType(), PostItemType.UGC_MOVIE_RANK.getValue())) {
                List<UGCContent> contentList = operateItem.getContentList();
                if (contentList != null) {
                    i16 = contentList.size();
                } else {
                    i16 = 0;
                }
                if (i16 < 3) {
                }
            } else if (Intrinsics.c(operateItem.getType(), PostItemType.CUSTOM_DATA.getValue())) {
                BannerBean banner = operateItem.getBanner();
                if (banner == null || (banners2 = banner.getBanners()) == null) {
                    i15 = 0;
                } else {
                    i15 = banners2.size();
                }
                if (i15 < 3) {
                }
            } else if (Intrinsics.c(operateItem.getType(), PostItemType.UGC_BANNER.getValue())) {
                BannerBean banner2 = operateItem.getBanner();
                if (banner2 == null || (banners = banner2.getBanners()) == null) {
                    i14 = 0;
                } else {
                    i14 = banners.size();
                }
                if (i14 == 0) {
                }
            }
            arrayList2.add(operateItem);
        }
        Integer groupPos = mainOperateData.getGroupPos();
        if (groupPos != null) {
            i11 = groupPos.intValue();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            h.f50200a.m(true);
            Integer groupPos2 = mainOperateData.getGroupPos();
            if (groupPos2 != null) {
                i13 = groupPos2.intValue();
            } else {
                i13 = 0;
            }
            if (i13 >= items.size()) {
                arrayList2.add(new OperateItem((String) null, PostItemType.ROOM.getValue(), (Integer) null, (String) null, "TrendingRoom", (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483629, (DefaultConstructorMarker) null));
            } else {
                arrayList2.add(i13, new OperateItem((String) null, PostItemType.ROOM.getValue(), (Integer) null, (String) null, "TrendingRoom", (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483629, (DefaultConstructorMarker) null));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (OperateItem operateItem2 : arrayList2) {
            String type = operateItem2.getType();
            PostItemType postItemType = PostItemType.UGC_SUBJECT_LIST;
            if (!Intrinsics.c(type, postItemType.getValue()) || !Intrinsics.c(operateItem2.getStyleTemplate(), com.transsion.home.adapter.operateUGC.b.M)) {
                if (Intrinsics.c(operateItem2.getType(), postItemType.getValue()) && Intrinsics.c(operateItem2.getStyleTemplate(), com.transsion.home.adapter.operateUGC.b.N)) {
                    operateItem2.setType(PostItemType.UGC_PORTRAIT_GRID.getValue());
                }
                arrayList3.add(operateItem2);
            } else {
                List<UGCContent> contentList2 = operateItem2.getContentList();
                if (contentList2 != null) {
                    i12 = contentList2.size();
                } else {
                    i12 = 0;
                }
                if (i12 % 2 == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                String title = operateItem2.getTitle();
                if (title == null || title.length() == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    arrayList3.add(new OperateItem(operateItem2.getTitle(), PostItemType.FEEDS_TITLE.getValue(), (Integer) null, operateItem2.getDeepLink(), (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483636, (DefaultConstructorMarker) null));
                }
                List<UGCContent> contentList3 = operateItem2.getContentList();
                if (contentList3 != null) {
                    int i17 = 0;
                    for (Object next2 : contentList3) {
                        int i18 = i17 + 1;
                        if (i17 < 0) {
                            CollectionsKt.u();
                        }
                        UGCContent uGCContent = (UGCContent) next2;
                        if (i17 == 0) {
                            OperateItem operateItem3 = r7;
                            OperateItem operateItem4 = new OperateItem((String) null, PostItemType.TRENDING_FEES_BIG.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, uGCContent.getVideo(), (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, operateItem2, (HomePreferencesConfig) null, (TvChannelItem) null, 1877999613, (DefaultConstructorMarker) null);
                            arrayList3.add(operateItem3);
                        } else {
                            if (z10) {
                                List<UGCContent> contentList4 = operateItem2.getContentList();
                                if (contentList4 == null || i17 != contentList4.size() - 1) {
                                    z12 = false;
                                } else {
                                    z12 = true;
                                }
                                if (z12) {
                                }
                            }
                            arrayList3.add(new OperateItem((String) null, PostItemType.TRENDING_FEES_GRID.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, uGCContent.getVideo(), (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, operateItem2, (HomePreferencesConfig) null, (TvChannelItem) null, 1877999613, (DefaultConstructorMarker) null));
                        }
                        i17 = i18;
                    }
                }
                arrayList3.add(new OperateItem((String) null, PostItemType.TRENDING_MARGIN.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null));
            }
        }
        if (y().f() == null && !m.f34545a.e()) {
            int x10 = x(arrayList3);
            if (x10 >= 0 && x10 < arrayList3.size()) {
                arrayList3.add(x10, new OperateItem((String) null, PostItemType.NO_NETWORK.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483645, (DefaultConstructorMarker) null));
            }
        }
        if (mainOperateData.getTrendingTitle() != null) {
            arrayList3.add(new OperateItem(mainOperateData.getTrendingTitle(), PostItemType.FEEDS_TITLE.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483644, (DefaultConstructorMarker) null));
        }
        mainOperateData2.setItems(arrayList3);
    }

    /* access modifiers changed from: private */
    public static final b0 G() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final b0 H() {
        return new b0();
    }

    private final void K() {
        LaunchWithErrorHandlerKt.b(this, new TrendingUGCViewModel$requestOperateData$1(this, (Continuation<? super TrendingUGCViewModel$requestOperateData$1>) null), new TrendingUGCViewModel$requestOperateData$2(this, (Continuation<? super TrendingUGCViewModel$requestOperateData$2>) null));
    }

    /* access modifiers changed from: private */
    public static final b0 L() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public final void M(MainOperateData mainOperateData) {
        List<OperateItem> items;
        if (mainOperateData != null && (items = mainOperateData.getItems()) != null && (!items.isEmpty())) {
            String json = new Gson().toJson((Object) mainOperateData);
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            bVar.b().putString("trending_operating_version", mainOperateData.getVersion());
            bVar.b().putString("trending_operating_data", json);
        }
    }

    /* access modifiers changed from: private */
    public static final e O() {
        return (e) c.f2522e.a().h(e.class);
    }

    /* access modifiers changed from: private */
    public static final b0 P() {
        return new b0();
    }

    /* access modifiers changed from: private */
    public static final PreloadTrendingBuiltInHelper s() {
        return new PreloadTrendingBuiltInHelper();
    }

    /* access modifiers changed from: private */
    public final List t(List list) {
        UGCVideo uGCVideo;
        String str;
        String str2;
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
                    DisplayMeta displayMeta2 = trendingRespItem.getDisplayMeta();
                    if (displayMeta2 != null) {
                        str2 = displayMeta2.getLayoutType();
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.c(str2, FeedsLayoutType.HALF.getValue())) {
                        String value2 = PostItemType.TRENDING_FEES_GRID.getValue();
                        UGCContent content3 = trendingRespItem.getContent();
                        if (content3 != null) {
                            uGCVideo2 = content3.getVideo();
                        }
                        arrayList.add(new OperateItem((String) null, value2, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, uGCVideo2, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2146435069, (DefaultConstructorMarker) null));
                    }
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final Unit v(TrendingUGCViewModel trendingUGCViewModel) {
        String string = rl.e.f63050a.b().getString("trending_room_entrance_cache_v2", "");
        if (string == null || string.length() == 0) {
            lg.a.f27369a.c("TrendingUGCFragment", "fetchGroupInfo failed without cache", true);
        } else {
            trendingUGCViewModel.B().n((RoomEntranceResponse) o.d(string, RoomEntranceResponse.class));
            lg.a.f27369a.c("TrendingUGCFragment", "fetchGroupInfo use cache", true);
        }
        return Unit.f74408a;
    }

    private final PreloadTrendingBuiltInHelper w() {
        return (PreloadTrendingBuiltInHelper) this.f54923k.getValue();
    }

    public final void A(Context context) {
        Integer num;
        Intrinsics.h(context, "context");
        String string = com.transsion.baselib.report.launch.b.f1681a.b().getString("trending_operating_data", "");
        if (string == null || string.length() == 0) {
            string = w().g(context);
        }
        if (string != null) {
            try {
                if (string.length() != 0) {
                    MainOperateData mainOperateData = (MainOperateData) o.d(string, MainOperateData.class);
                    if (mainOperateData != null) {
                        a.C0299a aVar = lg.a.f27369a;
                        List<OperateItem> items = mainOperateData.getItems();
                        if (items != null) {
                            num = Integer.valueOf(items.size());
                        } else {
                            num = null;
                        }
                        aVar.c("PreloadTrending", "load operating cache size=" + num + "}", true);
                        F(mainOperateData);
                        y().n(mainOperateData);
                    }
                    K();
                }
            } catch (Exception e11) {
                a.C0299a aVar2 = lg.a.f27369a;
                String message = e11.getMessage();
                aVar2.c("PreloadTrending", "exception when from json " + message, true);
            }
        }
        lg.a.f27369a.c("PreloadTrending", "preloadOperatingCache json is null", true);
        K();
    }

    public final b0 B() {
        return (b0) this.f54922j.getValue();
    }

    public final List D() {
        return this.f54917e;
    }

    public final b0 E() {
        return (b0) this.f54920h.getValue();
    }

    public final void I() {
        this.f54914b = "1";
        this.f54915c = 14;
        K();
    }

    public final void J() {
        String str;
        if (!this.f54916d) {
            this.f54916d = true;
            TrendingRequestEntity trendingRequestEntity = new TrendingRequestEntity();
            trendingRequestEntity.setPage(this.f54914b);
            trendingRequestEntity.setPerPage(this.f54915c);
            trendingRequestEntity.setSessionId(yg.b.f27678a.h());
            Uri c11 = com.transsion.baselib.report.h.f52571a.c();
            if (c11 == null || (str = c11.toString()) == null) {
                str = "";
            }
            trendingRequestEntity.setDeepLink(str);
            trendingRequestEntity.setLatest_events(new wj.a(wj.b.f64003a.e()));
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new TrendingUGCViewModel$requestFeedsList$1(trendingRequestEntity, this, (Continuation<? super TrendingUGCViewModel$requestFeedsList$1>) null), 2, (Object) null);
        }
    }

    public final void N(List list) {
        this.f54917e = list;
    }

    public final void u(boolean z10) {
        u uVar = new u(this);
        if (z10) {
            uVar.invoke();
        } else {
            t1 unused = k.d(u0.a(this), y0.b(), (CoroutineStart) null, new TrendingUGCViewModel$fetchGroupInfo$1(this, uVar, (Continuation<? super TrendingUGCViewModel$fetchGroupInfo$1>) null), 2, (Object) null);
        }
    }

    public final int x(List list) {
        String str;
        Intrinsics.h(list, "operateItems");
        OperateItem operateItem = (OperateItem) CollectionsKt.l0(list, 0);
        if (operateItem != null) {
            str = operateItem.getType();
        } else {
            str = null;
        }
        if (Intrinsics.c(str, PostItemType.TRENDING_FEES_GRID.getValue())) {
            return 2;
        }
        return 1;
    }

    public final b0 y() {
        return (b0) this.f54919g.getValue();
    }

    public final b0 z() {
        return (b0) this.f54918f.getValue();
    }
}
