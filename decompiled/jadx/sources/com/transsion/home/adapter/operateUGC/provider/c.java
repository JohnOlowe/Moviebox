package com.transsion.home.adapter.operateUGC.provider;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewTreeObserver;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.indicator.BannerIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.BannerUGCAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.web.api.WebConstants;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class c extends BaseItemProvider implements f {

    /* renamed from: e  reason: collision with root package name */
    private final int f53453e;

    /* renamed from: f  reason: collision with root package name */
    private final BaseHomeSubFragment f53454f;

    /* renamed from: g  reason: collision with root package name */
    private final Set f53455g = new LinkedHashSet();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Handler f53456h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPager2 f53457i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public BannerIndicator f53458j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f53459k = -1;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public long f53460l = 5000;

    /* renamed from: m  reason: collision with root package name */
    private boolean f53461m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public final Runnable f53462n = new b(this);

    /* compiled from: source */
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperateItem f53463a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f53464b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ List f53465c;

        a(OperateItem operateItem, c cVar, List list) {
            this.f53463a = operateItem;
            this.f53464b = cVar;
            this.f53465c = list;
        }

        public void onPageSelected(int i11) {
            boolean z10;
            BannerBean banner = this.f53463a.getBanner();
            if (banner != null) {
                z10 = Intrinsics.c(banner.getAutoPlay(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                Handler C = this.f53464b.f53456h;
                if (C != null) {
                    C.removeCallbacks(this.f53464b.f53462n);
                }
                Handler C2 = this.f53464b.f53456h;
                if (C2 != null) {
                    C2.postDelayed(this.f53464b.f53462n, this.f53464b.f53460l);
                }
            }
            this.f53464b.f53459k = i11;
            BannerIndicator B = this.f53464b.f53458j;
            if (B == null) {
                Intrinsics.z("circleIndicator");
                B = null;
            }
            B.onPageSelected(i11 % this.f53465c.size());
        }
    }

    /* compiled from: source */
    public static final class b implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseViewHolder f53466a;

        b(BaseViewHolder baseViewHolder) {
            this.f53466a = baseViewHolder;
        }

        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = this.f53466a.itemView.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.TRENDING_END, 0, 2, (DefaultConstructorMarker) null));
            return true;
        }
    }

    public c(int i11, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.f53453e = i11;
        this.f53454f = baseHomeSubFragment;
    }

    private final void F() {
        Handler handler = this.f53456h;
        if (handler != null) {
            handler.postDelayed(this.f53462n, this.f53460l);
        }
    }

    /* access modifiers changed from: private */
    public static final void H(c cVar) {
        BannerIndicator bannerIndicator = cVar.f53458j;
        if (bannerIndicator == null) {
            Intrinsics.z("circleIndicator");
            bannerIndicator = null;
        }
        bannerIndicator.requestLayout();
    }

    /* access modifiers changed from: private */
    public static final void J(c cVar) {
        if (cVar.f53454f.isVisible()) {
            ViewPager2 viewPager2 = cVar.f53457i;
            Integer num = null;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            ViewPager2 viewPager22 = cVar.f53457i;
            if (viewPager22 == null) {
                Intrinsics.z("viewPager2");
                viewPager22 = null;
            }
            int currentItem = viewPager22.getCurrentItem() + 1;
            ViewPager2 viewPager23 = cVar.f53457i;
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
        } else if (cVar.f53454f.isAdded()) {
            cVar.F();
        }
    }

    /* renamed from: G */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        List list;
        int i11;
        String interval;
        Integer v11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.f53457i = (ViewPager2) baseViewHolder.itemView.findViewById(R$id.provider_ugc_banner_view_pager);
        ((OperateScrollableHost) baseViewHolder.itemView.findViewById(R$id.provider_ugc_banner_view_scroll_helper)).interceptAllEvent(true);
        this.f53458j = (BannerIndicator) baseViewHolder.itemView.findViewById(R$id.provider_ugc_banner_view_pager_indicator);
        BannerBean banner = operateItem.getBanner();
        if (banner == null || (list = banner.getBanners()) == null) {
            list = new ArrayList();
        }
        ViewPager2 viewPager2 = this.f53457i;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        viewPager2.setAdapter(new BannerUGCAdapter(list, this.f53453e, this, operateItem));
        if (!list.isEmpty()) {
            Handler handler = this.f53456h;
            if (handler != null) {
                handler.removeCallbacks(this.f53462n);
            }
            this.f53456h = new Handler(Looper.getMainLooper());
            ViewPager2 viewPager23 = this.f53457i;
            if (viewPager23 == null) {
                Intrinsics.z("viewPager2");
                viewPager23 = null;
            }
            viewPager23.registerOnPageChangeCallback(new a(operateItem, this, list));
            BannerIndicator bannerIndicator = this.f53458j;
            if (bannerIndicator == null) {
                Intrinsics.z("circleIndicator");
                bannerIndicator = null;
            }
            com.tn.lib.view.indicator.a indicatorConfig = bannerIndicator.getIndicatorConfig();
            indicatorConfig.s(-1);
            indicatorConfig.q(androidx.core.content.b.getColor(k(), R$color.white_20));
            indicatorConfig.r(a0.a(4.0f));
            indicatorConfig.t(a0.a(8.0f));
            indicatorConfig.o(a0.a(4.0f));
            indicatorConfig.n(list.size());
            BannerIndicator bannerIndicator2 = this.f53458j;
            if (bannerIndicator2 == null) {
                Intrinsics.z("circleIndicator");
                bannerIndicator2 = null;
            }
            bannerIndicator2.post(new a(this));
            BannerBean banner2 = operateItem.getBanner();
            if (banner2 == null || (interval = banner2.getInterval()) == null || (v11 = StringsKt.v(interval)) == null) {
                i11 = 0;
            } else {
                i11 = v11.intValue();
            }
            long j11 = ((long) i11) * 1000;
            if (j11 <= 0) {
                j11 = this.f53460l;
            }
            this.f53460l = j11;
            int i12 = this.f53459k;
            if (i12 < 0) {
                i12 = 1073741823 - (1073741823 % list.size());
            }
            ViewPager2 viewPager24 = this.f53457i;
            if (viewPager24 == null) {
                Intrinsics.z("viewPager2");
            } else {
                viewPager22 = viewPager24;
            }
            viewPager22.setCurrentItem(i12, false);
        }
    }

    public final boolean I(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.f53455g.add(str);
    }

    public int l() {
        return PostItemType.UGC_BANNER.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_item_banner;
    }

    public /* synthetic */ void onCreate(u uVar) {
        e.a(this, uVar);
    }

    public /* synthetic */ void onDestroy(u uVar) {
        e.b(this, uVar);
    }

    public void onPause(u uVar) {
        Handler handler;
        Intrinsics.h(uVar, "owner");
        e.c(this, uVar);
        if (this.f53461m && (handler = this.f53456h) != null) {
            handler.removeCallbacks(this.f53462n);
        }
    }

    public void onResume(u uVar) {
        Handler handler;
        Intrinsics.h(uVar, "owner");
        e.d(this, uVar);
        if (this.f53461m && (handler = this.f53456h) != null) {
            handler.postDelayed(this.f53462n, this.f53460l);
        }
    }

    public /* synthetic */ void onStart(u uVar) {
        e.e(this, uVar);
    }

    public /* synthetic */ void onStop(u uVar) {
        e.f(this, uVar);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.f53461m = true;
        Handler handler = this.f53456h;
        if (handler != null) {
            handler.postDelayed(this.f53462n, this.f53460l);
        }
        baseViewHolder.itemView.getViewTreeObserver().addOnPreDrawListener(new b(baseViewHolder));
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.f53461m = false;
        Handler handler = this.f53456h;
        if (handler != null) {
            handler.removeCallbacks(this.f53462n);
        }
    }
}
