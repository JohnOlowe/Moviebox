package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesViewModel f54512a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54513b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f54514c;

    public /* synthetic */ d(HomePreferencesViewModel homePreferencesViewModel, int i11, String str) {
        this.f54512a = homePreferencesViewModel;
        this.f54513b = i11;
        this.f54514c = str;
    }

    public final Object invoke(Object obj) {
        return HomePreferencesUiHelperKt.m(this.f54512a, this.f54513b, this.f54514c, (HomePreferencesConfig) obj);
    }
}
