/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.view.View;
import com.transsion.member.dialog.PayFailedDialog;

public final class b0
implements View.OnClickListener {
    public final /* synthetic */ PayFailedDialog a;

    public /* synthetic */ b0(PayFailedDialog payFailedDialog) {
        this.a = payFailedDialog;
    }

    public final void onClick(View view) {
        PayFailedDialog.p0(this.a, view);
    }
}

