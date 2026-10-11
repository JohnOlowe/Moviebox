/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.bean.ProfileEntranceInfo;
import sg.a;

public final class ProfileViewModel$a
extends a {
    final /* synthetic */ ProfileViewModel d;

    ProfileViewModel$a(ProfileViewModel profileViewModel) {
        this.d = profileViewModel;
    }

    public void a(String charSequence, String string2) {
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("fetchEntrance: error:");
        ((StringBuilder)charSequence).append(string2);
        this.d.l().q(null);
    }

    public void e(ProfileEntranceInfo profileEntranceInfo) {
        super.c(profileEntranceInfo);
        this.d.l().q(profileEntranceInfo);
    }
}

