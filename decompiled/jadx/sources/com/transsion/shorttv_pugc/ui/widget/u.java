package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.loadmore.LoadMoreStatus;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv_pugc.base.pager.PagerLayoutManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import nh.m;
import r6.f;

/* compiled from: source */
public final class u extends gt.a implements r {

    /* renamed from: l  reason: collision with root package name */
    public static final a f66623l = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f66624a;

    /* renamed from: b  reason: collision with root package name */
    private final BaseProviderMultiAdapter f66625b;

    /* renamed from: c  reason: collision with root package name */
    private final g f66626c;

    /* renamed from: d  reason: collision with root package name */
    private final ORPlayerView f66627d;

    /* renamed from: e  reason: collision with root package name */
    private PagerLayoutManager f66628e;

    /* renamed from: f  reason: collision with root package name */
    private int f66629f;

    /* renamed from: g  reason: collision with root package name */
    private int f66630g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f66631h = true;

    /* renamed from: i  reason: collision with root package name */
    private View f66632i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f66633j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f66634k;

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
        public static final /* synthetic */ int[] f66635a;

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
                f66635a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.u.b.<clinit>():void");
        }
    }

    public u(Fragment fragment, BaseProviderMultiAdapter baseProviderMultiAdapter, g gVar, ORPlayerView oRPlayerView, PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(fragment, "fragment");
        this.f66624a = fragment;
        this.f66625b = baseProviderMultiAdapter;
        this.f66626c = gVar;
        this.f66627d = oRPlayerView;
        this.f66628e = pagerLayoutManager;
        fragment.getLifecycle().a(this);
    }

    private final void e() {
        LoadMoreStatus loadMoreStatus;
        f h02;
        BaseProviderMultiAdapter baseProviderMultiAdapter = this.f66625b;
        if (baseProviderMultiAdapter == null || (h02 = baseProviderMultiAdapter.h0()) == null) {
            loadMoreStatus = null;
        } else {
            loadMoreStatus = h02.i();
        }
        if (loadMoreStatus == LoadMoreStatus.Fail && m.f34545a.e()) {
            a.C0299a.f(lg.a.f27369a, "ShortTvControl", "current is fail, try load more", false, 4, (Object) null);
            this.f66625b.h0().w();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: com.transsion.shorttv_pugc.ShorttvModel$UGCVideo} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void j(int r7, android.view.View r8) {
        /*
            r6 = this;
            r6.f66632i = r8
            lg.a$a r0 = lg.a.f27369a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "ep = "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = r1.toString()
            r4 = 4
            r5 = 0
            java.lang.String r1 = "ShortTvControl"
            r3 = 0
            lg.a.C0299a.f(r0, r1, r2, r3, r4, r5)
            if (r7 >= 0) goto L_0x0020
            return
        L_0x0020:
            com.chad.library.adapter.base.BaseProviderMultiAdapter r0 = r6.f66625b
            r1 = 0
            if (r0 == 0) goto L_0x004b
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L_0x004b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0031:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0049
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r3 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r3
            int r3 = r3.getEp()
            int r4 = com.transsion.shorttv_pugc.utils.ShortTvExtKt.l(r7)
            if (r3 != r4) goto L_0x0031
            r1 = r2
        L_0x0049:
            com.transsion.shorttv_pugc.ShorttvModel$UGCVideo r1 = (com.transsion.shorttv_pugc.ShorttvModel.UGCVideo) r1
        L_0x004b:
            r6.f66629f = r7
            boolean r7 = r8 instanceof com.transsion.shorttv_pugc.ui.widget.a
            if (r7 == 0) goto L_0x005a
            com.transsion.shorttv_pugc.ui.widget.a r8 = (com.transsion.shorttv_pugc.ui.widget.a) r8
            com.transsion.player.orplayer.g r7 = r6.f66626c
            com.transsion.player.ui.ORPlayerView r0 = r6.f66627d
            r8.onPageSelected(r7, r0, r1)
        L_0x005a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.ui.widget.u.j(int, android.view.View):void");
    }

    public void a(int i11, boolean z10, View view) {
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.r(aVar, "ShortTvControl", new String[]{"onEachPageSelected, position = " + i11}, false, 4, (Object) null);
    }

    public void b(View view) {
        if (this.f66633j) {
            this.f66633j = false;
            return;
        }
        PagerLayoutManager pagerLayoutManager = this.f66628e;
        if (pagerLayoutManager != null) {
            int findFirstVisibleItemPosition = pagerLayoutManager.findFirstVisibleItemPosition();
            a.C0299a aVar = lg.a.f27369a;
            int i11 = this.f66629f;
            a.C0299a.v(aVar, "ShortTvControl", "onInitComplete, position = " + findFirstVisibleItemPosition + ", ----- currentPosition = " + i11, false, 4, (Object) null);
            if (this.f66629f != findFirstVisibleItemPosition) {
                if (findFirstVisibleItemPosition != -1) {
                    this.f66629f = findFirstVisibleItemPosition;
                }
                j(this.f66629f, view);
            }
        }
    }

    public void c(boolean z10, int i11, View view) {
        RecyclerView recyclerView;
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f66629f;
        a.C0299a.v(aVar, "ShortTvControl", "onPageRelease, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        if (i11 == this.f66629f) {
            BaseProviderMultiAdapter baseProviderMultiAdapter = this.f66625b;
            if (!(baseProviderMultiAdapter == null || (recyclerView = baseProviderMultiAdapter.getRecyclerView()) == null || recyclerView.getScrollState() != 1)) {
                a.C0299a.v(aVar, "ShortTvControl", "onPageRelease, 连续滑动，暂停", false, 4, (Object) null);
                g gVar = this.f66626c;
                if (gVar != null) {
                    gVar.pause();
                }
            }
            if (view instanceof a) {
                ((a) view).onPageRelease(i11);
            }
        }
    }

    public void d(int i11, boolean z10, View view) {
        e();
        a.C0299a aVar = lg.a.f27369a;
        int i12 = this.f66629f;
        a.C0299a.f(aVar, "ShortTvControl", "onPageSelected, position = " + i11 + ", ----- currentPosition = " + i12, false, 4, (Object) null);
        int i13 = this.f66629f;
        if (i13 != i11 || !this.f66634k) {
            this.f66634k = true;
            this.f66630g = i13;
            this.f66629f = i11;
            j(i11, view);
        }
    }

    public final View f() {
        return this.f66632i;
    }

    public final int g() {
        return this.f66629f;
    }

    public final long h() {
        a aVar;
        View view = this.f66632i;
        if (view instanceof a) {
            aVar = (a) view;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            return aVar.getProgress();
        }
        return 0;
    }

    public final void i() {
        ShortTvVideoItemView shortTvVideoItemView;
        View view = this.f66632i;
        if (view instanceof ShortTvVideoItemView) {
            shortTvVideoItemView = (ShortTvVideoItemView) view;
        } else {
            shortTvVideoItemView = null;
        }
        if (shortTvVideoItemView != null) {
            shortTvVideoItemView.onNetConnect();
        }
    }

    public final void k(boolean z10) {
        this.f66633j = z10;
    }

    public void onStateChanged(androidx.lifecycle.u uVar, Lifecycle.Event event) {
        Intrinsics.h(uVar, EventConstants.KEY_SOURCE);
        Intrinsics.h(event, NotificationCompat.CATEGORY_EVENT);
        if (b.f66635a[event.ordinal()] == 3) {
            this.f66632i = null;
            this.f66624a.getLifecycle().d(this);
        }
    }
}
