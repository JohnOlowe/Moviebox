/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.see;

import com.transsion.usercenter.profile.see.ProfileSeeListFragment;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ ProfileSeeListFragment a;

    public /* synthetic */ e(ProfileSeeListFragment profileSeeListFragment) {
        this.a = profileSeeListFragment;
    }

    public final Object invoke(Object object) {
        ProfileSeeListFragment profileSeeListFragment = this.a;
        object = (AddToDownloadEvent)object;
        return ProfileSeeListFragment.S0(profileSeeListFragment, (AddToDownloadEvent)object);
    }
}

