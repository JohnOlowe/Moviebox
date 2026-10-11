/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import android.os.Bundle;
import com.transsion.baselib.report.e;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ Bundle a;

    public /* synthetic */ c(Bundle bundle) {
        this.a = bundle;
    }

    public final Object invoke(Object object) {
        Bundle bundle = this.a;
        object = (String)object;
        return e.a(bundle, (String)object);
    }
}

