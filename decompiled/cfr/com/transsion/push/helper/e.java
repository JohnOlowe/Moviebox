/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import com.transsion.push.bean.CalendarData;
import com.transsion.push.helper.CalendarRemindHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class e
implements Function0 {
    public final /* synthetic */ CalendarData a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ e(CalendarData calendarData, Function1 function1, Function0 function0) {
        this.a = calendarData;
        this.b = function1;
        this.c = function0;
    }

    public final Object invoke() {
        CalendarData calendarData = this.a;
        Function1 function1 = this.b;
        Function0 function0 = this.c;
        return CalendarRemindHelper.b(calendarData, function1, function0);
    }
}

