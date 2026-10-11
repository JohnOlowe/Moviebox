/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.bottom;

import ak.g;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.blankj.utilcode.util.a0;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.commercializationapi.IPsLinkApi;
import com.transsion.home.R$id;
import com.transsion.home.adapter.d;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.enum.HomeTabId$a;
import com.transsion.home.fragment.bottom.BottomOpFragment$a;
import com.transsion.home.fragment.bottom.BottomOpFragment$b;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import gl.j;
import hj.b;
import j00.a;
import java.util.LinkedHashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import net.lucode.hackware.magicindicator.MagicIndicator;
import net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator;
import yj.a$a;

public final class BottomOpFragment
extends BaseFragment {
    public static final BottomOpFragment$a c;
    public static final int d;
    private int a;
    private String b;

    static {
        BottomOpFragment$a bottomOpFragment$a;
        c = bottomOpFragment$a = new BottomOpFragment$a(null);
        d = 8;
    }

    public BottomOpFragment() {
        int n8;
        this.a = n8 = HomeTabId.Companion.e();
    }

    public static /* synthetic */ void a0(BottomOpFragment bottomOpFragment, View view) {
        BottomOpFragment.h0(bottomOpFragment, view);
    }

    public static /* synthetic */ void b0(BottomOpFragment bottomOpFragment, View view) {
        BottomOpFragment.g0(bottomOpFragment, view);
    }

    private final void e0() {
        Object object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            jg.c.h((View)object);
        }
        Object object2 = this.getContext();
        object = new CommonNavigator((Context)object2);
        j j8 = (j)this.getMViewBinding();
        object2 = new d(j8);
        ((CommonNavigator)object).setAdapter((a)object2);
        object2 = (j)this.getMViewBinding();
        if (object2 != null && (object2 = ((j)object2).h) != null) {
            ((MagicIndicator)object2).setNavigator((h00.a)object);
        }
    }

    private final void f0() {
        Object object;
        Object object2 = (j)this.getMViewBinding();
        if (object2 != null && (object2 = ((j)object2).k) != null) {
            jg.c.h((View)object2);
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).h) != null) {
            jg.c.h((View)object2);
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).j) != null) {
            jg.c.h((View)object2);
        }
        if ((object2 = this.getArguments()) != null) {
            object = "tab_code";
            object2 = ((BaseBundle)object2).getString((String)object);
        } else {
            object2 = null;
        }
        object = SubTabFragment.u;
        int n8 = this.a;
        object2 = ((SubTabFragment$a)object).b(n8, (String)object2);
        object = this.getChildFragmentManager().p();
        n8 = R$id.bottom_op_container;
        ((w)object).s(n8, (Fragment)object2).i();
    }

    private static final void g0(BottomOpFragment bottomOpFragment, View object) {
        object = yj.a.a;
        Class<yj.b> clazz = yj.b.class;
        if ((object = (yj.b)((a$a)object).a(clazz)) != null) {
            clazz = bottomOpFragment.requireContext();
            Intrinsics.g(clazz, "requireContext(...)");
            String string2 = "";
            object.c(string2, (Context)((Object)clazz));
        }
        bottomOpFragment.k0();
    }

    private static final void h0(BottomOpFragment bottomOpFragment, View object) {
        object = TheRouter.c("/commercial/playstore");
        Context context = bottomOpFragment.requireContext();
        Navigator.x((Navigator)object, context, null, 2, null);
        bottomOpFragment.j0();
    }

    private final void i0() {
        Object object = (j)this.getMViewBinding();
        object = object != null ? ((j)object).k : null;
        int n8 = this.a;
        String string2 = this.b;
        Object object2 = new com.transsion.home.adapter.c((ViewPager2)object, n8, string2, this);
        object = (j)this.getMViewBinding();
        if (object != null) {
            object = ((j)object).k;
            ((ViewPager2)object).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((object2 = (j)this.getMViewBinding()) != null && (object2 = ((j)object2).k) != null) {
            object = new BottomOpFragment$b(this);
            ((ViewPager2)object2).registerOnPageChangeCallback((ViewPager2$OnPageChangeCallback)object);
        }
    }

    private final void j0() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "app_center");
        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
        Object object = SubTabFragment.u;
        int n8 = this.a;
        object = ((SubTabFragment$a)object).a(n8);
        a9.i((String)object, linkedHashMap);
    }

    private final void k0() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "search");
        linkedHashMap.put("hot_search_word", "");
        com.transsion.baselib.helper.a a9 = com.transsion.baselib.helper.a.a;
        Object object = SubTabFragment.u;
        int n8 = this.a;
        object = ((SubTabFragment$a)object).a(n8);
        a9.i((String)object, linkedHashMap);
    }

    public final int c0() {
        float f9 = 56.0f;
        int n8 = a0.a(f9);
        int n9 = com.blankj.utilcode.util.d.c();
        n8 += n9;
        n9 = this.a;
        HomeTabId$a homeTabId$a = HomeTabId.Companion;
        int n10 = homeTabId$a.e();
        if (n9 == n10) {
            float f10 = 22.0f;
            n9 = a0.a(f10);
            n8 += n9;
        }
        return n8;
    }

    public j d0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle clazz) {
        Object object2;
        int n8;
        clazz = "view";
        Intrinsics.h(object, (String)((Object)clazz));
        object = this.getArguments();
        if (object != null) {
            clazz = "tab_id";
            n8 = ((BaseBundle)object).getInt((String)((Object)clazz));
        } else {
            n8 = this.a;
        }
        this.a = n8;
        object = this.getArguments();
        clazz = null;
        if (object != null) {
            object2 = "tab_code";
            object = ((BaseBundle)object).getString((String)object2);
        } else {
            n8 = 0;
            object = null;
        }
        this.b = object;
        n8 = this.a;
        object2 = HomeTabId.Companion;
        int n9 = ((HomeTabId$a)object2).e();
        if (n8 == n9 && (n8 = (int)(((g)(object = g.a)).b() ? 1 : 0)) == 0) {
            this.i0();
            this.e0();
        } else {
            this.f0();
        }
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).f) != null) {
            clazz = ((View)object).getLayoutParams();
        }
        Intrinsics.f(clazz, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        clazz = (ConstraintLayout$b)((Object)clazz);
        ((ViewGroup.MarginLayoutParams)((Object)clazz)).topMargin = n8 = com.blankj.utilcode.util.d.c();
        object = (j)this.getMViewBinding();
        if (object != null && (object = ((j)object).g) != null) {
            clazz = new Class<IPsLinkApi>(this);
            ((View)object).setOnClickListener((View.OnClickListener)((Object)clazz));
        }
        if ((object = (j)this.getMViewBinding()) != null && (object = ((j)object).d) != null) {
            clazz = new Class<IPsLinkApi>(this);
            ((View)object).setOnClickListener((View.OnClickListener)((Object)clazz));
        }
        n8 = 0;
        object = new Object[]{};
        clazz = IPsLinkApi.class;
        if (((object = (IPsLinkApi)TheRouter.d(clazz, (Object[])object)) == null || (n8 = (int)(object.a() ? 1 : 0)) == 0 || (n8 = (int)(((rl.a)(object = rl.a.a)).a() ? 1 : 0)) != 0) && (object = (j)this.getMViewBinding()) != null && (object = ((j)object).d) != null) {
            jg.c.g((View)object);
        }
    }

    public void lazyLoadData() {
    }

    public b newLogViewConfig() {
        String string2 = this.b;
        if (string2 == null) {
            int n8 = this.a;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "BottomOpFragment: ";
            stringBuilder.append(string3);
            stringBuilder.append(n8);
            string2 = stringBuilder.toString();
        }
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        boolean bl2 = this.isResumed();
        if (bl2) {
            if (bl) {
                this.logPause();
            } else {
                this.logResume();
            }
        }
        k.h(null, this, bl, null, 9, null);
    }

    public void onResume() {
        super.onResume();
    }
}

