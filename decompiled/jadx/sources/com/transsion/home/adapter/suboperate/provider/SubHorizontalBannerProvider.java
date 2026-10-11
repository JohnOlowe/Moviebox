package com.transsion.home.adapter.suboperate.provider;

import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.gslb.Utils;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.p000enum.HomeTabId;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.PostItemType;
import com.transsion.web.api.WebConstants;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class SubHorizontalBannerProvider extends BaseItemProvider implements f {

    /* renamed from: e  reason: collision with root package name */
    private final int f53642e;

    /* renamed from: f  reason: collision with root package name */
    private final BaseHomeSubFragment f53643f;

    /* renamed from: g  reason: collision with root package name */
    private final Set f53644g = new LinkedHashSet();
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public Handler f53645h;

    /* renamed from: i  reason: collision with root package name */
    private ViewPager2 f53646i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public int f53647j = -1;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public long f53648k = 5000;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public View f53649l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f53650m;

    /* renamed from: n  reason: collision with root package name */
    private t1 f53651n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public OperateItem f53652o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public SubHorizontalViewPagerAdapter f53653p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final Runnable f53654q = new x(this);

    /* compiled from: source */
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ OperateItem f53655a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SubHorizontalBannerProvider f53656b;

        a(OperateItem operateItem, SubHorizontalBannerProvider subHorizontalBannerProvider) {
            this.f53655a = operateItem;
            this.f53656b = subHorizontalBannerProvider;
        }

        public void onPageSelected(int i11) {
            boolean z10;
            int i12;
            List<BannerData> banners;
            BannerData bannerData;
            Image image;
            String averageHueLight;
            List<BannerData> banners2;
            BannerBean banner = this.f53655a.getBanner();
            if (banner != null) {
                z10 = Intrinsics.c(banner.getAutoPlay(), Boolean.TRUE);
            } else {
                z10 = false;
            }
            if (z10) {
                Handler B = this.f53656b.f53645h;
                if (B != null) {
                    B.removeCallbacks(this.f53656b.f53654q);
                }
                Handler B2 = this.f53656b.f53645h;
                if (B2 != null) {
                    B2.postDelayed(this.f53656b.f53654q, this.f53656b.f53648k);
                }
            }
            this.f53656b.f53647j = i11;
            BannerBean banner2 = this.f53655a.getBanner();
            if (banner2 == null || (banners2 = banner2.getBanners()) == null) {
                i12 = 1;
            } else {
                i12 = banners2.size();
            }
            int i13 = i11 % i12;
            BannerBean banner3 = this.f53655a.getBanner();
            if (!(banner3 == null || (banners = banner3.getBanners()) == null || (bannerData = banners.get(i13)) == null || (image = bannerData.getImage()) == null || (averageHueLight = image.getAverageHueLight()) == null)) {
                SubHorizontalBannerProvider subHorizontalBannerProvider = this.f53656b;
                String str = averageHueLight;
                View view = null;
                GradientDrawable c11 = il.a.c(StringsKt.Q(str, Utils.SEPARATOR, "#ff", false, 4, (Object) null), StringsKt.Q(str, Utils.SEPARATOR, "#00", false, 4, (Object) null), (GradientDrawable.Orientation) null, 4, (Object) null);
                View A = subHorizontalBannerProvider.f53649l;
                if (A == null) {
                    Intrinsics.z("bgColorView");
                } else {
                    view = A;
                }
                view.setBackground(c11);
            }
            this.f53656b.L(this.f53655a, i13);
        }
    }

    public SubHorizontalBannerProvider(int i11, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.f53642e = i11;
        this.f53643f = baseHomeSubFragment;
    }

    private final void H() {
        Handler handler = this.f53645h;
        if (handler != null) {
            handler.postDelayed(this.f53654q, this.f53648k);
        }
    }

    private final boolean J(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.f53644g.add(str);
    }

    private final void K() {
        if (HomeTabId.Companion.h(Integer.valueOf(this.f53642e), true)) {
            this.f53651n = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SubHorizontalBannerProvider$registerCourse$1(this, (Continuation<? super SubHorizontalBannerProvider$registerCourse$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void L(OperateItem operateItem, int i11) {
        BannerData bannerData;
        List<BannerData> banners;
        BannerBean banner = operateItem.getBanner();
        String str = null;
        if (banner == null || (banners = banner.getBanners()) == null) {
            bannerData = null;
        } else {
            bannerData = banners.get(i11);
        }
        if (bannerData != null) {
            str = bannerData.getSubjectId();
        }
        if (J(str)) {
            HashMap hashMap = new HashMap();
            hashMap.put("event_type", "browse_banner");
            hashMap.put("sequence", String.valueOf(i11));
            hashMap.put("tabId", String.valueOf(this.f53642e));
            if (bannerData != null) {
                b.c(bannerData, hashMap);
            }
            b.a(operateItem, hashMap);
            com.transsion.baselib.helper.a.f52514a.e(SubTabFragment.f54435u.a(this.f53642e), hashMap);
        }
    }

    /* access modifiers changed from: private */
    public static final void M(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        if (subHorizontalBannerProvider.f53643f.isVisible()) {
            ViewPager2 viewPager2 = subHorizontalBannerProvider.f53646i;
            Integer num = null;
            if (viewPager2 == null) {
                Intrinsics.z("viewPager2");
                viewPager2 = null;
            }
            ViewPager2 viewPager22 = subHorizontalBannerProvider.f53646i;
            if (viewPager22 == null) {
                Intrinsics.z("viewPager2");
                viewPager22 = null;
            }
            int currentItem = viewPager22.getCurrentItem() + 1;
            ViewPager2 viewPager23 = subHorizontalBannerProvider.f53646i;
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
        } else if (subHorizontalBannerProvider.f53643f.isAdded()) {
            subHorizontalBannerProvider.H();
        }
    }

    private final void N() {
        t1 t1Var = this.f53651n;
        if (t1Var != null) {
            t1.a.b(t1Var, (CancellationException) null, 1, (Object) null);
        }
        this.f53651n = null;
    }

    /* renamed from: I */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        List list;
        int i11;
        String interval;
        Integer v11;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        this.f53646i = (ViewPager2) baseViewHolder.getView(R$id.sub_operation_horizontal_view_pager);
        this.f53649l = baseViewHolder.getView(R$id.sub_operation_banner_bg);
        int min = Math.min(y.e(), y.c()) - a0.a(112.0f);
        int i12 = (int) ((((float) min) * 9.0f) / ((float) 16));
        ViewPager2 viewPager2 = this.f53646i;
        ViewPager2 viewPager22 = null;
        if (viewPager2 == null) {
            Intrinsics.z("viewPager2");
            viewPager2 = null;
        }
        viewPager2.getLayoutParams().height = i12;
        ((OperateScrollableHost) baseViewHolder.getView(R$id.sub_operation_view_scroll_helper)).interceptAllEvent(true);
        int h02 = this.f53643f.h0();
        baseViewHolder.getView(R$id.sub_operation_banner_space).getLayoutParams().height = h02;
        View view = this.f53649l;
        if (view == null) {
            Intrinsics.z("bgColorView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewPager2 viewPager23 = this.f53646i;
        if (viewPager23 == null) {
            Intrinsics.z("viewPager2");
            viewPager23 = null;
        }
        layoutParams.height = h02 + viewPager23.getLayoutParams().height;
        BannerBean banner = operateItem.getBanner();
        if (banner == null || (list = banner.getBanners()) == null) {
            list = new ArrayList();
        }
        ViewPager2 viewPager24 = this.f53646i;
        if (viewPager24 == null) {
            Intrinsics.z("viewPager2");
            viewPager24 = null;
        }
        viewPager24.setPageTransformer(new CompositePageTransformer());
        ViewPager2 viewPager25 = this.f53646i;
        if (viewPager25 == null) {
            Intrinsics.z("viewPager2");
            viewPager25 = null;
        }
        viewPager25.setOffscreenPageLimit(3);
        ViewPager2 viewPager26 = this.f53646i;
        if (viewPager26 == null) {
            Intrinsics.z("viewPager2");
            viewPager26 = null;
        }
        viewPager26.setAdapter(new SubHorizontalViewPagerAdapter(list, this.f53642e, operateItem, min, i12));
        if (!list.isEmpty()) {
            Handler handler = this.f53645h;
            if (handler != null) {
                handler.removeCallbacks(this.f53654q);
            }
            this.f53645h = new Handler(Looper.getMainLooper());
            ViewPager2 viewPager27 = this.f53646i;
            if (viewPager27 == null) {
                Intrinsics.z("viewPager2");
                viewPager27 = null;
            }
            viewPager27.registerOnPageChangeCallback(new a(operateItem, this));
            BannerBean banner2 = operateItem.getBanner();
            if (banner2 == null || (interval = banner2.getInterval()) == null || (v11 = StringsKt.v(interval)) == null) {
                i11 = 0;
            } else {
                i11 = v11.intValue();
            }
            long j11 = ((long) i11) * 1000;
            if (j11 <= 0) {
                j11 = this.f53648k;
            }
            this.f53648k = j11;
            int i13 = this.f53647j;
            if (i13 < 0) {
                i13 = 1073741823 - (1073741823 % list.size());
            }
            ViewPager2 viewPager28 = this.f53646i;
            if (viewPager28 == null) {
                Intrinsics.z("viewPager2");
                viewPager28 = null;
            }
            viewPager28.setCurrentItem(i13, false);
            ViewPager2 viewPager29 = this.f53646i;
            if (viewPager29 == null) {
                Intrinsics.z("viewPager2");
            } else {
                viewPager22 = viewPager29;
            }
            RecyclerView.Adapter adapter = viewPager22.getAdapter();
            Intrinsics.f(adapter, "null cannot be cast to non-null type com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter");
            this.f53653p = (SubHorizontalViewPagerAdapter) adapter;
            this.f53652o = operateItem;
        }
    }

    public int l() {
        return PostItemType.HORIZONTAL_BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_horizontal_banner;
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
        if (this.f53650m && (handler = this.f53645h) != null) {
            handler.removeCallbacks(this.f53654q);
        }
    }

    public void onResume(u uVar) {
        Handler handler;
        Intrinsics.h(uVar, "owner");
        e.d(this, uVar);
        if (this.f53650m && (handler = this.f53645h) != null) {
            handler.postDelayed(this.f53654q, this.f53648k);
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
        this.f53650m = true;
        Handler handler = this.f53645h;
        if (handler != null) {
            handler.postDelayed(this.f53654q, this.f53648k);
        }
        K();
    }

    public void u(BaseViewHolder baseViewHolder) {
        Intrinsics.h(baseViewHolder, "holder");
        super.u(baseViewHolder);
        this.f53650m = false;
        Handler handler = this.f53645h;
        if (handler != null) {
            handler.removeCallbacks(this.f53654q);
        }
        N();
    }
}
