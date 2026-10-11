/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.View;
import com.transsion.usercenter.laboratory.LabWebTestDialog;
import fw.c0;

public final class j0
implements View.OnClickListener {
    public final /* synthetic */ c0 a;
    public final /* synthetic */ LabWebTestDialog b;

    public /* synthetic */ j0(c0 c02, LabWebTestDialog labWebTestDialog) {
        this.a = c02;
        this.b = labWebTestDialog;
    }

    public final void onClick(View view) {
        c0 c02 = this.a;
        LabWebTestDialog labWebTestDialog = this.b;
        LabWebTestDialog.n0(c02, labWebTestDialog, view);
    }
}

