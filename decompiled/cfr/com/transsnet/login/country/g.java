/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import com.transsnet.login.country.SelectCountryViewModel;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;

public final class g
implements Comparator {
    public final /* synthetic */ Function2 a;

    public /* synthetic */ g(Function2 function2) {
        this.a = function2;
    }

    public final int compare(Object object, Object object2) {
        return SelectCountryViewModel.d(this.a, object, object2);
    }
}

