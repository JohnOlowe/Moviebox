/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import androidx.fragment.app.Fragment;
import com.tn.lib.widget.toast.core.h;
import com.transsion.usercenter.ProfileEditNicknameDialog;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.t$a;

public final class ProfileEditNicknameDialog$a
implements t$a {
    final /* synthetic */ ProfileEditNicknameDialog a;

    ProfileEditNicknameDialog$a(ProfileEditNicknameDialog profileEditNicknameDialog) {
        this.a = profileEditNicknameDialog;
    }

    public void a() {
        h h9 = h.a;
        Object object = this.a;
        int n8 = R$string.profile_edit_nickname_tip;
        object = ((Fragment)object).getString(n8);
        h9.a((CharSequence)object);
    }
}

