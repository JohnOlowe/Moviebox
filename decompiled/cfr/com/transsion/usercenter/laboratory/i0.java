/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.widget.RadioGroup;
import com.transsion.usercenter.laboratory.LabStreamingDialog;

public final class i0
implements RadioGroup.OnCheckedChangeListener {
    public final /* synthetic */ LabStreamingDialog a;

    public /* synthetic */ i0(LabStreamingDialog labStreamingDialog) {
        this.a = labStreamingDialog;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int n8) {
        LabStreamingDialog.n0(this.a, radioGroup, n8);
    }
}

