package com.transsion.usercenter.profile;

import com.transsnet.flow.event.sync.event.PublishEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class l0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileSubjectListViewModel f69339a;

    public /* synthetic */ l0(ProfileSubjectListViewModel profileSubjectListViewModel) {
        this.f69339a = profileSubjectListViewModel;
    }

    public final Object invoke(Object obj) {
        return ProfileSubjectListViewModel.g0(this.f69339a, (PublishEvent) obj);
    }
}
