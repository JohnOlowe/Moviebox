/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.ui;

import android.view.View;
import com.transsion.subroom.ui.WarningMessageDialog;

public final class a
implements View.OnClickListener {
    public final /* synthetic */ WarningMessageDialog a;

    public /* synthetic */ a(WarningMessageDialog warningMessageDialog) {
        this.a = warningMessageDialog;
    }

    public final void onClick(View view) {
        WarningMessageDialog.p0(this.a, view);
    }
}

