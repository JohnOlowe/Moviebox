/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import com.transsion.push.helper.CalendarRemindHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class f
implements Function0 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ f(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke() {
        return CalendarRemindHelper.e(this.a);
    }
}

