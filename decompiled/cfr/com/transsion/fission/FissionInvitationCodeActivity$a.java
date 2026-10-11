/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.transsion.fission.FissionInvitationCodeActivity;
import yk.a;

public final class FissionInvitationCodeActivity$a
implements TextWatcher {
    final /* synthetic */ FissionInvitationCodeActivity a;

    public FissionInvitationCodeActivity$a(FissionInvitationCodeActivity fissionInvitationCodeActivity) {
        this.a = fissionInvitationCodeActivity;
    }

    public void afterTextChanged(Editable editable) {
        int n8;
        int n9;
        AppCompatButton appCompatButton = ((a)this.a.getMViewBinding()).b;
        boolean bl = false;
        if (editable != null && (n9 = editable.length()) == (n8 = 8)) {
            bl = true;
        }
        ((View)appCompatButton).setSelected(bl);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

