/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.view.View;
import com.transsion.postdetail.ui.dialog.SpeedConfigDialog;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ SpeedConfigDialog a;
    public final /* synthetic */ float b;

    public /* synthetic */ n(SpeedConfigDialog speedConfigDialog, float f9) {
        this.a = speedConfigDialog;
        this.b = f9;
    }

    public final void onClick(View view) {
        SpeedConfigDialog speedConfigDialog = this.a;
        float f9 = this.b;
        SpeedConfigDialog.n0(speedConfigDialog, f9, view);
    }
}

