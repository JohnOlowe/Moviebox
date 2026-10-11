/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.widget.RadioGroup;
import com.transsion.usercenter.laboratory.LabChannelDialog;

public final class c
implements RadioGroup.OnCheckedChangeListener {
    public final /* synthetic */ LabChannelDialog a;

    public /* synthetic */ c(LabChannelDialog labChannelDialog) {
        this.a = labChannelDialog;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int n8) {
        LabChannelDialog.o0(this.a, radioGroup, n8);
    }
}

