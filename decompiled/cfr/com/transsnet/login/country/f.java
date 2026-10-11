/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import com.transsnet.login.country.SelectCountryViewModel;
import com.transsnet.loginapi.bean.Country;
import kotlin.jvm.functions.Function2;

public final class f
implements Function2 {
    public final Object invoke(Object object, Object object2) {
        object = (Country)object;
        object2 = (Country)object2;
        return SelectCountryViewModel.c((Country)object, (Country)object2);
    }
}

