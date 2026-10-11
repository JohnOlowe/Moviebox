/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import com.transsion.usercenter.profile.ProfileSubjectListViewModel;
import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ ProfileSubjectListViewModel a;

    public /* synthetic */ l0(ProfileSubjectListViewModel profileSubjectListViewModel) {
        this.a = profileSubjectListViewModel;
    }

    public final Object invoke(Object object) {
        ProfileSubjectListViewModel profileSubjectListViewModel = this.a;
        object = (PublishEvent)object;
        return ProfileSubjectListViewModel.P(profileSubjectListViewModel, (PublishEvent)object);
    }
}

