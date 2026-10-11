/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$b0;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.view.indicator.BannerIndicator;
import com.tn.lib.view.indicator.BaseIndicator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.operateUGC.adapter.BannerUGCAdapter;
import com.transsion.home.adapter.operateUGC.provider.a;
import com.transsion.home.adapter.operateUGC.provider.b;
import com.transsion.home.adapter.operateUGC.provider.c$a;
import com.transsion.home.adapter.operateUGC.provider.c$b;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class c
extends BaseItemProvider
implements f {
    private final int e;
    private final BaseHomeSubFragment f;
    private final Set g;
    private Handler h;
    private ViewPager2 i;
    private BannerIndicator j;
    private int k;
    private long l;
    private boolean m;
    private final Runnable n;

    public c(int n8, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.e = n8;
        this.f = baseHomeSubFragment;
        Object object = new LinkedHashSet();
        this.g = object;
        this.k = -1;
        this.l = 5000L;
        this.n = object = new b(this);
    }

    public static final /* synthetic */ long A(c c9) {
        return c9.l;
    }

    public static final /* synthetic */ BannerIndicator B(c c9) {
        return c9.j;
    }

    public static final /* synthetic */ Handler C(c c9) {
        return c9.h;
    }

    public static final /* synthetic */ Runnable D(c c9) {
        return c9.n;
    }

    public static final /* synthetic */ void E(c c9, int n8) {
        c9.k = n8;
    }

    private final void F() {
        Handler handler = this.h;
        if (handler != null) {
            Runnable runnable2 = this.n;
            long l8 = this.l;
            handler.postDelayed(runnable2, l8);
        }
    }

    private static final void H(c object) {
        object = ((c)object).j;
        if (object == null) {
            Intrinsics.z("circleIndicator");
            object = null;
        }
        ((View)object).requestLayout();
    }

    private static final void J(c object) {
        Object object2 = ((c)object).f;
        boolean bl = ((Fragment)object2).isVisible();
        if (bl) {
            int n8;
            int n9;
            ViewPager2 viewPager2;
            object2 = ((c)object).i;
            String string2 = "viewPager2";
            Integer n10 = null;
            if (object2 == null) {
                Intrinsics.z(string2);
                bl = false;
                object2 = null;
            }
            if ((viewPager2 = ((c)object).i) == null) {
                Intrinsics.z(string2);
                n9 = 0;
                viewPager2 = null;
            }
            n9 = viewPager2.getCurrentItem() + 1;
            object = ((c)object).i;
            if (object == null) {
                Intrinsics.z(string2);
                n8 = 0;
                object = null;
            }
            if ((object = ((ViewPager2)object).getAdapter()) != null) {
                n8 = ((RecyclerView$Adapter)object).getItemCount();
                n10 = n8;
            }
            Intrinsics.e(n10);
            n8 = n10;
            ((ViewPager2)object2).setCurrentItem(n9 %= n8);
        } else {
            object2 = ((c)object).f;
            bl = ((Fragment)object2).isAdded();
            if (bl) {
                ((c)object).F();
            }
        }
    }

    public static /* synthetic */ void y(c c9) {
        c.H(c9);
    }

    public static /* synthetic */ void z(c c9) {
        c.J(c9);
    }

    public void G(BaseViewHolder object, OperateItem object2) {
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(object2, "item");
        Object object3 = ((RecyclerView$b0)object).itemView;
        int bl = R$id.provider_ugc_banner_view_pager;
        object3 = (ViewPager2)((View)object3).findViewById(bl);
        this.i = object3;
        object3 = ((RecyclerView$b0)object).itemView;
        int n9 = R$id.provider_ugc_banner_view_scroll_helper;
        object3 = (OperateScrollableHost)((View)object3).findViewById(n9);
        boolean bl2 = true;
        ((OperateScrollableHost)object3).interceptAllEvent(bl2);
        object = ((RecyclerView$b0)object).itemView;
        int n10 = R$id.provider_ugc_banner_view_pager_indicator;
        this.j = object = (BannerIndicator)((View)object).findViewById(n10);
        object = ((OperateItem)object2).getBanner();
        if (object == null || (object = ((BannerBean)object).getBanners()) == null) {
            object = new ArrayList();
        }
        object3 = this.i;
        String string2 = "viewPager2";
        Object object4 = null;
        if (object3 == null) {
            Intrinsics.z(string2);
            n10 = 0;
            object3 = null;
        }
        int n11 = this.e;
        Object object5 = new BannerUGCAdapter((List)object, n11, this, (OperateItem)object2);
        ((ViewPager2)object3).setAdapter((RecyclerView$Adapter)object5);
        n10 = object.isEmpty() ? 1 : 0;
        if (n10 != 0) {
            return;
        }
        object3 = this.h;
        if (object3 != null) {
            object5 = this.n;
            ((Handler)object3).removeCallbacks((Runnable)object5);
        }
        object5 = Looper.getMainLooper();
        this.h = object3 = new Handler((Looper)object5);
        object3 = this.i;
        if (object3 == null) {
            Intrinsics.z(string2);
            n10 = 0;
            object3 = null;
        }
        object5 = new c$a((OperateItem)object2, this, (List)object);
        ((ViewPager2)object3).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object5);
        object3 = this.j;
        object5 = "circleIndicator";
        if (object3 == null) {
            Intrinsics.z((String)object5);
            n10 = 0;
            object3 = null;
        }
        object3 = ((BaseIndicator)object3).getIndicatorConfig();
        ((com.tn.lib.view.indicator.a)object3).s(-1);
        Context context = this.k();
        int n12 = R$color.white_20;
        n11 = androidx.core.content.b.getColor(context, n12);
        ((com.tn.lib.view.indicator.a)object3).q(n11);
        float f9 = 4.0f;
        n12 = a0.a(f9);
        ((com.tn.lib.view.indicator.a)object3).r(n12);
        float f10 = 8.0f;
        n12 = a0.a(f10);
        ((com.tn.lib.view.indicator.a)object3).t(n12);
        n11 = a0.a(f9);
        ((com.tn.lib.view.indicator.a)object3).o(n11);
        n11 = object.size();
        ((com.tn.lib.view.indicator.a)object3).n(n11);
        object3 = this.j;
        if (object3 == null) {
            Intrinsics.z((String)object5);
            n10 = 0;
            object3 = null;
        }
        object5 = new a(this);
        ((View)object3).post((Runnable)object5);
        object2 = ((OperateItem)object2).getBanner();
        n10 = 0;
        object3 = null;
        if (object2 != null && (object2 = ((BannerBean)object2).getInterval()) != null && (object2 = StringsKt.v((String)object2)) != null) {
            n8 = (Integer)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        long l8 = (long)n8 * 1000L;
        long l9 = 0L;
        n8 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (n8 <= 0) {
            l8 = this.l;
        }
        this.l = l8;
        n8 = this.k;
        if (n8 < 0) {
            int n13 = object.size();
            n8 = -1 >>> 2;
            n13 = n8 % n13;
            n8 -= n13;
        }
        object = this.i;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object4 = object;
        }
        ((ViewPager2)object4).setCurrentItem(n8, false);
    }

    public final boolean I(String string2) {
        boolean bl;
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Set set = this.g;
            bl = set.add(string2);
        } else {
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public int l() {
        return PostItemType.UGC_BANNER.ordinal();
    }

    public int m() {
        return R$layout.provider_ugc_item_banner;
    }

    public /* synthetic */ void onCreate(u u8) {
        androidx.lifecycle.e.a(this, u8);
    }

    public /* synthetic */ void onDestroy(u u8) {
        androidx.lifecycle.e.b(this, u8);
    }

    public void onPause(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        androidx.lifecycle.e.c(this, (u)object);
        boolean bl = this.m;
        if (bl && (object = this.h) != null) {
            object2 = this.n;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
    }

    public void onResume(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        androidx.lifecycle.e.d(this, (u)object);
        boolean bl = this.m;
        if (bl && (object = this.h) != null) {
            object2 = this.n;
            long l8 = this.l;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    public /* synthetic */ void onStart(u u8) {
        androidx.lifecycle.e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        androidx.lifecycle.e.f(this, u8);
    }

    public void t(BaseViewHolder baseViewHolder) {
        Object object;
        boolean bl;
        Intrinsics.h(baseViewHolder, "holder");
        super.t(baseViewHolder);
        this.m = bl = true;
        Object object2 = this.h;
        if (object2 != null) {
            object = this.n;
            long l8 = this.l;
            ((Handler)object2).postDelayed((Runnable)object, l8);
        }
        object2 = baseViewHolder.itemView.getViewTreeObserver();
        object = new c$b(baseViewHolder);
        ((ViewTreeObserver)object2).addOnPreDrawListener((ViewTreeObserver.OnPreDrawListener)object);
    }

    public void u(BaseViewHolder object) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.u((BaseViewHolder)object);
        this.m = false;
        object = this.h;
        if (object != null) {
            object2 = this.n;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
    }
}

