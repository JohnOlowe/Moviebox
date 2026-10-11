/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.cloud.tmc.miniapp.dialog.l;
import com.gyf.immersionbar.h;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog$a;
import com.transsion.ugcvideodetail.dialog.UGCImmVideoSettingDialog$bindingInflater$1;
import com.transsion.ugcvideodetail.dialog.i;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingFragment;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoSettingSubtitleFragment;
import dk.a;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import qv.c;

public final class UGCImmVideoSettingDialog
extends BaseViewBindingDialog {
    public static final UGCImmVideoSettingDialog$a l;
    private UGCImmVideoSettingFragment d;
    private UGCImmVideoSettingSubtitleFragment e;
    private Function1 f;
    private Function1 g;
    private Function0 h;
    private Function0 i;
    private Function1 j;
    private Function1 k;

    static {
        UGCImmVideoSettingDialog$a uGCImmVideoSettingDialog$a;
        l = uGCImmVideoSettingDialog$a = new UGCImmVideoSettingDialog$a(null);
    }

    public static /* synthetic */ Unit p0(UGCImmVideoSettingDialog uGCImmVideoSettingDialog) {
        return UGCImmVideoSettingDialog.y0(uGCImmVideoSettingDialog);
    }

    private final void q0() {
        hj.i i8 = hj.i.a;
        Map map2 = MapsKt.f(TuplesKt.a("dialog_name", "half_screen"));
        i8.r("/ugc_video/immersive_detail", map2);
    }

    private static final Unit y0(UGCImmVideoSettingDialog uGCImmVideoSettingDialog) {
        uGCImmVideoSettingDialog.dismissAllowingStateLoss();
        return Unit.a;
    }

    public Function3 n0() {
        return UGCImmVideoSettingDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        this.q0();
    }

    public Dialog onCreateDialog(Bundle object) {
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n8 = this.getTheme();
        com.google.android.material.bottomsheet.c c9 = new com.google.android.material.bottomsheet.c((Context)object, n8);
        object = c9.getWindow();
        if (object != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            ((Window)object).setWindowAnimations(n8);
        }
        if ((object = c9.getWindow()) != null) {
            int n9;
            ((Window)object).setGravity(80);
            n8 = 0;
            ((Window)object).setDimAmount(0.0f);
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            layoutParams.height = n9 = a.b(470);
            ((Window)object).setAttributes(layoutParams);
        }
        return c9;
    }

    public void onStart() {
        Object object;
        super.onStart();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 29;
        if (n8 >= n9 && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            com.gyf.immersionbar.h.a((Window)object, false);
            com.cloud.tmc.miniapp.dialog.l.a((Window)object, false);
            ((Window)object).clearFlags(0x4000000);
            n9 = -1 << -1;
            ((Window)object).addFlags(n9);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        String string2 = "view";
        Intrinsics.h(view, string2);
        super.onViewCreated(view, bundle);
        if (bundle == null) {
            this.w0();
        }
    }

    public final void r0(Function1 function1) {
        this.j = function1;
    }

    public final void s0(Function0 function0) {
        this.i = function0;
    }

    public final void t0(Function1 function1) {
        this.g = function1;
    }

    public final void u0(Function1 function1) {
        this.f = function1;
    }

    public final void v0(Function1 function1) {
        this.k = function1;
    }

    public final void w0() {
        int n8;
        Object object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = this.e;
        if (object2 != null) {
            ((w)object).p((Fragment)object2);
        }
        object2 = this.getChildFragmentManager();
        String string2 = "UGCImmVideoSettingFragment";
        object2 = ((FragmentManager)object2).k0(string2);
        boolean bl = object2 instanceof UGCImmVideoSettingFragment;
        Integer n9 = null;
        if (bl) {
            object2 = (UGCImmVideoSettingFragment)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.d = object2;
        if (object2 == null) {
            object2 = new UGCImmVideoSettingFragment();
            Object object3 = this.f;
            ((UGCImmVideoSettingFragment)object2).H0((Function1)object3);
            object3 = this.g;
            ((UGCImmVideoSettingFragment)object2).G0((Function1)object3);
            object3 = this.h;
            ((UGCImmVideoSettingFragment)object2).I0((Function0)object3);
            object3 = this.i;
            ((UGCImmVideoSettingFragment)object2).F0((Function0)object3);
            object3 = this.j;
            ((UGCImmVideoSettingFragment)object2).E0((Function1)object3);
            this.d = object2;
            object2 = (c)this.o0();
            if (object2 != null && (object2 = ((c)object2).b) != null) {
                n8 = ((View)object2).getId();
                n9 = n8;
            }
            if (n9 != null && (n8 = n9.intValue()) != 0) {
                n8 = n9;
                object3 = this.d;
                Intrinsics.e(object3);
                ((w)object).c(n8, (Fragment)object3, string2);
            }
        } else {
            Intrinsics.e(object2);
            ((w)object).y((Fragment)object2);
        }
        ((w)object).i();
    }

    public final void x0() {
        int n8;
        Object object = this.getChildFragmentManager();
        Intrinsics.g(object, "getChildFragmentManager(...)");
        object = ((FragmentManager)object).p();
        Intrinsics.g(object, "beginTransaction()");
        Object object2 = this.d;
        if (object2 != null) {
            ((w)object).p((Fragment)object2);
        }
        object2 = this.getChildFragmentManager();
        String string2 = "UGCImmVideoSettingSubtitleFragment";
        object2 = ((FragmentManager)object2).k0(string2);
        boolean bl = object2 instanceof UGCImmVideoSettingSubtitleFragment;
        Integer n9 = null;
        if (bl) {
            object2 = (UGCImmVideoSettingSubtitleFragment)object2;
        } else {
            n8 = 0;
            object2 = null;
        }
        this.e = object2;
        if (object2 == null) {
            object2 = new UGCImmVideoSettingSubtitleFragment();
            Object object3 = this.k;
            ((UGCImmVideoSettingSubtitleFragment)object2).g0((Function1)object3);
            object3 = new i(this);
            ((UGCImmVideoSettingSubtitleFragment)object2).f0((Function0)object3);
            this.e = object2;
            object2 = (c)this.o0();
            if (object2 != null && (object2 = ((c)object2).b) != null) {
                n8 = ((View)object2).getId();
                n9 = n8;
            }
            if (n9 != null && (n8 = n9.intValue()) != 0) {
                n8 = n9;
                object3 = this.e;
                Intrinsics.e(object3);
                ((w)object).c(n8, (Fragment)object3, string2);
            }
        } else {
            Intrinsics.e(object2);
            ((w)object).y((Fragment)object2);
        }
        ((w)object).i();
    }
}

