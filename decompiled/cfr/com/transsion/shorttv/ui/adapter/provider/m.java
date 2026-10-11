/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.d;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.to.aboomy.pager2banner.Banner;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.bean.BannerBean;
import com.transsion.shorttv.bean.BannerData;
import com.transsion.shorttv.bean.Image;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.ShortTvItemType;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.ShortTVBannerAdapter;
import com.transsion.shorttv.ui.adapter.provider.k;
import com.transsion.shorttv.ui.adapter.provider.l;
import com.transsion.shorttv.ui.widget.ShortTVBannerView;
import com.transsion.shorttv.utils.a;
import ds.c;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public final class m
extends BaseItemProvider {
    private final Fragment e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final int i;
    private ShortTVBannerAdapter j;
    private final Lazy k;
    private int l;
    private long m;

    public m(Fragment object, String string2, boolean bl, boolean bl2) {
        int n8;
        Intrinsics.h(object, "fragment");
        Intrinsics.h(string2, "pageName");
        this.e = object;
        this.f = string2;
        this.g = bl;
        this.h = bl2;
        this.i = n8 = d.c();
        object = new l(this);
        this.k = object = LazyKt.b((Function0)object);
        this.l = -1;
    }

    public static /* synthetic */ void A(m m8, View view) {
        com.transsion.shorttv.ui.adapter.provider.m.K(m8, view);
    }

    public static final /* synthetic */ int B(m m8) {
        return m8.l;
    }

    public static final /* synthetic */ Fragment C(m m8) {
        return m8.e;
    }

    public static final /* synthetic */ void D(m m8) {
        m8.M();
    }

    public static final /* synthetic */ void E(m m8, View view, int n8, int n9, float f9) {
        m8.O(view, n8, n9, f9);
    }

    public static final /* synthetic */ void F(m m8, long l8) {
        m8.m = l8;
    }

    public static final /* synthetic */ void G(m m8, int n8) {
        m8.l = n8;
    }

    private static final a H(m object) {
        object = ((m)object).f;
        a a9 = new a((String)object);
        return a9;
    }

    private static final Unit J(m m8, View view, int n8, BannerData bannerData) {
        Intrinsics.h(view, "<unused var>");
        Intrinsics.h(bannerData, "item");
        m8.N(n8, bannerData);
        return Unit.a;
    }

    private static final void K(m m8, View view) {
        m8.O(view, 0, 0, 0.0f);
    }

    private final a L() {
        return (a)this.k.getValue();
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void M() {
        int n8;
        m m8 = this;
        int n9 = this.l;
        if (n9 < 0) return;
        Object object = this.j;
        if (object != null && (object = ((ShortTVBannerAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        if (n9 >= n8) {
            return;
        }
        long l8 = m8.m;
        long l9 = 0L;
        long l10 = l8 - l9;
        n9 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n9 > 0) {
            l8 = System.currentTimeMillis();
            l9 = m8.m;
            l9 = l8 - l9;
        }
        long l11 = l9;
        Object object2 = m8.j;
        if (object2 == null) return;
        if ((object2 = ((ShortTVBannerAdapter)object2).getData()) == null) return;
        n8 = m8.l;
        if ((object2 = (BannerData)object2.get(n8)) == null) return;
        a a9 = this.L();
        String string2 = m8.f;
        object = ShortTvItemType.BANNER;
        String string3 = ((ShortTvItemType)((Object)object)).getValue();
        String string4 = ((BannerData)object2).getSubjectId();
        Object object3 = ((BannerData)object2).getOps();
        Object object4 = object3 == null && (object3 = (object3 = ((BannerData)object2).getSubject()) != null ? ((Subject)object3).getOps() : null) == null ? (object = ((ShortTvItemType)((Object)object)).getValue()) : object3;
        Boolean bl = ((BannerData)object2).getHasResource();
        String string5 = ((BannerData)object2).getDeepLink();
        n8 = m8.l;
        Integer n10 = n8;
        object = ((BannerData)object2).getImage();
        Object object5 = object != null ? (object = ((Image)object).getUrl()) : null;
        n9 = ((BannerData)object2).getBuiltIn() ? 1 : 0;
        Boolean bl2 = n9 != 0;
        int n11 = 4112;
        String string6 = "opt";
        com.transsion.shorttv.utils.a.b(a9, string2, string6, string3, string4, null, (String)object4, bl, string5, n10, (String)object5, l11, bl2, null, n11, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void N(int n8, BannerData bannerData) {
        boolean bl;
        Object object = this.L();
        Object object2 = this.f;
        ShortTvItemType shortTvItemType = ShortTvItemType.BANNER;
        CharSequence charSequence = shortTvItemType.getValue();
        String string2 = bannerData.getSubjectId();
        Boolean bl2 = bannerData.getHasResource();
        String string3 = bannerData.getDeepLink();
        Integer n9 = n8;
        Object object3 = bannerData.getImage();
        if (object3 != null) {
            object3 = ((Image)object3).getUrl();
        } else {
            bl = false;
            object3 = null;
        }
        Object object4 = object3;
        bl = bannerData.getBuiltIn();
        Boolean bl3 = bl;
        int n10 = 4272;
        object3 = "opt";
        com.transsion.shorttv.utils.a.d((a)object, (String)object2, (String)object3, (String)charSequence, string2, null, null, bl2, null, string3, n9, (String)object4, bl3, null, n10, null);
        object = bannerData.getDeepLink();
        if (object != null) {
            object2 = zr.a.a;
            object3 = shortTvItemType.getValue();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append("&ops=");
            ((StringBuilder)charSequence).append((String)object3);
            object = Uri.parse(((StringBuilder)charSequence).toString());
            object = ((zr.a)object2).a((Uri)object);
            if (object != null) {
                c.j((Uri)object);
            }
        }
    }

    private final void O(View view, int n8, int n9, float f9) {
        Object object = this.j;
        Object object2 = null;
        object = object != null && (object = ((ShortTVBannerAdapter)object).getData()) != null ? (BannerData)object.get(n8) : null;
        Object object3 = this.j;
        if (object3 != null && (object3 = ((ShortTVBannerAdapter)object3).getData()) != null) {
            object2 = (BannerData)object3.get(n9);
        }
        if (object != null && (object = ((BannerData)object).getImage()) != null && (object = ((Image)object).getAverageHueDark()) != null && object2 != null && (object2 = ((BannerData)object2).getImage()) != null && (object2 = ((Image)object2).getAverageHueDark()) != null) {
            if (n8 == n9) {
                n8 = Color.parseColor((String)object);
            } else {
                n8 = Color.parseColor((String)object);
                n9 = Color.parseColor((String)object2);
                n8 = i00.a.a(f9, n8, n9);
            }
            n9 = 0;
            int[] nArray = new int[]{n8, 0};
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, nArray);
            view.setBackground(gradientDrawable);
        }
    }

    public static /* synthetic */ a y(m m8) {
        return com.transsion.shorttv.ui.adapter.provider.m.H(m8);
    }

    public static /* synthetic */ Unit z(m m8, View view, int n8, BannerData bannerData) {
        return com.transsion.shorttv.ui.adapter.provider.m.J(m8, view, n8, bannerData);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void I(BaseViewHolder object, OperateItem object2) {
        Intrinsics.h(object, "helper");
        Object object3 = "item";
        Intrinsics.h(object2, (String)object3);
        object2 = ((OperateItem)object2).getBanner();
        if (object2 == null) return;
        if ((object2 = ((BannerBean)object2).getBanners()) == null) {
            return;
        }
        int n8 = R$id.v_banner_bg;
        object3 = ((BaseViewHolder)object).getView(n8);
        int n9 = R$id.v_top_space;
        ((BaseViewHolder)object).getView(n9);
        n9 = R$id.v_bar_space;
        Object object4 = ((BaseViewHolder)object).getView(n9);
        ArrayList arrayList = ((View)object4).getLayoutParams();
        if (arrayList == null) {
            object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            throw object;
        }
        arrayList = (ConstraintLayout$b)((Object)arrayList);
        int n10 = this.i;
        int n11 = this.h;
        n11 = n11 != 0 ? 50 : 10;
        n11 = yr.a.a(n11);
        ((ViewGroup.MarginLayoutParams)((Object)arrayList)).height = n10 += n11;
        ((View)object4).setLayoutParams((ViewGroup.LayoutParams)((Object)arrayList));
        n9 = R$id.banner;
        object = (ShortTVBannerView)((BaseViewHolder)object).getView(n9);
        object4 = new ShortTVBannerAdapter();
        arrayList = new ArrayList(this);
        ((ShortTVBannerAdapter)object4).k((Function3)((Object)arrayList));
        ((Banner)object).setAutoTurningTime(4000L);
        long l8 = 1000L;
        ((Banner)object).setPagerScrollDuration(l8);
        int n12 = this.g;
        n12 = n12 != 0 ? 3 : 1;
        n12 = a0.a((float)n12 * 44.0f);
        n10 = a0.a(16.0f);
        ((Banner)object).setPageMargin(n12, n10);
        arrayList = new ArrayList();
        ((Banner)object).addPageTransformer((ViewPager2$PageTransformer)((Object)arrayList));
        arrayList = new ArrayList(this, (View)object3);
        ((Banner)object).setOuterPageChangeListener((ViewPager2$OnPageChangeCallback)((Object)arrayList));
        ((Banner)object).setAdapter((RecyclerView$Adapter)object4);
        arrayList = new ArrayList();
        object2 = (Collection)object2;
        arrayList.addAll(object2);
        ((ShortTVBannerAdapter)object4).setData(arrayList);
        object2 = new k(this, (View)object3);
        ((View)object).post((Runnable)object2);
    }

    public int l() {
        return ShortTvItemType.BANNER.ordinal();
    }

    public int m() {
        return R$layout.short_tv_view_banner;
    }
}

