package com.transsion.ugcvideodetail.hepler;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.tn.lib.pager.PagerLayoutManager;
import com.transsion.baselib.report.l;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.f;

/* compiled from: source */
public final class b extends ch.a implements l.a {

    /* renamed from: k  reason: collision with root package name */
    public static final a f68455k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f68456a;

    /* renamed from: b  reason: collision with root package name */
    private final BaseProviderMultiAdapter f68457b;

    /* renamed from: c  reason: collision with root package name */
    private final g f68458c;

    /* renamed from: d  reason: collision with root package name */
    private final ORPlayerView f68459d;

    /* renamed from: e  reason: collision with root package name */
    private PagerLayoutManager f68460e;

    /* renamed from: f  reason: collision with root package name */
    private int f68461f;

    /* renamed from: g  reason: collision with root package name */
    private int f68462g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f68463h;

    /* renamed from: i  reason: collision with root package name */
    private View f68464i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f68465j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(Fragment fragment, BaseProviderMultiAdapter baseProviderMultiAdapter, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.f68456a = fragment;
        this.f68457b = baseProviderMultiAdapter;
        this.f68458c = gVar;
        this.f68459d = oRPlayerView;
        this.f68460e = pagerLayoutManager;
        l.f1671a.g(this);
    }

    private final void e() {
        LoadMoreStatus loadMoreStatus;
        f h02;
        BaseProviderMultiAdapter baseProviderMultiAdapter = this.f68457b;
        if (baseProviderMultiAdapter == null || (h02 = baseProviderMultiAdapter.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus == LoadMoreStatus.Fail && m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "UGCImmVideoControl", "current is fail, try load more", false, 4, (Object) null);
            this.f68457b.h0().w();
        }
    }

    private final void h(int i11, View view) {
        UGCImmVideo uGCImmVideo;
        this.f68464i = view;
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "UGCImmVideoControl", "on page select position = " + i11, false, 4, (Object) null);
        if (i11 >= 0) {
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.f68457b;
            if (baseProviderMultiAdapter != null) {
                uGCImmVideo = (UGCImmVideo) baseProviderMultiAdapter.f0(i11);
            } else {
                uGCImmVideo = null;
            }
            this.f68461f = i11;
            if (uGCImmVideo == null) {
                g gVar = this.f68458c;
                if (gVar != null) {
                    gVar.pause();
                }
            } else if (view instanceof UGCImmVideoItemView) {
                ((UGCImmVideoItemView) view).onPageSelected(this.f68458c, this.f68459d, uGCImmVideo);
            }
        }
    }

    public void a(int i11, boolean z10, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "UGCImmVideoControl", new String[]{"onEachPageSelected, position = " + i11}, false, 4, (Object) null);
    }

    public void b(View view) {
        if (this.f68465j) {
            this.f68465j = false;
            return;
        }
        PagerLayoutManager pagerLayoutManager = this.f68460e;
        if (pagerLayoutManager != null) {
            int findFirstVisibleItemPosition = pagerLayoutManager.findFirstVisibleItemPosition();
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f68461f;
            a.C0299a.v(aVar, "UGCImmVideoControl", "onInitComplete, position = " + findFirstVisibleItemPosition + ", ----- currentPosition = " + i11, false, 4, (Object) null);
            if (this.f68461f != findFirstVisibleItemPosition) {
                if (findFirstVisibleItemPosition != -1) {
                    this.f68461f = findFirstVisibleItemPosition;
                }
                h(this.f68461f, view);
            }
        }
    }

    public void c(boolean z10, int i11, View view) {
        RecyclerView recyclerView;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f68461f;
        a.C0299a.v(aVar, "UGCImmVideoControl", "onPageRelease, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (i11 == this.f68461f) {
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.f68457b;
            if (!(baseProviderMultiAdapter == null || (recyclerView = baseProviderMultiAdapter.getRecyclerView()) == null || recyclerView.getScrollState() != 1)) {
                a.C0299a.v(aVar, "UGCImmVideoControl", "onPageRelease, 连续滑动，暂停", false, 4, (Object) null);
                g gVar = this.f68458c;
                if (gVar != null) {
                    gVar.pause();
                }
            }
            if (view instanceof UGCImmVideoItemView) {
                ((UGCImmVideoItemView) view).onPageRelease(i11);
            }
        }
    }

    public void d(int i11, boolean z10, View view) {
        e();
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f68461f;
        a.C0299a.f(aVar, "UGCImmVideoControl", "onPageSelected, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        int i13 = this.f68461f;
        if (i13 != i11 || this.f68463h) {
            this.f68463h = false;
            this.f68462g = i13;
            this.f68461f = i11;
            h(i11, view);
        }
    }

    public final UGCImmVideoItemView f() {
        View view = this.f68464i;
        if (view instanceof UGCImmVideoItemView) {
            return (UGCImmVideoItemView) view;
        }
        return null;
    }

    public final void g() {
        UGCImmVideoItemView uGCImmVideoItemView;
        View view = this.f68464i;
        if (view instanceof UGCImmVideoItemView) {
            uGCImmVideoItemView = (UGCImmVideoItemView) view;
        } else {
            uGCImmVideoItemView = null;
        }
        if (uGCImmVideoItemView != null) {
            uGCImmVideoItemView.onPageDestroy();
        }
        l.f1671a.u(this);
    }

    public void onBackgroundStatusChange(boolean z10) {
        UGCImmVideoItemView uGCImmVideoItemView;
        if (z10) {
            View view = this.f68464i;
            if (view instanceof UGCImmVideoItemView) {
                uGCImmVideoItemView = (UGCImmVideoItemView) view;
            } else {
                uGCImmVideoItemView = null;
            }
            if (uGCImmVideoItemView != null) {
                uGCImmVideoItemView.app2Background();
            }
        }
    }
}
