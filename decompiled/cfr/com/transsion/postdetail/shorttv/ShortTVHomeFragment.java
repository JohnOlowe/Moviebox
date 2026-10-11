/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.gyf.immersionbar.ImmersionBar;
import com.tn.lib.view.GradientLinePagerIndicator;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.postdetail.R$color;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment$a;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment$b;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment$c;
import com.transsion.postdetail.shorttv.ShortTVHomeFragment$d;
import com.transsion.postdetail.shorttv.i;
import com.transsion.postdetail.shorttv.widget.ShortTVTabTitleView;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment$a;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.ui.fragment.VideoFragment$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import j00.a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.R$id;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import sm.f;
import so.t;
import uy.d;

public final class ShortTVHomeFragment
extends BaseFragment {
    public static final ShortTVHomeFragment$a k;
    private final String a;
    private final Integer[] b;
    private final Map c;
    private CommonNavigator d;
    private int e;
    private int f;
    private FragmentStateAdapter g;
    private Integer h;
    private Integer i;
    private boolean j;

    static {
        ShortTVHomeFragment$a shortTVHomeFragment$a;
        k = shortTVHomeFragment$a = new ShortTVHomeFragment$a(null);
    }

    public ShortTVHomeFragment() {
        LinkedHashMap linkedHashMap = ShortTVHomeFragment.class.getSimpleName();
        this.a = linkedHashMap;
        linkedHashMap = R$string.discover;
        Integer n8 = R$string.title_for_you;
        Integer[] integerArray = new Integer[]{linkedHashMap, n8};
        this.b = integerArray;
        this.c = linkedHashMap = new LinkedHashMap();
    }

    public static /* synthetic */ void a0(ShortTVHomeFragment shortTVHomeFragment) {
        ShortTVHomeFragment.r0(shortTVHomeFragment);
    }

    public static final /* synthetic */ void b0(ShortTVHomeFragment shortTVHomeFragment, boolean bl) {
        shortTVHomeFragment.l0(bl);
    }

    public static final /* synthetic */ void c0(ShortTVHomeFragment shortTVHomeFragment, boolean bl) {
        shortTVHomeFragment.n0(bl);
    }

    public static final /* synthetic */ Fragment d0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.p0();
    }

    public static final /* synthetic */ int e0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.f;
    }

    public static final /* synthetic */ String f0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.a;
    }

    public static final /* synthetic */ Map g0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.c;
    }

    public static final /* synthetic */ Integer[] h0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.b;
    }

    public static final /* synthetic */ boolean i0(ShortTVHomeFragment shortTVHomeFragment) {
        return shortTVHomeFragment.j;
    }

    private final void initViewPager() {
        Object object;
        Object object2 = new ShortTVHomeFragment$d(this);
        this.g = object2;
        object2 = (t)this.getMViewBinding();
        if (object2 != null && (object2 = ((t)object2).c) != null) {
            object = this.g;
            ((ViewPager2)object2).setAdapter((RecyclerView$Adapter)object);
        }
        this.k0();
        object2 = new Handler();
        object = new i(this);
        ((Handler)object2).postDelayed((Runnable)object, 10);
    }

    public static final /* synthetic */ void j0(ShortTVHomeFragment shortTVHomeFragment, int n8) {
        shortTVHomeFragment.f = n8;
    }

    private final void k0() {
        Object object = this.requireContext();
        Object object2 = new CommonNavigator((Context)object);
        int n8 = 1;
        ((CommonNavigator)object2).setFollowTouch(n8 != 0);
        object = new ShortTVHomeFragment$b(this);
        ((CommonNavigator)object2).setAdapter((a)object);
        this.d = object2;
        object2 = (t)this.getMViewBinding();
        if (object2 != null && (object2 = ((t)object2).b) != null) {
            object = this.d;
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
        if ((object2 = (t)this.getMViewBinding()) != null && (object2 = ((t)object2).c) != null) {
            object = new ShortTVHomeFragment$c(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
        if ((object2 = (t)this.getMViewBinding()) != null && (object2 = ((t)object2).c) != null) {
            n8 = this.f;
            ((ViewPager2)object2).setCurrentItem(n8, false);
        }
    }

    private final void l0(boolean bl) {
        boolean bl2 = this.isVisible();
        if (bl2) {
            d d9 = new d(bl);
            FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            String string2 = d.class.getName();
            String string3 = "getName(...)";
            Intrinsics.g(string2, string3);
            long l8 = 0L;
            flowEventBus.postEvent(string2, d9, l8);
        }
    }

    private final void n0(boolean bl) {
        x x8;
        ImmersionBar immersionBar = ImmersionBar.with(this);
        boolean bl2 = false;
        if (!bl && !(bl = (x8 = x.a).a())) {
            bl2 = true;
        }
        immersionBar.statusBarDarkFont(bl2);
        immersionBar.init();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void o0(int var1_1, boolean var2_2) {
        block24: {
            block23: {
                block22: {
                    block25: {
                        block27: {
                            block26: {
                                var3_3 = 0;
                                var4_4 = 1;
                                var5_5 = this.requireContext();
                                var6_6 = this.h;
                                var7_7 = var6_6 != null ? var6_6.intValue() : com.tn.lib.widget.R$color.text_01;
                                var8_8 = androidx.core.content.b.getColor((Context)var5_5, var7_7);
                                var6_6 = this.requireContext();
                                var9_9 = this.i;
                                var10_10 = var9_9 != null ? var9_9.intValue() : R$color.short_tv_top_title_gray_color;
                                var7_7 = androidx.core.content.b.getColor((Context)var6_6, var10_10);
                                var9_9 = this.requireContext();
                                var11_11 = com.tn.lib.widget.R$color.white;
                                var10_10 = androidx.core.content.b.getColor((Context)var9_9, var11_11);
                                var12_12 = this.requireContext();
                                var13_13 = com.tn.lib.widget.R$color.white_60;
                                var11_11 = androidx.core.content.b.getColor((Context)var12_12, var13_13);
                                var14_14 = this.d;
                                if (var14_14 == null) break block25;
                                var15_15 = R$id.title_container;
                                var14_14 = (LinearLayout)var14_14.findViewById(var15_15);
                                var16_16 = var14_14.getChildAt(0);
                                var14_14 = var14_14.getChildAt(var4_4);
                                if (var1_1 == 0) break block26;
                                if (var1_1 == var4_4) {
                                    var1_1 = var16_16 instanceof ShortTVTabTitleView;
                                    if (var1_1 != 0) {
                                        var17_17 = var16_16;
                                        var17_17 = (ShortTVTabTitleView)var16_16;
                                        var17_17.setNormalColor(var11_11);
                                        var17_17.setTextColor(var11_11);
                                    }
                                    if ((var1_1 = var14_14 instanceof ShortTVTabTitleView) != 0) {
                                        var17_17 = var14_14;
                                        var17_17 = (ShortTVTabTitleView)var14_14;
                                        var17_17.setSelectedColor(var10_10);
                                        var17_17.setTextColor(var10_10);
                                    }
                                }
                                break block27;
                            }
                            if (var2_2) {
                                var1_1 = var16_16 instanceof ShortTVTabTitleView;
                                if (var1_1 != 0) {
                                    var17_17 = var16_16;
                                    var17_17 = (ShortTVTabTitleView)var16_16;
                                    var17_17.setSelectedColor(var10_10);
                                    var17_17.setTextColor(var10_10);
                                }
                                if ((var1_1 = var14_14 instanceof ShortTVTabTitleView) != 0) {
                                    var17_17 = var14_14;
                                    var17_17 = (ShortTVTabTitleView)var14_14;
                                    var17_17.setNormalColor(var11_11);
                                    var17_17.setTextColor(var11_11);
                                }
                            } else {
                                var1_1 = var16_16 instanceof ShortTVTabTitleView;
                                if (var1_1 != 0) {
                                    var17_17 = var16_16;
                                    var17_17 = (ShortTVTabTitleView)var16_16;
                                    var17_17.setSelectedColor(var8_8);
                                    var17_17.setTextColor(var8_8);
                                }
                                if ((var1_1 = var14_14 instanceof ShortTVTabTitleView) != 0) {
                                    var17_17 = var14_14;
                                    var17_17 = (ShortTVTabTitleView)var14_14;
                                    var17_17.setNormalColor(var7_7);
                                    var17_17.setTextColor(var7_7);
                                }
                            }
                        }
                        var1_1 = 2;
                        var17_17 = new View[var1_1];
                        var17_17[0] = var16_16;
                        var17_17[var4_4] = var14_14;
                        var17_17 = ((Iterable)CollectionsKt.o((Object[])var17_17)).iterator();
                        while ((var8_8 = (int)var17_17.hasNext()) != 0) {
                            var5_5 = (View)var17_17.next();
                            if (var5_5 != null) {
                                var6_6 = var5_5.getLayoutParams();
                            } else {
                                var7_7 = 0;
                                var6_6 = null;
                            }
                            var12_12 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams";
                            Intrinsics.f(var6_6, (String)var12_12);
                            var6_6 = (LinearLayout.LayoutParams)var6_6;
                            var6_6.width = -2;
                            var6_6.height = var11_11 = -1;
                            var5_5.setLayoutParams((ViewGroup.LayoutParams)var6_6);
                        }
                    }
                    if ((var17_17 = this.d) == null) return;
                    var8_8 = R$id.indicator_container;
                    if ((var17_17 = (LinearLayout)var17_17.findViewById(var8_8)) == null) return;
                    try {
                        var5_5 = Result.Companion;
                        var8_8 = var17_17.getChildCount();
lbl90:
                        // 2 sources

                        while (var3_3 < var8_8) {
                            break block22;
                        }
                        break block23;
                    }
                    catch (Throwable var17_18) {
                        break block24;
                    }
                }
                var6_6 = var17_17.getChildAt(var3_3);
                var11_11 = var6_6 instanceof GradientLinePagerIndicator;
                if (var11_11 != 0) {
                    var6_6 = (GradientLinePagerIndicator)var6_6;
                } else {
                    var7_7 = 0;
                    var6_6 = null;
                }
                if (!var2_2 && (var11_11 = this.f) == 0) {
                    if (var6_6 != null) {
                        var12_12 = this.requireContext();
                        var13_13 = com.tn.lib.widget.R$color.brand_gradient_start;
                        var11_11 = androidx.core.content.b.getColor((Context)var12_12, var13_13);
                        var14_14 = this.requireContext();
                        var15_15 = com.tn.lib.widget.R$color.brand_gradient_center;
                        var13_13 = androidx.core.content.b.getColor((Context)var14_14, var15_15);
                        var16_16 = this.requireContext();
                        var18_20 = com.tn.lib.widget.R$color.brand_gradient_end;
                        var15_15 = androidx.core.content.b.getColor((Context)var16_16, var18_20);
                        var6_6.setColors(var11_11, var13_13, var15_15);
                    }
                } else if (var6_6 != null) {
                    var6_6.setColors(var10_10, var10_10, var10_10);
                }
                var3_3 += var4_4;
                ** GOTO lbl90
            }
            var17_17 = Unit.a;
            Result.constructor-impl(var17_17);
            return;
        }
        var17_19 = ResultKt.a(var17_18);
        Result.constructor-impl(var17_19);
    }

    private final Fragment p0() {
        int n8;
        boolean bl;
        Object object = sm.f.c.a();
        Object object2 = "sa_for_you_mode";
        boolean bl2 = true;
        if ((object = ((f)object).c((String)object2, bl2)) != null) {
            object = ((ConfigBean)object).getValue();
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (n8 = object.length()) != 0 && !(bl = Intrinsics.c(object, object2 = "1"))) {
            object2 = VideoFragment.Companion;
            int n9 = 8064;
            bl2 = false;
            Object var7_7 = null;
            boolean bl3 = true;
            boolean bl4 = false;
            boolean bl5 = true;
            boolean bl6 = false;
            boolean bl7 = false;
            object = VideoFragment$a.b((VideoFragment$a)object2, null, null, null, bl3, false, null, bl5, null, null, false, null, false, false, n9, null);
        } else {
            object2 = ShortTvVideoFragment.u;
            Context context = this.requireContext();
            Intrinsics.g(context, "requireContext(...)");
            int n10 = 64;
            boolean bl8 = false;
            boolean bl9 = true;
            boolean bl10 = false;
            boolean bl11 = true;
            object = ShortTvVideoFragment$a.b((ShortTvVideoFragment$a)object2, context, null, null, null, bl9, false, null, bl11, n10, null);
        }
        return object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void r0(ShortTVHomeFragment object) {
        Throwable throwable2;
        block3: {
            block2: {
                try {
                    Object object2 = Result.Companion;
                    boolean bl = ((Fragment)object).isAdded();
                    if (!bl || (object2 = ((Fragment)object).getContext()) == null) break block2;
                    bl = ((ShortTVHomeFragment)object).j;
                    ((ShortTVHomeFragment)object).m0(bl);
                }
                catch (Throwable throwable2) {
                    break block3;
                }
            }
            object = Unit.a;
            Result.constructor-impl(object);
            return;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
    }

    private final boolean s0() {
        boolean bl;
        Object object = sm.f.c.a();
        String string2 = "shorts_tab_in_for_you";
        boolean bl2 = true;
        if ((object = ((f)object).c(string2, bl2)) != null) {
            object = ((ConfigBean)object).getValue();
        } else {
            bl = false;
            object = null;
        }
        if (object == null) {
            bl = false;
            object = null;
        } else {
            string2 = "true";
            bl = Intrinsics.c(object, string2);
        }
        return bl;
    }

    public void initView(View object, Bundle bundle) {
        int n8;
        boolean bl;
        String string2 = "view";
        Intrinsics.h(object, string2);
        object = (t)this.getMViewBinding();
        if (object != null && (object = ((t)object).b) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            bl = false;
            object = null;
        }
        string2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
        Intrinsics.f(object, string2);
        object = (FrameLayout.LayoutParams)object;
        ((FrameLayout.LayoutParams)object).topMargin = n8 = com.blankj.utilcode.util.d.c();
        bl = this.s0();
        this.e = bl;
        if (bundle != null) {
            string2 = "CURRENT_TAB";
            bl = bundle.getInt(string2, bl ? 1 : 0);
        }
        this.f = bl;
        bl = true;
        if (bundle != null) {
            string2 = "IS_BANNER";
            bl = bundle.getBoolean(string2, bl);
        }
        this.j = bl;
        this.initViewPager();
    }

    public void lazyLoadData() {
    }

    public final void m0(boolean bl) {
        this.j = bl;
        int n8 = this.f;
        this.o0(n8, bl);
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        int bl = this.f;
        bundle.putInt("CURRENT_TAB", bl);
        boolean bl2 = this.j;
        bundle.putBoolean("IS_BANNER", bl2);
    }

    public t q0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = t.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

