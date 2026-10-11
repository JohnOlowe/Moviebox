/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.myactivity;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.m;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout$OnTabSelectedListener;
import com.google.android.material.tabs.TabLayout$Tab;
import com.google.android.material.tabs.TabLayoutMediator;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$style;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.postdetail.myactivity.MyActivityFragment$a;
import com.transsion.postdetail.myactivity.MyActivityFragment$b;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import dz.a;
import dz.a$a;
import f.j;
import hj.b;
import java.util.HashMap;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import so.n;
import wo.d;
import wo.e;
import wo.f;
import wo.h;

public final class MyActivityFragment
extends BaseFragment
implements a {
    public static final MyActivityFragment$a g;
    private final Lazy a;
    private TabLayoutMediator b;
    private Integer c;
    private boolean d;
    private long e;
    private final androidx.activity.result.b f;

    static {
        MyActivityFragment$a myActivityFragment$a;
        g = myActivityFragment$a = new MyActivityFragment$a(null);
    }

    public MyActivityFragment() {
        Object object = new wo.a();
        this.a = object = LazyKt.b((Function0)object);
        object = new j();
        wo.b b9 = new wo.b(this);
        object = this.registerForActivityResult((f.a)object, b9);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.f = object;
    }

    /*
     * WARNING - void declaration
     */
    private final void A0(TextView textView, boolean bl) {
        void var2_5;
        float f9;
        int n8 = bl ? R$style.style_import_text : R$style.style_regular_text;
        m.q(textView, n8);
        if (bl) {
            n8 = 1098907648;
            f9 = 16.0f;
        } else {
            n8 = 1096810496;
            f9 = 14.0f;
        }
        textView.setTextSize(f9);
        Context context = this.requireContext();
        if (bl) {
            int n9 = R$color.white_100;
        } else {
            int n10 = R$color.white_80;
        }
        int n11 = androidx.core.content.b.getColor(context, (int)var2_5);
        textView.setTextColor(n11);
    }

    public static /* synthetic */ ILoginApi a0() {
        return MyActivityFragment.s0();
    }

    public static /* synthetic */ Unit b0(MyActivityFragment myActivityFragment, View view) {
        return MyActivityFragment.r0(myActivityFragment, view);
    }

    public static /* synthetic */ void c0(MyActivityFragment myActivityFragment, UserInfo userInfo) {
        MyActivityFragment.u0(myActivityFragment, userInfo);
    }

    public static /* synthetic */ void d0(MyActivityFragment myActivityFragment, n n8) {
        MyActivityFragment.w0(myActivityFragment, n8);
    }

    public static /* synthetic */ void e0(MyActivityFragment myActivityFragment, h h9, TabLayout$Tab tabLayout$Tab, int n8) {
        MyActivityFragment.p0(myActivityFragment, h9, tabLayout$Tab, n8);
    }

    public static /* synthetic */ void f0(MyActivityFragment myActivityFragment, ActivityResult activityResult) {
        MyActivityFragment.t0(myActivityFragment, activityResult);
    }

    public static final /* synthetic */ void g0(MyActivityFragment myActivityFragment, Integer n8) {
        myActivityFragment.i0(n8);
    }

    private final ILoginApi getLoginApi() {
        return (ILoginApi)this.a.getValue();
    }

    public static final /* synthetic */ void h0(MyActivityFragment myActivityFragment, TabLayout$Tab tabLayout$Tab, boolean bl) {
        myActivityFragment.z0(tabLayout$Tab, bl);
    }

    private final void i0(Integer object) {
        if (object != null) {
            int n8 = (Integer)object;
            if (n8 == 0) {
                return;
            }
            Object object2 = this.getLoginApi();
            int n9 = 1;
            if (object2 != null && (n8 = (int)(object2.a() ? 1 : 0)) == n9) {
                return;
            }
            object2 = this.x0();
            if (object2 == null) {
                return;
            }
            this.c = object;
            boolean bl = this.d;
            if (bl) {
                return;
            }
            this.d = n9;
            object = this.getLoginApi();
            if (object != null && (object = object.o((Context)object2)) != null) {
                object2 = this.f;
                ((androidx.activity.result.b)object2).a(object);
            }
        }
    }

    private final ColorStateList j0() {
        Object object = this.requireContext();
        int n8 = R$color.white_100;
        int n9 = androidx.core.content.b.getColor((Context)object, n8);
        Context context = this.requireContext();
        int n10 = R$color.white_80;
        n8 = androidx.core.content.b.getColor(context, n10);
        int[] nArray = new int[]{};
        int[][] nArrayArray = new int[2][];
        int[] nArray2 = new int[]{0x10100A1};
        nArrayArray[0] = nArray2;
        nArrayArray[1] = nArray;
        object = new int[]{n9, n8};
        ColorStateList colorStateList = new ColorStateList(nArrayArray, (int[])object);
        return colorStateList;
    }

    private final TextView k0(int n8, boolean bl) {
        Context context = this.requireContext();
        Intrinsics.g(context, "requireContext(...)");
        TnTextView tnTextView = new TnTextView(context);
        tnTextView.setText(n8);
        tnTextView.setIncludeFontPadding(false);
        tnTextView.setGravity(17);
        ColorStateList colorStateList = this.j0();
        tnTextView.setTextColor(colorStateList);
        this.A0(tnTextView, bl);
        return tnTextView;
    }

    private final void l0(boolean bl) {
        Object object;
        long l8 = this.e;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = SystemClock.elapsedRealtime();
            long l12 = this.e;
            l8 -= l12;
        } else {
            l8 = l9;
        }
        if (bl && (object = this.getLogViewConfig()) != null) {
            boolean bl2 = true;
            ((b)object).k(bl2);
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((b)object).g()) != null) {
            String string2 = "load_duration";
            String string3 = String.valueOf(l8);
            object = ((HashMap)object).put(string2, string3);
        }
        this.e = l9;
    }

    private final void m0(UserInfo userInfo) {
        Object object = (n)this.getMViewBinding();
        Object object2 = null;
        boolean bl = (object = object != null && (object = ((n)object).g) != null ? ((ViewPager2)object).getAdapter() : null) instanceof h;
        if (bl) {
            object2 = object;
            object2 = (h)object;
        }
        if (object2 == null) {
            return;
        }
        object = this.getLoginApi();
        if (object == null || (object = object.i()) == null || (object = ((UserInfo)object).getUserId()) == null) {
            object = userInfo.getUserId();
        }
        ((h)object2).i((String)object);
    }

    private final boolean o0() {
        n n8 = (n)this.getMViewBinding();
        if (n8 == null) {
            return false;
        }
        Object object = this.getLoginApi();
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        Object object2 = new h(this, (String)object);
        n8.g.setAdapter((RecyclerView$Adapter)object2);
        n8.g.setOffscreenPageLimit(3);
        TabLayout tabLayout = n8.d;
        ViewPager2 viewPager2 = n8.g;
        d d9 = new d(this, (h)object2);
        object = new TabLayoutMediator(tabLayout, viewPager2, d9);
        ((TabLayoutMediator)object).attach();
        this.b = object;
        object2 = n8.d;
        object = new MyActivityFragment$b(this);
        ((TabLayout)object2).addOnTabSelectedListener((TabLayout$OnTabSelectedListener)object);
        n8.g.setCurrentItem(0, false);
        return true;
    }

    private static final void p0(MyActivityFragment object, h h9, TabLayout$Tab tabLayout$Tab, int n8) {
        String string2 = "tab";
        Intrinsics.h(tabLayout$Tab, string2);
        int n9 = h9.k(n8);
        n8 = n8 == 0 ? 1 : 0;
        object = ((MyActivityFragment)object).k0(n9, n8 != 0);
        tabLayout$Tab.setCustomView((View)object);
    }

    private final void q0() {
        AppCompatImageView appCompatImageView;
        n n8 = (n)this.getMViewBinding();
        if (n8 != null && (appCompatImageView = n8.b) != null) {
            wo.c c9 = new wo.c(this);
            int n9 = 1;
            long l8 = 0L;
            jg.c.c(appCompatImageView, l8, c9, n9, null);
        }
    }

    private static final Unit r0(MyActivityFragment y02, View view) {
        String string2 = "it";
        Intrinsics.h(view, string2);
        y02 = ((Fragment)y02).getActivity();
        if (y02 != null) {
            ((Activity)((Object)y02)).finish();
        }
        return Unit.a;
    }

    private static final ILoginApi s0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final void t0(MyActivityFragment myActivityFragment, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        myActivityFragment.v0();
    }

    private static final void u0(MyActivityFragment myActivityFragment, UserInfo userInfo) {
        FragmentActivity fragmentActivity = myActivityFragment.x0();
        if (fragmentActivity == null) {
            return;
        }
        myActivityFragment.m0(userInfo);
    }

    private final void v0() {
        boolean bl;
        boolean bl2 = false;
        this.d = false;
        Object object = this.getLoginApi();
        if (object != null && (bl2 = object.a()) == (bl = true)) {
            return;
        }
        bl2 = false;
        this.c = null;
        object = (n)this.getMViewBinding();
        if (object == null) {
            return;
        }
        ViewPager2 viewPager2 = ((n)object).g;
        e e9 = new e(this, (n)object);
        viewPager2.post(e9);
    }

    private static final void w0(MyActivityFragment object, n n8) {
        if ((object = ((MyActivityFragment)object).x0()) == null) {
            return;
        }
        object = n8.g;
        int n9 = ((ViewPager2)object).getCurrentItem();
        if (n9 != 0) {
            object = n8.g;
            n8 = null;
            ((ViewPager2)object).setCurrentItem(0, false);
        }
    }

    private final FragmentActivity x0() {
        boolean bl;
        FragmentActivity fragmentActivity = this.getActivity();
        if (fragmentActivity == null || (bl = fragmentActivity.isDestroyed()) || (bl = fragmentActivity.isFinishing())) {
            fragmentActivity = null;
        }
        return fragmentActivity;
    }

    private final void y0() {
        long l8;
        this.e = l8 = SystemClock.elapsedRealtime();
        Object object = this.getLogViewConfig();
        if (object != null && (object = ((b)object).g()) != null) {
            String string2 = "load_duration";
            object = (String)((HashMap)object).remove(string2);
        }
    }

    private final void z0(TabLayout$Tab object, boolean bl) {
        Object object2 = null;
        boolean bl2 = (object = object != null ? ((TabLayout$Tab)object).getCustomView() : null) instanceof TextView;
        if (bl2) {
            object2 = object;
            object2 = (TextView)object;
        }
        if (object2 == null) {
            return;
        }
        this.A0((TextView)object2, bl);
        ((TextView)object2).setSelected(bl);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (n)this.getMViewBinding();
        if (object != null && (object = ((n)object).b()) != null) {
            jg.c.e((View)object);
        }
        if ((object = this.getLoginApi()) != null) {
            object.g(this);
        }
        this.y0();
        this.q0();
        boolean bl = this.o0();
        this.l0(bl);
    }

    public void lazyLoadData() {
    }

    public n n0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = n.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public b newLogViewConfig() {
        b b9 = new b("/profile/my_activity", false, 2, null);
        return b9;
    }

    public void onDestroyView() {
        ILoginApi iLoginApi = this.getLoginApi();
        if (iLoginApi != null) {
            iLoginApi.p(this);
        }
        iLoginApi = null;
        this.c = null;
        this.d = false;
        Object object = this.b;
        if (object != null) {
            ((TabLayoutMediator)object).detach();
        }
        this.b = null;
        object = (n)this.getMViewBinding();
        if (object != null && (object = ((n)object).g) != null) {
            ((ViewPager2)object).setAdapter(null);
        }
        super.onDestroyView();
    }

    public void onLogin(UserInfo userInfo) {
        Intrinsics.h(userInfo, "user");
        this.c = null;
        this.d = false;
        Object object = (n)this.getMViewBinding();
        if (object == null) {
            return;
        }
        object = ((n)object).g;
        f f9 = new f(this, userInfo);
        ((View)object).post(f9);
    }

    public void onLogout() {
        a$a.b(this);
    }

    public void onResume() {
        boolean bl;
        boolean bl2;
        super.onResume();
        ILoginApi iLoginApi = this.getLoginApi();
        if (iLoginApi == null || (bl2 = iLoginApi.a()) != (bl = true)) {
            bl2 = false;
            iLoginApi = null;
            this.d = false;
        }
    }

    public void onUpdateUserInfo(UserInfo userInfo) {
        a$a.c(this, userInfo);
    }
}

