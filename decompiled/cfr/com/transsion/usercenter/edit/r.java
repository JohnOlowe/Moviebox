/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import com.transsion.usercenter.edit.ProfileEditCenterFragment;

public final class r
implements Runnable {
    public final /* synthetic */ ProfileEditCenterFragment a;
    public final /* synthetic */ String b;

    public /* synthetic */ r(ProfileEditCenterFragment profileEditCenterFragment, String string2) {
        this.a = profileEditCenterFragment;
        this.b = string2;
    }

    public final void run() {
        ProfileEditCenterFragment profileEditCenterFragment = this.a;
        String string2 = this.b;
        ProfileEditCenterFragment.a0(profileEditCenterFragment, string2);
    }
}

