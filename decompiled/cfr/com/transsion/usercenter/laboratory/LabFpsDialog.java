/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.m;
import com.transsion.usercenter.laboratory.n;
import com.transsion.usercenter.laboratory.o;
import fw.v;
import kotlin.jvm.internal.Intrinsics;

public final class LabFpsDialog
extends BaseDialog {
    private v c;

    public LabFpsDialog() {
        int n8 = R$layout.dialog_lab_fps_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(LabFpsDialog labFpsDialog, View view) {
        LabFpsDialog.r0(labFpsDialog, view);
    }

    public static /* synthetic */ void o0(RadioGroup radioGroup, int n8) {
        LabFpsDialog.s0(radioGroup, n8);
    }

    public static /* synthetic */ void p0(LabFpsDialog labFpsDialog, View view) {
        LabFpsDialog.q0(labFpsDialog, view);
    }

    private static final void q0(LabFpsDialog labFpsDialog, View view) {
        labFpsDialog.dismissAllowingStateLoss();
    }

    private static final void r0(LabFpsDialog labFpsDialog, View view) {
        labFpsDialog.dismissAllowingStateLoss();
    }

    private static final void s0(RadioGroup object, int n8) {
        int n9 = R$id.radioButtonFpsOpen;
        String string2 = "debug_fps";
        if (n8 == n9) {
            uh.b.a.e("show fps");
            object = b.a.b();
            String string3 = "open";
            ((MMKV)object).putString(string2, string3);
        } else {
            n9 = R$id.radioButtonFpsClose;
            if (n8 == n9) {
                uh.b.a.e("dismiss fps");
                object = b.a.b();
                String string4 = "close";
                ((MMKV)object).putString(string2, string4);
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.c = object = v.a((View)object);
        object = this.getActivity();
        if (object != null) {
            object = b.a.b();
            string2 = "";
            boolean bl = Intrinsics.c(object = ((MMKV)object).getString("debug_fps", string2), object2 = "open");
            if (bl) {
                object = this.c;
                if (object != null && (object = ((v)object).f) != null) {
                    int n8 = R$id.radioButtonFpsOpen;
                    ((RadioGroup)object).check(n8);
                }
            } else {
                object = this.c;
                if (object != null && (object = ((v)object).f) != null) {
                    int n9 = R$id.radioButtonFpsClose;
                    ((RadioGroup)object).check(n9);
                }
            }
        }
        if ((object = this.c) != null && (object = ((v)object).b) != null) {
            object2 = new m(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((v)object).c) != null) {
            object2 = new n(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((v)object).f) != null) {
            object2 = new o();
            ((RadioGroup)object).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object2);
        }
    }
}

