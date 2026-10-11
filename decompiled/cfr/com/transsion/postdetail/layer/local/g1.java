/*
 * Decompiled with CFR 0.152.
 */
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
import com.tn.lib.view.SecondariesSeekBar;
import com.transsion.baselib.helper.d;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.a0;
import com.transsion.postdetail.layer.local.f1;
import com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment;
import com.transsion.postdetail.ui.view.ImmSpeedView;
import hj.b;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import so.d0;
import so.p0;

public final class g1
extends a0 {
    private final Fragment b0;
    private d0 c0;

    public g1(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        super(fragment);
        this.b0 = fragment;
    }

    public static /* synthetic */ void o3(g1 g12) {
        g1.q3(g12);
    }

    private final void p3() {
        LayerFlag layerFlag = LayerFlag.LOCAL_UI_CHANGED;
        Object[] objectArray = new Object[1];
        LocalUiType localUiType = LocalUiType.MIDDLE;
        objectArray[0] = localUiType;
        this.F(layerFlag, objectArray);
    }

    private static final void q3(g1 g12) {
        a$a a$a = a.a;
        String string2 = g12.m1();
        Intrinsics.g(string2, "<get-TAG>(...)");
        a$a.f(a$a, string2, "portrait onBackPressed", false, 4, null);
        g12.p3();
    }

    public View A0() {
        Object object = this.c0;
        object = object != null ? ((d0)object).u : null;
        return object;
    }

    public boolean C0() {
        return false;
    }

    public ViewGroup D0() {
        Object object = this.c0;
        object = object != null ? ((d0)object).v : null;
        return object;
    }

    public ViewGroup E0() {
        return null;
    }

    public View F0() {
        Object object = this.c0;
        object = object != null && (object = ((d0)object).t) != null ? ((p0)object).d : null;
        return object;
    }

    public TextView G0() {
        Object object = this.c0;
        object = object != null && (object = ((d0)object).t) != null ? ((p0)object).c : null;
        return object;
    }

    public TextView H0() {
        Object object = this.c0;
        object = object != null && (object = ((d0)object).t) != null ? ((p0)object).b : null;
        return object;
    }

    public TextView I0() {
        Object object = this.c0;
        object = object != null ? ((d0)object).w : null;
        return object;
    }

    public ViewGroup N2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).b : null;
        return object;
    }

    public ImageView O0() {
        Object object = this.c0;
        object = object != null ? ((d0)object).d : null;
        return object;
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
        Object object = this.c0;
        object = object != null ? ((d0)object).q : null;
        return object;
    }

    public TextView Q2() {
        return null;
    }

    public TextView R2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).k : null;
        return object;
    }

    public SimpleSubtitleView S2() {
        return null;
    }

    public SimpleSubtitleView T2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).r : null;
        return object;
    }

    public ViewGroup U2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).b : null;
        return object;
    }

    public void V1() {
        this.p3();
    }

    public SimpleSubtitleView V2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).s : null;
        return object;
    }

    public TextView W2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).A : null;
        return object;
    }

    public TextView X2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).o : null;
        return object;
    }

    public void Y1() {
        LayerFlag layerFlag = LayerFlag.LOCAL_UI_CHANGED;
        Object[] objectArray = new Object[1];
        LocalUiType localUiType = LocalUiType.MIDDLE;
        objectArray[0] = localUiType;
        this.F(layerFlag, objectArray);
    }

    public TextView Y2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).p : null;
        return object;
    }

    public Group Z2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).x : null;
        return object;
    }

    public void a(LocalUiType localUiType) {
        boolean bl;
        Intrinsics.h((Object)localUiType, "uiType");
        LocalUiType localUiType2 = LocalUiType.PORTRAIT;
        if (localUiType == localUiType2) {
            this.z0();
        }
        if (localUiType == localUiType2) {
            bl = true;
        } else {
            bl = false;
            localUiType2 = null;
        }
        this.T1(bl);
        super.a(localUiType);
    }

    public LocalUiType a3() {
        return LocalUiType.PORTRAIT;
    }

    public ImageView f2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).y : null;
        return object;
    }

    public ViewGroup g2() {
        return null;
    }

    public TextView h2() {
        return null;
    }

    public TextView h3() {
        Object object = this.c0;
        object = object != null ? ((d0)object).B : null;
        return object;
    }

    public View i2() {
        return null;
    }

    public View j1() {
        Object object = this.c0;
        object = object != null ? ((d0)object).n : null;
        return object;
    }

    public FrameLayout j3() {
        Object object = this.c0;
        object = object != null ? ((d0)object).D : null;
        return object;
    }

    public View k2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).m : null;
        return object;
    }

    public TextView k3() {
        Object object = this.c0;
        object = object != null ? ((d0)object).C : null;
        return object;
    }

    public void m(LocalUiType localUiType) {
        Intrinsics.h((Object)localUiType, "newConfig");
        super.m(localUiType);
        LocalUiType localUiType2 = LocalUiType.LAND;
        if (localUiType == localUiType2) {
            this.Y1();
        }
    }

    public ViewStub m3() {
        Object object = this.c0;
        object = object != null ? ((d0)object).E : null;
        return object;
    }

    public ConstraintLayout n2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).i : null;
        return object;
    }

    public ViewStub n3() {
        Object object = this.c0;
        object = object != null ? ((d0)object).F : null;
        return object;
    }

    public void o(float f9) {
        super.o(f9);
        Object object = this.c0;
        if (object != null && (object = ((d0)object).l) != null) {
            int n8 = 2;
            ImmSpeedView.updateSpeed$default((ImmSpeedView)object, f9, false, n8, null);
        }
    }

    public void onBackPressed() {
        Object object = this.c0;
        if (object != null && (object = ((d0)object).i) != null) {
            f1 f12 = new f1(this);
            long l8 = 30;
            ((View)object).postDelayed(f12, l8);
        }
    }

    public void p(String object, String string2, String object2, boolean bl, boolean bl2) {
        Intrinsics.h(object, "resourceId");
        Intrinsics.h(string2, "subjectId");
        String string3 = "postId";
        Intrinsics.h(object2, string3);
        super.p((String)object, string2, (String)object2, bl, bl2);
        object = this.b0;
        object2 = "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment";
        Intrinsics.f(object, (String)object2);
        object = ((LocalVideoDetailFragment)object).getLogViewConfig();
        if (object == null || (object = ((b)object).f()) == null) {
            object = "";
        }
        if ((object2 = this.c0) != null && (object2 = ((d0)object2).l) != null) {
            ((ImmSpeedView)object2).setPageParams((String)object, string2);
        }
    }

    public View p2() {
        return null;
    }

    public View q1() {
        Object object = this.c0;
        object = object != null ? ((d0)object).f : null;
        return object;
    }

    public SecondariesSeekBar q2() {
        Object object = this.c0;
        object = object != null ? ((d0)object).z : null;
        return object;
    }

    public void r(View object, LocalUiType object2) {
        int n8;
        boolean bl;
        Intrinsics.h(object, "rootView");
        Intrinsics.h(object2, "uiType");
        Object object3 = LocalUiType.PORTRAIT;
        if (object2 != object3) {
            return;
        }
        object3 = d0.a((View)object);
        this.c0 = object3;
        if (object3 != null && (object3 = ((d0)object3).b()) != null) {
            object3 = ((View)object3).getLayoutParams();
        } else {
            bl = false;
            object3 = null;
        }
        String string2 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams";
        Intrinsics.f(object3, string2);
        object3 = (ViewGroup.MarginLayoutParams)object3;
        ((ViewGroup.MarginLayoutParams)object3).topMargin = n8 = com.blankj.utilcode.util.d.c();
        super.r((View)object, (LocalUiType)((Object)object2));
        object = this.b0;
        object2 = "null cannot be cast to non-null type com.transsion.postdetail.ui.fragment.LocalVideoDetailFragment";
        Intrinsics.f(object, (String)object2);
        object = ((LocalVideoDetailFragment)object).getLogViewConfig();
        if (object == null || (object = ((b)object).f()) == null) {
            object = "";
        }
        if ((object2 = this.c0) != null && (object2 = ((d0)object2).l) != null) {
            object3 = this.k1();
            ((ImmSpeedView)object2).setPageParams((String)object, (String)object3);
            object = d.a;
            float f9 = ((d)object).d();
            bl = true;
            ((ImmSpeedView)object2).updateSpeed(f9, bl);
            ((ImmSpeedView)object2).setPortrait(bl);
        }
    }

    public View r1() {
        Object object = this.c0;
        object = object != null ? ((d0)object).e : null;
        return object;
    }
}

