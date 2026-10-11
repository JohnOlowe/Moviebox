/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.widget.RadioGroup;
import com.transsion.usercenter.laboratory.LabContentModeDialog;

public final class f
implements RadioGroup.OnCheckedChangeListener {
    public final /* synthetic */ LabContentModeDialog a;

    public /* synthetic */ f(LabContentModeDialog labContentModeDialog) {
        this.a = labContentModeDialog;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int n8) {
        LabContentModeDialog.p0(this.a, radioGroup, n8);
    }
}

