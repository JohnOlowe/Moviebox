package com.transsion.usercenter.profile.see;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileSeeListFragment f69391a;

    public /* synthetic */ e(ProfileSeeListFragment profileSeeListFragment) {
        this.f69391a = profileSeeListFragment;
    }

    public final Object invoke(Object obj) {
        return ProfileSeeListFragment.b1(this.f69391a, (AddToDownloadEvent) obj);
    }
}
