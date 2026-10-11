package com.transsion.home.fragment.tab;

import com.transsion.home.bean.HomePreferencesConfig;
import com.transsion.home.viewmodel.HomePreferencesViewModel;
import java.util.List;
import kotlin.jvm.functions.Function3;

/* compiled from: source */
public final /* synthetic */ class b implements Function3 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HomePreferencesViewModel f54494a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f54495b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f54496c;

    public /* synthetic */ b(HomePreferencesViewModel homePreferencesViewModel, int i11, String str) {
        this.f54494a = homePreferencesViewModel;
        this.f54495b = i11;
        this.f54496c = str;
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return HomePreferencesUiHelperKt.k(this.f54494a, this.f54495b, this.f54496c, (HomePreferencesConfig) obj, (List) obj2, (String) obj3);
    }
}
