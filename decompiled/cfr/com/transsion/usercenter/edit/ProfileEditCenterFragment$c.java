/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import com.transsion.usercenter.edit.a;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class ProfileEditCenterFragment$c
implements a {
    final /* synthetic */ ProfileEditCenterFragment a;

    ProfileEditCenterFragment$c(ProfileEditCenterFragment profileEditCenterFragment) {
        this.a = profileEditCenterFragment;
    }

    public void a(String object, String string2) {
        object = b.a;
        int n8 = R$string.profile_saved_fail_retry;
        ((b$a)object).d(n8);
        ProfileEditCenterFragment.access$hideRequestLoading(this.a);
    }

    public void c(String string2, boolean bl, String string3) {
        Object object = "bucket";
        Intrinsics.h(string3, (String)object);
        if (string2 != null) {
            ProfileEditCenterFragment.access$setRetry$p(this.a, false);
            object = this.a;
            String string4 = ProfileEditCenterFragment.access$getCropImage$p((ProfileEditCenterFragment)object);
            ((ProfileEditCenterFragment)object).onAvatarUrl(string2, string4, string3);
        }
    }
}

