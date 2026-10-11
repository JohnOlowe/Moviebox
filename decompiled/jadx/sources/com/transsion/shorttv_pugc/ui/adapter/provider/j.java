package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.to.aboomy.pager2banner.b;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv_pugc.bean.BannerBean;
import com.transsion.shorttv_pugc.bean.BannerData;
import com.transsion.shorttv_pugc.bean.Image;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.bean.ShortTvItemType;
import com.transsion.shorttv_pugc.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv_pugc.ui.widget.ShortTVBannerView;
import com.transsion.web.api.WebConstants;
import ds.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class j extends BaseItemProvider {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Fragment f66280e;

    /* renamed from: f  reason: collision with root package name */
    private final String f66281f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f66282g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f66283h;

    /* renamed from: i  reason: collision with root package name */
    private final int f66284i = d.c();

    /* renamed from: j  reason: collision with root package name */
    private ShortTVBannerAdapter f66285j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f66286k = LazyKt.b(new g(this));
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f66287l = -1;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public long f66288m;

    /* compiled from: source */
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f66289a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f66290b;

        a(j jVar, View view) {
            this.f66289a = jVar;
            this.f66290b = view;
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            j jVar = this.f66289a;
            jVar.O(this.f66290b, i11, jVar.f66287l, f11);
        }

        public void onPageSelected(int i11) {
            if (this.f66289a.f66280e.isResumed()) {
                this.f66289a.M();
                this.f66289a.f66288m = System.currentTimeMillis();
            }
            this.f66289a.f66287l = i11;
        }
    }

    public j(Fragment fragment, String str, boolean z10, boolean z11) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, "pageName");
        this.f66280e = fragment;
        this.f66281f = str;
        this.f66282g = z10;
        this.f66283h = z11;
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv_pugc.utils.a H(j jVar) {
        return new com.transsion.shorttv_pugc.utils.a(jVar.f66281f);
    }

    /* access modifiers changed from: private */
    public static final Unit J(j jVar, View view, int i11, BannerData bannerData) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(bannerData, WebConstants.FIELD_ITEM);
        jVar.N(i11, bannerData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void K(j jVar, View view) {
        jVar.O(view, 0, 0, 0.0f);
    }

    private final com.transsion.shorttv_pugc.utils.a L() {
        return (com.transsion.shorttv_pugc.utils.a) this.f66286k.getValue();
    }

    /* access modifiers changed from: private */
    public final void M() {
        int i11;
        List data;
        BannerData bannerData;
        String str;
        List data2;
        int i12 = this.f66287l;
        if (i12 >= 0) {
            ShortTVBannerAdapter shortTVBannerAdapter = this.f66285j;
            if (shortTVBannerAdapter == null || (data2 = shortTVBannerAdapter.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data2.size();
            }
            if (i12 < i11) {
                long j11 = 0;
                if (this.f66288m > 0) {
                    j11 = System.currentTimeMillis() - this.f66288m;
                }
                long j12 = j11;
                ShortTVBannerAdapter shortTVBannerAdapter2 = this.f66285j;
                if (shortTVBannerAdapter2 != null && (data = shortTVBannerAdapter2.getData()) != null && (bannerData = (BannerData) data.get(this.f66287l)) != null) {
                    com.transsion.shorttv_pugc.utils.a L = L();
                    String str2 = this.f66281f;
                    String value = ShortTvItemType.BANNER.getValue();
                    String subjectId = bannerData.getSubjectId();
                    Boolean hasResource = bannerData.getHasResource();
                    String deepLink = bannerData.getDeepLink();
                    Integer valueOf = Integer.valueOf(this.f66287l);
                    Image image = bannerData.getImage();
                    if (image != null) {
                        str = image.getUrl();
                    } else {
                        str = null;
                    }
                    com.transsion.shorttv_pugc.utils.a.b(L, str2, "opt", value, subjectId, (String) null, (String) null, hasResource, deepLink, valueOf, str, j12, Boolean.valueOf(bannerData.getBuiltIn()), (String) null, 4144, (Object) null);
                }
            }
        }
    }

    private final void N(int i11, BannerData bannerData) {
        String str;
        com.transsion.shorttv_pugc.utils.a L = L();
        String str2 = this.f66281f;
        ShortTvItemType shortTvItemType = ShortTvItemType.BANNER;
        String value = shortTvItemType.getValue();
        String subjectId = bannerData.getSubjectId();
        Boolean hasResource = bannerData.getHasResource();
        String deepLink = bannerData.getDeepLink();
        Integer valueOf = Integer.valueOf(i11);
        Image image = bannerData.getImage();
        if (image != null) {
            str = image.getUrl();
        } else {
            str = null;
        }
        com.transsion.shorttv_pugc.utils.a.d(L, str2, "opt", value, subjectId, (String) null, (String) null, hasResource, (Boolean) null, deepLink, valueOf, str, Boolean.valueOf(bannerData.getBuiltIn()), (String) null, 4272, (Object) null);
        String deepLink2 = bannerData.getDeepLink();
        if (deepLink2 != null) {
            dt.a aVar = dt.a.f72919a;
            String value2 = shortTvItemType.getValue();
            Uri a11 = aVar.a(Uri.parse(deepLink2 + "&ops=" + value2));
            if (a11 != null) {
                c.j(a11);
            }
        }
    }

    /* access modifiers changed from: private */
    public final void O(View view, int i11, int i12, float f11) {
        BannerData bannerData;
        Image image;
        String averageHueDark;
        Image image2;
        String averageHueDark2;
        int i13;
        List data;
        List data2;
        ShortTVBannerAdapter shortTVBannerAdapter = this.f66285j;
        BannerData bannerData2 = null;
        if (shortTVBannerAdapter == null || (data2 = shortTVBannerAdapter.getData()) == null) {
            bannerData = null;
        } else {
            bannerData = (BannerData) data2.get(i11);
        }
        ShortTVBannerAdapter shortTVBannerAdapter2 = this.f66285j;
        if (!(shortTVBannerAdapter2 == null || (data = shortTVBannerAdapter2.getData()) == null)) {
            bannerData2 = (BannerData) data.get(i12);
        }
        if (bannerData != null && (image = bannerData.getImage()) != null && (averageHueDark = image.getAverageHueDark()) != null && bannerData2 != null && (image2 = bannerData2.getImage()) != null && (averageHueDark2 = image2.getAverageHueDark()) != null) {
            if (i11 == i12) {
                i13 = Color.parseColor(averageHueDark);
            } else {
                i13 = i00.a.a(f11, Color.parseColor(averageHueDark), Color.parseColor(averageHueDark2));
            }
            view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{i13, 0}));
        }
    }

    /* renamed from: I */
    public void b(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        List<BannerData> banners;
        int i11;
        int i12;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(operateItem, WebConstants.FIELD_ITEM);
        BannerBean banner = operateItem.getBanner();
        if (banner != null && (banners = banner.getBanners()) != null) {
            View view = baseViewHolder.getView(R$id.v_banner_bg);
            baseViewHolder.getView(R$id.v_top_space);
            View view2 = baseViewHolder.getView(R$id.v_bar_space);
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
                int i13 = this.f66284i;
                if (this.f66283h) {
                    i11 = 50;
                } else {
                    i11 = 10;
                }
                bVar.height = i13 + ct.a.a(i11);
                view2.setLayoutParams(bVar);
                ShortTVBannerView shortTVBannerView = (ShortTVBannerView) baseViewHolder.getView(R$id.banner);
                ShortTVBannerAdapter shortTVBannerAdapter = new ShortTVBannerAdapter();
                shortTVBannerAdapter.k(new h(this));
                shortTVBannerView.setAutoTurningTime(4000);
                shortTVBannerView.setPagerScrollDuration(1000);
                if (this.f66282g) {
                    i12 = 3;
                } else {
                    i12 = 1;
                }
                shortTVBannerView.setPageMargin(a0.a(((float) i12) * 44.0f), a0.a(16.0f));
                shortTVBannerView.addPageTransformer(new b());
                shortTVBannerView.setOuterPageChangeListener(new a(this, view));
                shortTVBannerView.setAdapter(shortTVBannerAdapter);
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(banners);
                shortTVBannerAdapter.setData(arrayList);
                shortTVBannerView.post(new i(this, view));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    public int l() {
        return ShortTvItemType.BANNER.ordinal();
    }

    public int m() {
        return R$layout.pugc_short_tv_view_banner;
    }
}
