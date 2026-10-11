/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.View;
import com.transsion.usercenter.laboratory.LabInfoDialog;
import fw.x;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ x a;
    public final /* synthetic */ LabInfoDialog b;

    public /* synthetic */ t(x x8, LabInfoDialog labInfoDialog) {
        this.a = x8;
        this.b = labInfoDialog;
    }

    public final void onClick(View view) {
        x x8 = this.a;
        LabInfoDialog labInfoDialog = this.b;
        LabInfoDialog.o0(x8, labInfoDialog, view);
    }
}

