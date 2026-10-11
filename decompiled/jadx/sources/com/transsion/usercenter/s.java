package com.transsion.usercenter;

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: source */
public final /* synthetic */ class s implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileEditNicknameDialog f69438a;

    public /* synthetic */ s(ProfileEditNicknameDialog profileEditNicknameDialog) {
        this.f69438a = profileEditNicknameDialog;
    }

    public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
        return ProfileEditNicknameDialog.f0(this.f69438a, textView, i11, keyEvent);
    }
}
