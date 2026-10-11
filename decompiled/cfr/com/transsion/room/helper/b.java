/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.location.LocationSettingsResponse;
import com.transsion.room.helper.e;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ b(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        object = (LocationSettingsResponse)object;
        return e.f(function1, (LocationSettingsResponse)object);
    }
}

