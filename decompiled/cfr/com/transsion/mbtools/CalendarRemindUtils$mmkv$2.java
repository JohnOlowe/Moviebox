/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbtools;

import com.tencent.mmkv.MMKV;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class CalendarRemindUtils$mmkv$2
extends Lambda
implements Function0 {
    public static final CalendarRemindUtils$mmkv$2 INSTANCE;

    static {
        CalendarRemindUtils$mmkv$2 calendarRemindUtils$mmkv$2;
        INSTANCE = calendarRemindUtils$mmkv$2 = new CalendarRemindUtils$mmkv$2();
    }

    CalendarRemindUtils$mmkv$2() {
        super(0);
    }

    public final MMKV invoke() {
        return MMKV.I("kv_calendar");
    }
}

