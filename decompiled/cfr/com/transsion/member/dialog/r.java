/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import androidx.appcompat.widget.AppCompatEditText;
import com.transsion.member.dialog.MemberPromoCodeDialog;

public final class r
implements Runnable {
    public final /* synthetic */ AppCompatEditText a;

    public /* synthetic */ r(AppCompatEditText appCompatEditText) {
        this.a = appCompatEditText;
    }

    public final void run() {
        MemberPromoCodeDialog.n0(this.a);
    }
}

