package com.transsion.home.fragment.home;

import com.transsion.usercenterapi.UpdateResultEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomeSearchViewManager f54274a;

    public /* synthetic */ b0(HomeSearchViewManager homeSearchViewManager) {
        this.f54274a = homeSearchViewManager;
    }

    public final Object invoke(Object obj) {
        return HomeSearchViewManager.y(this.f54274a, (UpdateResultEvent) obj);
    }
}
