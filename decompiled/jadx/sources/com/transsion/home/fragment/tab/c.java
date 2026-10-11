package com.transsion.home.fragment.tab;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesViewModel f54504a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54505b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f54506c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BaseProviderMultiAdapter f54507d;

    public /* synthetic */ c(HomePreferencesViewModel homePreferencesViewModel, int i11, String str, BaseProviderMultiAdapter baseProviderMultiAdapter) {
        this.f54504a = homePreferencesViewModel;
        this.f54505b = i11;
        this.f54506c = str;
        this.f54507d = baseProviderMultiAdapter;
    }

    public final Object invoke(Object obj) {
        return HomePreferencesUiHelperKt.l(this.f54504a, this.f54505b, this.f54506c, this.f54507d, (HomePreferencesConfig) obj);
    }
}
