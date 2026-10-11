package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.MbAdImage;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.gslb.GslbSdk;
import com.transsion.gslb.Utils;
import com.transsion.home.R$id;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.bean.BannerData;
import cy.b;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class SubBannerADViewHolder extends RecyclerView.b0 {

    /* renamed from: h  reason: collision with root package name */
    public static final a f53542h = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public static final int f53543i = 8;

    /* renamed from: j  reason: collision with root package name */
    private static final int f53544j = Color.parseColor("#101114");

    /* renamed from: k  reason: collision with root package name */
    private static final int f53545k = a0.a(237.0f);

    /* renamed from: l  reason: collision with root package name */
    private static final int f53546l = a0.a(37.0f);

    /* renamed from: m  reason: collision with root package name */
    private static final int f53547m = a0.a(57.0f);

    /* renamed from: a  reason: collision with root package name */
    private final View f53548a;

    /* renamed from: b  reason: collision with root package name */
    private final View f53549b;

    /* renamed from: c  reason: collision with root package name */
    private final View f53550c;

    /* renamed from: d  reason: collision with root package name */
    private final FrameLayout f53551d;

    /* renamed from: e  reason: collision with root package name */
    private final NativeWrapperAdView f53552e;

    /* renamed from: f  reason: collision with root package name */
    private r f53553f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public n0 f53554g;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubBannerADViewHolder(View view) {
        super(view);
        Intrinsics.h(view, "itemView");
        View findViewById = view.findViewById(R$id.home_sub_pager_items_status);
        Intrinsics.g(findViewById, "findViewById(...)");
        this.f53548a = findViewById;
        View findViewById2 = view.findViewById(R$id.home_sub_pager_items_space);
        Intrinsics.g(findViewById2, "findViewById(...)");
        this.f53549b = findViewById2;
        View findViewById3 = view.findViewById(R$id.home_sub_pager_items_top_mask);
        Intrinsics.g(findViewById3, "findViewById(...)");
        this.f53550c = findViewById3;
        View findViewById4 = view.findViewById(R$id.home_sub_pager_items_container);
        Intrinsics.g(findViewById4, "findViewById(...)");
        this.f53551d = (FrameLayout) findViewById4;
        View findViewById5 = view.findViewById(R$id.nativeView);
        Intrinsics.g(findViewById5, "findViewById(...)");
        this.f53552e = (NativeWrapperAdView) findViewById5;
    }

    private final GradientDrawable j(String str) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        String str2 = str;
        gradientDrawable.setColors(new int[]{Color.parseColor(StringsKt.Q(str2, Utils.SEPARATOR, "#ff", false, 4, (Object) null)), Color.parseColor(StringsKt.Q(str2, Utils.SEPARATOR, "#ff", false, 4, (Object) null)), Color.parseColor(StringsKt.Q(str, Utils.SEPARATOR, "#00", false, 4, (Object) null))});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        return gradientDrawable;
    }

    private final void l(TAdNativeInfo tAdNativeInfo) {
        String str;
        TAdNativeInfo.Image image;
        ViewGroup.LayoutParams layoutParams = this.f53552e.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        List<TAdNativeInfo.Image> imageList = tAdNativeInfo.getImageList();
        if (imageList == null || (image = (TAdNativeInfo.Image) CollectionsKt.k0(imageList)) == null) {
            str = null;
        } else {
            str = image.getUrl();
        }
        if (str == null || StringsKt.q0(str)) {
            m(ViewCompat.MEASURED_STATE_MASK);
        } else {
            Glide.with(GslbSdk.context).asBitmap().load(str).into(new SubBannerADViewHolder$renderHiADMask$1(this));
        }
    }

    /* access modifiers changed from: private */
    public final void m(int i11) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
        String format = String.format(Locale.ROOT, "#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(16777215 & i11)}, 1));
        Intrinsics.g(format, "format(...)");
        this.f53548a.setBackgroundColor(i11);
        this.f53549b.setBackgroundColor(i11);
        this.f53550c.setBackground(j(format));
        this.f53552e.post(new f(this));
    }

    /* access modifiers changed from: private */
    public static final void n(SubBannerADViewHolder subBannerADViewHolder) {
        int i11;
        int measuredHeight = subBannerADViewHolder.f53552e.getMeasuredHeight();
        if (measuredHeight == 0) {
            i11 = f53546l;
        } else if (measuredHeight < 10) {
            i11 = 1;
        } else {
            i11 = f53545k - measuredHeight;
        }
        subBannerADViewHolder.f53549b.getLayoutParams().height = RangesKt.m(i11, 1, f53547m);
        a.C0299a.f(lg.a.f27369a, "BannerADDataHelper", "nativeViewHeight: " + measuredHeight + ", space height: " + i11 + ", space.layoutParams.height: " + subBannerADViewHolder.f53549b.getLayoutParams().height, false, 4, (Object) null);
        subBannerADViewHolder.f53549b.requestLayout();
        c.k(subBannerADViewHolder.f53549b);
    }

    public final void i(BannerData bannerData) {
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean;
        BiddingIntermediateMaterialBean biddingAdData;
        String str;
        n0 n0Var = this.f53554g;
        if (n0Var == null || !o0.g(n0Var)) {
            this.f53554g = o0.a(y0.c().plus(JobKt__JobKt.b((t1) null, 1, (Object) null)));
        }
        this.f53548a.getLayoutParams().height = d.c();
        this.f53551d.getLayoutParams().height = ((y.e() * 9) / 16) + a0.a(44.0f);
        if (this.f53553f == null) {
            b bVar = b.f72870a;
            Context context = this.itemView.getContext();
            Intrinsics.g(context, "getContext(...)");
            this.f53553f = bVar.a(context, "TrendingNativeBannerScene");
        }
        BannerADDataHelper bannerADDataHelper = BannerADDataHelper.f53774a;
        NativeWrapperAdView nativeWrapperAdView = this.f53552e;
        r rVar = this.f53553f;
        if (bannerData != null) {
            biddingIntermediateMaterialBean = bannerData.getBiddingAdData();
        } else {
            biddingIntermediateMaterialBean = null;
        }
        bannerADDataHelper.i(nativeWrapperAdView, rVar, biddingIntermediateMaterialBean);
        if (bannerData != null && (biddingAdData = bannerData.getBiddingAdData()) != null) {
            this.f53549b.getLayoutParams().height = 0;
            c.g(this.f53549b);
            TAdNativeInfo nativeInfo = biddingAdData.getNativeInfo();
            if (nativeInfo != null) {
                l(nativeInfo);
                return;
            }
            AdPlans plans = biddingAdData.getPlans();
            if (plans != null) {
                ViewGroup.LayoutParams layoutParams = this.f53552e.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -1;
                }
                MbAdImage b11 = com.transsion.ad.monopoly.plan.b.f51527a.b(plans);
                if (b11 != null) {
                    str = b11.getAverageHueDark();
                } else {
                    str = null;
                }
                if (str == null || !StringsKt.c0(str, Utils.SEPARATOR, false, 2, (Object) null)) {
                    int i11 = f53544j;
                    this.f53548a.setBackgroundColor(i11);
                    View view = this.f53550c;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.f74635a;
                    String format = String.format(Locale.ROOT, "#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i11 & 16777215)}, 1));
                    Intrinsics.g(format, "format(...)");
                    view.setBackground(j(format));
                    return;
                }
                this.f53548a.setBackgroundColor(Color.parseColor(str));
                this.f53550c.setBackground(j(str));
            }
        }
    }

    public final void k() {
        BannerADDataHelper.f53774a.n();
        n0 n0Var = this.f53554g;
        if (n0Var != null) {
            o0.d(n0Var, (CancellationException) null, 1, (Object) null);
        }
    }
}
