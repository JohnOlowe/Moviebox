/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import com.transsion.push.bean.CalendarData;
import com.transsion.push.helper.CalendarRemindHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

public final class c
implements Function0 {
    public final /* synthetic */ CalendarData a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ c(CalendarData calendarData, String string2, Function1 function1, Function0 function0) {
        this.a = calendarData;
        this.b = string2;
        this.c = function1;
        this.d = function0;
    }

    public final Object invoke() {
        CalendarData calendarData = this.a;
        String string2 = this.b;
        Function1 function1 = this.c;
        Function0 function0 = this.d;
        return CalendarRemindHelper.c(calendarData, string2, function1, function0);
    }
}

