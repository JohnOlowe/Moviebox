/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import com.transsion.mbtools.CalendarRemindUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class CalendarRemindUtils$md5Json$2
extends Lambda
implements Function0 {
    public static final CalendarRemindUtils$md5Json$2 INSTANCE;

    static {
        CalendarRemindUtils$md5Json$2 calendarRemindUtils$md5Json$2;
        INSTANCE = calendarRemindUtils$md5Json$2 = new CalendarRemindUtils$md5Json$2();
    }

    CalendarRemindUtils$md5Json$2() {
        super(0);
    }

    public final String invoke() {
        return CalendarRemindUtils.a.h().getString("calendar_md5_list", "");
    }
}

