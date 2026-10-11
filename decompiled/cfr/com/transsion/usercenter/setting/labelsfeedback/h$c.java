/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.usercenter.setting.labelsfeedback.h;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;

public final class h$c
implements TextWatcher {
    final /* synthetic */ h a;

    public h$c(h h9) {
        this.a = h9;
    }

    public void afterTextChanged(Editable charSequence) {
        FBContact fBContact = this.a.m().getContact();
        if (charSequence == null || (charSequence = charSequence.toString()) == null) {
            charSequence = "";
        }
        fBContact.setPhone((String)charSequence);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

