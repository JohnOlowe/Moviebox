/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.text.Editable;
import android.widget.EditText;
import android.widget.TextView;
import com.transsion.usercenter.ProfileEditNicknameDialog;
import com.transsion.usercenter.a;

public final class ProfileEditNicknameDialog$b
extends a {
    final /* synthetic */ ProfileEditNicknameDialog a;
    final /* synthetic */ EditText b;

    ProfileEditNicknameDialog$b(ProfileEditNicknameDialog profileEditNicknameDialog, EditText editText) {
        this.a = profileEditNicknameDialog;
        this.b = editText;
    }

    public void afterTextChanged(Editable object) {
        object = ProfileEditNicknameDialog.b0(this.a);
        if (object != null) {
            int n8 = this.b.getText().length();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(n8);
            stringBuilder.append("/30");
            String string2 = stringBuilder.toString();
            ((TextView)object).setText(string2);
        }
    }
}

