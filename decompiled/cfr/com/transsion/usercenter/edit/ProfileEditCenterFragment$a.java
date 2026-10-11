/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import android.os.Bundle;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class ProfileEditCenterFragment$a {
    private ProfileEditCenterFragment$a() {
    }

    public /* synthetic */ ProfileEditCenterFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ProfileEditCenterFragment a(UserInfo object, KidsProfile kidsProfile) {
        ProfileEditCenterFragment profileEditCenterFragment = new ProfileEditCenterFragment();
        Bundle bundle = new Bundle();
        String string2 = "user";
        bundle.putSerializable(string2, (Serializable)object);
        if (kidsProfile != null) {
            object = "arg_kids_profile";
            bundle.putParcelable((String)object, kidsProfile);
        }
        profileEditCenterFragment.setArguments(bundle);
        return profileEditCenterFragment;
    }
}

