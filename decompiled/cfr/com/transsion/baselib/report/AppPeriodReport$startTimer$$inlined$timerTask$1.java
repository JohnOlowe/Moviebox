/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report;

import com.transsion.baselib.report.AppPeriodReport;
import java.util.TimerTask;
import lg.a;
import lg.a$a;

public final class AppPeriodReport$startTimer$$inlined$timerTask$1
extends TimerTask {
    final /* synthetic */ boolean $background$inlined;

    public AppPeriodReport$startTimer$$inlined$timerTask$1(boolean bl) {
        this.$background$inlined = bl;
    }

    public void run() {
        Object object = a.a;
        boolean bl = this.$background$inlined;
        long l8 = AppPeriodReport.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("period event ");
        stringBuilder.append(bl);
        stringBuilder.append(" period ");
        stringBuilder.append(l8);
        stringBuilder.append(" ");
        String string2 = stringBuilder.toString();
        a$a.f((a$a)object, "AppPeriodReport", string2, false, 4, null);
        object = AppPeriodReport.a;
        Long l9 = AppPeriodReport.a();
        boolean bl2 = this.$background$inlined;
        ((AppPeriodReport)object).d(l9, bl2);
    }
}

