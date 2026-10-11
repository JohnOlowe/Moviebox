package com.transsion.postdetail.layer.local;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.d;
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import hj.b;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import so.d0;
import so.p0;

/* compiled from: source */
public final class g1 extends a0 {

    /* renamed from: b0  reason: collision with root package name */
    private final Fragment f57925b0;

    /* renamed from: c0  reason: collision with root package name */
    private d0 f57926c0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g1(Fragment fragment) {
        super(fragment);
        Intrinsics.h(fragment, "fragment");
        this.f57925b0 = fragment;
    }

    private final void p3() {
        F(LayerFlag.LOCAL_UI_CHANGED, LocalUiType.MIDDLE);
    }

    /* access modifiers changed from: private */
    public static final void q3(g1 g1Var) {
        a.C0299a aVar = a.f27369a;
        String m12 = g1Var.m1();
        Intrinsics.g(m12, "<get-TAG>(...)");
        a.C0299a.f(aVar, m12, "portrait onBackPressed", false, 4, (Object) null);
        g1Var.p3();
    }

    public View A0() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63323u;
        }
        return null;
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63324v;
        }
        return null;
    }

    public ViewGroup E0() {
        return null;
    }

    public View F0() {
        p0 p0Var;
        d0 d0Var = this.f57926c0;
        if (d0Var == null || (p0Var = d0Var.f63322t) == null) {
            return null;
        }
        return p0Var.f63512d;
    }

    public TextView G0() {
        p0 p0Var;
        d0 d0Var = this.f57926c0;
        if (d0Var == null || (p0Var = d0Var.f63322t) == null) {
            return null;
        }
        return p0Var.f63511c;
    }

    public TextView H0() {
        p0 p0Var;
        d0 d0Var = this.f57926c0;
        if (d0Var == null || (p0Var = d0Var.f63322t) == null) {
            return null;
        }
        return p0Var.f63510b;
    }

    public TextView I0() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63325w;
        }
        return null;
    }

    public ViewGroup N2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63304b;
        }
        return null;
    }

    public ImageView O0() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63306d;
        }
        return null;
    }

    public ImageView O2() {
        return null;
    }

    public View P1() {
        return null;
    }

    public ProgressBar P2() {
        return null;
    }

    public View Q0() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63319q;
        }
        return null;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63313k;
        }
        return null;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63320r;
        }
        return null;
    }

    public ViewGroup U2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63304b;
        }
        return null;
    }

    public void V1() {
        p3();
    }

    public SimpleSubtitleView V2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63321s;
        }
        return null;
    }

    public TextView W2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.A;
        }
        return null;
    }

    public TextView X2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63317o;
        }
        return null;
    }

    public void Y1() {
        F(LayerFlag.LOCAL_UI_CHANGED, LocalUiType.MIDDLE);
    }

    public TextView Y2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63318p;
        }
        return null;
    }

    public Group Z2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63326x;
        }
        return null;
    }

    public void a(LocalUiType localUiType) {
        boolean z10;
        Intrinsics.h(localUiType, "uiType");
        LocalUiType localUiType2 = LocalUiType.PORTRAIT;
        if (localUiType == localUiType2) {
            z0();
        }
        if (localUiType == localUiType2) {
            z10 = true;
        } else {
            z10 = false;
        }
        T1(z10);
        super.a(localUiType);
    }

    public LocalUiType a3() {
        return LocalUiType.PORTRAIT;
    }

    public ImageView f2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63327y;
        }
        return null;
    }

    public ViewGroup g2() {
        return null;
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.B;
        }
        return null;
    }

    public View i2() {
        return null;
    }

    public View j1() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63316n;
        }
        return null;
    }

    public FrameLayout j3() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.D;
        }
        return null;
    }

    public View k2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63315m;
        }
        return null;
    }

    public TextView k3() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.C;
        }
        return null;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h(localUiType, "newConfig");
        super.m(localUiType);
        if (localUiType == LocalUiType.LAND) {
            Y1();
        }
    }

    public ViewStub m3() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.E;
        }
        return null;
    }

    public ConstraintLayout n2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63311i;
        }
        return null;
    }

    public ViewStub n3() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.F;
        }
        return null;
    }

    public void o(float f11) {
        ImmSpeedView immSpeedView;
        super.o(f11);
        d0 d0Var = this.f57926c0;
        if (d0Var != null && (immSpeedView = d0Var.f63314l) != null) {
            ImmSpeedView.updateSpeed$default(immSpeedView, f11, false, 2, (Object) null);
        }
    }

    public void onBackPressed() {
        ConstraintLayout constraintLayout;
        d0 d0Var = this.f57926c0;
        if (d0Var != null && (constraintLayout = d0Var.f63311i) != null) {
            constraintLayout.postDelayed(new f1(this), 30);
        }
    }

    public void p(String str, String str2, String str3, boolean z10, boolean z11) {
        String str4;
        ImmSpeedView immSpeedView;
        Intrinsics.h(str, "resourceId");
        Intrinsics.h(str2, "subjectId");
        Intrinsics.h(str3, "postId");
        super.p(str, str2, str3, z10, z11);
        Fragment fragment = this.f57925b0;
        Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
        b logViewConfig = ((LocalVideoDetailFragment) fragment).getLogViewConfig();
        if (logViewConfig == null || (str4 = logViewConfig.f()) == null) {
            str4 = "";
        }
        d0 d0Var = this.f57926c0;
        if (d0Var != null && (immSpeedView = d0Var.f63314l) != null) {
            immSpeedView.setPageParams(str4, str2);
        }
    }

    public View p2() {
        return null;
    }

    public View q1() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63308f;
        }
        return null;
    }

    public SecondariesSeekBar q2() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63328z;
        }
        return null;
    }

    public void r(View view, LocalUiType localUiType) {
        ViewGroup.LayoutParams layoutParams;
        String str;
        ImmSpeedView immSpeedView;
        ConstraintLayout b11;
        Intrinsics.h(view, "rootView");
        Intrinsics.h(localUiType, "uiType");
        if (localUiType == LocalUiType.PORTRAIT) {
            d0 a11 = d0.a(view);
            this.f57926c0 = a11;
            if (a11 == null || (b11 = a11.getRoot()) == null) {
                layoutParams = null;
            } else {
                layoutParams = b11.getLayoutParams();
            }
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = d.c();
            super.r(view, localUiType);
            Fragment fragment = this.f57925b0;
            Intrinsics.f(fragment, "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment");
            b logViewConfig = ((LocalVideoDetailFragment) fragment).getLogViewConfig();
            if (logViewConfig == null || (str = logViewConfig.f()) == null) {
                str = "";
            }
            d0 d0Var = this.f57926c0;
            if (d0Var != null && (immSpeedView = d0Var.f63314l) != null) {
                immSpeedView.setPageParams(str, k1());
                immSpeedView.updateSpeed(com.transsion.baselib.helper.d.f52517a.d(), true);
                immSpeedView.setPortrait(true);
            }
        }
    }

    public View r1() {
        d0 d0Var = this.f57926c0;
        if (d0Var != null) {
            return d0Var.f63307e;
        }
        return null;
    }
}
