/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import android.os.Bundle;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ProfileSeeListFragment$a {
    private ProfileSeeListFragment$a() {
    }

    public /* synthetic */ ProfileSeeListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ProfileSeeListFragment a(int n8, String string2, String string3) {
        ProfileSeeListFragment profileSeeListFragment = new ProfileSeeListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("load_type", n8);
        bundle.putString("load_user_id", string2);
        bundle.putString("load_title_txt", string3);
        profileSeeListFragment.setArguments(bundle);
        return profileSeeListFragment;
    }
}

