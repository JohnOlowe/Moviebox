/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.View;
import com.transsion.usercenter.laboratory.LabLaneDialog;
import fw.y;

public final class v
implements View.OnClickListener {
    public final /* synthetic */ y a;
    public final /* synthetic */ LabLaneDialog b;

    public /* synthetic */ v(y y8, LabLaneDialog labLaneDialog) {
        this.a = y8;
        this.b = labLaneDialog;
    }

    public final void onClick(View view) {
        y y8 = this.a;
        LabLaneDialog labLaneDialog = this.b;
        LabLaneDialog.n0(y8, labLaneDialog, view);
    }
}

