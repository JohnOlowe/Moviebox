package com.transsion.home.tv;

import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.cloud.tmc.integration.params.TmcStartParams;
import com.transsion.home.tv.bean.Pager;
import com.transsion.home.tv.bean.StreamItem;
import com.transsion.home.tv.bean.TvChannelItem;
import com.transsion.home.tv.bean.TvChannelListDataBean;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import sg.d;

/* compiled from: source */
public final class g extends t0 {

    /* renamed from: f  reason: collision with root package name */
    public static final a f54769f = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public static final int f54770g = 8;

    /* renamed from: a  reason: collision with root package name */
    private final b0 f54771a = new b0();

    /* renamed from: b  reason: collision with root package name */
    private final b0 f54772b = new b0();

    /* renamed from: c  reason: collision with root package name */
    private boolean f54773c = true;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public String f54774d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f54775e = LazyKt.b(new f());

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
        final /* synthetic */ g f54776d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ String f54777e;

        b(g gVar, String str) {
            this.f54776d = gVar;
            this.f54777e = str;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TvLiveDetailViewModel", "fetchChannelList failed code=" + str + " msg=" + str2, true);
            this.f54776d.f().q((Object) null);
        }

        /* renamed from: e */
        public void c(TvChannelListDataBean tvChannelListDataBean) {
            boolean z10;
            String str;
            Integer num;
            Pager pager;
            List<TvChannelItem> items;
            Pager pager2;
            Pager pager3;
            g gVar = this.f54776d;
            if (tvChannelListDataBean == null || (pager3 = tvChannelListDataBean.getPager()) == null) {
                z10 = false;
            } else {
                z10 = Intrinsics.c(pager3.getHasMore(), Boolean.TRUE);
            }
            Boolean bool = null;
            if (!z10 || (pager2 = tvChannelListDataBean.getPager()) == null) {
                str = null;
            } else {
                str = pager2.getNextPage();
            }
            gVar.f54774d = str;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f54777e;
            if (tvChannelListDataBean == null || (items = tvChannelListDataBean.getItems()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(items.size());
            }
            if (!(tvChannelListDataBean == null || (pager = tvChannelListDataBean.getPager()) == null)) {
                bool = pager.getHasMore();
            }
            aVar.c("TvLiveDetailViewModel", "fetchChannelList success page=" + str2 + " size=" + num + " hasMore=" + bool, false);
            this.f54776d.f().q(tvChannelListDataBean);
        }
    }

    /* compiled from: source */
    public static final class c extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ String f54778d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ g f54779e;

        c(String str, g gVar) {
            this.f54778d = str;
            this.f54779e = gVar;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            aVar.i("TvLiveDetailViewModel", "loadChannelDetail failed code=" + str + " msg=" + str2, true);
            this.f54779e.e().q((Object) null);
        }

        /* renamed from: e */
        public void c(TvChannelItem tvChannelItem) {
            String str;
            List<StreamItem> streams;
            StreamItem streamItem;
            a.C0299a aVar = lg.a.f27369a;
            String str2 = this.f54778d;
            if (tvChannelItem == null || (streams = tvChannelItem.getStreams()) == null || (streamItem = (StreamItem) CollectionsKt.k0(streams)) == null) {
                str = null;
            } else {
                str = streamItem.getUrl();
            }
            aVar.c("TvLiveDetailViewModel", "loadChannelDetail success channelId=" + str2 + " url=" + str, false);
            this.f54779e.e().q(tvChannelItem);
        }
    }

    private final void d(String str, String str2) {
        g().d(str2, 20, str).f(d.f27513a.c()).subscribe(new b(this, str2));
    }

    private final ql.a g() {
        return (ql.a) this.f54775e.getValue();
    }

    /* access modifiers changed from: private */
    public static final ql.a m() {
        return (ql.a) zg.c.f2522e.a().h(ql.a.class);
    }

    public final b0 e() {
        return this.f54771a;
    }

    public final b0 f() {
        return this.f54772b;
    }

    public final boolean h() {
        boolean z10;
        String str = this.f54774d;
        if (str == null || str.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }

    public final boolean i() {
        return this.f54773c;
    }

    public final void j(String str) {
        Intrinsics.h(str, TmcStartParams.KEY_CHANNEL_ID);
        g().b(str).f(d.f27513a.c()).subscribe(new c(str, this));
    }

    public final void k(String str) {
        Intrinsics.h(str, "countryCode");
        String str2 = this.f54774d;
        if (str2 == null || str2.length() == 0) {
            lg.a.f27369a.x("TvLiveDetailViewModel", "loadMoreChannelList: nextPage is null, stop", false);
            return;
        }
        this.f54773c = false;
        d(str, str2);
    }

    public final void l(String str) {
        Intrinsics.h(str, "countryCode");
        this.f54773c = true;
        this.f54774d = null;
        d(str, "1");
    }
}
