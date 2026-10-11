/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.View;
import com.transsion.usercenter.laboratory.LabPwdDialog;
import fw.a0;

public final class f0
implements View.OnClickListener {
    public final /* synthetic */ a0 a;
    public final /* synthetic */ LabPwdDialog b;

    public /* synthetic */ f0(a0 a02, LabPwdDialog labPwdDialog) {
        this.a = a02;
        this.b = labPwdDialog;
    }

    public final void onClick(View view) {
        a0 a02 = this.a;
        LabPwdDialog labPwdDialog = this.b;
        LabPwdDialog.n0(a02, labPwdDialog, view);
    }
}

