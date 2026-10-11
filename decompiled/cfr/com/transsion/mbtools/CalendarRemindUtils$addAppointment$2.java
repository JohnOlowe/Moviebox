/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class CalendarRemindUtils$addAppointment$2
extends Lambda
implements Function0 {
    final /* synthetic */ Function1 $error;

    CalendarRemindUtils$addAppointment$2(Function1 function1) {
        this.$error = function1;
        super(0);
    }

    public final void invoke() {
        this.$error.invoke("checkPermission-onDenied");
    }
}

