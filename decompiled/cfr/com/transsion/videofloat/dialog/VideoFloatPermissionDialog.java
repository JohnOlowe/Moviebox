/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.a0;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.permissionx.guolindev.dialog.RationaleDialog;
import com.transsion.baseui.R$style;
import com.transsion.videofloat.R$layout;
import com.transsion.videofloat.R$string;
import java.util.List;
import jg.c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qx.a;

public final class VideoFloatPermissionDialog
extends RationaleDialog {
    private final boolean c;
    private final List d;
    private Function1 e;
    private Function1 f;

    public VideoFloatPermissionDialog(boolean bl, List list2) {
        Intrinsics.h(list2, "permissions");
        int n8 = R$layout.dialog_video_float_permission;
        super(n8);
        this.c = bl;
        this.d = list2;
    }

    private final void q0(View object) {
        object = a.a((View)object);
        Intrinsics.g(object, "bind(...)");
        Object object2 = ((a)object).e;
        Object object3 = Utils.a();
        int n8 = this.c;
        n8 = n8 != 0 ? R$string.video_float_tips_pip : R$string.video_float_tips_v2;
        object3 = ((Context)object3).getString(n8);
        ((TextView)object2).setText((CharSequence)object3);
        object2 = this.e;
        if (object2 != null) {
            object3 = ((a)object).d;
            object2.invoke(object3);
        }
        if ((object2 = this.f) != null) {
            object = ((a)object).b;
            object2.invoke(object);
        }
    }

    public List n0() {
        return this.d;
    }

    public void o0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f = function1;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.NormalDialogTheme;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle object) {
        Object object2 = "view";
        Intrinsics.h(view, object2);
        super.onViewCreated(view, (Bundle)object);
        object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            float f9;
            int n8 = jg.c.f();
            n8 = n8 != 0 ? com.tn.lib.widget.R$style.ActionSheetDialogLeft : com.tn.lib.widget.R$style.ActionSheetDialogRight;
            ((Window)object).setWindowAnimations(n8);
            n8 = jg.c.f() ? 1 : 0;
            if (n8 != 0) {
                n8 = 0x800003;
                f9 = 1.1754948E-38f;
            } else {
                n8 = 0x800005;
                f9 = 1.175495E-38f;
            }
            ((Window)object).setGravity(n8);
            ((Window)object).setDimAmount(0.0f);
            ((Window)object).setBackgroundDrawable(null);
            f9 = 360.0f;
            n8 = a0.a(f9);
            int n9 = -1;
            ((Window)object).setLayout(n8, n9);
            object = ImmersionBar.with(this);
            object2 = BarHide.FLAG_HIDE_BAR;
            ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
            ((ImmersionBar)object).init();
        }
        this.q0(view);
    }

    public void p0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.e = function1;
    }
}

