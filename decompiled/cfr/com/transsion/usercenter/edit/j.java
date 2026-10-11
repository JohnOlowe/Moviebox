/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.view.View;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;

public final class j
implements View.OnClickListener {
    public final /* synthetic */ ProfileEditCenterFragment a;
    public final /* synthetic */ KidsProfile b;

    public /* synthetic */ j(ProfileEditCenterFragment profileEditCenterFragment, KidsProfile kidsProfile) {
        this.a = profileEditCenterFragment;
        this.b = kidsProfile;
    }

    public final void onClick(View view) {
        ProfileEditCenterFragment profileEditCenterFragment = this.a;
        KidsProfile kidsProfile = this.b;
        ProfileEditCenterFragment.o0(profileEditCenterFragment, kidsProfile, view);
    }
}

