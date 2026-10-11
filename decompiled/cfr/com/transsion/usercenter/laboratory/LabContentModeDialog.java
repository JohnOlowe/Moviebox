/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import ak.g;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.laboratory.d;
import com.transsion.usercenter.laboratory.e;
import com.transsion.usercenter.laboratory.f;
import fw.t;
import kotlin.jvm.internal.Intrinsics;
import uh.b$a;

public final class LabContentModeDialog
extends BaseDialog {
    private t c;
    private boolean d;
    private boolean e;

    public LabContentModeDialog() {
        int n8 = R$layout.dialog_lab_content_mode;
        super(n8);
    }

    public static /* synthetic */ void n0(LabContentModeDialog labContentModeDialog, View view) {
        LabContentModeDialog.q0(labContentModeDialog, view);
    }

    public static /* synthetic */ void o0(LabContentModeDialog labContentModeDialog, View view) {
        LabContentModeDialog.r0(labContentModeDialog, view);
    }

    public static /* synthetic */ void p0(LabContentModeDialog labContentModeDialog, RadioGroup radioGroup, int n8) {
        LabContentModeDialog.s0(labContentModeDialog, radioGroup, n8);
    }

    private static final void q0(LabContentModeDialog labContentModeDialog, View view) {
        labContentModeDialog.dismissAllowingStateLoss();
    }

    private static final void r0(LabContentModeDialog labContentModeDialog, View object) {
        boolean bl = labContentModeDialog.e;
        String string2 = "key_or_content_mode_local";
        if (bl) {
            object = uh.b.a;
            String string3 = "\u5f53\u524d\u5a92\u4f53\u64ad\u653e\u6a21\u5f0f\u5df2\u4f7f\u7528\u7ebf\u4e0a\u914d\u7f6e";
            ((b$a)object).e(string3);
            object = b.a.b();
            ((MMKV)object).remove(string2);
        } else {
            object = uh.b.a;
            int n8 = labContentModeDialog.d ? 1 : 0;
            String string4 = n8 != 0 ? "UGCVideo" : "Subject";
            StringBuilder stringBuilder = new StringBuilder();
            String string5 = "\u5f53\u524d\u5a92\u4f53\u64ad\u653e\u6a21\u5f0f\u662f playMode = ";
            stringBuilder.append(string5);
            stringBuilder.append(string4);
            string4 = stringBuilder.toString();
            ((b$a)object).e(string4);
            object = g.a;
            n8 = labContentModeDialog.d;
            ((g)object).e(n8 != 0);
            object = b.a.b();
            n8 = labContentModeDialog.d;
            ((MMKV)object).putInt(string2, n8);
        }
        labContentModeDialog.dismissAllowingStateLoss();
    }

    private static final void s0(LabContentModeDialog labContentModeDialog, RadioGroup radioGroup, int n8) {
        int n9 = R$id.radioButtonSubject;
        if (n8 == n9) {
            labContentModeDialog.d = false;
            labContentModeDialog.e = false;
        } else {
            n9 = R$id.radioButtonUGCVideo;
            boolean bl = true;
            if (n8 == n9) {
                labContentModeDialog.d = bl;
                labContentModeDialog.e = false;
            } else {
                n9 = R$id.radioButtonReset;
                if (n8 == n9) {
                    labContentModeDialog.d = false;
                    labContentModeDialog.e = bl;
                }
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
        this.c = object = t.a((View)object);
        object = b.a.b();
        object2 = "key_or_content_mode_local";
        int n8 = -1;
        int n9 = ((MMKV)object).getInt((String)object2, n8);
        int n10 = 1;
        if (n9 == n8) {
            object = this.c;
            if (object != null && (object = ((t)object).g) != null) {
                n8 = R$id.radioButtonReset;
                ((RadioGroup)object).check(n8);
            }
            this.e = n10;
            this.d = false;
        } else {
            object = g.a;
            n9 = ((g)object).b() ? 1 : 0;
            if (n9 != 0) {
                object = this.c;
                if (object != null && (object = ((t)object).g) != null) {
                    n8 = R$id.radioButtonUGCVideo;
                    ((RadioGroup)object).check(n8);
                }
                this.d = n10;
                this.e = false;
            } else {
                object = this.c;
                if (object != null && (object = ((t)object).g) != null) {
                    n10 = R$id.radioButtonSubject;
                    ((RadioGroup)object).check(n10);
                }
                this.d = false;
                this.e = false;
            }
        }
        object = this.c;
        if (object != null && (object = ((t)object).b) != null) {
            object2 = new d(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((t)object).c) != null) {
            object2 = new e(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((t)object).g) != null) {
            object2 = new f(this);
            ((RadioGroup)object).setOnCheckedChangeListener((RadioGroup.OnCheckedChangeListener)object2);
        }
    }
}

