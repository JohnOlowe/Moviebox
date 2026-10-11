package com.transsion.home.adapter.suboperate.provider;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.baseui.recycler.InterceptView;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubBannerChildPagerAdapter;
import com.transsion.home.adapter.suboperate.adapter.u;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.web.api.WebConstants;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.DownloadDialogShowEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class i extends BaseItemProvider implements f {

    /* renamed from: e  reason: collision with root package name */
    private final int f53707e;

    /* renamed from: f  reason: collision with root package name */
    private final BaseHomeSubFragment f53708f;

    /* renamed from: g  reason: collision with root package name */
    private final Set f53709g = new LinkedHashSet();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Handler f53710h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPager2 f53711i;

    /* renamed from: j  reason: collision with root package name */
    private ViewPager2 f53712j;

    /* renamed from: k  reason: collision with root package name */
    private InterceptView f53713k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f53714l = -1;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public long f53715m = 5000;

    /* renamed from: n  reason: collision with root package name */
    private boolean f53716n;

    /* renamed from: o  reason: collision with root package name */
    private u f53717o;

    /* renamed from: p  reason: collision with root package name */
    private SubBannerChildPagerAdapter f53718p;

    /* renamed from: q  reason: collision with root package name */
    private u f53719q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final Runnable f53720r;

    /* compiled from: source */
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperateItem f53721a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ i f53722b;

        a(OperateItem operateItem, i iVar) {
            this.f53721a = operateItem;
            this.f53722b = iVar;
        }

        public void onPageSelected(int i11) {
            boolean z10;
            BannerBean banner = this.f53721a.getBanner();
            boolean z11 = false;
            if (banner != null) {
                z10 = Intrinsics.c(banner.getAutoPlay(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                Handler G = this.f53722b.f53710h;
                if (G != null) {
                    G.removeCallbacks(this.f53722b.f53720r);
                }
                Handler G2 = this.f53722b.f53710h;
                if (G2 != null) {
                    G2.postDelayed(this.f53722b.f53720r, this.f53722b.f53715m);
                }
            }
            if (this.f53722b.f53714l != -1) {
                z11 = true;
            }
            this.f53722b.f53714l = i11;
            this.f53722b.a0(i11, z11);
        }
    }

    /* compiled from: source */
    public static final class b extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f53723a;

        b(i iVar) {
            this.f53723a = iVar;
        }

        public void onPageSelected(int i11) {
            super.onPageSelected(i11);
            int E = this.f53723a.Q();
            if (E != -1) {
                this.f53723a.W(E);
            }
        }
    }

    /* compiled from: source */
    public static final class c implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseViewHolder f53724a;

        c(BaseViewHolder baseViewHolder) {
            this.f53724a = baseViewHolder;
        }

        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = this.f53724a.itemView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_END, 0, 2, (DefaultConstructorMarker) null));
            return true;
        }
    }

    public i(int i11, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.f53707e = i11;
        this.f53708f = baseHomeSubFragment;
        U();
        this.f53720r = new e(this);
    }

    private final List L(List list, Function1 function1) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = list;
        boolean m11 = BannerADDataHelper.f53774a.m();
        Iterable iterable = list;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (true) {
            BiddingIntermediateMaterialBean biddingIntermediateMaterialBean2 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            BannerData bannerData = (BannerData) next;
            if (bannerData != null) {
                biddingIntermediateMaterialBean2 = bannerData.getBiddingAdData();
            }
            if (biddingIntermediateMaterialBean2 != null) {
                arrayList.add(next);
            }
        }
        List U0 = CollectionsKt.U0(arrayList);
        if (m11 || U0.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object next2 : iterable) {
                BannerData bannerData2 = (BannerData) next2;
                if (bannerData2 != null) {
                    biddingIntermediateMaterialBean = bannerData2.getBiddingAdData();
                } else {
                    biddingIntermediateMaterialBean = null;
                }
                if (biddingIntermediateMaterialBean == null) {
                    arrayList2.add(next2);
                }
            }
            T U02 = CollectionsKt.U0(arrayList2);
            objectRef.element = U02;
            if (((List) U02).isEmpty()) {
                return (List) objectRef.element;
            }
            BannerADDataHelper.f53774a.k(new h(objectRef, function1));
        }
        return (List) objectRef.element;
    }

    /* access modifiers changed from: private */
    public static final Unit M(Ref.ObjectRef objectRef, Function1 function1, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean, int i11) {
        Ref.ObjectRef objectRef2 = objectRef;
        int i12 = i11;
        if (biddingIntermediateMaterialBean == null) {
            return Unit.f74408a;
        }
        if (((List) objectRef2.element).size() > i12) {
            BannerData bannerData = r3;
            BannerData bannerData2 = new BannerData((String) null, (String) null, (Image) null, false, (Boolean) null, (Integer) null, (String) null, (String) null, 0, (Subject) null, (String) null, biddingIntermediateMaterialBean, 2047, (DefaultConstructorMarker) null);
            ((List) objectRef2.element).add(i12, bannerData);
        } else {
            BannerData bannerData3 = r2;
            BannerData bannerData4 = new BannerData((String) null, (String) null, (Image) null, false, (Boolean) null, (Integer) null, (String) null, (String) null, 0, (Subject) null, (String) null, biddingIntermediateMaterialBean, 2047, (DefaultConstructorMarker) null);
            ((List) objectRef2.element).add(bannerData3);
        }
        function1.invoke(objectRef2.element);
        return Unit.f74408a;
    }

    private final void N() {
        Handler handler = this.f53710h;
        if (handler != null) {
            handler.postDelayed(this.f53720r, this.f53715m);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit P(i iVar, List list) {
        Intrinsics.h(list, "data");
        iVar.b0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final int Q() {
        ViewPager2 viewPager2 = this.f53712j;
        if (viewPager2 == null) {
            Intrinsics.z("cardPager");
            viewPager2 = null;
        }
        return viewPager2.getCurrentItem();
    }

    private final int R(int i11) {
        return 1073741823 - (1073741823 % i11);
    }

    private final void S(List list, OperateItem operateItem) {
        ViewPager2 viewPager2 = this.f53712j;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("cardPager");
            viewPager2 = null;
        }
        viewPager2.setPageTransformer(new CompositePageTransformer());
        ViewPager2 viewPager23 = this.f53712j;
        if (viewPager23 == null) {
            Intrinsics.z("cardPager");
            viewPager23 = null;
        }
        viewPager23.setOffscreenPageLimit(3);
        this.f53718p = new SubBannerChildPagerAdapter(list, this.f53707e, operateItem);
        ViewPager2 viewPager24 = this.f53712j;
        if (viewPager24 == null) {
            Intrinsics.z("cardPager");
            viewPager24 = null;
        }
        viewPager24.setAdapter(this.f53718p);
        ViewPager2 viewPager25 = this.f53712j;
        if (viewPager25 == null) {
            Intrinsics.z("cardPager");
        } else {
            viewPager22 = viewPager25;
        }
        viewPager22.registerOnPageChangeCallback(new b(this));
    }

    private final void U() {
        BaseHomeSubFragment baseHomeSubFragment = this.f53708f;
        g gVar = new g(this);
        String name = DownloadDialogShowEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(baseHomeSubFragment, name, Lifecycle.State.CREATED, y0.c().d(), false, gVar);
    }

    /* access modifiers changed from: private */
    public static final Unit V(i iVar, DownloadDialogShowEvent downloadDialogShowEvent) {
        Intrinsics.h(downloadDialogShowEvent, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (iVar.f53716n) {
            if (downloadDialogShowEvent.getShow()) {
                Handler handler = iVar.f53710h;
                if (handler != null) {
                    handler.removeCallbacks(iVar.f53720r);
                }
            } else {
                Handler handler2 = iVar.f53710h;
                if (handler2 != null) {
                    handler2.postDelayed(iVar.f53720r, iVar.f53715m);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void W(int i11) {
        ViewPager2 viewPager2 = this.f53711i;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        if (i11 != viewPager2.getCurrentItem()) {
            ViewPager2 viewPager23 = this.f53711i;
            if (viewPager23 == null) {
                Intrinsics.z("viewPager2");
            } else {
                viewPager22 = viewPager23;
            }
            viewPager22.setCurrentItem(i11, true);
        }
    }

    private final void X() {
        List list;
        List g11;
        if (this.f53708f.isAdded() && this.f53708f.isVisible()) {
            ViewPager2 viewPager2 = this.f53711i;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            if (viewPager2.isShown()) {
                u uVar = this.f53719q;
                if (uVar == null || (g11 = uVar.g()) == null || (list = CollectionsKt.U0(g11)) == null) {
                    list = new ArrayList();
                }
                L(list, new f(this));
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Y(i iVar, List list) {
        Intrinsics.h(list, "data");
        iVar.b0(list);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void Z(i iVar) {
        if (iVar.f53708f.isVisible()) {
            ViewPager2 viewPager2 = iVar.f53711i;
            Integer num = null;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            ViewPager2 viewPager22 = iVar.f53711i;
            if (viewPager22 == null) {
                Intrinsics.z("viewPager2");
                viewPager22 = null;
            }
            int currentItem = viewPager22.getCurrentItem() + 1;
            ViewPager2 viewPager23 = iVar.f53711i;
            if (viewPager23 == null) {
                Intrinsics.z("viewPager2");
                viewPager23 = null;
            }
            RecyclerView.Adapter adapter = viewPager23.getAdapter();
            if (adapter != null) {
                num = Integer.valueOf(adapter.getItemCount());
            }
            Intrinsics.e(num);
            viewPager2.setCurrentItem(currentItem % num.intValue());
        } else if (iVar.f53708f.isAdded()) {
            iVar.N();
        }
    }

    /* access modifiers changed from: private */
    public final void a0(int i11, boolean z10) {
        if (i11 != Q()) {
            ViewPager2 viewPager2 = this.f53712j;
            if (viewPager2 == null) {
                Intrinsics.z("cardPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(i11, z10);
        }
    }

    private final void b0(List list) {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            u uVar = this.f53719q;
            if (uVar != null) {
                uVar.i(list);
            }
            u uVar2 = this.f53719q;
            if (uVar2 != null) {
                uVar2.notifyDataSetChanged();
            }
            SubBannerChildPagerAdapter subBannerChildPagerAdapter = this.f53718p;
            if (subBannerChildPagerAdapter != null) {
                subBannerChildPagerAdapter.h(list);
            }
            SubBannerChildPagerAdapter subBannerChildPagerAdapter2 = this.f53718p;
            if (subBannerChildPagerAdapter2 != null) {
                subBannerChildPagerAdapter2.notifyDataSetChanged();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    /* renamed from: O */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        List list;
        int i11;
        String interval;
        Integer v11;
        List<BannerData> banners;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.f53711i = (ViewPager2) baseViewHolder.itemView.findViewById(R$id.sub_operation_view_pager);
        this.f53712j = (ViewPager2) baseViewHolder.getView(R$id.cardPager);
        InterceptView interceptView = (InterceptView) baseViewHolder.getView(R$id.interestLayout);
        this.f53713k = interceptView;
        ViewPager2 viewPager2 = null;
        if (interceptView == null) {
            Intrinsics.z("interestLayout");
            interceptView = null;
        }
        ViewPager2 viewPager22 = this.f53712j;
        if (viewPager22 == null) {
            Intrinsics.z("cardPager");
            viewPager22 = null;
        }
        interceptView.setPostView(viewPager22);
        ((OperateScrollableHost) baseViewHolder.getView(R$id.sub_operation_view_scroll_helper)).interceptAllEvent(true);
        ((OperateScrollableHost) baseViewHolder.getView(R$id.sub_operation_card_helper)).interceptAllEvent(true);
        BannerBean banner = operateItem.getBanner();
        if (banner == null || (banners = banner.getBanners()) == null || (list = CollectionsKt.U0(banners)) == null) {
            list = new ArrayList();
        }
        List L = L(list, new d(this));
        BannerBean banner2 = operateItem.getBanner();
        if (banner2 != null) {
            banner2.setBanners(L);
        }
        if (!L.isEmpty()) {
            u uVar = this.f53719q;
            if (uVar == null) {
                this.f53719q = new u(L, this.f53707e, this, operateItem);
            } else if (uVar != null) {
                uVar.i(L);
            }
            this.f53717o = this.f53719q;
            ViewPager2 viewPager23 = this.f53711i;
            if (viewPager23 == null) {
                Intrinsics.z("viewPager2");
                viewPager23 = null;
            }
            viewPager23.setAdapter(this.f53717o);
            S(L, operateItem);
            Handler handler = this.f53710h;
            if (handler != null) {
                handler.removeCallbacks(this.f53720r);
            }
            this.f53710h = new Handler(Looper.getMainLooper());
            ViewPager2 viewPager24 = this.f53711i;
            if (viewPager24 == null) {
                Intrinsics.z("viewPager2");
                viewPager24 = null;
            }
            viewPager24.registerOnPageChangeCallback(new a(operateItem, this));
            BannerBean banner3 = operateItem.getBanner();
            if (banner3 == null || (interval = banner3.getInterval()) == null || (v11 = StringsKt.v(interval)) == null) {
                i11 = 0;
            } else {
                i11 = v11.intValue();
            }
            long j11 = ((long) i11) * 1000;
            if (j11 <= 0) {
                j11 = this.f53715m;
            }
            this.f53715m = j11;
            int i12 = this.f53714l;
            if (i12 < 0) {
                i12 = R(L.size());
            }
            ViewPager2 viewPager25 = this.f53711i;
            if (viewPager25 == null) {
                Intrinsics.z("viewPager2");
                viewPager25 = null;
            }
            viewPager25.setCurrentItem(i12, false);
            ViewPager2 viewPager26 = this.f53712j;
            if (viewPager26 == null) {
                Intrinsics.z("cardPager");
            } else {
                viewPager2 = viewPager26;
            }
            viewPager2.setCurrentItem(i12, false);
        }
    }

    public final boolean T(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.f53709g.add(str);
    }

    public int l() {
        return PostItemType.BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_banner;
    }

    public /* synthetic */ void onCreate(androidx.lifecycle.u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(androidx.lifecycle.u uVar) {
        e.b(this, uVar);
    }

    public void onPause(androidx.lifecycle.u uVar) {
        Handler handler;
        Intrinsics.h(uVar, "owner");
        e.c(this, uVar);
        if (this.f53716n && (handler = this.f53710h) != null) {
            handler.removeCallbacks(this.f53720r);
        }
    }

    public void onResume(androidx.lifecycle.u uVar) {
        Intrinsics.h(uVar, "owner");
        e.d(this, uVar);
        if (this.f53716n) {
            Handler handler = this.f53710h;
            if (handler != null) {
                handler.postDelayed(this.f53720r, this.f53715m);
            }
            X();
        }
    }

    public /* synthetic */ void onStart(androidx.lifecycle.u uVar) {
        e.e(this, uVar);
    }

    public /* synthetic */ void onStop(androidx.lifecycle.u uVar) {
        e.f(this, uVar);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.f53716n = true;
        Handler handler = this.f53710h;
        if (handler != null) {
            handler.postDelayed(this.f53720r, this.f53715m);
        }
        baseViewHolder.itemView.getViewTreeObserver().addOnPreDrawListener(new c(baseViewHolder));
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.f53716n = false;
        Handler handler = this.f53710h;
        if (handler != null) {
            handler.removeCallbacks(this.f53720r);
        }
    }
}
