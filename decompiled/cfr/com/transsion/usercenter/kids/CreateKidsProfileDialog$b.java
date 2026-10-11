/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;

public final class CreateKidsProfileDialog$b
implements TextWatcher {
    final /* synthetic */ CreateKidsProfileDialog a;

    CreateKidsProfileDialog$b(CreateKidsProfileDialog createKidsProfileDialog) {
        this.a = createKidsProfileDialog;
    }

    public void afterTextChanged(Editable editable) {
        boolean bl;
        CreateKidsProfileDialog createKidsProfileDialog = this.a;
        boolean bl2 = true;
        if (editable != null && (bl = editable.length())) {
            bl = false;
            editable = null;
        } else {
            bl = bl2;
        }
        CreateKidsProfileDialog.g0(createKidsProfileDialog, bl ^= bl2);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

