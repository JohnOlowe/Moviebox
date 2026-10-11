package com.transsion.shorttv.ui.widget;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.web.api.WebConstants;
import js.e;
import js.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import lg.a;
import nh.m;
import r6.f;

/* compiled from: source */
public final class ShortTvPagerChangeControl extends cs.a implements r, a1 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f65702o = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f65703a;

    /* renamed from: b  reason: collision with root package name */
    private final BaseProviderMultiAdapter f65704b;

    /* renamed from: c  reason: collision with root package name */
    private final g f65705c;

    /* renamed from: d  reason: collision with root package name */
    private final ORPlayerView f65706d;

    /* renamed from: e  reason: collision with root package name */
    private PagerLayoutManager f65707e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f65708f = true;

    /* renamed from: g  reason: collision with root package name */
    private int f65709g;

    /* renamed from: h  reason: collision with root package name */
    private Integer f65710h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f65711i = true;

    /* renamed from: j  reason: collision with root package name */
    private boolean f65712j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public View f65713k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f65714l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public final Handler f65715m = new Handler(Looper.getMainLooper());

    /* renamed from: n  reason: collision with root package name */
    private Runnable f65716n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f65717a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_START     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f65717a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.widget.ShortTvPagerChangeControl.b.<clinit>():void");
        }
    }

    public ShortTvPagerChangeControl(Fragment fragment, BaseProviderMultiAdapter baseProviderMultiAdapter, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.f65703a = fragment;
        this.f65704b = baseProviderMultiAdapter;
        this.f65705c = gVar;
        this.f65706d = oRPlayerView;
        this.f65707e = pagerLayoutManager;
        fragment.getLifecycle().a(this);
    }

    private final void i() {
        LoadMoreStatus loadMoreStatus;
        f h02;
        BaseProviderMultiAdapter baseProviderMultiAdapter = this.f65704b;
        if (baseProviderMultiAdapter == null || (h02 = baseProviderMultiAdapter.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus == LoadMoreStatus.Fail && m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "ShortTvControl", "current is fail, try load more", false, 4, (Object) null);
            this.f65704b.h0().w();
        }
    }

    private final void q(int i11, View view) {
        ShortTvVideoItemView shortTvVideoItemView;
        k kVar;
        this.f65713k = view;
        boolean z10 = view instanceof ShortTvVideoItemView;
        ShortTvVideoItemView shortTvVideoItemView2 = null;
        if (z10) {
            shortTvVideoItemView = (ShortTvVideoItemView) view;
        } else {
            shortTvVideoItemView = null;
        }
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.setCountdownController(this);
        }
        a.C0299a.f(lg.a.f27369a, "ShortTvControl", "on page select position = " + i11, false, 4, (Object) null);
        if (i11 >= 0) {
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.f65704b;
            if (baseProviderMultiAdapter != null) {
                kVar = (k) baseProviderMultiAdapter.f0(i11);
            } else {
                kVar = null;
            }
            this.f65709g = i11;
            if (!(kVar instanceof e)) {
                g gVar = this.f65705c;
                if (gVar != null) {
                    gVar.pause();
                }
            } else if (view instanceof d) {
                if (z10) {
                    shortTvVideoItemView2 = (ShortTvVideoItemView) view;
                }
                if (shortTvVideoItemView2 != null) {
                    shortTvVideoItemView2.setFirstPlayInSession(this.f65708f);
                }
                this.f65708f = false;
                ((d) view).onPageSelected(this.f65705c, this.f65706d, (e) kVar);
            }
        }
    }

    public void a(int i11) {
        ShortTvVideoItemView shortTvVideoItemView;
        b();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i11;
        View view = this.f65713k;
        if (view instanceof ShortTvVideoItemView) {
            shortTvVideoItemView = (ShortTvVideoItemView) view;
        } else {
            shortTvVideoItemView = null;
        }
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.updateUnlockCountdownText$shortTvLib_release(Integer.valueOf(i11));
        }
        ShortTvPagerChangeControl$startCountdown$1 shortTvPagerChangeControl$startCountdown$1 = new ShortTvPagerChangeControl$startCountdown$1(intRef, this);
        this.f65716n = shortTvPagerChangeControl$startCountdown$1;
        Handler handler = this.f65715m;
        Intrinsics.e(shortTvPagerChangeControl$startCountdown$1);
        handler.postDelayed(shortTvPagerChangeControl$startCountdown$1, 1000);
    }

    public void b() {
        ShortTvVideoItemView shortTvVideoItemView;
        View view = this.f65713k;
        if (view instanceof ShortTvVideoItemView) {
            shortTvVideoItemView = (ShortTvVideoItemView) view;
        } else {
            shortTvVideoItemView = null;
        }
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.updateUnlockCountdownText$shortTvLib_release((Integer) null);
        }
        Runnable runnable = this.f65716n;
        if (runnable != null) {
            this.f65715m.removeCallbacks(runnable);
        }
        this.f65716n = null;
    }

    public void c(int i11, boolean z10, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "ShortTvControl", new String[]{"onEachPageSelected, position = " + i11}, false, 4, (Object) null);
    }

    public void d(View view) {
        if (this.f65714l) {
            this.f65714l = false;
            return;
        }
        PagerLayoutManager pagerLayoutManager = this.f65707e;
        if (pagerLayoutManager != null) {
            int findFirstVisibleItemPosition = pagerLayoutManager.findFirstVisibleItemPosition();
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f65709g;
            a.C0299a.v(aVar, "ShortTvControl", "onInitComplete, position = " + findFirstVisibleItemPosition + ", ----- currentPosition = " + i11, false, 4, (Object) null);
            if (this.f65709g != findFirstVisibleItemPosition) {
                if (findFirstVisibleItemPosition != -1) {
                    this.f65709g = findFirstVisibleItemPosition;
                }
                q(this.f65709g, view);
            }
        }
    }

    public void e(boolean z10, int i11, View view) {
        RecyclerView recyclerView;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f65709g;
        a.C0299a.v(aVar, "ShortTvControl", "onPageRelease, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (i11 == this.f65709g) {
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.f65704b;
            if (!(baseProviderMultiAdapter == null || (recyclerView = baseProviderMultiAdapter.getRecyclerView()) == null || recyclerView.getScrollState() != 1)) {
                a.C0299a.v(aVar, "ShortTvControl", "onPageRelease, 连续滑动，暂停", false, 4, (Object) null);
                g gVar = this.f65705c;
                if (gVar != null) {
                    gVar.pause();
                }
            }
            if (view instanceof d) {
                ((d) view).onPageRelease(i11);
            }
        }
    }

    public void f(int i11, boolean z10, View view) {
        k kVar;
        i();
        a.C0299a.f(lg.a.f27369a, "ShortTvControl", "onPageSelected, position = " + i11 + ", ----- currentPosition = " + this.f65709g, false, 4, (Object) null);
        if (this.f65709g != i11 || this.f65712j) {
            b();
            this.f65712j = false;
            Integer valueOf = Integer.valueOf(this.f65709g);
            this.f65710h = valueOf;
            e eVar = null;
            if (valueOf.intValue() < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                BaseProviderMultiAdapter baseProviderMultiAdapter = this.f65704b;
                if (baseProviderMultiAdapter != null) {
                    kVar = (k) baseProviderMultiAdapter.getItem(intValue);
                } else {
                    kVar = null;
                }
                if (kVar != null) {
                    if (kVar instanceof e) {
                        eVar = (e) kVar;
                    }
                    if (eVar != null) {
                        ShortTvPlayerOverlayAdManager.f64923a.e(eVar.a());
                    }
                }
            }
            this.f65709g = i11;
            q(i11, view);
        }
    }

    public final View j() {
        return this.f65713k;
    }

    public final int k() {
        return this.f65709g;
    }

    public final long l() {
        d dVar;
        View view = this.f65713k;
        if (view instanceof d) {
            dVar = (d) view;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            return dVar.getProgress();
        }
        return 0;
    }

    public final void m() {
        d dVar;
        View view = this.f65713k;
        if (view instanceof d) {
            dVar = (d) view;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.onAudioTrackChange();
        }
    }

    public final void n() {
        d dVar;
        View view = this.f65713k;
        if (view instanceof d) {
            dVar = (d) view;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            dVar.onGetDubsInfo();
        }
    }

    public final void o() {
        if (this.f65711i) {
            this.f65711i = false;
        }
    }

    public void onStateChanged(u uVar, Lifecycle.Event event) {
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        if (b.f65717a[event.ordinal()] == 3) {
            b();
            this.f65713k = null;
            this.f65703a.getLifecycle().d(this);
        }
    }

    public final void p() {
        ShortTvVideoItemView shortTvVideoItemView;
        View view = this.f65713k;
        if (view instanceof ShortTvVideoItemView) {
            shortTvVideoItemView = (ShortTvVideoItemView) view;
        } else {
            shortTvVideoItemView = null;
        }
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.onNetConnect();
        }
    }

    public final void r(boolean z10) {
        this.f65714l = z10;
    }

    public final void s(int i11) {
        this.f65709g = i11;
    }

    public final void t(ShortTvVideoItemView shortTvVideoItemView, int i11, e eVar) {
        Intrinsics.h(shortTvVideoItemView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(eVar, WebConstants.FIELD_ITEM);
        shortTvVideoItemView.updateShortTvInfo(this.f65705c, this.f65706d, eVar);
    }
}
