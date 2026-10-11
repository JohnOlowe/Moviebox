package com.transsion.home.tv;

import android.app.Application;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.lifecycle.b0;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.google.gson.Gson;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.R$string;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.CustomData;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.RankingData;
import com.transsion.home.bean.RankingListData;
import com.transsion.home.bean.SingleImagePage;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.tv.bean.CountryDataBean;
import com.transsion.home.tv.bean.CountryItem;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.PendingRefreshResult;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import com.transsion.home.tv.bean.TvChannelLoadMoreResult;
import com.transsion.home.tv.bean.TvChannelRefreshResult;
import com.transsion.memberapi.MemberRemindData;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import rl.h;

/* compiled from: source */
public final class TVChannelHomeViewModel extends androidx.lifecycle.b {

    /* renamed from: p  reason: collision with root package name */
    public static final a f54634p = new a((DefaultConstructorMarker) null);

    /* renamed from: q  reason: collision with root package name */
    public static final int f54635q = 8;

    /* renamed from: b  reason: collision with root package name */
    private final b0 f54636b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private final b0 f54637c = new b0();

    /* renamed from: d  reason: collision with root package name */
    private final b0 f54638d = new b0();

    /* renamed from: e  reason: collision with root package name */
    private final b0 f54639e = new b0();

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f54640f = LazyKt.b(new a());

    /* renamed from: g  reason: collision with root package name */
    private final Gson f54641g = new Gson();

    /* renamed from: h  reason: collision with root package name */
    private String f54642h = "";
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public Pager f54643i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f54644j = true;

    /* renamed from: k  reason: collision with root package name */
    private long f54645k;

    /* renamed from: l  reason: collision with root package name */
    private PendingRefreshResult f54646l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f54647m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f54648n;

    /* renamed from: o  reason: collision with root package name */
    private final TVChannelHomeViewModel$localeChangedReceiver$1 f54649o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TVChannelHomeViewModel f54650d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ boolean f54651e;

        b(TVChannelHomeViewModel tVChannelHomeViewModel, boolean z10) {
            this.f54650d = tVChannelHomeViewModel;
            this.f54651e = z10;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TVChannelHomeViewModel", "loadCountryList failed code=" + str + " msg=" + str2, true);
            if (!this.f54651e) {
                this.f54650d.q().q((Object) null);
                this.f54650d.p().q((Object) null);
            }
        }

        /* renamed from: e */
        public void c(CountryDataBean countryDataBean) {
            List<CountryItem> list;
            CountryItem countryItem;
            String countryCode;
            if (countryDataBean == null || (list = countryDataBean.getItems()) == null) {
                list = CollectionsKt.l();
            }
            this.f54650d.m().q(list);
            if (this.f54651e) {
                lg.a.f27369a.c("TVChannelHomeViewModel", "loadCountryList success, country list updated, cache hit skip refresh", false);
                return;
            }
            String str = null;
            if (countryDataBean != null) {
                countryItem = countryDataBean.getCurrentCountry();
            } else {
                countryItem = null;
            }
            this.f54650d.q().q(countryItem);
            a.C0299a aVar = lg.a.f27369a;
            if (countryItem != null) {
                str = countryItem.getCountryName();
            }
            aVar.c("TVChannelHomeViewModel", "loadCountryList success, first=" + str, false);
            if (countryItem != null && (countryCode = countryItem.getCountryCode()) != null) {
                this.f54650d.y(countryCode);
            }
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TVChannelHomeViewModel f54652d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f54653e;

        c(TVChannelHomeViewModel tVChannelHomeViewModel, String str) {
            this.f54652d = tVChannelHomeViewModel;
            this.f54653e = str;
        }

        public void a(String str, String str2) {
            this.f54652d.f54648n = false;
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TVChannelHomeViewModel", "loadMore failed code=" + str + " msg=" + str2, true);
            this.f54652d.o().q((Object) null);
        }

        /* renamed from: e */
        public void c(TvChannelListDataBean tvChannelListDataBean) {
            Pager pager;
            List<TvChannelItem> list;
            this.f54652d.f54648n = false;
            TVChannelHomeViewModel tVChannelHomeViewModel = this.f54652d;
            Boolean bool = null;
            if (tvChannelListDataBean != null) {
                pager = tvChannelListDataBean.getPager();
            } else {
                pager = null;
            }
            tVChannelHomeViewModel.f54643i = pager;
            TVChannelHomeViewModel tVChannelHomeViewModel2 = this.f54652d;
            if (tvChannelListDataBean == null || (list = tvChannelListDataBean.getItems()) == null) {
                list = CollectionsKt.l();
            }
            List d11 = tVChannelHomeViewModel2.k(list, false);
            a.C0299a aVar = lg.a.f27369a;
            String str = this.f54653e;
            int size = d11.size();
            Pager e11 = this.f54652d.f54643i;
            if (e11 != null) {
                bool = e11.getHasMore();
            }
            aVar.c("TVChannelHomeViewModel", "loadMore success page=" + str + " size=" + size + " hasMore=" + bool, false);
            this.f54652d.o().q(new TvChannelLoadMoreResult(d11, this.f54652d.s()));
        }
    }

    /* compiled from: source */
    public static final class d extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TVChannelHomeViewModel f54654d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ long f54655e;

        d(TVChannelHomeViewModel tVChannelHomeViewModel, long j11) {
            this.f54654d = tVChannelHomeViewModel;
            this.f54655e = j11;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TVChannelHomeViewModel", "requestFirstPageChannels failed code=" + str + " msg=" + str2, true);
            this.f54654d.v(this.f54655e, (TvChannelListDataBean) null);
        }

        /* renamed from: e */
        public void c(TvChannelListDataBean tvChannelListDataBean) {
            this.f54654d.v(this.f54655e, tvChannelListDataBean);
        }
    }

    /* compiled from: source */
    public static final class e extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TVChannelHomeViewModel f54656d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ long f54657e;

        e(TVChannelHomeViewModel tVChannelHomeViewModel, long j11) {
            this.f54656d = tVChannelHomeViewModel;
            this.f54657e = j11;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TVChannelHomeViewModel", "requestOperateData failed code=" + str + " msg=" + str2, true);
            this.f54656d.w(this.f54657e, (SubOperateData) null);
        }

        /* JADX WARNING: type inference failed for: r2v0, types: [java.util.List] */
        /* JADX WARNING: type inference failed for: r0v4, types: [java.util.List] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* renamed from: e */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void c(com.transsion.home.bean.SubOperateData r9) {
            /*
                r8 = this;
                r0 = 0
                if (r9 == 0) goto L_0x001b
                java.util.List r1 = r9.getItems()
                if (r1 == 0) goto L_0x000f
                java.util.Collection r1 = (java.util.Collection) r1
                java.util.List r0 = kotlin.collections.CollectionsKt.U0(r1)
            L_0x000f:
                r2 = r0
                r6 = 14
                r7 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r1 = r9
                com.transsion.home.bean.SubOperateData r0 = com.transsion.home.bean.SubOperateData.copy$default(r1, r2, r3, r4, r5, r6, r7)
            L_0x001b:
                com.transsion.home.tv.TVChannelHomeViewModel r9 = r8.f54656d
                long r1 = r8.f54657e
                r9.w(r1, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.home.tv.TVChannelHomeViewModel.e.c(com.transsion.home.bean.SubOperateData):void");
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TVChannelHomeViewModel(Application application) {
        super(application);
        Intrinsics.h(application, "app");
        TVChannelHomeViewModel$localeChangedReceiver$1 tVChannelHomeViewModel$localeChangedReceiver$1 = new TVChannelHomeViewModel$localeChangedReceiver$1(this);
        this.f54649o = tVChannelHomeViewModel$localeChangedReceiver$1;
        String packageName = b().getPackageName();
        IntentFilter intentFilter = new IntentFilter(packageName + "_LOCALE_CHANGED_ACTION");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = b().registerReceiver(tVChannelHomeViewModel$localeChangedReceiver$1, intentFilter, 2);
        } else {
            b().registerReceiver(tVChannelHomeViewModel$localeChangedReceiver$1, intentFilter);
        }
    }

    private final void A(long j11, String str) {
        r().c(str).f(sg.d.f27513a.c()).subscribe(new e(this, j11));
    }

    /* access modifiers changed from: private */
    public static final ql.a C() {
        return (ql.a) zg.c.f2522e.a().h(ql.a.class);
    }

    private final void D(long j11) {
        PendingRefreshResult pendingRefreshResult;
        Pager pager;
        List<TvChannelItem> list;
        if (j11 == this.f54645k && (pendingRefreshResult = this.f54646l) != null && pendingRefreshResult.getChannelDone() && pendingRefreshResult.getOperateDone()) {
            this.f54647m = false;
            Boolean bool = null;
            if (pendingRefreshResult.getChannelFailed() || pendingRefreshResult.getChannelData() == null) {
                this.f54638d.q((Object) null);
                return;
            }
            TvChannelListDataBean channelData = pendingRefreshResult.getChannelData();
            if (channelData != null) {
                pager = channelData.getPager();
            } else {
                pager = null;
            }
            this.f54643i = pager;
            List l11 = l(pendingRefreshResult.getOperateData());
            TvChannelListDataBean channelData2 = pendingRefreshResult.getChannelData();
            if (channelData2 == null || (list = channelData2.getItems()) == null) {
                list = CollectionsKt.l();
            }
            List k11 = k(list, true);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(l11);
            arrayList.addAll(k11);
            a.C0299a aVar = lg.a.f27369a;
            int size = l11.size();
            int size2 = k11.size();
            Pager pager2 = this.f54643i;
            if (pager2 != null) {
                bool = pager2.getHasMore();
            }
            aVar.c("TVChannelHomeViewModel", "refresh merge success operate=" + size + " channels=" + size2 + " hasMore=" + bool, false);
            this.f54638d.q(new TvChannelRefreshResult(arrayList, s()));
        }
    }

    /* access modifiers changed from: private */
    public final List k(List list, boolean z10) {
        if (list.isEmpty()) {
            return CollectionsKt.l();
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            String string = b().getString(R$string.home_tv_all_channels);
            Intrinsics.g(string, "getString(...)");
            arrayList.add(new OperateItem(string, PostItemType.TV_CHANNEL_HEADER.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483644, (DefaultConstructorMarker) null));
        }
        Iterable<TvChannelItem> iterable = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(iterable, 10));
        for (TvChannelItem operateItem : iterable) {
            arrayList2.add(new OperateItem((String) null, PostItemType.TV_CHANNEL_ITEM.getValue(), (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, operateItem, 1073741821, (DefaultConstructorMarker) null));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private final List l(SubOperateData subOperateData) {
        List list;
        String str;
        String str2;
        List<OperateItem> items;
        List I0;
        if (subOperateData == null || (items = subOperateData.getItems()) == null || (I0 = CollectionsKt.I0(items, new TVChannelHomeViewModel$convertOperateDataToList$$inlined$sortedBy$1())) == null || (list = CollectionsKt.U0(I0)) == null) {
            list = new ArrayList();
        }
        String str3 = null;
        if (subOperateData != null) {
            str = subOperateData.getTrendingTitle();
        } else {
            str = null;
        }
        if (!(str == null || str.length() == 0)) {
            String value = PostItemType.FEEDS_TITLE.getValue();
            if (subOperateData != null) {
                str2 = subOperateData.getTrendingTitle();
            } else {
                str2 = null;
            }
            list.add(new OperateItem(str2, value, (Integer) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (BannerBean) null, (List) null, (List) null, (CustomData) null, (Subject) null, (SingleImagePage) null, (RankingData) null, (RankingListData) null, (List) null, (List) null, (List) null, (List) null, (UGCVideo) null, (List) null, (List) null, (String) null, (MemberRemindData) null, (BiddingNativeManager) null, (String) null, (String) null, (OperateItem) null, (HomePreferencesConfig) null, (TvChannelItem) null, 2147483644, (DefaultConstructorMarker) null));
        }
        if (subOperateData != null) {
            str3 = subOperateData.getOps();
        }
        h.c(list, str3);
        return list;
    }

    private final ql.a r() {
        return (ql.a) this.f54640f.getValue();
    }

    /* access modifiers changed from: private */
    public final void v(long j11, TvChannelListDataBean tvChannelListDataBean) {
        PendingRefreshResult pendingRefreshResult;
        if (j11 == this.f54645k && (pendingRefreshResult = this.f54646l) != null) {
            boolean z10 = true;
            pendingRefreshResult.setChannelDone(true);
            pendingRefreshResult.setChannelData(tvChannelListDataBean);
            if (tvChannelListDataBean != null) {
                z10 = false;
            }
            pendingRefreshResult.setChannelFailed(z10);
            D(j11);
        }
    }

    /* access modifiers changed from: private */
    public final void w(long j11, SubOperateData subOperateData) {
        PendingRefreshResult pendingRefreshResult;
        if (j11 == this.f54645k && (pendingRefreshResult = this.f54646l) != null) {
            pendingRefreshResult.setOperateDone(true);
            pendingRefreshResult.setOperateData(subOperateData);
            D(j11);
        }
    }

    /* access modifiers changed from: private */
    public final void y(String str) {
        if (!this.f54647m) {
            this.f54647m = true;
            this.f54642h = str;
            this.f54643i = null;
            this.f54644j = true;
            long j11 = this.f54645k + 1;
            this.f54645k = j11;
            this.f54646l = new PendingRefreshResult(str, false, false, false, (SubOperateData) null, (TvChannelListDataBean) null, 62, (DefaultConstructorMarker) null);
            A(j11, str);
            z(j11, str);
        }
    }

    private final void z(long j11, String str) {
        r().d("1", 10, str).f(sg.d.f27513a.c()).subscribe(new d(this, j11));
    }

    public final void B(CountryItem countryItem) {
        Intrinsics.h(countryItem, PlaceTypes.COUNTRY);
        this.f54636b.q(countryItem);
        rl.e.f63050a.b().putString("default_tv_country", this.f54641g.toJson((Object) countryItem));
        String countryCode = countryItem.getCountryCode();
        if (countryCode != null) {
            y(countryCode);
        }
    }

    public final b0 m() {
        return this.f54637c;
    }

    public final String n() {
        TvChannelListDataBean channelData;
        List<TvChannelItem> items;
        TvChannelItem tvChannelItem;
        PendingRefreshResult pendingRefreshResult = this.f54646l;
        if (pendingRefreshResult == null || (channelData = pendingRefreshResult.getChannelData()) == null || (items = channelData.getItems()) == null || (tvChannelItem = (TvChannelItem) CollectionsKt.k0(items)) == null) {
            return null;
        }
        return tvChannelItem.getChannelId();
    }

    public final b0 o() {
        return this.f54639e;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b().unregisterReceiver(this.f54649o);
    }

    public final b0 p() {
        return this.f54638d;
    }

    public final b0 q() {
        return this.f54636b;
    }

    public final boolean s() {
        Pager pager = this.f54643i;
        if (pager != null) {
            return Intrinsics.c(pager.getHasMore(), Boolean.TRUE);
        }
        return false;
    }

    public final void t() {
        boolean z10;
        String string = rl.e.f63050a.b().getString("default_tv_country", "");
        if (string == null || string.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z11 = !z10;
        if (!z10) {
            try {
                CountryItem countryItem = (CountryItem) this.f54641g.fromJson(string, CountryItem.class);
                if (countryItem != null) {
                    this.f54636b.q(countryItem);
                    lg.a.f27369a.c("TVChannelHomeViewModel", "loadCountryList use cache country=" + countryItem.getCountryName(), false);
                    String countryCode = countryItem.getCountryCode();
                    if (countryCode != null) {
                        y(countryCode);
                    }
                }
            } catch (Exception e11) {
                lg.a.f27369a.i("TVChannelHomeViewModel", "restore country from cache failed: " + e11.getMessage(), false);
            }
        }
        r().a().f(sg.d.f27513a.c()).subscribe(new b(this, z11));
    }

    public final void u() {
        String str;
        if (!this.f54647m && !this.f54648n) {
            Pager pager = this.f54643i;
            if (pager != null) {
                str = pager.getNextPage();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                lg.a.f27369a.x("TVChannelHomeViewModel", "loadMoreChannels: nextPage is null, ignore", false);
                return;
            }
            this.f54648n = true;
            this.f54644j = false;
            r().d(str, 10, this.f54642h).f(sg.d.f27513a.c()).subscribe(new c(this, str));
        }
    }

    public final void x() {
        if (this.f54642h.length() != 0 && !this.f54647m) {
            y(this.f54642h);
        }
    }
}
