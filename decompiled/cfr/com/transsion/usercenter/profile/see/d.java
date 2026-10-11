/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import com.transsion.publish.bean.SubjectCollection;
import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ ProfileSeeListFragment a;

    public /* synthetic */ d(ProfileSeeListFragment profileSeeListFragment) {
        this.a = profileSeeListFragment;
    }

    public final Object invoke(Object object) {
        ProfileSeeListFragment profileSeeListFragment = this.a;
        object = (SubjectCollection)object;
        return ProfileSeeListFragment.Q0(profileSeeListFragment, (SubjectCollection)object);
    }
}

