/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.activity;

import ak.x;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import bl.d;
import com.therouter.TheRouter;
import com.tn.lib.view.TitleLayout;
import com.transsion.baselib.helper.a;
import com.transsion.baselib.report.g;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.R$mipmap;
import com.transsion.home.R$string;
import com.transsion.home.activity.MovieFilterActivity$a;
import com.transsion.home.activity.MovieFilterActivity$b;
import com.transsion.home.activity.MovieFilterActivity$c;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.enum.HomeTabType;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import gl.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import oh.h;
import yj.a$a;
import yj.b;

public final class MovieFilterActivity
extends BaseActivity
implements g {
    public int a;
    public boolean b = true;
    public String c = "";
    public String d;
    private final List e;

    public MovieFilterActivity() {
        ArrayList arrayList;
        this.e = arrayList = new ArrayList();
    }

    public static /* synthetic */ void e0(MovieFilterActivity movieFilterActivity, View view) {
        MovieFilterActivity.k0(movieFilterActivity, view);
    }

    public static /* synthetic */ void f0(MovieFilterActivity movieFilterActivity, View view) {
        MovieFilterActivity.l0(movieFilterActivity, view);
    }

    public static final /* synthetic */ List g0(MovieFilterActivity movieFilterActivity) {
        return movieFilterActivity.e;
    }

    private final int h0(int n8) {
        Collection collection = this.e;
        int n9 = collection.size();
        for (int i8 = 0; i8 < n9; ++i8) {
            int n10;
            Integer n11 = ((HomeTabItem)this.e.get(i8)).getTabId();
            if (n11 == null || (n10 = n11.intValue()) != n8) continue;
            return i8;
        }
        return 0;
    }

    private final void j0() {
        Object object = PreloadTrendingData.n;
        Object object2 = (AppTab)((PreloadTrendingData$a)object).a().D().f();
        if (object2 == null) {
            object2 = object = ((PreloadTrendingData$a)object).a().C().f();
            object2 = (AppTab)object;
        }
        object = this.e;
        object.clear();
        boolean bl = this.b;
        if (bl && (bl = this.o0((Integer)(object = Integer.valueOf(this.a))))) {
            if (object2 != null && (object = ((AppTab)object2).getHomeTabs()) != null) {
                boolean bl2;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    String string2;
                    boolean bl3;
                    Object object3;
                    object2 = (HomeTabItem)object.next();
                    if (object2 != null) {
                        object3 = ((HomeTabItem)object2).getType();
                    } else {
                        bl3 = false;
                        object3 = null;
                    }
                    if (!(bl3 = Intrinsics.c(object3, string2 = HomeTabType.SUB_OPERATION.getValue())) || !(bl3 = this.o0((Integer)(object3 = ((HomeTabItem)object2).getTabId())))) continue;
                    object3 = this.e;
                    object3.add(object2);
                }
            }
        } else {
            HomeTabItem homeTabItem;
            object = this.e;
            int n8 = this.a;
            String string3 = this.c;
            Integer n9 = n8;
            int n10 = 480;
            String string4 = "";
            String string5 = "";
            String string6 = "";
            HomeTabItem homeTabItem2 = homeTabItem;
            homeTabItem = new HomeTabItem(string4, n9, string5, string6, string3, null, null, null, null, n10, null);
            object.add((HomeTabItem)homeTabItem);
            object = ((c)this.getMViewBinding()).b;
            object2 = "magicIndicator";
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        }
    }

    private static final void k0(MovieFilterActivity movieFilterActivity, View object) {
        object = yj.a.a;
        Class<b> clazz = b.class;
        if ((object = (b)((a$a)object).a(clazz)) != null) {
            clazz = "";
            object.c((String)((Object)clazz), movieFilterActivity);
        }
    }

    private static final void l0(MovieFilterActivity movieFilterActivity, View view) {
        movieFilterActivity.q0();
        movieFilterActivity.finish();
    }

    private final void m0() {
        ViewPager2 viewPager2 = ((c)this.getMViewBinding()).d;
        Object object = new MovieFilterActivity$a(this);
        viewPager2.setAdapter((RecyclerView$Adapter)object);
        viewPager2 = ((c)this.getMViewBinding()).d;
        object = new MovieFilterActivity$b(this);
        viewPager2.registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        int n8 = this.a;
        this.r0(n8);
    }

    private final void n0() {
        MagicIndicator magicIndicator = ((c)this.getMViewBinding()).b;
        CommonNavigator commonNavigator = new CommonNavigator(this);
        MovieFilterActivity$c movieFilterActivity$c = new MovieFilterActivity$c(this);
        commonNavigator.setAdapter(movieFilterActivity$c);
        magicIndicator.setNavigator(commonNavigator);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final boolean o0(Integer n8) {
        int n9;
        HomeTabId$a homeTabId$a = HomeTabId.Companion;
        int n10 = homeTabId$a.d();
        if (n8 != null) {
            n9 = n8;
            if (n9 == n10) return 1 != 0;
        }
        n10 = homeTabId$a.f();
        if (n8 != null) {
            n9 = n8;
            if (n9 == n10) return 1 != 0;
        }
        int n11 = homeTabId$a.b();
        if (n8 == null) {
            return 0 != 0;
        }
        int n12 = n8;
        if (n12 != n11) return 0 != 0;
        return 1 != 0;
    }

    private final void p0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_browse");
        Object object = String.valueOf(this.a);
        hashMap.put("tabId", (String)object);
        object = com.transsion.baselib.helper.a.a;
        String string2 = this.getPageName();
        ((a)object).e(string2, hashMap);
    }

    private final void q0() {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("event_type", "back_click");
        Object object = String.valueOf(this.a);
        hashMap.put("tabId", (String)object);
        object = com.transsion.baselib.helper.a.a;
        String string2 = this.getPageName();
        ((a)object).f(string2, hashMap);
    }

    private final void r0(int n8) {
        n8 = this.h0(n8);
        ((c)this.getMViewBinding()).d.setCurrentItem(n8, false);
    }

    public String getPageName() {
        return "movie_filter_page";
    }

    public c i0() {
        c c9 = gl.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public void initView(Bundle object) {
        object = ((c)this.getMViewBinding()).c;
        int n8 = R$mipmap.ic_search_movie;
        Object object2 = new bl.c(this);
        ((TitleLayout)object).setRightView(n8, (View.OnClickListener)object2);
        Object object3 = new d(this);
        ((TitleLayout)object).setLeftOnclick((View.OnClickListener)object3);
        this.p0();
        n8 = R$string.filter;
        object3 = this.getString(n8);
        Intrinsics.g(object3, "getString(...)");
        ((TitleLayout)object).setTitleText((String)object3);
        object3 = h.a;
        object2 = ((View)object).getContext();
        Intrinsics.g(object2, "getContext(...)");
        n8 = ((h)object3).d((Context)object2);
        ((View)object).setPadding(0, n8, 0, 0);
        this.j0();
        this.n0();
        this.m0();
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        b9.l(true);
        return b9;
    }

    protected void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
    }
}

