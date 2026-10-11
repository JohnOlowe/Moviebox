/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.transsion.member.a;
import com.transsion.member.dialog.MemberGuideDialog;
import zm.b;

public final class MemberGuideDialog$c
implements b {
    final /* synthetic */ MemberGuideDialog a;

    MemberGuideDialog$c(MemberGuideDialog memberGuideDialog) {
        this.a = memberGuideDialog;
    }

    public void a() {
        MemberGuideDialog.p0(this.a, false);
        Object object = com.transsion.member.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startMemberPage --> onFailed() --> isPayMemberSuccess = false");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (bl && !(bl = ((Fragment)(object = this.a)).isDetached())) {
            object = this.a;
            ((DialogFragment)object).dismissAllowingStateLoss();
        }
    }

    public void onSuccess() {
        Object object = this.a;
        boolean bl = true;
        MemberGuideDialog.p0((MemberGuideDialog)object, bl);
        object = com.transsion.member.a.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> startMemberPage --> onSuccess() --> isPayMemberSuccess = true");
        string2 = stringBuilder.toString();
        ((a)object).a(string2);
        object = this.a;
        boolean bl2 = ((Fragment)object).isAdded();
        if (bl2 && !(bl2 = ((Fragment)(object = this.a)).isDetached())) {
            object = this.a;
            ((DialogFragment)object).dismissAllowingStateLoss();
        }
    }
}

