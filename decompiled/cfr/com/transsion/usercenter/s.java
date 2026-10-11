/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.view.KeyEvent;
import android.widget.TextView;
import com.transsion.usercenter.ProfileEditNicknameDialog;

public final class s
implements TextView.OnEditorActionListener {
    public final /* synthetic */ ProfileEditNicknameDialog a;

    public /* synthetic */ s(ProfileEditNicknameDialog profileEditNicknameDialog) {
        this.a = profileEditNicknameDialog;
    }

    public final boolean onEditorAction(TextView textView, int n8, KeyEvent keyEvent) {
        return ProfileEditNicknameDialog.Z(this.a, textView, n8, keyEvent);
    }
}

