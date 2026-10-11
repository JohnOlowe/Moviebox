/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2$PageTransformer;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.widget.OperateScrollableHost;
import com.transsion.home.R$id;
import com.transsion.home.R$layout;
import com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider$a;
import com.transsion.home.adapter.suboperate.provider.SubHorizontalBannerProvider$registerCourse$1;
import com.transsion.home.adapter.suboperate.provider.x;
import com.transsion.home.bean.BannerBean;
import com.transsion.home.bean.BannerData;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.moviedetailapi.bean.PostItemType;
import il.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import kotlinx.coroutines.y0;

public final class SubHorizontalBannerProvider
extends BaseItemProvider
implements f {
    private final int e;
    private final BaseHomeSubFragment f;
    private final Set g;
    private Handler h;
    private ViewPager2 i;
    private int j;
    private long k;
    private View l;
    private boolean m;
    private t1 n;
    private OperateItem o;
    private SubHorizontalViewPagerAdapter p;
    private final Runnable q;

    public SubHorizontalBannerProvider(int n8, BaseHomeSubFragment baseHomeSubFragment) {
        Intrinsics.h(baseHomeSubFragment, "fragment");
        this.e = n8;
        this.f = baseHomeSubFragment;
        Object object = new LinkedHashSet();
        this.g = object;
        this.j = -1;
        this.k = 5000L;
        this.q = object = new x(this);
    }

    public static final /* synthetic */ View A(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.l;
    }

    public static final /* synthetic */ Handler B(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.h;
    }

    public static final /* synthetic */ SubHorizontalViewPagerAdapter C(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.p;
    }

    public static final /* synthetic */ OperateItem D(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.o;
    }

    public static final /* synthetic */ Runnable E(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.q;
    }

    public static final /* synthetic */ void F(SubHorizontalBannerProvider subHorizontalBannerProvider, OperateItem operateItem, int n8) {
        subHorizontalBannerProvider.L(operateItem, n8);
    }

    public static final /* synthetic */ void G(SubHorizontalBannerProvider subHorizontalBannerProvider, int n8) {
        subHorizontalBannerProvider.j = n8;
    }

    private final void H() {
        Handler handler = this.h;
        if (handler != null) {
            Runnable runnable2 = this.q;
            long l8 = this.k;
            handler.postDelayed(runnable2, l8);
        }
    }

    private final boolean J(String string2) {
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

    private final void K() {
        boolean bl;
        Object object = HomeTabId.Companion;
        int n8 = this.e;
        Object object2 = n8;
        boolean bl2 = ((HomeTabId$a)object).h((Integer)object2, bl = true);
        if (!bl2) {
            return;
        }
        object2 = o0.a(y0.b());
        SubHorizontalBannerProvider$registerCourse$1 subHorizontalBannerProvider$registerCourse$1 = new SubHorizontalBannerProvider$registerCourse$1(this, null);
        this.n = object = kotlinx.coroutines.i.d((n0)object2, null, null, subHorizontalBannerProvider$registerCourse$1, 3, null);
    }

    private final void L(OperateItem object, int n8) {
        int n9;
        Object object2 = ((OperateItem)object).getBanner();
        boolean bl = false;
        HashMap<String, String> hashMap = null;
        if (object2 != null && (object2 = ((BannerBean)object2).getBanners()) != null) {
            object2 = (BannerData)object2.get(n8);
        } else {
            n9 = 0;
            object2 = null;
        }
        if (object2 != null) {
            hashMap = ((BannerData)object2).getSubjectId();
        }
        if (!(bl = this.J((String)((Object)hashMap)))) {
            return;
        }
        hashMap = new HashMap<String, String>();
        String string2 = "browse_banner";
        hashMap.put("event_type", string2);
        Object object3 = String.valueOf(n8);
        hashMap.put("sequence", (String)object3);
        n8 = this.e;
        object3 = String.valueOf(n8);
        String string3 = "tabId";
        hashMap.put(string3, (String)object3);
        if (object2 != null) {
            b.c((BannerData)object2, hashMap);
        }
        b.a((OperateItem)object, hashMap);
        object = com.transsion.baselib.helper.a.a;
        object3 = SubTabFragment.u;
        n9 = this.e;
        object3 = ((SubTabFragment$a)object3).a(n9);
        ((a)object).e((String)object3, hashMap);
    }

    private static final void M(SubHorizontalBannerProvider object) {
        Object object2 = ((SubHorizontalBannerProvider)object).f;
        boolean bl = ((Fragment)object2).isVisible();
        if (bl) {
            int n8;
            int n9;
            ViewPager2 viewPager2;
            object2 = ((SubHorizontalBannerProvider)object).i;
            String string2 = "viewPager2";
            Integer n10 = null;
            if (object2 == null) {
                Intrinsics.z(string2);
                bl = false;
                object2 = null;
            }
            if ((viewPager2 = ((SubHorizontalBannerProvider)object).i) == null) {
                Intrinsics.z(string2);
                n9 = 0;
                viewPager2 = null;
            }
            n9 = viewPager2.getCurrentItem() + 1;
            object = ((SubHorizontalBannerProvider)object).i;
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
            object2 = ((SubHorizontalBannerProvider)object).f;
            bl = ((Fragment)object2).isAdded();
            if (bl) {
                ((SubHorizontalBannerProvider)object).H();
            }
        }
    }

    private final void N() {
        t1 t12 = this.n;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.n = null;
    }

    public static /* synthetic */ void y(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        SubHorizontalBannerProvider.M(subHorizontalBannerProvider);
    }

    public static final /* synthetic */ long z(SubHorizontalBannerProvider subHorizontalBannerProvider) {
        return subHorizontalBannerProvider.k;
    }

    public void I(BaseViewHolder object, OperateItem operateItem) {
        SubHorizontalViewPagerAdapter subHorizontalViewPagerAdapter;
        int n8;
        Intrinsics.h(object, "helper");
        Intrinsics.h(operateItem, "item");
        int n9 = R$id.sub_operation_horizontal_view_pager;
        Object object2 = (ViewPager2)((BaseViewHolder)object).getView(n9);
        this.i = object2;
        n9 = R$id.sub_operation_banner_bg;
        object2 = ((BaseViewHolder)object).getView(n9);
        this.l = object2;
        n9 = y.e();
        int n10 = y.c();
        n9 = Math.min(n9, n10);
        n10 = a0.a(112.0f);
        int n11 = n9 - n10;
        float f9 = (float)n11 * 9.0f;
        n10 = 16;
        float f10 = n10;
        int n12 = (int)(f9 /= f10);
        object2 = this.i;
        String string2 = "viewPager2";
        Object object3 = null;
        if (object2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        ((View)object2).getLayoutParams().height = n12;
        n9 = R$id.sub_operation_view_scroll_helper;
        ((OperateScrollableHost)((BaseViewHolder)object).getView(n9)).interceptAllEvent(true);
        object2 = this.f;
        n9 = ((BaseHomeSubFragment)object2).h0();
        int n13 = R$id.sub_operation_banner_space;
        ((BaseViewHolder)object).getView((int)n13).getLayoutParams().height = n9;
        object = this.l;
        if (object == null) {
            Intrinsics.z("bgColorView");
            n8 = 0;
            object = null;
        }
        object = ((View)object).getLayoutParams();
        Object object4 = this.i;
        if (object4 == null) {
            Intrinsics.z(string2);
            n13 = 0;
            object4 = null;
        }
        object4 = ((View)object4).getLayoutParams();
        n13 = ((ViewGroup.LayoutParams)object4).height;
        ((ViewGroup.LayoutParams)object).height = n9 += n13;
        object = operateItem.getBanner();
        if (object == null || (object = ((BannerBean)object).getBanners()) == null) {
            object = new ArrayList();
        }
        if ((object2 = this.i) == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        object4 = new CompositePageTransformer();
        ((ViewPager2)object2).setPageTransformer((ViewPager2$PageTransformer)object4);
        object2 = this.i;
        if (object2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        n13 = 3;
        ((ViewPager2)object2).setOffscreenPageLimit(n13);
        object2 = this.i;
        if (object2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        int n14 = this.e;
        object4 = subHorizontalViewPagerAdapter;
        subHorizontalViewPagerAdapter = new SubHorizontalViewPagerAdapter((List)object, n14, operateItem, n11, n12);
        ((ViewPager2)object2).setAdapter(subHorizontalViewPagerAdapter);
        n9 = object.isEmpty() ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        object2 = this.h;
        if (object2 != null) {
            object4 = this.q;
            ((Handler)object2).removeCallbacks((Runnable)object4);
        }
        object4 = Looper.getMainLooper();
        this.h = object2 = new Handler((Looper)object4);
        object2 = this.i;
        if (object2 == null) {
            Intrinsics.z(string2);
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        object4 = new SubHorizontalBannerProvider$a(operateItem, this);
        ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object4);
        object2 = operateItem.getBanner();
        n13 = 0;
        object4 = null;
        if (object2 != null && (object2 = ((BannerBean)object2).getInterval()) != null && (object2 = StringsKt.v((String)object2)) != null) {
            n9 = (Integer)object2;
        } else {
            n9 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        long l8 = (long)n9 * 1000L;
        long l9 = 0L;
        n9 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (n9 <= 0) {
            l8 = this.k;
        }
        this.k = l8;
        n9 = this.j;
        if (n9 < 0) {
            n8 = object.size();
            n9 = -1 >>> 2;
            f9 = 1.9999999f;
            n8 = n9 % n8;
            n9 -= n8;
        }
        object = this.i;
        if (object == null) {
            Intrinsics.z(string2);
            n8 = 0;
            object = null;
        }
        ((ViewPager2)object).setCurrentItem(n9, false);
        object = this.i;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        object = ((ViewPager2)object3).getAdapter();
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.home.adapter.suboperate.adapter.SubHorizontalViewPagerAdapter");
        this.p = object = (SubHorizontalViewPagerAdapter)object;
        this.o = operateItem;
    }

    public int l() {
        return PostItemType.HORIZONTAL_BANNER.ordinal();
    }

    public int m() {
        return R$layout.item_sub_operation_horizontal_banner;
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
            object2 = this.q;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
    }

    public void onResume(u object) {
        Object object2 = "owner";
        Intrinsics.h(object, (String)object2);
        androidx.lifecycle.e.d(this, (u)object);
        boolean bl = this.m;
        if (bl && (object = this.h) != null) {
            object2 = this.q;
            long l8 = this.k;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    public /* synthetic */ void onStart(u u8) {
        androidx.lifecycle.e.e(this, u8);
    }

    public /* synthetic */ void onStop(u u8) {
        androidx.lifecycle.e.f(this, u8);
    }

    public void t(BaseViewHolder object) {
        boolean bl;
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.t((BaseViewHolder)object);
        this.m = bl = true;
        object = this.h;
        if (object != null) {
            object2 = this.q;
            long l8 = this.k;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
        this.K();
    }

    public void u(BaseViewHolder object) {
        Object object2 = "holder";
        Intrinsics.h(object, (String)object2);
        super.u((BaseViewHolder)object);
        this.m = false;
        object = this.h;
        if (object != null) {
            object2 = this.q;
            ((Handler)object).removeCallbacks((Runnable)object2);
        }
        this.N();
    }
}

