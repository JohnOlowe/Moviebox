/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.widget.CompoundButton;
import com.transsion.member.dialog.MemberTaskCheckInDialog;

public final class x
implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ MemberTaskCheckInDialog a;

    public /* synthetic */ x(MemberTaskCheckInDialog memberTaskCheckInDialog) {
        this.a = memberTaskCheckInDialog;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean bl) {
        MemberTaskCheckInDialog.q0(this.a, compoundButton, bl);
    }
}

