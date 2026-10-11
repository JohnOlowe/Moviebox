/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.View;
import com.transsion.usercenter.laboratory.LabHttpHostDialog;
import fw.w;

public final class q
implements View.OnClickListener {
    public final /* synthetic */ w a;
    public final /* synthetic */ LabHttpHostDialog b;

    public /* synthetic */ q(w w8, LabHttpHostDialog labHttpHostDialog) {
        this.a = w8;
        this.b = labHttpHostDialog;
    }

    public final void onClick(View view) {
        w w8 = this.a;
        LabHttpHostDialog labHttpHostDialog = this.b;
        LabHttpHostDialog.n0(w8, labHttpHostDialog, view);
    }
}

