package com.transsion.rewardscenter.ui;

import android.graphics.Color;
import android.view.View;
import androidx.core.content.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.core.utils.e;
import com.transsion.rewardscenter.R$color;
import g4.a;
import jg.c;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0011H$¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005¨\u0006\u0019"}, d2 = {"Lcom/transsion/rewardscenter/ui/FitStatusBarFragment;", "Lg4/a;", "VB", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "<init>", "()V", "", "p0", "", "alpha", "r0", "(F)V", "", "color", "fraction", "k0", "(IF)I", "Landroid/view/View;", "n0", "()Landroid/view/View;", "o0", "m0", "()I", "l0", "initViewData", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class FitStatusBarFragment<VB extends a> extends PageStatusFragment<VB> {

    /* renamed from: a  reason: collision with root package name */
    public static final int f60073a = PageStatusFragment.$stable;

    private final int k0(int i11, float f11) {
        return Color.argb((int) (((float) Color.alpha(i11)) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    private final void p0() {
        View o02 = o0();
        if (o02 != null) {
            o02.setOnScrollChangeListener(new m(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void q0(FitStatusBarFragment fitStatusBarFragment, View view, int i11, int i12, int i13, int i14) {
        View n02 = fitStatusBarFragment.n0();
        if (n02 != null) {
            int measuredHeight = n02.getMeasuredHeight();
            if (measuredHeight < 1) {
                measuredHeight = e.a(48.0f);
            }
            fitStatusBarFragment.r0(Math.abs(((float) i12) * 1.0f) / ((float) measuredHeight));
        }
    }

    private final void r0(float f11) {
        View n02;
        if (isAdded() && (n02 = n0()) != null) {
            n02.setBackgroundColor(k0(b.getColor(requireContext(), m0()), RangesKt.h(f11, 1.0f)));
        }
    }

    public void initViewData() {
        l0();
        p0();
    }

    /* access modifiers changed from: protected */
    public final void l0() {
        BaseNewActivity baseNewActivity;
        View n02 = n0();
        if (n02 != null) {
            c.e(n02);
        }
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseNewActivity) {
            baseNewActivity = (BaseNewActivity) activity;
        } else {
            baseNewActivity = null;
        }
        if (baseNewActivity != null) {
            baseNewActivity.w0();
        }
        ImmersionBar.with((Fragment) this).statusBarDarkFont(false).init();
    }

    /* access modifiers changed from: protected */
    public int m0() {
        return R$color.rewards_center_title;
    }

    /* access modifiers changed from: protected */
    public abstract View n0();

    /* access modifiers changed from: protected */
    public abstract View o0();
}
