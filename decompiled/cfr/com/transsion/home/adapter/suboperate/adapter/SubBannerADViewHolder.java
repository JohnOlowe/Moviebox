/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView$b0;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.blankj.utilcode.util.y;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.Target;
import com.hisavana.common.bean.TAdNativeInfo;
import com.hisavana.common.bean.TAdNativeInfo$Image;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.b;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.gslb.GslbSdk;
import com.transsion.home.R$id;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder$a;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder$renderHiADMask$1;
import com.transsion.home.adapter.suboperate.adapter.f;
import com.transsion.home.adapter.trending.BannerADDataHelper;
import com.transsion.home.bean.BannerData;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.v1;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class SubBannerADViewHolder
extends RecyclerView$b0 {
    public static final SubBannerADViewHolder$a h;
    public static final int i;
    private static final int j;
    private static final int k;
    private static final int l;
    private static final int m;
    private final View a;
    private final View b;
    private final View c;
    private final FrameLayout d;
    private final NativeWrapperAdView e;
    private r f;
    private n0 g;

    static {
        SubBannerADViewHolder$a subBannerADViewHolder$a;
        h = subBannerADViewHolder$a = new SubBannerADViewHolder$a(null);
        i = 8;
        j = Color.parseColor("#101114");
        k = a0.a(237.0f);
        l = a0.a(37.0f);
        m = a0.a(57.0f);
    }

    public SubBannerADViewHolder(View view) {
        Intrinsics.h(view, "itemView");
        super(view);
        int n8 = R$id.home_sub_pager_items_status;
        Object object = view.findViewById(n8);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        this.a = object;
        n8 = R$id.home_sub_pager_items_space;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        this.b = object;
        n8 = R$id.home_sub_pager_items_top_mask;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        this.c = object;
        n8 = R$id.home_sub_pager_items_container;
        object = view.findViewById(n8);
        Intrinsics.g(object, string2);
        object = (FrameLayout)object;
        this.d = object;
        n8 = R$id.nativeView;
        view = view.findViewById(n8);
        Intrinsics.g(view, string2);
        view = (NativeWrapperAdView)view;
        this.e = view;
    }

    public static /* synthetic */ void f(SubBannerADViewHolder subBannerADViewHolder) {
        SubBannerADViewHolder.n(subBannerADViewHolder);
    }

    public static final /* synthetic */ n0 g(SubBannerADViewHolder subBannerADViewHolder) {
        return subBannerADViewHolder.g;
    }

    public static final /* synthetic */ void h(SubBannerADViewHolder subBannerADViewHolder, int n8) {
        subBannerADViewHolder.m(n8);
    }

    private final GradientDrawable j(String object) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        int n8 = 4;
        int n9 = Color.parseColor(StringsKt.Q((String)object, "#", "#ff", false, n8, null));
        int n10 = Color.parseColor(StringsKt.Q((String)object, "#", "#ff", false, n8, null));
        int n11 = Color.parseColor(StringsKt.Q((String)object, "#", "#00", false, 4, null));
        object = new int[]{n9, n10, n11};
        gradientDrawable.setColors((int[])object);
        object = GradientDrawable.Orientation.TOP_BOTTOM;
        gradientDrawable.setOrientation((GradientDrawable.Orientation)((Object)object));
        return gradientDrawable;
    }

    private final void l(TAdNativeInfo object) {
        boolean bl;
        Object object2 = this.e.getLayoutParams();
        if (object2 != null) {
            int n8;
            ((ViewGroup.LayoutParams)object2).height = n8 = -2;
        }
        if ((object = (object = ((TAdNativeInfo)object).getImageList()) != null && (object = (TAdNativeInfo$Image)CollectionsKt.k0((List)object)) != null ? ((TAdNativeInfo$Image)object).getUrl() : null) != null && !(bl = StringsKt.q0((CharSequence)object))) {
            object = Glide.with(GslbSdk.context).asBitmap().load((String)object);
            object2 = new SubBannerADViewHolder$renderHiADMask$1(this);
            ((RequestBuilder)object).into((Target)object2);
            return;
        }
        this.m(-16777216);
    }

    private final void m(int n8) {
        Object object = StringCompanionObject.a;
        object = Locale.ROOT;
        Object[] objectArray = Integer.valueOf(0xFFFFFF & n8);
        int n9 = 1;
        Object[] objectArray2 = new Object[n9];
        objectArray2[0] = objectArray;
        objectArray = Arrays.copyOf(objectArray2, n9);
        object = String.format((Locale)object, "#%06X", objectArray);
        Intrinsics.g(object, "format(...)");
        this.a.setBackgroundColor(n8);
        this.b.setBackgroundColor(n8);
        View view = this.c;
        object = this.j((String)object);
        view.setBackground((Drawable)object);
        view = this.e;
        object = new f(this);
        view.post((Runnable)object);
    }

    private static final void n(SubBannerADViewHolder subBannerADViewHolder) {
        int n8;
        NativeWrapperAdView nativeWrapperAdView = subBannerADViewHolder.e;
        int n9 = nativeWrapperAdView.getMeasuredHeight();
        int n10 = 1;
        n8 = n9 == 0 ? l : (n9 < (n8 = 10) ? n10 : k - n9);
        Object object = subBannerADViewHolder.b.getLayoutParams();
        int n11 = m;
        ((ViewGroup.LayoutParams)object).height = n10 = RangesKt.m(n8, n10, n11);
        a$a a$a = lg.a.a;
        n10 = subBannerADViewHolder.b.getLayoutParams().height;
        object = new StringBuilder();
        ((StringBuilder)object).append("nativeViewHeight: ");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", space height: ");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", space.layoutParams.height: ");
        ((StringBuilder)object).append(n10);
        String string2 = ((StringBuilder)object).toString();
        a$a.f(a$a, "BannerADDataHelper", string2, false, 4, null);
        subBannerADViewHolder.b.requestLayout();
        jg.c.k(subBannerADViewHolder.b);
    }

    public final void i(BannerData object) {
        Object object2;
        int n8;
        Object[] objectArray;
        int n9;
        int n10 = 0;
        Object object3 = null;
        Object object4 = this.g;
        int n11 = 1;
        Object object5 = null;
        if (object4 == null || (n9 = o0.g((n0)object4)) != n11) {
            object4 = y0.c();
            objectArray = v1.b(null, n11, null);
            this.g = object4 = o0.a(((AbstractCoroutineContextElement)object4).plus((CoroutineContext)objectArray));
        }
        object4 = this.a.getLayoutParams();
        ((ViewGroup.LayoutParams)object4).height = n8 = com.blankj.utilcode.util.d.c();
        object4 = this.d.getLayoutParams();
        n8 = y.e() * 9 / 16;
        float f9 = 44.0f;
        int n12 = a0.a(f9);
        ((ViewGroup.LayoutParams)object4).height = n8 += n12;
        object4 = this.f;
        if (object4 == null) {
            object4 = cy.b.a;
            objectArray = this.itemView.getContext();
            Intrinsics.g(objectArray, "getContext(...)");
            object2 = "TrendingNativeBannerScene";
            this.f = object4 = ((cy.b)object4).a((Context)objectArray, (String)object2);
        }
        object4 = BannerADDataHelper.a;
        objectArray = this.e;
        object2 = this.f;
        BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = object != null ? object.getBiddingAdData() : null;
        ((BannerADDataHelper)object4).i((NativeWrapperAdView)objectArray, (r)object2, biddingIntermediateMaterialBean);
        if (object != null && (object = object.getBiddingAdData()) != null) {
            this.b.getLayoutParams().height = 0;
            jg.c.g(this.b);
            object4 = object.getNativeInfo();
            if (object4 != null) {
                this.l((TAdNativeInfo)object4);
            } else if ((object = object.getPlans()) != null) {
                int n13;
                object4 = this.e.getLayoutParams();
                if (object4 != null) {
                    ((ViewGroup.LayoutParams)object4).height = n8 = -1;
                }
                if ((object = ((b)(object4 = com.transsion.ad.monopoly.plan.b.a)).b((AdPlans)object)) != null) {
                    object = object.getAverageHueDark();
                } else {
                    n13 = 0;
                    object = null;
                }
                if (object != null && (n9 = (int)(StringsKt.c0((CharSequence)object, (CharSequence)(object4 = "#"), false, n8 = 2, null) ? 1 : 0)) == n11) {
                    n10 = Color.parseColor((String)object);
                    object4 = this.a;
                    ((View)object4).setBackgroundColor(n10);
                    object3 = this.c;
                    object = this.j((String)object);
                    ((View)object3).setBackground((Drawable)object);
                } else {
                    n13 = j;
                    this.a.setBackgroundColor(n13);
                    object4 = this.c;
                    object5 = StringCompanionObject.a;
                    object5 = Locale.ROOT;
                    n8 = 0xFFFFFF;
                    object = n13 &= n8;
                    objectArray = new Object[n11];
                    objectArray[0] = object;
                    object = Arrays.copyOf(objectArray, n11);
                    object = String.format((Locale)object5, "#%06X", object);
                    object3 = "format(...)";
                    Intrinsics.g(object, (String)object3);
                    object = this.j((String)object);
                    ((View)object4).setBackground((Drawable)object);
                }
            }
        }
    }

    public final void k() {
        BannerADDataHelper.a.n();
        n0 n02 = this.g;
        if (n02 != null) {
            int n8 = 1;
            o0.d(n02, null, n8, null);
        }
    }
}

