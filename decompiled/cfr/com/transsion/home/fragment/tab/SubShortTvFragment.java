/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.home.R$id;
import com.transsion.home.fragment.tab.BaseHomeSubFragment;
import com.transsion.home.fragment.tab.SubShortTvFragment$a;
import com.transsion.home.fragment.tab.SubShortTvFragment$b;
import com.transsion.home.fragment.tab.v;
import com.transsion.home.fragment.tab.w;
import com.transsion.home.fragment.tab.x;
import com.transsion.postdetail.shorttv.factory.i;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment$a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lr.c;
import ys.a;

public final class SubShortTvFragment
extends BaseHomeSubFragment {
    public static final SubShortTvFragment$a l;
    public static final int m;
    private boolean g;
    private int h;
    private boolean i = true;
    private ShortTVDiscoverFragment j;
    private final SubShortTvFragment$b k;

    static {
        SubShortTvFragment$a subShortTvFragment$a;
        l = subShortTvFragment$a = new SubShortTvFragment$a(null);
        m = 8;
    }

    public SubShortTvFragment() {
        SubShortTvFragment$b subShortTvFragment$b;
        this.k = subShortTvFragment$b = new SubShortTvFragment$b(this);
    }

    private static final rs.a B0() {
        i i8 = new i();
        return i8;
    }

    private static final tt.a C0() {
        com.transsion.postdetail.shorttv.factory.a a9 = new com.transsion.postdetail.shorttv.factory.a();
        return a9;
    }

    private static final Unit D0(SubShortTvFragment subShortTvFragment, boolean bl) {
        subShortTvFragment.g = bl;
        bl = subShortTvFragment.i;
        if (bl) {
            subShortTvFragment.y0();
            bl = false;
            subShortTvFragment.i = false;
        }
        return Unit.a;
    }

    private final void E0(float f9) {
        Object object = (gl.x)this.getMViewBinding();
        if (object != null && (object = ((gl.x)object).c) != null) {
            ((View)object).setAlpha(f9);
        }
    }

    public static /* synthetic */ rs.a r0() {
        return SubShortTvFragment.B0();
    }

    public static /* synthetic */ tt.a s0() {
        return SubShortTvFragment.C0();
    }

    public static /* synthetic */ Unit t0(SubShortTvFragment subShortTvFragment, boolean bl) {
        return SubShortTvFragment.D0(subShortTvFragment, bl);
    }

    public static final /* synthetic */ float u0(SubShortTvFragment subShortTvFragment) {
        return subShortTvFragment.z0();
    }

    public static final /* synthetic */ boolean v0(SubShortTvFragment subShortTvFragment) {
        return subShortTvFragment.g;
    }

    public static final /* synthetic */ int w0(SubShortTvFragment subShortTvFragment) {
        return subShortTvFragment.h;
    }

    public static final /* synthetic */ void x0(SubShortTvFragment subShortTvFragment, float f9) {
        subShortTvFragment.E0(f9);
    }

    private final void y0() {
        float f9;
        int n8;
        Object object = (gl.x)this.getMViewBinding();
        if (object != null && (object = ((gl.x)object).b) != null) {
            object = ((View)object).getLayoutParams();
        } else {
            n8 = 0;
            f9 = 0.0f;
            object = null;
        }
        Object object2 = "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams";
        Intrinsics.f(object, (String)object2);
        object = (FrameLayout.LayoutParams)object;
        int n9 = this.g;
        if (n9 != 0) {
            ((FrameLayout.LayoutParams)object).topMargin = 0;
            object = null;
            this.E0(0.0f);
            n8 = 1;
            f9 = Float.MIN_VALUE;
            this.b0(n8 != 0);
        } else {
            object2 = (gl.x)this.getMViewBinding();
            if (object2 != null && (object2 = ((gl.x)object2).c) != null) {
                n9 = ((View)object2).getHeight();
            } else {
                n9 = 0;
                object2 = null;
            }
            ((FrameLayout.LayoutParams)object).topMargin = n9;
            n8 = 1065353216;
            f9 = 1.0f;
            this.E0(f9);
            this.b0(false);
        }
    }

    private final float z0() {
        float f9;
        Object object = (gl.x)this.getMViewBinding();
        if (object != null && (object = ((gl.x)object).c) != null) {
            f9 = ((View)object).getAlpha();
        } else {
            f9 = 0.0f;
            object = null;
        }
        return f9;
    }

    public gl.x A0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = gl.x.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public RecyclerView f0() {
        return null;
    }

    public void initView(View object, Bundle object2) {
        int n8;
        Intrinsics.h(object, "view");
        object = c.a;
        object2 = new v();
        ((c)object).a((Function0)object2);
        object = a.a;
        object2 = new w();
        ((a)object).a((Function0)object2);
        object = ShortTVDiscoverFragment.I;
        int n9 = 1;
        Object object3 = this.getArguments();
        this.j = object = ((ShortTVDiscoverFragment$a)object).a(n9 != 0, (Bundle)object3);
        this.h = n8 = this.h0();
        object = (gl.x)this.getMViewBinding();
        if (object != null && (object = ((gl.x)object).c) != null && (object = ((View)object).getLayoutParams()) != null) {
            ((ViewGroup.LayoutParams)object).height = n9 = this.h;
        }
        if ((object = this.j) != null) {
            object2 = this.k;
            object3 = new x(this);
            ((ShortTVDiscoverFragment)object).B1((RecyclerView$r)object2, (Function1)object3);
        }
    }

    public void l0(int n8, BiddingNativeManager biddingNativeManager) {
        Intrinsics.h(biddingNativeManager, "wrapperNativeManager");
    }

    public void lazyLoadData() {
        this.y0();
        Object object = this.j;
        if (object != null) {
            androidx.fragment.app.w w8 = this.getChildFragmentManager().p();
            int n8 = R$id.sub_shor_tv_container;
            object = w8.s(n8, (Fragment)object);
            ((androidx.fragment.app.w)object).i();
        }
    }

    public void p0() {
        ShortTVDiscoverFragment shortTVDiscoverFragment = this.j;
        if (shortTVDiscoverFragment != null) {
            shortTVDiscoverFragment.u1();
        }
    }
}

