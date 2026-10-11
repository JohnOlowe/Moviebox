/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileViewModel;
import com.transsion.usercenter.profile.bean.ProfileInfo;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class ProfileViewModel$d
extends a {
    final /* synthetic */ ProfileViewModel d;

    ProfileViewModel$d(ProfileViewModel profileViewModel) {
        this.d = profileViewModel;
    }

    public void a(String string2, String string3) {
        ProfileViewModel.g(this.d).q(null);
    }

    public void e(ProfileInfo profileInfo) {
        super.c(profileInfo);
        ProfileViewModel.g(this.d).q(profileInfo);
    }

    public void onSubscribe(c c9) {
        Intrinsics.h(c9, "d");
        super.onSubscribe(c9);
        ProfileViewModel.h(this.d, c9);
    }
}

