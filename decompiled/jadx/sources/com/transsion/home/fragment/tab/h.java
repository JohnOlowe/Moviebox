package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: source */
public final /* synthetic */ class h implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesViewModel f54539a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesConfig f54540b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseHomeSubFragment f54541c;

    public /* synthetic */ h(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
        this.f54539a = homePreferencesViewModel;
        this.f54540b = homePreferencesConfig;
        this.f54541c = baseHomeSubFragment;
    }

    public final Object invoke() {
        return HomePreferencesUiHelperKt.a.g(this.f54539a, this.f54540b, this.f54541c);
    }
}
