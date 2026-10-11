/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import com.transsion.startup.pref.consume.AppStartReport;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ long a;

    public /* synthetic */ a(long l8) {
        this.a = l8;
    }

    public final Object invoke(Object object) {
        long l8 = this.a;
        object = (String)object;
        return AppStartReport.a(l8, (String)object);
    }
}

