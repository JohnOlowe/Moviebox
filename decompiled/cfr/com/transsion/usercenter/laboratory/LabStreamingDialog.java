/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import ak.t;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import com.transsion.baselib.utils.PlayMode;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.g0;
import com.transsion.usercenter.laboratory.h0;
import com.transsion.usercenter.laboratory.i0;
import fw.b0;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class LabStreamingDialog
extends BaseDialog {
    private b0 c;
    private PlayMode d;

    public LabStreamingDialog() {
        int n8 = R$layout.dialog_lab_streaming_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(LabStreamingDialog labStreamingDialog, RadioGroup radioGroup, int n8) {
        LabStreamingDialog.s0(labStreamingDialog, radioGroup, n8);
    }

    public static /* synthetic */ void o0(LabStreamingDialog labStreamingDialog, View view) {
        LabStreamingDialog.q0(labStreamingDialog, view);
    }

    public static /* synthetic */ void p0(LabStreamingDialog labStreamingDialog, View view) {
        LabStreamingDialog.r0(labStreamingDialog, view);
    }

    private static final void q0(LabStreamingDialog labStreamingDialog, View view) {
        labStreamingDialog.dismissAllowingStateLoss();
    }

    private static final void r0(LabStreamingDialog labStreamingDialog, View object) {
        object = b.a;
        Object object2 = labStreamingDialog.d;
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "\u5f53\u524d\u5a92\u4f53\u64ad\u653e\u6a21\u5f0f\u662f playMode = ";
        stringBuilder.append(string2);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        ((b$a)object).e((CharSequence)object2);
        object = labStreamingDialog.d;
        if (object != null) {
            object2 = t.a;
            ((t)object2).c((PlayMode)((Object)object));
        }
        labStreamingDialog.dismissAllowingStateLoss();
    }

    private static final void s0(LabStreamingDialog labStreamingDialog, RadioGroup object, int n8) {
        int n9 = R$id.radioButtonDownload;
        if (n8 == n9) {
            object = b.a;
            String string2 = "PlayMode.DOWNLOAD";
            ((b$a)object).e(string2);
            object = PlayMode.DOWNLOAD;
            labStreamingDialog.d = object;
        } else {
            n9 = R$id.radioButtonStream;
            if (n8 == n9) {
                object = b.a;
                String string3 = "PlayMode.STREAM";
                ((b$a)object).e(string3);
                object = PlayMode.STREAM;
                labStreamingDialog.d = object;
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
        this.c = object = b0.a((View)object);
        object = this.getActivity();
        if (object != null) {
            object = t.a;
            boolean bl = ((t)object).b();
            if (bl) {
                object = this.c;
                if (object != null && (object = ((b0)object).f) != null) {
                    int n8 = R$id.radioButtonStream;
                    ((RadioGroup)object).check(n8);
                }
                object = PlayMode.STREAM;
                this.d = object;
            } else {
                object = this.c;
                if (object != null && (object = ((b0)object).f) != null) {
                    int n9 = R$id.radioButtonDownload;
                    ((RadioGroup)object).check(n9);
                }
                object = PlayMode.DOWNLOAD;
                this.d = object;
            }
        }
        if ((object = this.c) != null && (object = ((b0)object).b) != null) {
            object2 = new g0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((b0)object).c) != null) {
            object2 = new h0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((b0)object).f) != null) {
            object2 = new i0(this);
            ((RadioGroup)object).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object2);
        }
    }
}

