/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.content.b;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.core.utils.e;
import com.transsion.rewardscenter.R$color;
import com.transsion.rewardscenter.ui.m;
import jg.c;
import kotlin.ranges.RangesKt;

public abstract class FitStatusBarFragment
extends PageStatusFragment {
    public static final int a = PageStatusFragment.$stable;

    public static /* synthetic */ void j0(FitStatusBarFragment fitStatusBarFragment, View view, int n8, int n9, int n10, int n11) {
        FitStatusBarFragment.q0(fitStatusBarFragment, view, n8, n9, n10, n11);
    }

    private final int k0(int n8, float f9) {
        int n9 = Color.red(n8);
        int n10 = Color.green(n8);
        int n11 = Color.blue(n8);
        return Color.argb((int)((float)Color.alpha(n8) * f9), n9, n10, n11);
    }

    private final void p0() {
        View view = this.o0();
        if (view != null) {
            m m8 = new m(this);
            view.setOnScrollChangeListener(m8);
        }
    }

    private static final void q0(FitStatusBarFragment fitStatusBarFragment, View view, int n8, int n9, int n10, int n11) {
        float f9;
        view = fitStatusBarFragment.n0();
        if (view == null) {
            return;
        }
        int n12 = view.getMeasuredHeight();
        n8 = 1;
        float f10 = Float.MIN_VALUE;
        if (n12 < n8) {
            f9 = 48.0f;
            n12 = e.a(f9);
        }
        f10 = Math.abs((float)n9 * 1.0f);
        f9 = n12;
        fitStatusBarFragment.r0(f10 /= f9);
    }

    private final void r0(float f9) {
        boolean bl = this.isAdded();
        if (!bl) {
            return;
        }
        View view = this.n0();
        if (view != null) {
            Context context = this.requireContext();
            int n8 = this.m0();
            int n9 = b.getColor(context, n8);
            n8 = 1065353216;
            float f10 = 1.0f;
            f9 = RangesKt.h(f9, f10);
            int n10 = this.k0(n9, f9);
            view.setBackgroundColor(n10);
        }
    }

    public void initViewData() {
        this.l0();
        this.p0();
    }

    protected final void l0() {
        boolean bl;
        KeyEvent.Callback callback = this.n0();
        if (callback != null) {
            c.e((View)callback);
        }
        if ((callback = (bl = (callback = this.getActivity()) instanceof BaseNewActivity) ? (BaseNewActivity)callback : null) != null) {
            ((BaseNewActivity)callback).w0();
        }
        ImmersionBar.with(this).statusBarDarkFont(false).init();
    }

    protected int m0() {
        return R$color.rewards_center_title;
    }

    protected abstract View n0();

    protected abstract View o0();
}

