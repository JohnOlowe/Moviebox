package com.transsnet.login.country;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class g implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function2 f72245a;

    public /* synthetic */ g(Function2 function2) {
        this.f72245a = function2;
    }

    public final int compare(Object obj, Object obj2) {
        return SelectCountryViewModel.o(this.f72245a, obj, obj2);
    }
}
