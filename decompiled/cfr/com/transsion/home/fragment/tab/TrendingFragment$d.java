/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.savedstate.e;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.blankj.utilcode.util.a0;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.home.fragment.tab.TrendingFragment;
import com.transsion.home.fragment.tab.w1;
import com.transsion.home.fragment.tab.x1;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout;
import com.transsion.wrapperad.view.secondfloor.CustomSwipeRefreshLayout$b;
import gl.z;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingFragment$d
implements CustomSwipeRefreshLayout$b {
    final /* synthetic */ TrendingFragment a;

    TrendingFragment$d(TrendingFragment trendingFragment) {
        this.a = trendingFragment;
    }

    public static /* synthetic */ void b(TrendingFragment trendingFragment) {
        TrendingFragment$d.d(trendingFragment);
    }

    public static /* synthetic */ void c(TrendingFragment trendingFragment) {
        TrendingFragment$d.e(trendingFragment);
    }

    private static final void d(TrendingFragment trendingFragment) {
        trendingFragment.c0();
    }

    private static final void e(TrendingFragment trendingFragment) {
        trendingFragment.c0();
    }

    public void a(String object, float f9, float f10) {
        boolean bl;
        e e9;
        Intrinsics.h(object, "action");
        String string2 = "DOWN";
        boolean bl2 = Intrinsics.c(object, string2);
        e e10 = null;
        if (bl2) {
            e9 = this.a;
            FragmentActivity fragmentActivity = ((Fragment)e9).getActivity();
            boolean bl3 = fragmentActivity instanceof BaseActivity;
            if (bl3) {
                fragmentActivity = (BaseActivity)fragmentActivity;
            } else {
                bl = false;
                fragmentActivity = null;
            }
            if (fragmentActivity != null) {
                bl = ((BaseActivity)fragmentActivity).hasAd();
            } else {
                bl = false;
                fragmentActivity = null;
            }
            TrendingFragment.d1((TrendingFragment)e9, bl);
        }
        if (!(bl2 = TrendingFragment.T0((TrendingFragment)(e9 = this.a)))) {
            Object object2;
            boolean bl4 = Intrinsics.c(object, string2);
            if (bl4 && (object = (z)this.a.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                object2 = this.a;
                int n8 = TrendingFragment.W0((TrendingFragment)object2);
                TrendingFragment trendingFragment = this.a;
                int n9 = TrendingFragment.W0(trendingFragment);
                float f11 = 50.0f;
                int n10 = a0.a(f11);
                ((SwipeRefreshLayout)object).setProgressViewOffset(false, n8, n9 += n10);
            }
            if ((object = (z)this.a.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                object2 = "IDLE";
                ((CustomSwipeRefreshLayout)object).setCurrentState((String)object2);
            }
            return;
        }
        e9 = this.a.getActivity();
        bl = e9 instanceof BaseActivity;
        if (bl) {
            e10 = e9;
            e10 = (BaseActivity)e9;
        }
        if (e10 != null) {
            ((BaseActivity)e10).onAction((String)object, f9, f10);
        }
        int n11 = ((String)object).hashCode();
        int n12 = -1435393951;
        f10 = -2.1460743E-13f;
        long l8 = 300L;
        bl = true;
        if (n11 != n12) {
            n12 = 2715;
            f10 = 3.805E-42f;
            if (n11 != n12) {
                n12 = 2104482;
                f10 = 2.949007E-39f;
                if (n11 != n12) {
                    Object object3;
                    boolean bl5;
                    n12 = 1803427515;
                    f10 = 3.0721228E26f;
                    if (n11 == n12 && (bl5 = ((String)object).equals(object3 = "REFRESH"))) {
                        object = (z)this.a.getMViewBinding();
                        if (object != null && (object = ((z)object).e) != null) {
                            ((SwipeRefreshLayout)object).setRefreshing(bl);
                        }
                        if ((object = (z)this.a.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                            object3 = this.a;
                            w1 w12 = new w1((TrendingFragment)object3);
                            ((View)object).postDelayed(w12, l8);
                        }
                    }
                } else {
                    boolean bl6 = ((String)object).equals(string2);
                    if (bl6 && (object = (z)this.a.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                        n11 = -600;
                        f9 = 0.0f / 0.0f;
                        ((SwipeRefreshLayout)object).setProgressViewOffset(false, n11, n11);
                    }
                }
            } else {
                String string3 = "UP";
                ((String)object).equals(string3);
            }
        } else {
            Object object4 = "SECOND_FLOOR";
            boolean bl7 = ((String)object).equals(object4);
            if (bl7) {
                object = (z)this.a.getMViewBinding();
                if (object != null && (object = ((z)object).e) != null) {
                    ((SwipeRefreshLayout)object).setRefreshing(bl);
                }
                if ((object = (z)this.a.getMViewBinding()) != null && (object = ((z)object).e) != null) {
                    object4 = this.a;
                    x1 x12 = new x1((TrendingFragment)object4);
                    ((View)object).postDelayed(x12, l8);
                }
            }
        }
    }
}

