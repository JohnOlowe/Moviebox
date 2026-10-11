package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.fragment.tab.HomePreferencesUiHelperKt;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesViewModel f54531a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesConfig f54532b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseHomeSubFragment f54533c;

    public /* synthetic */ g(HomePreferencesViewModel homePreferencesViewModel, HomePreferencesConfig homePreferencesConfig, BaseHomeSubFragment baseHomeSubFragment) {
        this.f54531a = homePreferencesViewModel;
        this.f54532b = homePreferencesConfig;
        this.f54533c = baseHomeSubFragment;
    }

    public final Object invoke(Object obj) {
        return HomePreferencesUiHelperKt.a.f(this.f54531a, this.f54532b, this.f54533c, (List) obj);
    }
}
