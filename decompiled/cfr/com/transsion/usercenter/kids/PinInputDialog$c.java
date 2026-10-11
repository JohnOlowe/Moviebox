/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.usercenter.kids.PinInputDialog;

public final class PinInputDialog$c
implements TextWatcher {
    final /* synthetic */ PinInputDialog a;

    PinInputDialog$c(PinInputDialog pinInputDialog) {
        this.a = pinInputDialog;
    }

    public void afterTextChanged(Editable charSequence) {
        PinInputDialog pinInputDialog;
        int n8;
        if (charSequence != null) {
            n8 = charSequence.length();
        } else {
            n8 = 0;
            pinInputDialog = null;
        }
        PinInputDialog pinInputDialog2 = this.a;
        PinInputDialog.j0(pinInputDialog2, n8);
        int n9 = 4;
        if (n8 == n9) {
            pinInputDialog = this.a;
            charSequence = String.valueOf(charSequence);
            PinInputDialog.f0(pinInputDialog, (String)charSequence);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

