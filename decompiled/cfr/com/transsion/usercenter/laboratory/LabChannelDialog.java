/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RadioGroup;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.a;
import com.transsion.usercenter.laboratory.b;
import com.transsion.usercenter.laboratory.c;
import fw.s;
import kotlin.jvm.internal.Intrinsics;
import uh.b$a;

public final class LabChannelDialog
extends BaseDialog {
    private s c;
    private String d;

    public LabChannelDialog() {
        int n8 = R$layout.dialog_lab_channel_layout;
        super(n8);
        this.d = "";
    }

    public static /* synthetic */ void n0(LabChannelDialog labChannelDialog, View view) {
        LabChannelDialog.q0(labChannelDialog, view);
    }

    public static /* synthetic */ void o0(LabChannelDialog labChannelDialog, RadioGroup radioGroup, int n8) {
        LabChannelDialog.s0(labChannelDialog, radioGroup, n8);
    }

    public static /* synthetic */ void p0(LabChannelDialog labChannelDialog, View view) {
        LabChannelDialog.r0(labChannelDialog, view);
    }

    private static final void q0(LabChannelDialog labChannelDialog, View view) {
        labChannelDialog.dismissAllowingStateLoss();
    }

    private static final void r0(LabChannelDialog labChannelDialog, View object) {
        object = labChannelDialog.d;
        boolean bl = TextUtils.isEmpty((CharSequence)object);
        if (!bl) {
            object = yg.b.a;
            String string2 = labChannelDialog.d;
            ((yg.b$a)object).k(string2);
            object = uh.b.a;
            string2 = labChannelDialog.d;
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "\u81ea\u5b9a\u4e49\u6210\u529f -- channel = ";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
            ((b$a)object).e(string2);
        }
        labChannelDialog.dismissAllowingStateLoss();
    }

    private static final void s0(LabChannelDialog labChannelDialog, RadioGroup object, int n8) {
        int n9 = R$id.radioButtonGP;
        if (n8 == n9) {
            object = uh.b.a;
            String string2 = "gp";
            ((b$a)object).e(string2);
            labChannelDialog.d = string2;
        } else {
            n9 = R$id.radioButtonPS;
            if (n8 == n9) {
                object = uh.b.a;
                String string3 = "ps";
                ((b$a)object).e(string3);
                labChannelDialog.d = string3;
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
        this.c = object = s.a((View)object);
        object = this.getActivity();
        if (object != null) {
            object2 = "ps";
            int n8 = TextUtils.equals((CharSequence)object2, (CharSequence)(object = yg.b.a.e((Context)object)));
            if (n8 != 0) {
                object = this.c;
                if (object != null && (object = ((s)object).f) != null) {
                    n8 = R$id.radioButtonPS;
                    ((RadioGroup)object).check(n8);
                }
            } else {
                object2 = "gp";
                boolean bl = TextUtils.equals((CharSequence)object2, (CharSequence)object);
                if (bl) {
                    object = this.c;
                    if (object != null && (object = ((s)object).f) != null) {
                        n8 = R$id.radioButtonGP;
                        ((RadioGroup)object).check(n8);
                    }
                } else {
                    object = this.c;
                    if (object != null && (object = ((s)object).f) != null) {
                        ((RadioGroup)object).clearCheck();
                    }
                }
            }
        }
        if ((object = this.c) != null && (object = ((s)object).b) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((s)object).c) != null) {
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((s)object).f) != null) {
            object2 = new c(this);
            ((RadioGroup)object).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object2);
        }
    }
}

