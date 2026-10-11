/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit;

import androidx.fragment.app.FragmentActivity;
import com.transsion.baselib.kids.KidsProfile;
import com.transsion.usercenter.edit.ProfileEditCenterFragment;
import kotlin.jvm.functions.Function0;

public final class o
implements Function0 {
    public final /* synthetic */ KidsProfile a;
    public final /* synthetic */ FragmentActivity b;

    public /* synthetic */ o(KidsProfile kidsProfile, FragmentActivity fragmentActivity) {
        this.a = kidsProfile;
        this.b = fragmentActivity;
    }

    public final Object invoke() {
        KidsProfile kidsProfile = this.a;
        FragmentActivity fragmentActivity = this.b;
        return ProfileEditCenterFragment.j0(kidsProfile, fragmentActivity);
    }
}

