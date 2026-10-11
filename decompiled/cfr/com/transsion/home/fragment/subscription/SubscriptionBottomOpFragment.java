/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.subscription;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.w;
import com.blankj.utilcode.util.d;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baselib.helper.a;
import com.transsion.baseui.activity.k;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.commercializationapi.IPsLinkApi;
import com.transsion.home.R$id;
import com.transsion.home.enum.HomeTabId;
import com.transsion.home.fragment.subscription.SubscriptionBottomOpFragment$a;
import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.home.fragment.tab.SubTabFragment$a;
import com.transsion.room.sub.fragment.subscription.SubscriptionFragment;
import java.util.LinkedHashMap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import yj.a$a;
import yj.b;

public final class SubscriptionBottomOpFragment
extends BaseFragment {
    public static final SubscriptionBottomOpFragment$a c;
    public static final int d;
    private int a;
    private String b;

    static {
        SubscriptionBottomOpFragment$a subscriptionBottomOpFragment$a;
        c = subscriptionBottomOpFragment$a = new SubscriptionBottomOpFragment$a(null);
        d = 8;
    }

    public SubscriptionBottomOpFragment() {
        int n8;
        this.a = n8 = HomeTabId.Companion.e();
    }

    public static /* synthetic */ void a0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View view) {
        SubscriptionBottomOpFragment.f0(subscriptionBottomOpFragment, view);
    }

    public static /* synthetic */ void b0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View view) {
        SubscriptionBottomOpFragment.e0(subscriptionBottomOpFragment, view);
    }

    private final void d0() {
        SubscriptionFragment subscriptionFragment = SubscriptionFragment.z.a();
        w w8 = this.getChildFragmentManager().p();
        int n8 = R$id.bottom_op_container;
        w8.s(n8, subscriptionFragment).i();
    }

    private static final void e0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View object) {
        object = yj.a.a;
        Class<b> clazz = b.class;
        if ((object = (b)((a$a)object).a(clazz)) != null) {
            clazz = subscriptionBottomOpFragment.requireContext();
            Intrinsics.g(clazz, "requireContext(...)");
            String string2 = "";
            object.c(string2, (Context)((Object)clazz));
        }
        subscriptionBottomOpFragment.h0();
    }

    private static final void f0(SubscriptionBottomOpFragment subscriptionBottomOpFragment, View object) {
        object = TheRouter.c("/commercial/playstore");
        Context context = subscriptionBottomOpFragment.requireContext();
        Navigator.x((Navigator)object, context, null, 2, null);
        subscriptionBottomOpFragment.g0();
    }

    private final void g0() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "app_center");
        a a9 = com.transsion.baselib.helper.a.a;
        Object object = SubTabFragment.u;
        int n8 = this.a;
        object = ((SubTabFragment$a)object).a(n8);
        a9.i((String)object, linkedHashMap);
    }

    private final void h0() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("module_name", "search");
        linkedHashMap.put("hot_search_word", "");
        a a9 = com.transsion.baselib.helper.a.a;
        Object object = SubTabFragment.u;
        int n8 = this.a;
        object = ((SubTabFragment$a)object).a(n8);
        a9.i((String)object, linkedHashMap);
    }

    public gl.k c0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.k.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle clazz) {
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
            String string2 = "tab_code";
            object = ((BaseBundle)object).getString(string2);
        } else {
            n8 = 0;
            object = null;
        }
        this.b = object;
        this.d0();
        object = (gl.k)this.getMViewBinding();
        if (object != null && (object = ((gl.k)object).f) != null) {
            clazz = ((View)object).getLayoutParams();
        }
        Intrinsics.f(clazz, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        clazz = (ConstraintLayout$b)((Object)clazz);
        ((ViewGroup.MarginLayoutParams)((Object)clazz)).topMargin = n8 = com.blankj.utilcode.util.d.c();
        object = (gl.k)this.getMViewBinding();
        if (object != null && (object = ((gl.k)object).c) != null) {
            clazz = new Class<IPsLinkApi>(this);
            ((View)object).setOnClickListener((View.OnClickListener)((Object)clazz));
        }
        if ((object = (gl.k)this.getMViewBinding()) != null && (object = ((gl.k)object).d) != null) {
            clazz = new Class<IPsLinkApi>(this);
            ((View)object).setOnClickListener((View.OnClickListener)((Object)clazz));
        }
        n8 = 0;
        object = new Object[]{};
        clazz = IPsLinkApi.class;
        if (((object = (IPsLinkApi)TheRouter.d(clazz, (Object[])object)) == null || (n8 = (int)(object.a() ? 1 : 0)) == 0 || (n8 = (int)(((rl.a)(object = rl.a.a)).a() ? 1 : 0)) != 0) && (object = (gl.k)this.getMViewBinding()) != null && (object = ((gl.k)object).d) != null) {
            jg.c.g((View)object);
        }
    }

    public void lazyLoadData() {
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

