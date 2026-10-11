package com.transsion.shorttv.ui.adapter.provider;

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
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv.ui.widget.ShortTVBannerView;
import com.transsion.web.api.WebConstants;
import ds.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class m extends BaseItemProvider {
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final Fragment f65394e;

    /* renamed from: f  reason: collision with root package name */
    private final String f65395f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f65396g;

    /* renamed from: h  reason: collision with root package name */
    private final boolean f65397h;

    /* renamed from: i  reason: collision with root package name */
    private final int f65398i = d.c();

    /* renamed from: j  reason: collision with root package name */
    private ShortTVBannerAdapter f65399j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f65400k = LazyKt.b(new l(this));
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f65401l = -1;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public long f65402m;

    /* compiled from: source */
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ m f65403a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f65404b;

        a(m mVar, View view) {
            this.f65403a = mVar;
            this.f65404b = view;
        }

        public void onPageScrolled(int i11, float f11, int i12) {
            m mVar = this.f65403a;
            mVar.O(this.f65404b, i11, mVar.f65401l, f11);
        }

        public void onPageSelected(int i11) {
            if (this.f65403a.f65394e.isResumed()) {
                this.f65403a.M();
                this.f65403a.f65402m = System.currentTimeMillis();
            }
            this.f65403a.f65401l = i11;
        }
    }

    public m(Fragment fragment, String str, boolean z10, boolean z11) {
        Intrinsics.h(fragment, "fragment");
        Intrinsics.h(str, "pageName");
        this.f65394e = fragment;
        this.f65395f = str;
        this.f65396g = z10;
        this.f65397h = z11;
    }

    /* access modifiers changed from: private */
    public static final com.transsion.shorttv.utils.a H(m mVar) {
        return new com.transsion.shorttv.utils.a(mVar.f65395f);
    }

    /* access modifiers changed from: private */
    public static final Unit J(m mVar, View view, int i11, BannerData bannerData) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(bannerData, WebConstants.FIELD_ITEM);
        mVar.N(i11, bannerData);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void K(m mVar, View view) {
        mVar.O(view, 0, 0, 0.0f);
    }

    private final com.transsion.shorttv.utils.a L() {
        return (com.transsion.shorttv.utils.a) this.f65400k.getValue();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0088  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void M() {
        /*
            r22 = this;
            r0 = r22
            int r1 = r0.f65401l
            if (r1 < 0) goto L_0x009d
            com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter r2 = r0.f65399j
            if (r2 == 0) goto L_0x0015
            java.util.List r2 = r2.getData()
            if (r2 == 0) goto L_0x0015
            int r2 = r2.size()
            goto L_0x0016
        L_0x0015:
            r2 = 0
        L_0x0016:
            if (r1 < r2) goto L_0x001a
            goto L_0x009d
        L_0x001a:
            long r1 = r0.f65402m
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 > 0) goto L_0x0025
        L_0x0022:
            r16 = r3
            goto L_0x002e
        L_0x0025:
            long r1 = java.lang.System.currentTimeMillis()
            long r3 = r0.f65402m
            long r3 = r1 - r3
            goto L_0x0022
        L_0x002e:
            com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter r1 = r0.f65399j
            if (r1 == 0) goto L_0x009d
            java.util.List r1 = r1.getData()
            if (r1 == 0) goto L_0x009d
            int r2 = r0.f65401l
            java.lang.Object r1 = r1.get(r2)
            com.transsion.shorttv.bean.BannerData r1 = (com.transsion.shorttv.bean.BannerData) r1
            if (r1 == 0) goto L_0x009d
            com.transsion.shorttv.utils.a r5 = r22.L()
            java.lang.String r6 = r0.f65395f
            com.transsion.shorttv.bean.ShortTvItemType r2 = com.transsion.shorttv.bean.ShortTvItemType.BANNER
            java.lang.String r8 = r2.getValue()
            java.lang.String r9 = r1.getSubjectId()
            java.lang.String r3 = r1.getOps()
            r4 = 0
            if (r3 != 0) goto L_0x006d
            com.transsion.shorttv.bean.Subject r3 = r1.getSubject()
            if (r3 == 0) goto L_0x0064
            java.lang.String r3 = r3.getOps()
            goto L_0x0065
        L_0x0064:
            r3 = r4
        L_0x0065:
            if (r3 != 0) goto L_0x006d
            java.lang.String r2 = r2.getValue()
            r11 = r2
            goto L_0x006e
        L_0x006d:
            r11 = r3
        L_0x006e:
            java.lang.Boolean r12 = r1.getHasResource()
            java.lang.String r13 = r1.getDeepLink()
            int r2 = r0.f65401l
            java.lang.Integer r14 = java.lang.Integer.valueOf(r2)
            com.transsion.shorttv.bean.Image r2 = r1.getImage()
            if (r2 == 0) goto L_0x0088
            java.lang.String r2 = r2.getUrl()
            r15 = r2
            goto L_0x0089
        L_0x0088:
            r15 = r4
        L_0x0089:
            boolean r1 = r1.getBuiltIn()
            java.lang.Boolean r18 = java.lang.Boolean.valueOf(r1)
            r20 = 4112(0x1010, float:5.762E-42)
            r21 = 0
            java.lang.String r7 = "opt"
            r10 = 0
            r19 = 0
            com.transsion.shorttv.utils.a.b(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.ui.adapter.provider.m.M():void");
    }

    private final void N(int i11, BannerData bannerData) {
        String str;
        com.transsion.shorttv.utils.a L = L();
        String str2 = this.f65395f;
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
        com.transsion.shorttv.utils.a.d(L, str2, "opt", value, subjectId, (String) null, (String) null, hasResource, (Boolean) null, deepLink, valueOf, str, Boolean.valueOf(bannerData.getBuiltIn()), (String) null, 4272, (Object) null);
        String deepLink2 = bannerData.getDeepLink();
        if (deepLink2 != null) {
            zr.a aVar = zr.a.f77579a;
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
        ShortTVBannerAdapter shortTVBannerAdapter = this.f65399j;
        BannerData bannerData2 = null;
        if (shortTVBannerAdapter == null || (data2 = shortTVBannerAdapter.getData()) == null) {
            bannerData = null;
        } else {
            bannerData = (BannerData) data2.get(i11);
        }
        ShortTVBannerAdapter shortTVBannerAdapter2 = this.f65399j;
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
                int i13 = this.f65398i;
                if (this.f65397h) {
                    i11 = 50;
                } else {
                    i11 = 10;
                }
                bVar.height = i13 + yr.a.a(i11);
                view2.setLayoutParams(bVar);
                ShortTVBannerView shortTVBannerView = (ShortTVBannerView) baseViewHolder.getView(R$id.banner);
                ShortTVBannerAdapter shortTVBannerAdapter = new ShortTVBannerAdapter();
                shortTVBannerAdapter.k(new j(this));
                shortTVBannerView.setAutoTurningTime(4000);
                shortTVBannerView.setPagerScrollDuration(1000);
                if (this.f65396g) {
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
                shortTVBannerView.post(new k(this, view));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
    }

    public int l() {
        return ShortTvItemType.BANNER.ordinal();
    }

    public int m() {
        return R$layout.short_tv_view_banner;
    }
}
